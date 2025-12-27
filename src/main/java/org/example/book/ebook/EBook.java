package org.example.book.ebook;

import org.example.book.Book;

public class EBook extends Book {

    private double fileSize;

    public EBook() {

    }

    public EBook(Long id, String title, double fileSize) {
        super(id,title);
        this.fileSize=fileSize;
    }

    public double getFileSize() {
        return fileSize;
    }

    public void setFileSize(double fileSize) {
        if (fileSize <= 0) {
            throw new IllegalArgumentException("حجم فایل باید بزرگ‌تر از صفر باشد");
        }

        long maxSize = 10 * 1024 * 1024;
        if (fileSize> maxSize) {
            throw new IllegalArgumentException("حجم فایل بیش از حد مجاز است");
        }

        this.fileSize = fileSize;
    }

    @Override
    public String toString() {
        return "EBook{" +
                "fileSize=" + fileSize +
                '}';
    }
}
