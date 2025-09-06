import java.util.Scanner;
public class Main
{ public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);VideoStore videoStore = new VideoStore(10);while (true) {

    System.out.println("\nWelcome to Video Store!\nMenu:");
    System.out.println("1. Add Videos");
    System.out.println("2. Check Out Videos");
    System.out.println("3. Return Videos");
    System.out.println("4. Receive Rating");
    System.out.println("5. List Inventory");
    System.out.println("6. Exit");
    System.out.print("Enter your choice (1-6): ");
    int choice = scanner.nextInt();
    switch (choice) {
        case 1:
        System.out.print("Enter the video title to add: ");                     scanner.nextLine();
        String addTitle = scanner.nextLine();                     videoStore.addVideo(addTitle);                     break;        case 2:
        System.out.print("Enter the video title to checkout: ");                     scanner.nextLine();
        String checkoutTitle = scanner.nextLine();                     videoStore.checkOutVideo(checkoutTitle);                     break;                 case 3:
        System.out.print("Enter the video title to return: ");                     scanner.nextLine();
        String returnTitle = scanner.nextLine();                     videoStore.returnVideo(returnTitle);                     break;                 case 4:
        System.out.print("Enter the video title to receive rating: ");                     scanner.nextLine();
        String ratingTitle = scanner.nextLine();                     System.out.print("Enter rating (1-5): ");                     int rating = scanner.nextInt();                     videoStore.receiveRating(ratingTitle, rating);                     break;                 case 5:                     videoStore.listInventory();                     break;                 case 6:
        System.out.println("Thank you to explore the video store!");                     System.exit(0);                 default:
        System.out.println("Invalid choice! Please enter a correct choice.");
    }
}
}
}

