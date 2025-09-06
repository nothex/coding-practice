class Video {
    private String title;
    private boolean checkedOut;
    private int rating;
    public Video(String title)
    {   this.title = title;
        this.checkedOut = false;
        this.rating = 0;}
    public String getTitle() {
        return title;
    }
    public boolean isCheckedOut() {
        return checkedOut;
    }
    public void setCheckedOut(boolean checkedOut) {
        this.checkedOut = checkedOut;
    }
    public int getRating() {
        return rating;
    }
    public void addRating(int rating) {
        this.rating = rating;
    }
}