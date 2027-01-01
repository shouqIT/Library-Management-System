
package Library_System;

public class BorrowRecord {
    
    //attributes
    private int recordNo;
    private Book book;
    private Member member;
    private String fineCode;
    private int severity;
    private double baseFine;
    private boolean returnedOnTime;
    
    //constructors
    public BorrowRecord(){
        
    }
    
    public BorrowRecord(int recordNo, Book book, Member member, String fineCode, int severity, double baseFine, boolean returnedOnTime) {
        this.recordNo = recordNo;
        this.book = book;
        this.member = member;
        this.fineCode = fineCode;
        this.severity = severity;
        this.baseFine = baseFine;
        this.returnedOnTime = returnedOnTime;
    }
    
    //getters and setters
    public int getRecordNo() {
        return recordNo;
    }

    public void setRecordNo(int recordNo) {
        this.recordNo = recordNo;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public Member getMember() {
        return member;
    }

    public void setMember(Member member) {
        this.member = member;
    }

    public String getFineCode() {
        return fineCode;
    }

    public void setFineCode(String fineCode) {
        this.fineCode = fineCode;
    }

    public int getSeverity() {
        return severity;
    }

    public void setSeverity(int severity) {
        this.severity = severity;
    }

    public double getBaseFine() {
        return baseFine;
    }

    public void setBaseFine(double baseFine) {
        this.baseFine = baseFine;
    }

    public boolean isReturnedOnTime() {
        return returnedOnTime;
    }

    public void setReturnedOnTime(boolean returnedOnTime) {
        this.returnedOnTime = returnedOnTime;
    }
    
    // method to calculate the final fine based on conditions
    public double CalculateFinalFine(){
        double total = baseFine;

        // add extra fine if member is under 18
	int age = 2026 - member.getBirthYear();
	if (age < 18) {
            total += 100;
	    }

        // add extra fine if book is published before 2000
	if (book.getPublishYear() < 2000) {
            total += 50;
	    }

	    return total;
    }
    
    
    //toString to return full borrow record information
    @Override
    public String toString() {
        StringBuilder br = new StringBuilder();
        br.append("=============== Borrow Record Information ===============\n");
        br.append("Record No= " + recordNo + "\n");
        br.append("Fine Code= " + fineCode + "\n");
        br.append("Severity= " + severity + "\n");
        br.append("Base Fine= " + baseFine + "\n");
        br.append("Returned On Time= " + (returnedOnTime ? "Yes" : "No") + "\n");
        br.append("\n");
        
        br.append(book.toString());
        br.append("\n");
        br.append(member.toString());
        
        br.append("\n");
        br.append("Total Fine= " + CalculateFinalFine() + "\n");
        br.append("--------------------------------------------------------");
        
        return br.toString();
    }
    
}
