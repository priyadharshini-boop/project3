package practice5;

import java.util.Scanner;

class Video {
    private String videoName;
    private boolean checkout;
    private int rating;

    public Video(String name) {
        this.videoName = name;
        this.checkout = false;
        this.rating = 0;
    }

    public String getName() {
        return videoName;
    }

    public void doCheckout() {
        checkout = true;
    }

    public void doReturn() {
        checkout = false;
    }

    public void receiveRating(int rating) {
        this.rating = rating;
    }

    public int getRating() {
        return rating;
    }

    public boolean getCheckout() {
        return checkout;
    }
}

class VideoStore {
    private Video[] store;
    private int count;

    public VideoStore() {
        store = new Video[100]; // you can adjust the size
        count = 0;
    }

    public void addVideo(String name) {
        store[count] = new Video(name);
        count++;
        System.out.println("Video \"" + name + "\" added successfully.");
    }

    public void doCheckout(String name) {
        for (int i = 0; i < count; i++) {
            if (store[i].getName().equalsIgnoreCase(name)) {
                if (!store[i].getCheckout()) {
                    store[i].doCheckout();
                    System.out.println("Video \"" + name + "\" checked out successfully.");
                } else {
                    System.out.println("Video \"" + name + "\" is already checked out.");
                }
                return;
            }
        }
        System.out.println("Video not found.");
    }

    public void doReturn(String name) {
        for (int i = 0; i < count; i++) {
            if (store[i].getName().equalsIgnoreCase(name)) {
                if (store[i].getCheckout()) {
                    store[i].doReturn();
                    System.out.println("Video \"" + name + "\" returned successfully.");
                } else {
                    System.out.println("Video \"" + name + "\" was not checked out.");
                }
                return;
            }
        }
        System.out.println("Video not found.");
    }

    public void receiveRating(String name, int rating) {
        for (int i = 0; i < count; i++) {
            if (store[i].getName().equalsIgnoreCase(name)) {
                store[i].receiveRating(rating);
                System.out.println("Rating \"" + rating + "\" has been mapped to the Video \"" + name + "\".");
                return;
            }
        }
        System.out.println("Video not found.");
    }

    public void listInventory() {
        System.out.println("\nCurrent Inventory:");
        System.out.println("--------------------------------------------------");
        System.out.printf("%-20s %-10s %-10s\n", "Video Name", "Checked Out", "Rating");
        System.out.println("--------------------------------------------------");
        for (int i = 0; i < count; i++) {
            System.out.printf("%-20s %-10s %-10d\n",
                store[i].getName(),
                store[i].getCheckout() ? "Yes" : "No",
                store[i].getRating());
        }
        System.out.println("--------------------------------------------------\n");
    }
}

public class VidoRental{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        VideoStore vs = new VideoStore();
        int choice;

        do {
            System.out.println("MAIN MENU");
            System.out.println("=========");
            System.out.println("1. Add Videos");
            System.out.println("2. Check Out Video");
            System.out.println("3. Return Video");
            System.out.println("4. Receive Rating");
            System.out.println("5. List Inventory");
            System.out.println("6. Exit");
            System.out.print("Enter your choice (1..6): ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter the name of the video you want to add: ");
                    String addName = sc.nextLine();
                    vs.addVideo(addName);
                    break;
                case 2:
                    System.out.print("Enter the name of the video you want to check out: ");
                    String checkoutName = sc.nextLine();
                    vs.doCheckout(checkoutName);
                    break;
                case 3:
                    System.out.print("Enter the name of the video you want to return: ");
                    String returnName = sc.nextLine();
                    vs.doReturn(returnName);
                    break;
                case 4:
                    System.out.print("Enter the name of the video you want to Rate: ");
                    String rateName = sc.nextLine();
                    System.out.print("Enter the rating for this video: ");
                    int rating = sc.nextInt();
                    sc.nextLine();
                    vs.receiveRating(rateName, rating);
                    break;
                case 5:
                    vs.listInventory();
                    break;
                case 6:
                    System.out.println("Exiting... Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 6);

        sc.close();
    }
}
