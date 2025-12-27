package org.example.library;

import org.example.base.BaseEntity;

public  class Library extends BaseEntity {
    private String name;
    private String city;

    public Library() {
    }

    public Library(Long id, String name, String city) {
        super(id);
        this.name=name;
        this.city=city;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("نام نمی‌تواند خالی یا null باشد");
        }


        if (!name.matches("^[a-zA-Z\u0600-\u06FF\\s]+$")) {
            throw new IllegalArgumentException("نام فقط می‌تواند شامل حروف فارسی یا انگلیسی باشد");
        }
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        if (city == null || city.trim().isEmpty()) {
            throw new IllegalArgumentException("نام شهر نمی‌تواند خالی یا null باشد");
        }


        if (!city.matches("^[a-zA-Z\u0600-\u06FF\\s]+$")) {
            throw new IllegalArgumentException("نام شهر فقط می‌تواند شامل حروف فارسی یا انگلیسی باشد");
        }
        this.city = city;
    }

    @Override
    public String toString() {
        return "Library{" +
                "name='" + name + '\'' +
                ", city='" + city + '\'' +
                '}';
    }
}
