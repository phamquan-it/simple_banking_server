package solution.dto;

import java.io.Serializable;
import java.util.List;

public class PaginatedResult<T extends Serializable> implements Serializable {
    private static final long serialVersionUID = 1L;

    private List<T> data;
    private long total;
    private int pageIndex;
    private int pageSize;

    public PaginatedResult(List<T> data, long total, int pageIndex, int pageSize) {
        this.data = data;
        this.total = total;
        this.pageIndex = pageIndex;
        this.pageSize = pageSize;
    }

    public List<T> getData() { return data; }
    public long getTotal() { return total; }
    public int getPageIndex() { return pageIndex; }
    public int getPageSize() { return pageSize; }

    public int getTotalPages() {
        return (int) Math.ceil((double) total / pageSize);
    }
}
