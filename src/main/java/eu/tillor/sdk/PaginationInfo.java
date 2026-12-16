package eu.tillor.sdk;

/** Where a page sits in its list. */
public record PaginationInfo(Integer page, Integer limit, Integer total, Integer pageCount, Boolean hasNextPage, Boolean hasPreviousPage, Integer nextPage, Integer previousPage) {
    /** Internal: reads the pagination fields of any generated meta model. */
    public static PaginationInfo from(Object meta) {
        if (meta == null) return new PaginationInfo(null, null, null, null, null, null, null, null);
        return new PaginationInfo(num(meta, "getPage"), num(meta, "getLimit"), num(meta, "getTotal"), num(meta, "getPageCount"),
                bool(meta, "getHasNextPage"), bool(meta, "getHasPreviousPage"), num(meta, "getNextPage"), num(meta, "getPreviousPage"));
    }

    private static Object get(Object meta, String getter) {
        try {
            return meta.getClass().getMethod(getter).invoke(meta);
        } catch (ReflectiveOperationException e) {
            return null;
        }
    }

    private static Integer num(Object meta, String getter) {
        return get(meta, getter) instanceof Number n ? n.intValue() : null;
    }

    private static Boolean bool(Object meta, String getter) {
        return get(meta, getter) instanceof Boolean b ? b : null;
    }
}
