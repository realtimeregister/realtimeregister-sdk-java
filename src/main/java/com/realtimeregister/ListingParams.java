package com.realtimeregister;

import org.jspecify.annotations.Nullable;

/**
 * The parameters of a listing, as one object: its filter conditions, its order, the page
 * ({@code offset}, {@code limit}), a free-text {@code q} and whether to count the matches.
 * Unset parameters are not sent, so the api's own defaults apply.
 *
 * <p>{@code L} is the listing's filter class, and a listing's parameters start there:
 * {@code DomainFilter.params()} for {@code listDomains}. Its conditions and order fit that
 * listing and no other, which the compiler holds you to.
 *
 * <pre>{@code
 * DomainsList first = client.domains().listDomains(ListingParams.none());
 *
 * DomainsList page = client.domains().listDomains(DomainFilter.params()
 *         .filter(DomainFilter.domainName.notLike("a%"), DomainFilter.tld.eq("nl"))
 *         .order(DomainOrder.createdDateDesc)
 *         .limit(10)
 *         .build());
 *
 * SparseDomainsList trimmed = client.domains().listDomainsSparse(
 *         List.of(DomainFields.domainName, DomainFields.expiryDate),
 *         DomainFilter.params().limit(10).build());
 *
 * for (Domain domain : client.domains().listDomainsAll(DomainFilter.params().limit(100).build())) {
 *     System.out.println(domain.getDomainName());
 * }
 * }</pre>
 *
 * <p>A {@code fields} selection is not one of these: it answers with a different type, so
 * it is an argument of its own, of {@code listDomainsSparse} and {@code exportDomains}.
 *
 * <p>Instances are immutable and safe to reuse across calls.
 */
public final class ListingParams<L> {

    private static final ListingParams<Object> NONE = new Builder<Object>().build();

    private final java.util.List<Filter<L>> filter;
    private final java.util.List<Filter.Order<L>> order;
    private final @Nullable Integer offset;
    private final @Nullable Integer limit;
    private final @Nullable String q;
    private final @Nullable Boolean total;

    private ListingParams(Builder<L> builder) {
        this.filter = Filter.copy(builder.filter);
        this.order = java.util.Collections.unmodifiableList(new java.util.ArrayList<Filter.Order<L>>(builder.order));
        this.offset = builder.offset;
        this.limit = builder.limit;
        this.q = builder.q;
        this.total = builder.total;
    }

    /**
     * A new builder for the listing of filter class {@code L}; every parameter starts unset and
     * unset parameters are not sent. {@code DomainFilter.params()} says the same with less.
     *
     * @param <L> the listing's filter class
     * @return the builder
     */
    public static <L> Builder<L> builder() {
        return new Builder<L>();
    }

    /**
     * No listing parameters at all - the api's own defaults.
     *
     * @param <L> the listing's filter class
     * @return the empty parameters
     */
    @SuppressWarnings("unchecked") // nothing in it mentions L
    public static <L> ListingParams<L> none() {
        return (ListingParams<L>) NONE;
    }

    /** A builder seeded with these values, for deriving one listing from another. */
    public Builder<L> toBuilder() {
        return new Builder<L>()
                .filter(filter)
                .order(order)
                .offset(offset)
                .limit(limit)
                .q(q)
                .total(total);
    }

    /**
     * The filter conditions, in the order given; each is sent as one query parameter.
     * Empty, never null, when there are none.
     */
    public java.util.List<Filter<L>> getFilter() {
        return filter;
    }

    /** How the listing sorts: by the first, then the next. Empty, never null, when unset. */
    public java.util.List<Filter.Order<L>> getOrder() {
        return order;
    }

    /** The first record to return; null when unset. */
    public @Nullable Integer getOffset() {
        return offset;
    }

    /** The page size, which the server may clamp; null when unset. */
    public @Nullable Integer getLimit() {
        return limit;
    }

    /** The free-text query; null when unset. */
    public @Nullable String getQ() {
        return q;
    }

    /** Whether the answer carries the total count; null when unset, and the api counts unless told not to. */
    public @Nullable Boolean getTotal() {
        return total;
    }

    @Override
    public String toString() {
        return "ListingParams{filter=" + filter + ", order=" + order + ", offset=" + offset
                + ", limit=" + limit + ", q=" + q + ", total=" + total + "}";
    }

    @Override
    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ListingParams<?>)) {
            return false;
        }
        ListingParams<?> that = (ListingParams<?>) other;
        return java.util.Objects.equals(filter, that.filter)
                && java.util.Objects.equals(order, that.order)
                && java.util.Objects.equals(offset, that.offset)
                && java.util.Objects.equals(limit, that.limit)
                && java.util.Objects.equals(q, that.q)
                && java.util.Objects.equals(total, that.total);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(filter, order, offset, limit, q, total);
    }

    /** Fluent builder for {@link ListingParams}. */
    public static final class Builder<L> {
        private final java.util.List<Filter<L>> filter = new java.util.ArrayList<Filter<L>>();
        private final java.util.List<Filter.Order<L>> order = new java.util.ArrayList<Filter.Order<L>>();
        private @Nullable Integer offset;
        private @Nullable Integer limit;
        private @Nullable String q;
        private @Nullable Boolean total;

        private Builder() { }

        /**
         * Adds filter conditions, after any added before: each is sent as one query
         * parameter, in that order, and the same field may repeat. Build them with a
         * listing's generated filter class, e.g.
         * {@code filter(DomainFilter.domainName.notLike("a%"), DomainFilter.field("customField").eq("x"))}.
         *
         * @throws IllegalArgumentException when a condition is null
         */
        @SafeVarargs
        public final Builder<L> filter(Filter<L>... conditions) {
            return filter(java.util.Arrays.asList(conditions));
        }

        /**
         * Adds filter conditions, after any added before, in the collection's order.
         *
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
         * Adds to how the listing sorts, after any added before: by the first, then the next.
         * Take the values from the listing's generated order class, e.g.
         * {@code order(DomainOrder.expiryDateDesc, DomainOrder.domainName)}.
         *
         * @throws IllegalArgumentException when a value is null
         */
        @SafeVarargs
        public final Builder<L> order(Filter.Order<L>... order) {
            return order(java.util.Arrays.asList(order));
        }

        /**
         * Adds to how the listing sorts, after any added before, in the collection's order.
         *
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

        /** The first record to return; null unsets it. */
        public Builder<L> offset(@Nullable Integer offset) {
            this.offset = offset;
            return this;
        }

        /** The page size, which the server may clamp; null unsets it. */
        public Builder<L> limit(@Nullable Integer limit) {
            this.limit = limit;
            return this;
        }

        /** The free-text query; null unsets it. */
        public Builder<L> q(@Nullable String q) {
            this.q = q;
            return this;
        }

        /** Whether the answer carries the total count; null unsets it. */
        public Builder<L> total(@Nullable Boolean total) {
            this.total = total;
            return this;
        }

        public ListingParams<L> build() {
            return new ListingParams<L>(this);
        }
    }
}
