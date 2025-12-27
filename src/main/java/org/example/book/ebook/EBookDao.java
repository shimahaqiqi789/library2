package org.example.book.ebook;

import org.example.Printable;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class EBookDao implements Printable {
    Scanner input = new Scanner(System.in);
    private
    static Long idCounter = 1L;
    private List<EBook>ebookList=new ArrayList<>();

    public void addEBook(EBook ebook) {
        ebook.setId(idCounter++);
        ebookList.add(ebook);
        System.out.println("id is="+ebook.getId());
    }

    public EBook showEBook(Long id) {
        for (EBook ebook : ebookList) {
            if (ebook.getId().equals(id)) {
                return ebook;
            }
        }
        return null;
    }

    public EBook updateEBook(Long id, EBook newEBook) {
        for (EBook ebook : ebookList) {
            if (ebook.getId().equals(id)) {
                ebook.setTitle(newEBook.getTitle());
                ebook.setFileSize(newEBook.getFileSize());
                return ebook;
            }
        }
        return null;
    }
    public boolean deleteEBook(Long id) {
        for (int i = 0; i < ebookList.size(); i++) {
            if (ebookList.get(i).getId().equals(id)) {
                ebookList.remove(i);
                return true;
            }
        }
        return false;
    }


    public List<EBook> getAll() {
        return ebookList;
    }
    @Override
    public void print() {
        System.out.println("ebook");
    }
}
