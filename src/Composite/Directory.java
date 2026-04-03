package Composite;

import java.util.ArrayList;
import java.util.List;

public class Directory extends FileSystemComponent {
    private List<FileSystemComponent> children;

    public Directory(String name) {
        super(name);
        this.children = new ArrayList<>();
    }

    public void addComponent(FileSystemComponent component) {
        if (component == null) {
            System.out.println("Cannot add null component");
            return;
        }
        if (component == this) {
            System.out.println("Cannot add directory to itself");
            return;
        }
        if (children.contains(component)) {
            System.out.println("Component already exists: " + component.getName());
            return;
        }
        children.add(component);
    }

    public void removeComponent(FileSystemComponent component) {
        if (children.remove(component)) {
            System.out.println("Removed: " + component.getName());
        } else {
            System.out.println("Component not found: " + component.getName());
        }
    }

    public FileSystemComponent findComponent(String name) {
        for (FileSystemComponent component : children) {
            if (component.getName().equals(name)) {
                return component;
            }
            if (component instanceof Directory) {
                FileSystemComponent found = ((Directory) component).findComponent(name);
                if (found != null) {
                    return found;
                }
            }
        }
        return null;
    }

    public List<FileSystemComponent> getChildren() {
        return new ArrayList<>(children);
    }

    @Override
    public void display(int indent) {
        String indentStr = getIndent(indent);
        System.out.println(indentStr + "📁 " + name + "/");

        for (FileSystemComponent component : children) {
            component.display(indent + 1);
        }
    }

    @Override
    public long getSize() {
        long totalSize = 0;
        for (FileSystemComponent component : children) {
            totalSize += component.getSize();
        }
        return totalSize;
    }

    @Override
    public String getName() {
        return name;
    }
}