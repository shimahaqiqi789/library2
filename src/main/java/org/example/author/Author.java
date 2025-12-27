package org.example.author;

import org.example.base.BaseEntity;

import java.time.LocalDate;

public class Author extends BaseEntity {
    private String name;
    private LocalDate birthDate;
    private String nationality;

    public Author( ) {

    }

    public Author(Long id, String name, LocalDate birthDate, String nationality) {
        super(id);
        this.name=name;
        this.birthDate=birthDate;
        this.nationality=nationality;
    }

    public String getName() {
        return name;
    }

    public void setName(String name)  {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("نام معتبر نیست");
        }
        if (!name.matches("^[a-zA-Z\u0600-\u06FF\\s]+$")) {
            throw new IllegalArgumentException("نام فقط می‌تواند شامل حروف فارسی یا انگلیسی باشد");
        }
        this.name = name;
    }





    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        if (nationality == null || nationality.trim().isEmpty()) {
            throw new IllegalArgumentException("ملیت نمی‌تواند خالی باشد");
        }

        if (!nationality.matches("^[a-zA-Z\u0600-\u06FF\\s]+$")) {
            throw new IllegalArgumentException("ملیت فقط می‌تواند شامل حروف فارسی یا انگلیسی باشد");
        }

        this.nationality = nationality;
    }

    @Override
    public String toString() {
        return "Author{" +
                "name='" + name + '\'' +
                ", birthDate=" + birthDate +
                ", nationality='" + nationality + '\'' +
                '}';
    }
}
