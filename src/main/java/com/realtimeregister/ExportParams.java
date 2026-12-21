package com.realtimeregister;

import org.jspecify.annotations.Nullable;

/**
 * What selects the records of an export: filter conditions, an order and a free-text
 * {@code q}. An export is every matching record in one answer, so there is no page to ask
 * for and nothing to count. Unset parameters are not sent.
 *
 * <p>{@code L} is the listing's filter class, and an export's parameters start there:
 * {@code DomainFilter.exportParams()} for {@code exportDomains}.
 *
 * <pre>{@code
 * try (Stream<SparseDomain> rows = client.domains().exportDomains(
 *         List.of(DomainFields.expiryDate),
 *         DomainFilter.exportParams().filter(DomainFilter.tld.eq("nl")).build())) {
 *     rows.forEach(row -> System.out.println(row.getDomainName() + " " + row.getExpiryDate()));
 * }
 * }</pre>
 *
 * <p>Instances are immutable and safe to reuse across calls.
 */
public final class ExportParams<L> {

    private static final ExportParams<Object> NONE = new Builder<Object>().build();

    private final java.util.List<Filter<L>> filter;
    private final java.util.List<Filter.Order<L>> order;
    private final @Nullable String q;

    private ExportParams(Builder<L> builder) {
        this.filter = Filter.copy(builder.filter);
        this.order = java.util.Collections.unmodifiableList(new java.util.ArrayList<Filter.Order<L>>(builder.order));
        this.q = builder.q;
    }

    /**
     * A new builder for the export of the listing of filter class {@code L}.
     * {@code DomainFilter.exportParams()} says the same with less.
     *
     * @param <L> the listing's filter class
     * @return the builder
     */
    public static <L> Builder<L> builder() {
        return new Builder<L>();
    }

    /**
     * Every record.
     *
     * @param <L> the listing's filter class
     * @return the empty parameters
     */
    @SuppressWarnings("unchecked") // nothing in it mentions L
    public static <L> ExportParams<L> none() {
        return (ExportParams<L>) NONE;
    }

    /**
     * The filter conditions, in the order given. Empty, never null, when there are none.
     *
     * @return the conditions
     */
    public java.util.List<Filter<L>> getFilter() {
        return filter;
    }

    /**
     * How the records are sorted. Empty, never null, when unset.
     *
     * @return the order
     */
    public java.util.List<Filter.Order<L>> getOrder() {
        return order;
    }

    /**
     * The free-text query, or null.
     *
     * @return the query
     */
    public @Nullable String getQ() {
        return q;
    }

    @Override
    public String toString() {
        return "ExportParams{filter=" + filter + ", order=" + order + ", q=" + q + "}";
    }

    @Override
    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExportParams<?>)) {
            return false;
        }
        ExportParams<?> that = (ExportParams<?>) other;
        return filter.equals(that.filter) && order.equals(that.order) && java.util.Objects.equals(q, that.q);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(filter, order, q);
    }

    /**
     * Fluent builder for {@link ExportParams}.
     *
     * @param <L> the listing's filter class
     */
    public static final class Builder<L> {
        private final java.util.List<Filter<L>> filter = new java.util.ArrayList<Filter<L>>();
        private final java.util.List<Filter.Order<L>> order = new java.util.ArrayList<Filter.Order<L>>();
        private @Nullable String q;

        private Builder() { }

        /**
         * Adds filter conditions, after any added before: each is sent as one query
         * parameter, in that order.
         *
         * @param conditions the conditions, from the listing's filter class
         * @return this builder
         * @throws IllegalArgumentException when a condition is null
         */
        @SafeVarargs
        public final Builder<L> filter(Filter<L>... conditions) {
            return filter(java.util.Arrays.asList(conditions));
        }

        /**
         * Adds filter conditions, after any added before, in the collection's order.
         *
         * @param conditions the conditions, from the listing's filter class
         * @return this builder
         * @throws IllegalArgumentException when a condition is null
         */
        public Builder<L> filter(java.util.Collection<? extends Filter<L>> conditions) {
            for (Filter<L> condition : conditions) {
                if (condition == null) {
                    throw new IllegalArgumentException("a filter condition cannot be null");
                }
                this.filter.add(condition);
            }
            return this;
        }

        /**
         * Adds to how the records are sorted, after any added before.
         *
         * @param order the values, from the listing's order class
         * @return this builder
         * @throws IllegalArgumentException when a value is null
         */
        @SafeVarargs
        public final Builder<L> order(Filter.Order<L>... order) {
            return order(java.util.Arrays.asList(order));
        }

        /**
         * Adds to how the records are sorted, after any added before, in the collection's order.
         *
         * @param order the values, from the listing's order class
         * @return this builder
         * @throws IllegalArgumentException when a value is null
         */
        public Builder<L> order(java.util.Collection<? extends Filter.Order<L>> order) {
            for (Filter.Order<L> sort : order) {
                if (sort == null) {
                    throw new IllegalArgumentException("an order value cannot be null");
                }
                this.order.add(sort);
            }
            return this;
        }

        /**
         * The free-text query; null unsets it.
         *
         * @param q the query, or null
         * @return this builder
         */
        public Builder<L> q(@Nullable String q) {
            this.q = q;
            return this;
        }

        /**
         * Builds the parameters.
         *
         * @return the parameters
         */
        public ExportParams<L> build() {
            return new ExportParams<L>(this);
        }
    }
}
