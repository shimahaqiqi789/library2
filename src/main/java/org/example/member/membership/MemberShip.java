package org.example.member.membership;

import org.example.member.SEXUALITY;
import org.example.member.Members;

public class MemberShip extends Members {


    private int age;
    private SEXUALITY sexuality;

    //constructor


    public MemberShip() {
    }

//    public MemberShip(Long id, String firstName, String lastName, int age, SEXUALITY sexuality) {
//        super(id,firstName,lastName);
//
//        this.age = age;
//        this.sexuality = sexuality;
//    }

    //setter


    public void setAge(int age) {

        if (age <= 0) {
            throw new IllegalArgumentException("سن باید عددی بزرگ‌تر از صفر باشد");
        }

        if (age > 150) {
            throw new IllegalArgumentException("سن واردشده غیرمنطقی است");
        }
        this.age = age;
    }

    public void setSexuality(SEXUALITY sexuality) {
        if (sexuality == null) {
            throw new IllegalArgumentException("مقدار گرایش جنسی نمی‌تواند null باشد");
        }
        this.sexuality = sexuality;
    }

    public int getAge() {
        return age;
    }

    public SEXUALITY getSexuality() {
        return sexuality;
    }

    @Override
    public String toString() {
        return "MemberShip{" +
                "firstName='" + getFirstName() + '\'' +
                ", lastName='" + getLastName() + '\'' +
                ", age=" + age +
                ", sexuality=" + sexuality +
                '}';
    }
}
