
package org.example.author;

import org.example.Printable;

import java.util.ArrayList;
import java.util.List;

public class AuthorDao implements Printable {

    private static List<Author> authorList = new ArrayList<>();
    private static long idCounter = 1;


    public void addAuthor(Author author) {
        author.setId(idCounter++);
        authorList.add(author);
    }

    public Author showAuthor(Long id) {
        for (Author a : authorList) {
            if (a.getId().equals(id)) {
                return a;
            }
        }
        return null;
    }

    public Author updateAuthor(Long id, Author newAuthor) {
        if (newAuthor == null) {
            throw new IllegalArgumentException("Author جدید نمی‌تواند null باشد");
        }

        for (Author a : authorList) {
            if (a.getId().equals(id)) {
                a.setName(newAuthor.getName());
                a.setNationality(newAuthor.getNationality());

                return a;
            }
        }

        return null;
    }


    public boolean deleteAuthor(Long id) {
        for (int i = 0; i < authorList.size(); i++) {
            if (authorList.get(i).getId().equals(id)) {
                authorList.remove(i);
                return true;
            }
        }
        return false;
    }

    public List<Author> getAll() {
        return authorList;
    }

    @Override
    public void print() {
        System.out.println("author");
    }
}
