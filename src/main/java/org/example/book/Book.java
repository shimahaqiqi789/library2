package org.example.book;

import org.example.base.BaseEntity;


public abstract class Book extends BaseEntity {

    private String title;

    public Book() {
    }

    public Book(Long id, String title) {
        super(id);
        this.title=title;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            System.out.println("نام نمیتونه خالی باشه ");
        }
        if (!title.matches("^[a-zA-Z\u0600-\u06FF\\s]+$")) {
            throw new IllegalArgumentException("نام فقط می‌تواند شامل حروف فارسی یا انگلیسی باشد");
        }
        this.title = title;
    }
}
