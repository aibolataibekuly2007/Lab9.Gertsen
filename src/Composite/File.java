package Composite;

public class File extends FileSystemComponent {
    private long size; // size in bytes

    public File(String name, long size) {
        super(name);
        this.size = size;
    }

    @Override
    public void display(int indent) {
        String indentStr = getIndent(indent);
        String sizeStr = formatSize(size);
        System.out.println(indentStr + "📄 " + name + " (" + sizeStr + ")");
    }

    @Override
    public long getSize() {
        return size;
    }

    @Override
    public String getName() {
        return name;
    }

    private String formatSize(long bytes) {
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