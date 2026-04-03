package Facade;

import java.util.Scanner;

public class HomeTheaterFacadeMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HomeTheaterFacade homeTheater = new HomeTheaterFacade();

        System.out.println("=== Home Theater System (Facade Pattern) ===\n");

        while (true) {
            System.out.println("\nSelect scenario:");
            System.out.println("1. Watch Movie");
            System.out.println("2. End Movie");
            System.out.println("3. Start Game");
            System.out.println("4. End Game");
            System.out.println("5. Listen to Music");
            System.out.println("6. End Music");
            System.out.println("7. Turn All Off");
            System.out.println("8. Adjust Volume");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter DVD name: ");
                    String dvd = scanner.nextLine();
                    System.out.print("Enter volume (0-100): ");
                    int volume = scanner.nextInt();
                    scanner.nextLine();
                    homeTheater.watchMovie(dvd, volume);
                    break;

                case 2:
                    homeTheater.endMovie();
                    break;

                case 3:
                    System.out.print("Enter game name: ");
                    String game = scanner.nextLine();
                    System.out.print("Enter volume (0-100): ");
                    int gameVolume = scanner.nextInt();
                    scanner.nextLine();
                    homeTheater.startGame(game, gameVolume);
                    break;

                case 4:
                    homeTheater.endGame();
                    break;

                case 5:
                    System.out.print("Enter volume for music (0-100): ");
                    int musicVolume = scanner.nextInt();
                    scanner.nextLine();
                    homeTheater.listenToMusic(musicVolume);
                    break;

                case 6:
                    homeTheater.endMusic();
                    break;

                case 7:
                    homeTheater.turnAllOff();
                    break;

                case 8:
                    System.out.println("1. Set specific volume");
                    System.out.println("2. Increase volume (+5)");
                    System.out.println("3. Decrease volume (-5)");
                    System.out.print("Choose: ");
                    int volChoice = scanner.nextInt();
                    scanner.nextLine();
                    switch (volChoice) {
                        case 1:
                            System.out.print("Enter volume (0-100): ");
                            int newVol = scanner.nextInt();
                            scanner.nextLine();
                            homeTheater.setVolume(newVol);
                            break;
                        case 2:
                            homeTheater.increaseVolume();
                            break;
                        case 3:
                            homeTheater.decreaseVolume();
                            break;
                        default:
                            System.out.println("Invalid choice!");
                    }
                    break;

                case 0:
                    System.out.println("Exiting...");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}