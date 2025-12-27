package org.example.member.librarian;

import org.example.member.Members;

public class Librarian extends Members {
    private double salary;

    public Librarian() {
    }

    public Librarian(Long id, String firstName, String lastName, double salary){
        super(id,firstName,lastName);
        this.salary=salary;

    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {

        if (salary <= 0) {
            throw new IllegalArgumentException("حقوق نمی‌تواند صفر یا منفی باشد");
        }

        if (salary > 1_000_000_000) {
            throw new IllegalArgumentException("مقدار حقوق غیرمنطقی است");
        }
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Librarian{" +
                "salary=" + salary +
                '}';
    }
}
