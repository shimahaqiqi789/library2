import org.example.author.Author;
import org.example.author.AuthorDao;
import org.example.book.ebook.EBook;
import org.example.book.ebook.EBookDao;
import org.example.book.printbook.PrintBook;
import org.example.book.printbook.PrintBookDao;
import org.example.library.Library;
import org.example.library.LibraryDao;
import org.example.member.SEXUALITY;
import org.example.member.librarian.Librarian;
import org.example.member.librarian.LibrarianDao;
import org.example.member.membership.MemberShip;
import org.example.member.membership.MemberShipDao;

import java.sql.SQLOutput;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class Teeest {
    public static void main(String[] args) {

        AuthorDao authorDao = new AuthorDao();
        EBookDao ebookDao = new EBookDao();
        PrintBookDao printBookDao = new PrintBookDao();
        LibraryDao libraryDao = new LibraryDao();
        LibrarianDao librarianDao = new LibrarianDao();
        MemberShipDao dao = new MemberShipDao();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        while (true) {
            System.out.println("\n1.Add Author");
            System.out.println("2.Show Author");
            System.out.println("3.Edit Author");
            System.out.println("4.Delete Author");
            System.out.println("5.Show All");
            System.out.println("6.Add ebook");
            System.out.println("7.Show ebook");
            System.out.println("8.Edit ebook");
            System.out.println("9.Delete ebook");
            System.out.println("10.Show All");
            System.out.println("11.Add print book");
            System.out.println("12.Show print book");
            System.out.println("13.Edit print book");
            System.out.println("14.Delete print book");
            System.out.println("15.Show All");
            System.out.println("16.Add library");
            System.out.println("17.Show library");
            System.out.println("18.Edit library");
            System.out.println("19.Delete library");
            System.out.println("20.Show All");
            System.out.println("21.Add librarian");
            System.out.println("22.Show librarian");
            System.out.println("23.Edit librarian");
            System.out.println("24.Delete librarian");
            System.out.println("25.Show All");
//            System.out.println("26.Add member ship");
//            System.out.println("27.Show member ship");
//            System.out.println("28.Edit member ship");
//            System.out.println("29.Delete member ship");
//            System.out.println("30.Show All");



            System.out.println("0.Exit");
            Scanner in = new Scanner(System.in);
            int choice = in.nextInt();
            in.nextLine();

            switch (choice) {


                case 1:
                    Author a = new Author();

                    while (true) {
                        try {
                            System.out.println("name:");
                            a.setName(in.nextLine());
                            break;
                        } catch (IllegalArgumentException e) {
                            System.out.println(e.getMessage());
                        }
                    }

                    while (true) {
                        try {
                            System.out.println("Birth date (yyyy-MM-dd):");
                            String birthDate = in.nextLine();
                            LocalDate.parse(birthDate, formatter);

                            break;
                        } catch (Exception e) {
                            System.out.println("تاریخ اشتباه، دوباره وارد کنید.");
                        }
                    }


                    while (true) {
                        try {
                            System.out.println("nationality:");
                            a.setNationality(in.nextLine());
                            break;
                        } catch (IllegalArgumentException e) {
                            System.out.println(e.getMessage());
                        }
                    }

                    authorDao.addAuthor(a);
                    System.out.println("added with id = " + a.getId());
                    break;

                case 2:
                    while (true) {
                        try {
                            System.out.println("Enter id to show author:");
                            long id = Long.parseLong(in.nextLine());

                            Author found = authorDao.showAuthor(id);

                            if (found != null) {
                                System.out.println(found);
                                break;
                            } else {
                                System.out.println("Author با این id پیدا نشد، دوباره تلاش کنید.");
                            }

                        } catch (NumberFormatException e) {
                            System.out.println("خطا: id باید عدد باشد، دوباره تلاش کنید.");
                        } catch (IllegalArgumentException e) {
                            System.out.println("خطا: " + e.getMessage() + "، دوباره تلاش کنید.");
                        }
                    }break;

                case 3:
                    Author a1 = new Author();
                    while (true) {
                        try {
                            System.out.println("Enter id to edit author:");
                            long id = Long.parseLong(in.nextLine());

                            a1.setId(id);
                            Author found = authorDao.updateAuthor(id,a1);

                            if (found != null) {
                                System.out.println(found);
                                break;
                            } else {
                                System.out.println("Author با این id پیدا نشد، دوباره تلاش کنید.");
                            }

                        } catch (NumberFormatException e) {
                            System.out.println("خطا: id باید عدد باشد، دوباره تلاش کنید.");
                        } catch (IllegalArgumentException e) {
                            System.out.println("خطا: " + e.getMessage() + "، دوباره تلاش کنید.");
                        }
                    }
                    break;
                case 4:
                    while (true) {
                        try {
                            System.out.println("enter author id:");
                            long id = Long.parseLong(in.nextLine());

                            boolean deleted = authorDao.deleteAuthor(id);

                            if (deleted) {
                                System.out.println("author deleted");
                                break;
                            } else {
                                System.out.println("author not found");
                            }

                        } catch (NumberFormatException e) {
                            System.out.println("id باید عدد باشد");
                        }
                    }
                    break;

                case 5:
                    if (authorDao.getAll().isEmpty()) {
                        System.out.println("no authors");
                    } else {
                        for (Author au : authorDao.getAll()) {
                            System.out.println(au);
                        }
                    }
                    break;

                case 6:
                  EBook eBook = new EBook();
                    while (true) {
                        try {
                            System.out.println("title ebook:");
                            eBook.setTitle(in.nextLine());
                            System.out.println("file size");
                            eBook.setFileSize(in.nextDouble());
                            ebookDao.addEBook(eBook);
                            System.out.println("EBook added successfully!");
                            break;
                        } catch (IllegalArgumentException e) {
                            System.out.println(e.getMessage());
                        }
                    }
                    break;
                case 7:
                    EBook eBook2 = new EBook();
                    while (true) {
                        try {
                            System.out.println("Enter id to show :");
                            long id = Long.parseLong(in.nextLine());

                            EBook found = ebookDao.showEBook(id);

                            if (found != null) {
                                System.out.println(found);
                                break;
                            } else {
                                System.out.println(" با این id پیدا نشد، دوباره تلاش کنید.");
                            }

                        } catch (NumberFormatException e) {
                            System.out.println("خطا: id باید عدد باشد، دوباره تلاش کنید.");
                        } catch (IllegalArgumentException e) {
                            System.out.println("خطا: " + e.getMessage() + "، دوباره تلاش کنید.");
                        }
                    }
                    break;
                case 8:
                    EBook eBook3 = new EBook();
                    while (true) {
                        try {
                            System.out.println("Enter id :");
                            long id = Long.parseLong(in.nextLine());

                            eBook3.setId(id);
                            EBook found = ebookDao.updateEBook(id,eBook3);

                            if (found != null) {
                                System.out.println(found);
                                break;
                            } else {
                                System.out.println(" با این id پیدا نشد، دوباره تلاش کنید.");
                            }

                        } catch (NumberFormatException e) {
                            System.out.println("خطا: id باید عدد باشد، دوباره تلاش کنید.");
                        } catch (IllegalArgumentException e) {
                            System.out.println("خطا: " + e.getMessage() + "، دوباره تلاش کنید.");
                        }
                    }
                    break;
                case 9:
                    while (true) {
                        try {
                            System.out.println("enter  id:");
                            long id = Long.parseLong(in.nextLine());

                            boolean deleted = ebookDao.deleteEBook(id);

                            if (deleted) {
                                System.out.println("ebook deleted");
                                break;
                            } else {
                                System.out.println("ebook not found");
                            }

                        } catch (NumberFormatException e) {
                            System.out.println("id باید عدد باشد");
                        }
                    }
                    break;
                case 10:

                    if (ebookDao.getAll().isEmpty()) {
                        System.out.println("no ebooks");
                    } else {
                        for (EBook eB: ebookDao.getAll()) {
                            System.out.println(eB);
                        }
                    }
                    break;
                case 11:

                    PrintBook pb = new PrintBook();

                    while (true) {
                        try {
                            System.out.println("title ");
                            pb.setTitle(in.nextLine());
                            System.out.println("page count");
                            pb.setPageCount(in.nextInt());
                            printBookDao.addPrintBook(pb);
                            System.out.println("print book added successfully!");
                            break;
                        } catch (IllegalArgumentException e) {
                            System.out.println(e.getMessage());
                        }
                    }

                    break;

                case 12: // SHOW PRINT BOOK
                    while (true) {
                        try {
                            System.out.println("enter print book id:");
                            Long id = Long.parseLong(in.nextLine());

                            PrintBook found = printBookDao.showPrintBook(id);
                            if (found == null) {
                                System.out.println("print book not found");
                            } else {
                                System.out.println(found);
                            }
                            break;

                        } catch (NumberFormatException e) {
                            System.out.println("id باید عدد باشد");
                        }
                    }
                    break;

                case 13:
                    PrintBook pb2 = new PrintBook();
                    while (true) {
                        try {
                            System.out.println("Enter id :");
                            long id = Long.parseLong(in.nextLine());

                            PrintBook found =printBookDao.showPrintBook(id);

                            if (found != null) {
                                System.out.println(found);
                                break;
                            } else {
                                System.out.println(" با این id پیدا نشد، دوباره تلاش کنید.");
                            }

                        } catch (NumberFormatException e) {
                            System.out.println("خطا: id باید عدد باشد، دوباره تلاش کنید.");
                        } catch (IllegalArgumentException e) {
                            System.out.println("خطا: " + e.getMessage() + "، دوباره تلاش کنید.");
                        }
                    }
                    break;
                case 14:
                    while (true) {
                        try {
                            System.out.println("enter  id:");
                            long id = Long.parseLong(in.nextLine());

                            boolean deleted = printBookDao.deletePrintBook(id);

                            if (deleted) {
                                System.out.println("print book deleted");
                                break;
                            } else {
                                System.out.println("print book not found");
                            }

                        } catch (NumberFormatException e) {
                            System.out.println("id باید عدد باشد");
                        }
                    }
                    break;
                case 15:
                    PrintBook pb3 = new PrintBook();
                    if (printBookDao.getAll().isEmpty()) {
                        System.out.println("no print books");
                    } else {
                        for (PrintBook PB3: printBookDao.getAll()) {
                            System.out.println(PB3);
                        }
                    }
                    break;
                case 16:
                    Library lib = new Library();


                    while (true) {
                        try {
                            System.out.println("name:");
                            lib.setName(in.nextLine());
                            System.out.println("city:");
                            lib.setCity(in.nextLine());
                            break;
                        } catch (IllegalArgumentException e) {
                            System.out.println(e.getMessage());
                        }
                    }

                   libraryDao.addLibrary(lib);
                    System.out.println("added with id = " + lib.getId());
                    break;

                case 17:
                    while (true) {
                        try {
                            System.out.println("Enter id :");
                            long id = Long.parseLong(in.nextLine());

                            Library found = libraryDao.showLibrary(id);

                            if (found != null) {
                                System.out.println(found);
                                break;
                            } else {
                                System.out.println("library با این id پیدا نشد، دوباره تلاش کنید.");
                            }

                        } catch (NumberFormatException e) {
                            System.out.println("خطا: id باید عدد باشد، دوباره تلاش کنید.");
                        } catch (IllegalArgumentException e) {
                            System.out.println("خطا: " + e.getMessage() + "، دوباره تلاش کنید.");
                        }
                    }
                    break;
                case 18:
                 Library lib2 = new Library();
                    while (true) {
                        try {
                            System.out.println("Enter id ");
                            long id = Long.parseLong(in.nextLine());

                            lib2.setId(id);
                            Library found = libraryDao.updateLibrary(id,lib2);

                            if (found != null) {
                                System.out.println(found);
                                break;
                            } else {
                                System.out.println("library با این id پیدا نشد، دوباره تلاش کنید.");
                            }

                        } catch (NumberFormatException e) {
                            System.out.println("خطا: id باید عدد باشد، دوباره تلاش کنید.");
                        } catch (IllegalArgumentException e) {
                            System.out.println("خطا: " + e.getMessage() + "، دوباره تلاش کنید.");
                        }
                    }
                    break;
                case 19:
                    Library lib3 = new Library();
                    while (true) {
                        try {
                            System.out.println("enter id:");
                            long id = Long.parseLong(in.nextLine());

                            boolean deleted = libraryDao.deleteLibrary(id);

                            if (deleted) {
                                System.out.println("library deleted");
                                break;
                            } else {
                                System.out.println("library not found");
                            }

                        } catch (NumberFormatException e) {
                            System.out.println("id باید عدد باشد");
                        }
                    }
                    break;
                case 20:
                    if (libraryDao.getAll().isEmpty()) {
                        System.out.println("no libraries");
                    } else {
                        for (Library l : libraryDao.getAll()) {
                            System.out.println(l);
                        }
                    }
                    break;
                case 21:
                    Librarian librarian = new Librarian();
                while (true) {
                    try {
                        System.out.println("enter first name:");
                        String firstName = in.nextLine();

                        librarian.setFirstName(firstName);
                        System.out.println("enter last name:");
                        String lastName = in.nextLine();

                        librarian.setLastName(lastName);
                        System.out.println("salary");
                        double salary = Double.parseDouble(in.nextLine());

                        librarian.setSalary(salary);
                        librarianDao.addLibrarian(librarian);
                        System.out.println("added with id = " + librarian.getId());
                        break;

                    } catch (NumberFormatException e) {
                        System.out.println("خطا: حقوق باید عدد باشد، دوباره وارد کنید.");
                    } catch (IllegalArgumentException e) {
                        System.out.println("خطا: " + e.getMessage() + "، دوباره وارد کنید.");
                    }
                }
                break;
                case 22:
                    while (true) {
                        try {
                            System.out.println("enter id:");
                            Long id = Long.parseLong(in.nextLine());

                            Librarian found = librarianDao.showLibrarian(id);
                            if (found == null) {
                                System.out.println("librarian not found");
                            } else {
                                System.out.println(found);
                            }
                            break;

                        } catch (NumberFormatException e) {
                            System.out.println("id باید عدد باشد");
                        }
                    }
                    break;
                case 23:
                    Librarian  librarian2 = new Librarian();
                    while (true) {
                        try {
                            System.out.println("Enter id ");
                            long id = Long.parseLong(in.nextLine());

                            librarian2.setId(id);
                            Librarian found = librarianDao.updateLibrarian(id,librarian2);

                            if (found != null) {
                                System.out.println(found);
                                break;
                            } else {
                                System.out.println("library با این id پیدا نشد، دوباره تلاش کنید.");
                            }

                        } catch (NumberFormatException e) {
                            System.out.println("خطا: id باید عدد باشد، دوباره تلاش کنید.");
                        } catch (IllegalArgumentException e) {
                            System.out.println("خطا: " + e.getMessage() + "، دوباره تلاش کنید.");
                        }
                    }
                    break;
                case 24:
                   Librarian librarian1 = new Librarian();
                    while (true) {
                        try {
                            System.out.println("enter id:");
                            long id = Long.parseLong(in.nextLine());

                            boolean deleted = librarianDao.deleteLibrarian(id);

                            if (deleted) {
                                System.out.println("librarian deleted");
                                break;
                            } else {
                                System.out.println("librarian not found");
                            }

                        } catch (NumberFormatException e) {
                            System.out.println("id باید عدد باشد");
                        }
                    }
                    break;

                case 25:
                    if (librarianDao.getAll().isEmpty()) {
                        System.out.println("no librarians");
                    } else {
                        for (Librarian librarian3 : librarianDao.getAll()) {
                            System.out.println(librarian3);
                        }
                    }
                    break;
                case 26:
                   MemberShip memberShip = new MemberShip();
                    while (true) {
                        try {
                            System.out.println("enter first name:");
                            String firstName = in.nextLine();
                            memberShip.setFirstName(firstName);
                            System.out.println("enter last name:");
                            String lastName = in.nextLine();
                            memberShip.setLastName(lastName);

                            dao.addMemberShip(memberShip);
                            System.out.println("added with id = " + memberShip.getId());
                            break;


                        } catch (IllegalArgumentException e) {
                            System.out.println("خطا: " + e.getMessage() + "، دوباره وارد کنید.");
                        }
                    }
                    break;
                case 27:
                  MemberShip memberShip2 = new MemberShip();
                    while (true) {
                        try {
                            System.out.println("Enter id ");
                            long id = Long.parseLong(in.nextLine());

                            memberShip2.setId(id);
                            MemberShip found = dao.showMemberShip(id,memberShip2);

                            if (found != null) {
                                System.out.println(found);
                                break;
                            } else {
                                System.out.println(" با این id پیدا نشد، دوباره تلاش کنید.");
                            }

                        } catch (NumberFormatException e) {
                            System.out.println("خطا: id باید عدد باشد، دوباره تلاش کنید.");
                        } catch (IllegalArgumentException e) {
                            System.out.println("خطا: " + e.getMessage() + "، دوباره تلاش کنید.");
                        }
                    }
                    break;
                case 28:
                  MemberShip memberShip3 = new MemberShip();
                    while (true) {
                        try {
                            System.out.println("Enter id ");
                            long id = Long.parseLong(in.nextLine());

                            memberShip3.setId(id);
                            MemberShip found = dao.editMemberShip(id,memberShip3);

                            if (found != null) {
                                System.out.println(found);
                                break;
                            } else {
                                System.out.println(" با این id پیدا نشد، دوباره تلاش کنید.");
                            }

                        } catch (NumberFormatException e) {
                            System.out.println("خطا: id باید عدد باشد، دوباره تلاش کنید.");
                        } catch (IllegalArgumentException e) {
                            System.out.println("خطا: " + e.getMessage() + "، دوباره تلاش کنید.");
                        }
                    }
                    break;
                case 29:
                    MemberShip memberShip5 = new MemberShip();
                    while (true) {
                        try {
                            System.out.println("enter id:");
                            long id = Long.parseLong(in.nextLine());

                            boolean deleted = dao.delete(id);

                            if (deleted) {
                                System.out.println("membership deleted");
                                break;
                            } else {
                                System.out.println("membership not found");
                            }

                        } catch (NumberFormatException e) {
                            System.out.println("id باید عدد باشد");
                        }
                    }

                case 30:

                    if (dao.getAll().isEmpty()) {
                        System.out.println("no memberships");
                    } else {
                        for (MemberShip memberShip6 : dao.getAll()) {
                            System.out.println(memberShip6);
                        }
                    }
                    break;

                default:
                    System.out.println("the choose is inc");

            }
        }
    }
}


