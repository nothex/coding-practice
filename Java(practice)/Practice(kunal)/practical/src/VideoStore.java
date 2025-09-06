class VideoStore {
    Video[] videos;
    public VideoStore(int capacity)
    {  videos = new Video[capacity];}
    public void addVideo(String title) {
        Video video = new Video(title);
        for (int i = 0; i < videos.length; i++) {
            if (videos[i] == null) {
                videos[i] = video;
                System.out.println("You have added the Video Successfully: " + title);
                return;             }
        }
        System.out.println("Unable to add more videos. Inventory is full!");
    }
    public void checkOutVideo(String title) {
        for (Video video : videos) {
            if (video != null && video.getTitle().equalsIgnoreCase(title) &&!video.isCheckedOut())
            { video.setCheckedOut(true);
                System.out.println("Video checked out successfully: " + title);
                return;
            }
        }
        System.out.println("Video is not available for checkout. Try another one!: " + title);
    }
    public void returnVideo(String title) {
        for (Video video : videos) {
            if (video != null && video.getTitle().equalsIgnoreCase(title) && video.isCheckedOut()) {
                video.setCheckedOut(false);
                System.out.println("Video returned successfully: " + title);
                return;
            }
        }
        System.out.println("Video is not available for return: " + title);
    }
    public void receiveRating(String title, int rating) {         for (Video video : videos) {
        if (video != null && video.getTitle().equalsIgnoreCase(title)) {
            video.addRating(rating);
        System.out.println("Rating for video is added successfully for " + title + ": " + rating);        return;
    }
    }
        System.out.println("Unable to find the video: " + title);
    }
    public void listInventory() {
        throw new UnsupportedOperationException("Unimplemented method 'listInventory'");
    }
}