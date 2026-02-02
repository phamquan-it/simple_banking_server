package utils;

import javax.servlet.http.HttpServletRequest;

public class PaginationUtils {

    public static PageRequest buildPageRequest(HttpServletRequest request) {
        int pageIndex = 1;
        int pageSize = 10;

        // page
        String pageParam = request.getParameter("page");
        if (pageParam != null) {
            try { pageIndex = Math.max(1, Integer.parseInt(pageParam)); } catch (NumberFormatException e) { pageIndex = 1; }
        }

        // pageSize
        String sizeParam = request.getParameter("pageSize");
        if (sizeParam != null) {
            try { pageSize = Math.max(1, Integer.parseInt(sizeParam)); } catch (NumberFormatException e) { pageSize = 10; }
        }

        // keyword search
        String keyword = request.getParameter("keyword");
        if (keyword != null && keyword.trim().isEmpty()) keyword = null;

        // sorting
        String sortField = request.getParameter("sortField");
        String sortOrder = request.getParameter("sortOrder");
        if (sortField == null || sortField.trim().isEmpty()) sortField = "userId";
        if (sortOrder == null || !(sortOrder.equalsIgnoreCase("ASC") || sortOrder.equalsIgnoreCase("DESC"))) sortOrder = "DESC";

        // filter enabled
        Boolean enabled = null;
        String enabledParam = request.getParameter("enabled");
        if ("true".equalsIgnoreCase(enabledParam)) enabled = true;
        else if ("false".equalsIgnoreCase(enabledParam)) enabled = false;

        return new PageRequest(pageIndex, pageSize, keyword, sortField, sortOrder, enabled);
    }
}
