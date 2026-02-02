/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;
public class PageRequest {
    private int pageIndex;
    private int pageSize;
    private String keyword;
    private String sortField;
    private String sortOrder;
    private Boolean enabled;

    public PageRequest(int pageIndex, int pageSize, String keyword, String sortField, String sortOrder, Boolean enabled) {
        this.pageIndex = pageIndex;
        this.pageSize = pageSize;
        this.keyword = keyword;
        this.sortField = sortField;
        this.sortOrder = sortOrder;
        this.enabled = enabled;
    }

    // Getters
    public int getPageIndex() { return pageIndex; }
    public int getPageSize() { return pageSize; }
    public String getKeyword() { return keyword; }
    public String getSortField() { return sortField; }
    public String getSortOrder() { return sortOrder; }
    public Boolean getEnabled() { return enabled; }
}