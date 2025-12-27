package org.example.book.printbook;

import org.example.book.Book;

public class PrintBook extends Book {
    private int pageCount;

    public PrintBook() {
    }

    public PrintBook(Long id, String title, int pageCount) {
        super(id,title);
        this.pageCount=pageCount;
    }

    public int getPageCount() {
        return pageCount;
    }

    public void setPageCount(int pageCount) {
        if (pageCount <= 0) {
            throw new IllegalArgumentException("تعداد صفحات نمی‌تواند صفر یا منفی باشد");
        }

        if (pageCount > 10000) {
            throw new IllegalArgumentException("تعداد صفحات غیرمنطقی است");
        }

        this.pageCount = pageCount;
    }

    @Override
    public String toString() {
        return "PrintBook{" +
                "pageCount=" + pageCount +
                '}';
    }
}
