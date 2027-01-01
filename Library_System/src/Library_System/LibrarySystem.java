

package Library_System;

import java.util.*;
import java.io.*;

public class LibrarySystem { 

    public static void main(String[] args) throws Exception {
    
    //creat input file and output file
    File inputfile = new File("input.txt");
    File outputfile = new File("LibraryDB.txt");
    
    //check whether or not input file exist
    if(inputfile.exists() == false){
    System.out.println("input file dose not exists, try again");
    System.exit(0);
    }
    
    //scanner to read from the input file
    Scanner read = new Scanner(inputfile);
    //printwriter to write into the output file
    PrintWriter write = new PrintWriter(outputfile);
    
    //read the sizes of arrays from the input file
    int booksCount = read.nextInt();
    int membersCount = read.nextInt();
    int fineTypesCount = read.nextInt();
    int recordsCount = read.nextInt();
    read.nextLine();
    
    //creat arrays
    Book[] books = new Book[booksCount];
    Member[] members = new Member[membersCount];    
    BorrowRecord[] records = new BorrowRecord[recordsCount];
    //store the available fine codes
    String[] fineCodes = {"LateReturn", "DamagedBook", "LostBook"};
    
    //ragged array to store fine values for each fine code
    double[][] fineRules = new double[fineTypesCount][];

    //indexes to track the next empty position in each array
    int bookIndex = 0;
    int memberIndex = 0;
    int recordIndex = 0;
    int recordNo = 1;
    
    //read commands from the input file until the end
    while(read.hasNext()){
        
        //read one command at a time
        String command = read.next();
        
        //add fine rule values to the fineRules array
        if(command.matches("AddFineRule")){
            addFineRule(fineCodes, fineRules, read);
        }
        
        //create a book object and store it in books array
        else if(command.matches("AddBook")){
            books[bookIndex++] = addBook(read);
        }
        
        //create a member object and store it in members array
        else if(command.matches("AddMember")){
            members[memberIndex++] = addMember(read);
        }
        
        //create a borrow record, print it, then move to the next record
        else if(command.matches("IssueBorrow")){
            records[recordIndex] = generateBorrow(read, books, members, fineCodes, fineRules, recordNo);
            printBorrow(records[recordIndex], write);
            recordIndex++;
            recordNo++;
        }
        
        //stop reading if the command is not recognized
        else{
            break;
        }
    }
    
    //print the total number of borrows for each member
    printBorrowsPerMember(members, records, write);
    
    //close files
    write.close();
    read.close();
    
    
}

public static void addFineRule(String[] fineCodes, double[][] fineRules, Scanner read){
    
    //read the fine code and number of levels
    String code = read.next();
    int level = read.nextInt();
    
    //find the position of the fine code in fineCodes array
    int index = -1;
    for (int i = 0; i < fineCodes.length; i++) {
        if (fineCodes[i].matches(code)) {
            index = i;
            break;
        }
    }
     
    //create an array for this fine code and store its values
    if (index != -1) {
       fineRules[index] = new double[level];

        for (int i = 0; i < level; i++) {
            fineRules[index][i] = read.nextInt();
        }
    }
    
}
    

public static Book addBook(Scanner read){
    
    //read book data and return a Book object
    String isbn = read.next();
    String title = read.next();
    String author = read.next();
    int year = read.nextInt();
    
    return new Book(isbn, title, author, year);
}

public static Member addMember(Scanner read){
    
    //read member data and return a Member object
    String memberID = read.next();
    String firstName = read.next();
    String lastName = read.next();
    int birthYear = read.nextInt();

    return new Member(memberID, firstName, lastName, birthYear);
}


public static BorrowRecord generateBorrow(Scanner read, Book[] books, Member[] members, String[] fineCodes,
                                                                        double[][] fineRules, int recordNo){
    //read borrow information from the file
    String isbn = read.next();
    String memberID = read.next();
    String fineCode = read.next();
    int severity = read.nextInt();
    boolean onTime = read.nextBoolean();
    
    //search for the book using its ISBN
    Book book = null;
    for (int i = 0; i < books.length; i++) {
        if (books[i] != null && books[i].getIsbn().equals(isbn)) {
            book = books[i];
            break;
        }
    }

    //search for the member using the member ID
    Member member = null;
    for (int i = 0; i < members.length; i++) {
        if (members[i] != null && members[i].getMemberID().equals(memberID)) {
            member = members[i];
            break;
        }
    }
    
    //find the index of the fine code
    int fineIndex = -1;
    for (int i = 0; i < fineCodes.length; i++) {
        if (fineCodes[i].equals(fineCode)) {
            fineIndex = i;
            break;
        }
    }
    
    
    //get the base fine using the fine code and severity level
    double baseFine = fineRules[fineIndex][severity - 1];

    //create and return a BorrowRecord object
    return new BorrowRecord(recordNo, book, member, fineCode, severity, baseFine, onTime);
    
}

public static void printBorrow(BorrowRecord r, PrintWriter write){
   
    //print one borrow record into the output file
    write.println(r);

}

public static void printBorrowsPerMember(Member[] members, BorrowRecord[] records, PrintWriter write){
    
    //print the summary header
    write.println();
    write.println("-------- Total Borrow(s) Per Member --------");
    write.println("Member ID \tName \t        Total Borrows");

    //loop through each member
    for(int i = 0; i < members.length; i++){

        int count = 0;

        //count how many borrow records belong to the current member
        for(int j = 0; j < records.length; j++){

            if(records[j] != null &&
               records[j].getMember().getMemberID().equals(members[i].getMemberID())){

                count++;
            }
        }

        //print member id, full name, and total borrows
        write.println(
            members[i].getMemberID() + "\t" +
            members[i].getFirstName() + " " +
            members[i].getLastName() + "\t" +
            count
        );
    }
    
}


}

