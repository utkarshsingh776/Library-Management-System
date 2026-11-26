package models;

public class Book {

    private int id;
    private String title;
    private String author;
    private int categoryId;
    private String categoryName;
    private int totalCopies;
    private int availableCopies;
    private String coverImage;

    public Book(int id, String title, String author, int categoryId,
                String categoryName, int totalCopies, int availableCopies,
                String coverImage) {

        this.id = id;
        this.title = title;
        this.author = author;
        this.categoryId = categoryId;
        this.categoryName = categoryName;
        this.totalCopies = totalCopies;
        this.availableCopies = availableCopies;
        this.coverImage = coverImage;
    }
    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public int getTotalCopies() {
        return totalCopies;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    public String getCoverImage() {
        return coverImage;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public void setTotalCopies(int totalCopies) {
        this.totalCopies = totalCopies;
    }

    public void setAvailableCopies(int availableCopies) {
        this.availableCopies = availableCopies;
    }

    public void setCoverImage(String coverImage) {
        this.coverImage = coverImage;
    }
}