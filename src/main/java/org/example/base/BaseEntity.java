package org.example.base;

public abstract class BaseEntity {
    private  Long id;

    public BaseEntity() {
    }

    public BaseEntity(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }


    public void setId(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("شناسه نمی‌تواند null باشد");
        }

        if (id <= 0) {
            throw new IllegalArgumentException("شناسه باید عددی بزرگ‌تر از صفر باشد");
        }

        this.id = id;
    }

}
