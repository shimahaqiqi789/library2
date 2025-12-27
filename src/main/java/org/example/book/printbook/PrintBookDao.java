package org.example.book.printbook;

import org.example.Printable;

import java.util.ArrayList;
import java.util.List;

public class PrintBookDao implements Printable {

    private Long idCounter = 1L;
    private List<PrintBook> printBookList = new ArrayList<>();


    public PrintBook addPrintBook(PrintBook printBook) {
        printBook.setId(idCounter++);
        printBookList.add(printBook);
        System.out.println("id is="+printBook.getId());
        return printBook;
    }


    public PrintBook showPrintBook(Long id) {
        for (PrintBook printBook : printBookList) {
            if (printBook.getId().equals(id)) {
                return printBook;
            }
        }
        return null;
    }

    // UPDATE
    public boolean updatePrintBook(Long id, PrintBook newPrintBook) {
        for (PrintBook pb : printBookList) {
            if (pb.getId().equals(id)) {
                pb.setTitle(newPrintBook.getTitle());
                pb.setPageCount(newPrintBook.getPageCount());
                return true;
            }
        }
        return false;
    }


    public boolean deletePrintBook(Long id) {
        for (int i = 0; i < printBookList.size(); i++) {
            if (printBookList.get(i).getId().equals(id)) {
                printBookList.remove(i);
                return true;
            }
        }
        return false;
    }


    public List<PrintBook> getAll() {
        return printBookList;
    }

    @Override
    public String toString() {
        return "PrintBookDao{" +
                "idCounter=" + idCounter +
                ", printBookList=" + printBookList +
                '}';
    }
    @Override
    public void print() {
        System.out.println("PRINT BOOK");
    }
}
