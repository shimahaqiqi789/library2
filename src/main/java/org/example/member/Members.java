package org.example.member;

import org.example.base.BaseEntity;

public abstract class Members extends BaseEntity {
    private String firstName;
    String lastName;

    public Members() {
    }

    public Members(Long id, String firstName, String lastName) {
        super(id);
        this.firstName=firstName;
        this.lastName=lastName;

    }

    public void setFirstName(String firstName) {
        if (firstName == null || firstName.trim().isEmpty()) {
            throw new IllegalArgumentException("نام نمی‌تواند خالی یا null باشد");
        }

        if (!firstName.matches("^[a-zA-Z\u0600-\u06FF]+$")) {
            throw new IllegalArgumentException("نام فقط می‌تواند شامل حروف فارسی یا انگلیسی باشد");
        }
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        if (lastName == null || lastName.trim().isEmpty()) {
            throw new IllegalArgumentException("نام خانوادگی نمی‌تواند خالی یا null باشد");
        }

        if (!lastName.matches("^[a-zA-Z\u0600-\u06FF]+$")) {
            throw new IllegalArgumentException("نام خانوادگی فقط می‌تواند شامل حروف فارسی یا انگلیسی باشد");
        }

        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    @Override
    public abstract String toString();
}
