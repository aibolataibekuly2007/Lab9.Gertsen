package Composite;

public class FileSystemMain {
    public static void main(String[] args) {
        System.out.println("=== File System (Composite Pattern) ===\n");

        File file1 = new File("document.txt", 1024);
        File file2 = new File("image.jpg", 204800);
        File file3 = new File("video.mp4", 52428800);
        File file4 = new File("readme.md", 512);
        File file5 = new File("data.csv", 8192);
        File file6 = new File("presentation.pptx", 1048576);
        File file7 = new File("music.mp3", 3145728);

        Directory root = new Directory("root");
        Directory documents = new Directory("Documents");
        Directory pictures = new Directory("Pictures");
        Directory videos = new Directory("Videos");
        Directory projects = new Directory("Projects");

        root.addComponent(documents);
        root.addComponent(pictures);
        root.addComponent(videos);
        root.addComponent(projects);

        documents.addComponent(file1);
        documents.addComponent(file4);
        documents.addComponent(file5);

        Directory subDocs = new Directory("SubDocuments");
        subDocs.addComponent(new File("notes.txt", 256));
        subDocs.addComponent(new File("backup.zip", 409600));
        documents.addComponent(subDocs);

        pictures.addComponent(file2);
        Directory vacation = new Directory("Vacation");
        vacation.addComponent(new File("beach.jpg", 307200));
        vacation.addComponent(new File("mountains.jpg", 409600));
        pictures.addComponent(vacation);

        videos.addComponent(file3);
        videos.addComponent(file7);

        projects.addComponent(file6);
        Directory src = new Directory("src");
        src.addComponent(new File("Main.java", 2048));
        src.addComponent(new File("Utils.java", 1024));
        projects.addComponent(src);

        System.out.println("=== File System Structure ===");
        root.display(0);

        System.out.println("\n=== File System Statistics ===");
        System.out.printf("Total size: %s\n", formatSize(root.getSize()));
        System.out.println("Total files: " + countFiles(root));
        System.out.println("Total directories: " + countDirectories(root));

        System.out.println("\n=== Finding Component ===");
        FileSystemComponent found = root.findComponent("video.mp4");
        if (found != null) {
            System.out.println("Found: " + found.getName());
            found.display(0);
        } else {
            System.out.println("Component not found");
        }

        System.out.println("\n=== Adding Duplicate Component ===");
        root.addComponent(documents);

        System.out.println("\n=== Removing Component ===");
        root.removeComponent(projects);

        System.out.println("\n=== File System After Removal ===");
        root.display(0);

        System.out.println("\n=== Trying to Add Self ===");
        root.addComponent(root);
    }

    private static int countFiles(FileSystemComponent component) {
        if (component instanceof File) {
            return 1;
        }
        if (component instanceof Directory) {
            int count = 0;
            for (FileSystemComponent child : ((Directory) component).getChildren()) {
                count += countFiles(child);
            }
            return count;
        }
        return 0;
    }

    private static int countDirectories(FileSystemComponent component) {
        if (component instanceof Directory) {
            int count = 1;
            for (FileSystemComponent child : ((Directory) component).getChildren()) {
                count += countDirectories(child);
            }
            return count;
        }
        return 0;
    }

    private static String formatSize(long bytes) {
        if (bytes < 1024) {
            return bytes + " B";
        } else if (bytes < 1024 * 1024) {
            return String.format("%.2f KB", bytes / 1024.0);
        } else if (bytes < 1024 * 1024 * 1024) {
            return String.format("%.2f MB", bytes / (1024.0 * 1024));
        } else {
            return String.format("%.2f GB", bytes / (1024.0 * 1024 * 1024));
        }
    }
}