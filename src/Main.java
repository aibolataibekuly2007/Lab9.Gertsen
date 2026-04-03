import Composite.FileSystemMain;
import Facade.HomeTheaterFacadeMain;

public class Main {
    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("MODULE 09 - HOMEWORK");
        System.out.println("Facade | Composite");
        System.out.println("==========================================\n");

        System.out.println("=== PART 1: Facade Pattern (Home Theater) ===\n");
        HomeTheaterFacadeMain.main(args);

        System.out.println("\n" + "=".repeat(80) + "\n");

        System.out.println("=== PART 2: Composite Pattern (File System) ===\n");
        FileSystemMain.main(args);
    }
}