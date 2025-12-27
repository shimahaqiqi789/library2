package org.example.library;

import org.example.Printable;

import java.util.ArrayList;
import java.util.List;

public class LibraryDao implements Printable {

    private List<Library> libraryList = new ArrayList<>();
    private Long counter = 1L;


    public Library addLibrary(Library library) {
        library.setId(counter++);
        libraryList.add(library);
        System.out.println("id is="+library.getId());
        return library;
    }

    public Library showLibrary(Long id) {
        for (Library library : libraryList) {
            if (library.getId().equals(id)) {
                return library;
            }
        }
        return null;
    }


    public Library updateLibrary(Long id, Library newLibrary) {
        for (Library l : libraryList) {
            if (l.getId().equals(id)) {
                l.setName(newLibrary.getName());
                l.setCity(newLibrary.getCity());
                return l;
            }
        }
        return null;
    }


    public boolean deleteLibrary(Long id) {
        for (int i = 0; i < libraryList.size(); i++) {
            if (libraryList.get(i).getId().equals(id)) {
                libraryList.remove(i);
                return true;
            }
        }
        return false;
    }


    public List<Library> getAll() {
        return libraryList;
    }
    @Override
    public void print() {
        System.out.println("library");
    }
}
