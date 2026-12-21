package com.realtimeregister;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;
import org.jspecify.annotations.Nullable;

/**
 * One condition of a listing's {@code filter}: a field, an operator and a value.
 *
 * <p>A listing takes its conditions as a list, so the same field may appear more than
 * once - the api ANDs them - and each condition is sent as one query parameter, in the
 * order given: {@code field=value} for {@code eq}, {@code field:operator=value}
 * otherwise. A condition is built from a field handle, never directly: every listing
 * with documented fields has a generated filter class (e.g. {@code DomainFilter} for
 * {@code listDomains}) with one typed handle per field, and its {@code field(name)} is a text
 * handle for a name only known as text. {@code L} is that class: a condition fits the listing
 * it was built for and no other.
 *
 * <pre>{@code
 * client.domains().listDomains(DomainFilter.params()
 *         .filter(DomainFilter.domainName.notLike("a%"),
 *                 DomainFilter.domainName.notLike("b%"),
 *                 DomainFilter.expiryDate.lt(OffsetDateTime.parse("2026-01-01T00:00:00Z")),
 *                 DomainFilter.field("customField").eq("x"))
 *         .build());
 * }</pre>
 *
 * <p>Each handle has one method per operator its kind of field allows:
 * <table border="1">
 *   <caption>Operators per kind of field</caption>
 *   <tr><th>handle</th><th>methods</th></tr>
 *   <tr><td>{@link TextField}</td><td>eq ne like notLike gt lt gte lte isIn notIn isNull notNull</td></tr>
 *   <tr><td>{@link NumberField}</td><td>eq ne gt lt gte lte isIn notIn isNull notNull</td></tr>
 *   <tr><td>{@link TimeField}</td><td>eq gt lt gte lte isNull notNull</td></tr>
 *   <tr><td>{@link BooleanField}</td><td>eq ne isNull notNull</td></tr>
 *   <tr><td>{@link EnumField}</td><td>eq ne like notLike isIn notIn isNull notNull</td></tr>
 * </table>
 *
 * <p>A handle formats the value the way the api reads it: a number in decimal, a boolean
 * as {@code true}/{@code false}, an enum as its wire value, a timestamp in UTC with a
 * {@code Z}, to the second, with milliseconds only when there are any. {@code isIn} and
 * {@code notIn} send their values as one comma-separated value, and {@code isNull} and
 * {@code notNull} send {@code true}. A condition the api would misread is refused with an
 * {@link IllegalArgumentException} when it is built, before anything is sent: a field
 * name that is not ASCII letters, an empty {@code isIn}/{@code notIn}, one of their values
 * containing a comma (the api splits on commas), or a null value.
 *
 * <p>Instances are immutable and safe to reuse across calls.
 */
public final class Filter<L> {

    private static final Pattern FIELD_NAME = Pattern.compile("^[a-zA-Z]+$");
    private static final DateTimeFormatter SECONDS = DateTimeFormatter.ofPattern("uuuu-MM-dd'T'HH:mm:ss");
    private static final DateTimeFormatter MILLISECONDS = DateTimeFormatter.ofPattern("uuuu-MM-dd'T'HH:mm:ss.SSS");

    private final String key;
    private final String value;

    private Filter(String field, String operator, String value) {
        this.key = "eq".equals(operator) ? field : field + ":" + operator;
        this.value = value;
    }

    /** The query parameter name: the field, then {@code :operator} unless it is {@code eq}. */
    public String getKey() {
        return key;
    }

    /** The formatted value, as it is sent. */
    public String getValue() {
        return value;
    }

    /**
     * The query pairs of a listing's conditions, one per condition in the order given.
     * Used by the generated listings; a null list sends nothing.
     *
     * @throws IllegalArgumentException when the list holds a null condition
     */
    static List<Pair> toPairs(@Nullable Collection<? extends Filter<?>> conditions) {
        List<Pair> pairs = new ArrayList<Pair>();
        if (conditions == null) {
            return pairs;
        }
        for (Filter<?> condition : conditions) {
            if (condition == null) {
                throw new IllegalArgumentException("a filter condition cannot be null");
            }
            pairs.add(new Pair(condition.key, condition.value));
        }
        return pairs;
    }

    @Override
    public String toString() {
        return key + "=" + value;
    }

    @Override
    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Filter<?>)) {
            return false;
        }
        Filter<?> that = (Filter<?>) other;
        return key.equals(that.key) && value.equals(that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(key, value);
    }

    // ------------------------------------------------------------------------ formatting

    private static String checkedName(String name) {
        if (name == null || !FIELD_NAME.matcher(name).matches()) {
            throw new IllegalArgumentException("a filter field name must be ASCII letters only, got "
                    + (name == null ? "null" : "`" + name + "`"));
        }
        return name;
    }

    private static <T> T present(T value, String field, String operator) {
        if (value == null) {
            throw new IllegalArgumentException("the value of filter `" + field + ":" + operator
                    + "` cannot be null; use isNull() or notNull() for a missing value");
        }
        return value;
    }

    private static String number(Number value) {
        if (value instanceof java.math.BigDecimal) {
            return ((java.math.BigDecimal) value).toPlainString();
        }
        if (value instanceof Double || value instanceof Float) {
            return new java.math.BigDecimal(value.toString()).stripTrailingZeros().toPlainString();
        }
        return value.toString();
    }

    private static String time(OffsetDateTime value) {
        OffsetDateTime utc = value.withOffsetSameInstant(ZoneOffset.UTC).truncatedTo(ChronoUnit.MILLIS);
        return (utc.getNano() == 0 ? SECONDS : MILLISECONDS).format(utc) + "Z";
    }

    private static String wire(Object value) {
        // an enum's UNRECOGNIZED is no value the api accepts
        Extras.refuseUnrecognized(value);
        return String.valueOf(value);
    }

    /** One comma-joined value of a list operator, each value formatted by {@code format}. */
    private static <T> String joined(Iterable<? extends T> values, String field, String operator,
            java.util.function.Function<? super T, String> format) {
        if (values == null) {
            throw new IllegalArgumentException("the values of filter `" + field + ":" + operator
                    + "` cannot be null");
        }
        StringBuilder joined = new StringBuilder();
        boolean empty = true;
        for (T value : values) {
            String text = format.apply(present(value, field, operator));
            if (text.contains(",")) {
                throw new IllegalArgumentException("a value of filter `" + field + ":" + operator
                        + "` cannot contain a comma, the api splits the list on commas: `" + text + "`");
            }
            if (!empty) {
                joined.append(',');
            }
            joined.append(text);
            empty = false;
        }
        if (empty) {
            throw new IllegalArgumentException("filter `" + field + ":" + operator
                    + "` takes at least one value, got an empty list");
        }
        return joined.toString();
    }

    // ------------------------------------------------------------------------- handles

    /**
     * What every handle shares: the wire name, and the two operators every kind allows.
     * Not extended outside this class.
     */
    public abstract static class Field<L> {
        final String name;

        Field(String name) {
            this.name = checkedName(name);
        }

        /** The field's name on the wire. */
        public final String getName() {
            return name;
        }

        Filter<L> condition(String operator, String value) {
            return new Filter<L>(name, operator, value);
        }

        /** The field is null: {@code field:null=true}. */
        public final Filter<L> isNull() {
            return condition("null", "true");
        }

        /** The field is not null: {@code field:not_null=true}. */
        public final Filter<L> notNull() {
            return condition("not_null", "true");
        }

        @Override
        public String toString() {
            return name;
        }
    }

    /**
     * A text field, and what a listing's {@code field(name)} answers; {@code like} and {@code notLike} take a pattern with {@code %} wildcards.
     */
    public static final class TextField<L> extends Field<L> {

        /**
         * The handle of a text field by its wire name, ASCII letters only.
         *
         * <p>Internal: the generated holders make these; a caller takes one from its holder
         * ({@code field(name)} or {@code fromText(text)} for a name only known as text).
         *
         * @hidden
         */
        public TextField(String name) {
            super(name);
        }

        private Filter<L> text(String operator, String value) {
            return condition(operator, present(value, name, operator));
        }

        /** {@code field=value} */
        public Filter<L> eq(String value) {
            return text("eq", value);
        }

        /** {@code field:ne=value} */
        public Filter<L> ne(String value) {
            return text("ne", value);
        }

        /** {@code field:like=pattern}, {@code %} matching any run of characters. */
        public Filter<L> like(String pattern) {
            return text("like", pattern);
        }

        /** {@code field:not_like=pattern}, {@code %} matching any run of characters. */
        public Filter<L> notLike(String pattern) {
            return text("not_like", pattern);
        }

        /** {@code field:gt=value} */
        public Filter<L> gt(String value) {
            return text("gt", value);
        }

        /** {@code field:lt=value} */
        public Filter<L> lt(String value) {
            return text("lt", value);
        }

        /** {@code field:gte=value} */
        public Filter<L> gte(String value) {
            return text("gte", value);
        }

        /** {@code field:lte=value} */
        public Filter<L> lte(String value) {
            return text("lte", value);
        }

        /** {@code field:in=a,b}: one of the values; at least one, none containing a comma. */
        public Filter<L> isIn(String... values) {
            return isIn(values == null ? null : Arrays.asList(values));
        }

        /** {@code field:in=a,b}: one of the values; at least one, none containing a comma. */
        public Filter<L> isIn(Collection<String> values) {
            return condition("in", joined(values, name, "in", Filter::wire));
        }

        /** {@code field:not_in=a,b}: none of the values; at least one, none containing a comma. */
        public Filter<L> notIn(String... values) {
            return notIn(values == null ? null : Arrays.asList(values));
        }

        /** {@code field:not_in=a,b}: none of the values; at least one, none containing a comma. */
        public Filter<L> notIn(Collection<String> values) {
            return condition("not_in", joined(values, name, "not_in", Filter::wire));
        }
    }

    /** A number field, sent in decimal. */
    public static final class NumberField<T extends Number, L> extends Field<L> {

        /**
         * The handle of a number field by its wire name, ASCII letters only.
         *
         * <p>Internal: the generated holders make these; a caller takes one from its holder
         * ({@code field(name)} or {@code fromText(text)} for a name only known as text).
         *
         * @hidden
         */
        public NumberField(String name) {
            super(name);
        }

        private Filter<L> numeric(String operator, T value) {
            return condition(operator, number(present(value, name, operator)));
        }

        /** {@code field=value} */
        public Filter<L> eq(T value) {
            return numeric("eq", value);
        }

        /** {@code field:ne=value} */
        public Filter<L> ne(T value) {
            return numeric("ne", value);
        }

        /** {@code field:gt=value} */
        public Filter<L> gt(T value) {
            return numeric("gt", value);
        }

        /** {@code field:lt=value} */
        public Filter<L> lt(T value) {
            return numeric("lt", value);
        }

        /** {@code field:gte=value} */
        public Filter<L> gte(T value) {
            return numeric("gte", value);
        }

        /** {@code field:lte=value} */
        public Filter<L> lte(T value) {
            return numeric("lte", value);
        }

        /** {@code field:in=1,2}: one of the values; at least one. */
        @SafeVarargs
        public final Filter<L> isIn(T... values) {
            return isIn(values == null ? null : Arrays.asList(values));
        }

        /** {@code field:in=1,2}: one of the values; at least one. */
        public Filter<L> isIn(Collection<? extends T> values) {
            return condition("in", joined(values, name, "in", Filter::number));
        }

        /** {@code field:not_in=1,2}: none of the values; at least one. */
        @SafeVarargs
        public final Filter<L> notIn(T... values) {
            return notIn(values == null ? null : Arrays.asList(values));
        }

        /** {@code field:not_in=1,2}: none of the values; at least one. */
        public Filter<L> notIn(Collection<? extends T> values) {
            return condition("not_in", joined(values, name, "not_in", Filter::number));
        }
    }

    /**
     * A timestamp field. The value is sent in UTC with a {@code Z}, to the second, with
     * milliseconds only when there are any; finer digits are dropped.
     */
    public static final class TimeField<L> extends Field<L> {

        /**
         * The handle of a timestamp field by its wire name, ASCII letters only.
         *
         * <p>Internal: the generated holders make these; a caller takes one from its holder
         * ({@code field(name)} or {@code fromText(text)} for a name only known as text).
         *
         * @hidden
         */
        public TimeField(String name) {
            super(name);
        }

        private Filter<L> timed(String operator, OffsetDateTime value) {
            return condition(operator, time(present(value, name, operator)));
        }

        /** {@code field=2026-01-02T03:04:05Z} */
        public Filter<L> eq(OffsetDateTime value) {
            return timed("eq", value);
        }

        /** {@code field:gt=2026-01-02T03:04:05Z} */
        public Filter<L> gt(OffsetDateTime value) {
            return timed("gt", value);
        }

        /** {@code field:lt=2026-01-02T03:04:05Z} */
        public Filter<L> lt(OffsetDateTime value) {
            return timed("lt", value);
        }

        /** {@code field:gte=2026-01-02T03:04:05Z} */
        public Filter<L> gte(OffsetDateTime value) {
            return timed("gte", value);
        }

        /** {@code field:lte=2026-01-02T03:04:05Z} */
        public Filter<L> lte(OffsetDateTime value) {
            return timed("lte", value);
        }
    }

    /** A boolean field, sent as {@code true} or {@code false}. */
    public static final class BooleanField<L> extends Field<L> {

        /**
         * The handle of a boolean field by its wire name, ASCII letters only.
         *
         * <p>Internal: the generated holders make these; a caller takes one from its holder
         * ({@code field(name)} or {@code fromText(text)} for a name only known as text).
         *
         * @hidden
         */
        public BooleanField(String name) {
            super(name);
        }

        /** {@code field=true} */
        public Filter<L> eq(boolean value) {
            return condition("eq", String.valueOf(value));
        }

        /** {@code field:ne=true} */
        public Filter<L> ne(boolean value) {
            return condition("ne", String.valueOf(value));
        }
    }

    /**
     * An enum field, sent as the enum's wire value. {@code like} and {@code notLike} take
     * a pattern string rather than a value. A field whose values the spec lists inline is
     * an enum field over {@code String}.
     */
    public static final class EnumField<E, L> extends Field<L> {

        /**
         * The handle of an enum field by its wire name, ASCII letters only.
         *
         * <p>Internal: the generated holders make these; a caller takes one from its holder
         * ({@code field(name)} or {@code fromText(text)} for a name only known as text).
         *
         * @hidden
         */
        public EnumField(String name) {
            super(name);
        }

        private Filter<L> enumerated(String operator, E value) {
            return condition(operator, wire(present(value, name, operator)));
        }

        /** {@code field=VALUE} */
        public Filter<L> eq(E value) {
            return enumerated("eq", value);
        }

        /** {@code field:ne=VALUE} */
        public Filter<L> ne(E value) {
            return enumerated("ne", value);
        }

        /** {@code field:like=pattern}, {@code %} matching any run of characters. */
        public Filter<L> like(String pattern) {
            return condition("like", present(pattern, name, "like"));
        }

        /** {@code field:not_like=pattern}, {@code %} matching any run of characters. */
        public Filter<L> notLike(String pattern) {
            return condition("not_like", present(pattern, name, "not_like"));
        }

        /** {@code field:in=A,B}: one of the values; at least one. */
        @SafeVarargs
        public final Filter<L> isIn(E... values) {
            return isIn(values == null ? null : Arrays.asList(values));
        }

        /** {@code field:in=A,B}: one of the values; at least one. */
        public Filter<L> isIn(Collection<? extends E> values) {
            return condition("in", joined(values, name, "in", Filter::wire));
        }

        /** {@code field:not_in=A,B}: none of the values; at least one. */
        @SafeVarargs
        public final Filter<L> notIn(E... values) {
            return notIn(values == null ? null : Arrays.asList(values));
        }

        /** {@code field:not_in=A,B}: none of the values; at least one. */
        public Filter<L> notIn(Collection<? extends E> values) {
            return condition("not_in", joined(values, name, "not_in", Filter::wire));
        }
    }

    /** An immutable copy of a list of conditions; used by {@link ListingParams}. */
    static <L> List<Filter<L>> copy(Collection<? extends Filter<L>> conditions) {
        return Collections.unmodifiableList(new ArrayList<Filter<L>>(conditions));
    }

    /**
     * One value a listing sorts on: a field, ascending or descending. The listing's generated
     * order class holds the values it documents ({@code DomainOrder.expiryDateDesc}), and its
     * {@code fromText} one only known as text. {@code L} is the listing's filter class, as for
     * a {@link Filter}.
     */
    public static final class Order<L> {
        private final String value;

        /**
         * A value by its wire form: the field name, {@code -} before it for descending.
         *
         * <p>Internal: the generated holders make these; a caller takes one from its holder
         * ({@code field(name)} or {@code fromText(text)} for a name only known as text).
         *
         * @hidden
         */
        public Order(String value) {
            this.value = Objects.requireNonNull(value, "value");
        }

        /** The value on the wire. */
        public String getValue() {
            return value;
        }

        @Override
        public String toString() {
            return value;
        }

        @Override
        public boolean equals(@Nullable Object other) {
            return other instanceof Order<?> && value.equals(((Order<?>) other).value);
        }

        @Override
        public int hashCode() {
            return value.hashCode();
        }
    }

    /**
     * One name of a {@code fields} selection. An entity's generated fields class holds the names
     * it documents ({@code DomainFields} for a domain, its {@code fromText} for one only known as
     * text); {@code L} is that class, so another's does not fit.
     */
    public static final class Selected<L> {
        private final String value;

        /**
         * A name by its wire form.
         *
         * <p>Internal: the generated holders make these; a caller takes one from its holder
         * ({@code field(name)} or {@code fromText(text)} for a name only known as text).
         *
         * @hidden
         */
        public Selected(String value) {
            this.value = Objects.requireNonNull(value, "value");
        }

        /** The name on the wire. */
        public String getValue() {
            return value;
        }

        @Override
        public boolean equals(@Nullable Object other) {
            return other instanceof Selected<?> && ((Selected<?>) other).value.equals(value);
        }

        @Override
        public int hashCode() {
            return value.hashCode();
        }

        @Override
        public String toString() {
            return value;
        }
    }

    /**
     * A selection for the query: comma separated, empty when it names nothing.
     *
     * @throws IllegalArgumentException when a name is null
     */
    static String fieldsText(@Nullable Collection<? extends Selected<?>> fields) {
        StringBuilder names = new StringBuilder();
        if (fields == null) {
            return "";
        }
        for (Selected<?> field : fields) {
            if (field == null) {
                throw new IllegalArgumentException("a field cannot be null");
            }
            names.append(names.length() == 0 ? "" : ",").append(field.value);
        }
        return names.toString();
    }

    /**
     * The query pair of a listing's order: the values comma separated, the form the api
     * documents. Used by the generated listings; a null or empty list sends nothing.
     *
     * @throws IllegalArgumentException when the list holds a null value
     */
    static List<Pair> orderToPairs(@Nullable Collection<? extends Order<?>> order) {
        List<Pair> pairs = new ArrayList<Pair>();
        if (order == null || order.isEmpty()) {
            return pairs;
        }
        StringBuilder values = new StringBuilder();
        for (Order<?> sort : order) {
            if (sort == null) {
                throw new IllegalArgumentException("an order value cannot be null");
            }
            values.append(values.length() == 0 ? "" : ",").append(sort.value);
        }
        pairs.add(new Pair("order", values.toString()));
        return pairs;
    }
}
