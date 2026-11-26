package models;

public class BorrowRecord {

    private int requestId;
    private String requestedAt;
    private String status;

    private int userId;
    private String studentName;
    private String studentEmail;

    private int bookId;
    private String bookTitle;
    private String bookAuthor;
    private String coverImage;

    private String issuedAt;
    private String dueDate;
    private String returnedAt;


    public BorrowRecord(
            int requestId,
            int userId,
            String studentName,
            String studentEmail,
            int bookId,
            String bookTitle,
            String bookAuthor,
            String coverImage,
            String requestedAt,
            String issuedAt,
            String dueDate,
            String returnedAt,
            String status) {

        this.requestId = requestId;
        this.userId = userId;
        this.studentName = studentName;
        this.studentEmail = studentEmail;
        this.bookId = bookId;
        this.bookTitle = bookTitle;
        this.bookAuthor = bookAuthor;
        this.coverImage = coverImage;
        this.requestedAt = requestedAt;
        this.issuedAt = issuedAt;
        this.dueDate = dueDate;
        this.returnedAt = returnedAt;
        this.status = status;
    }


    public int getRequestId() {
        return requestId;
    }

    public int getUserId() {
        return userId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getStudentEmail() {
        return studentEmail;
    }

    public int getBookId() {
        return bookId;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public String getBookAuthor() {
        return bookAuthor;
    }

    public String getCoverImage() {
        return coverImage;
    }

    public String getRequestedAt() {
        return requestedAt;
    }

    public String getIssuedAt() {
        return issuedAt;
    }

    public String getDueDate() {
        return dueDate;
    }

    public String getReturnedAt() {
        return returnedAt;
    }

    public String getStatus() {
        return status;
    }
}