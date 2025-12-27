package org.example.member.librarian;

import org.example.Printable;
import org.example.library.LibraryDao;

import java.util.ArrayList;
import java.util.List;

public class LibrarianDao implements Printable {

    private Long idCounter = 1L;
    private final List<Librarian> librarianList = new ArrayList<>();


    public Librarian addLibrarian(Librarian librarian) {
        librarian.setId(idCounter++);
        librarianList.add(librarian);
        System.out.println("id is="+librarian.getId());
        return librarian;
    }


    public Librarian showLibrarian(Long id) {
        for (Librarian librarian : librarianList) {
            if (librarian.getId().equals(id)) {
                return librarian;
            }
        }
        return null;
    }


    public Librarian updateLibrarian(Long id, Librarian newLibrarian) {
        for (Librarian l : librarianList) {
            if (l.getId().equals(id)) {
                l.setFirstName(newLibrarian.getFirstName());
                l.setLastName(newLibrarian.getLastName());
                l.setSalary(newLibrarian.getSalary());
                return l;
            }
        }
        return null;
    }


    public boolean deleteLibrarian(Long id) {
        for (int i = 0; i < librarianList.size(); i++) {
            if (librarianList.get(i).getId().equals(id)) {
                librarianList.remove(i);
                return true;
            }
        }
        return false;
    }

    public List<Librarian> getAll() {
        return librarianList;
    }
    @Override
    public void print() {
        System.out.println("librarian");
    }
}
