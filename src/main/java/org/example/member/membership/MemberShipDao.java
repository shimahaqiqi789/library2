package org.example.member.membership;

import org.example.Printable;
import org.example.author.Author;
import org.example.member.SEXUALITY;

import java.util.*;

public class MemberShipDao implements Printable {

    private Long idCounter = 1L;
    private final List<MemberShip> memberShipList = new ArrayList<>();
    private final Map<Long, String> borrowedBooks = new HashMap<>();


    public MemberShip addMemberShip(MemberShip memberShip) {


        memberShip.setId(idCounter++);
        memberShipList.add(memberShip);
        System.out.println("id is="+memberShip.getId());
        return memberShip;
    }


    public MemberShip showMemberShip(Long id,MemberShip memberShip) {
        for (MemberShip m : memberShipList) {
            if (id.equals(m.getId())) {
                return m;
            }
        }
        System.out.println("membership not found!");
        return null;
    }


    public List<MemberShip> getAll() {
        return memberShipList;
    }


    public MemberShip editMemberShip(Long id ,MemberShip memberShip) {


        for (MemberShip memberShip1 : memberShipList) {
            if (memberShip1.getId().equals(id)) {
                memberShip1.setFirstName(memberShip1.getFirstName());
                memberShip1.setLastName(memberShip1.getLastName());
                memberShip1.setAge(memberShip1.getAge());
                break;
            }
        }
        return memberShip;
    }


    public boolean delete(Long id) {
        Iterator<MemberShip> iterator = memberShipList.iterator();

        while (iterator.hasNext()) {
            MemberShip m = iterator.next();
            if (id.equals(m.getId())) {
                iterator.remove();
                borrowedBooks.remove(id); // پاک شدن امانت‌ها
                System.out.println("membership deleted");
                return true;
            }
        }

        System.out.println("membership not found!");
        return false;
    }


//    public void borrowBook(Long memberId) {
//
//        if (borrowedBooks.containsKey(memberId)) {
//            System.out.println("this member already borrowed a book");
//            return;
//        }
//
//        borrowedBooks.put(memberId);
//        System.out.println("book borrowed: " + bookTitle);
//    }
//
//    public void returnBook(Long memberId) {
//
//        if (!borrowedBooks.containsKey(memberId)) {
//            System.out.println("this member has no borrowed book");
//            return;
//        }
//
//        String title = borrowedBooks.remove(memberId);
//        System.out.println("book returned: " + title);
//    }
    @Override
    public void print() {
        System.out.println("membership");
    }
}
