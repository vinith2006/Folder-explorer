import java.util.ArrayList;
import java.util.List;

public class Folder extends StorageItem {
    private final List<StorageItem> items;

    public Folder(String name) {
        super(name);
        items = new ArrayList<>();
    }

    public void addItem(StorageItem item) {
        if (item == null) {
            throw new IllegalArgumentException("Folder cannot contain a null item.");
        }

        for (StorageItem existingItem : items) {
            if (existingItem.getName().equalsIgnoreCase(item.getName())) {
                throw new IllegalArgumentException(
                        "An item named '" + item.getName() + "' already exists in this folder.");
            }
        }

        if (item == this) {
            throw new IllegalArgumentException("A folder cannot contain itself.");
        }
        if (item instanceof Folder && ((Folder) item).containsFolder(this)) {
            throw new IllegalArgumentException("Adding this folder would create a folder cycle.");
        }

        items.add(item);
    }

    @Override
    public long calculateSize() {
        long totalSize = 0;
        for (StorageItem item : items) {
            totalSize += item.calculateSize();
        }
        return totalSize;
    }

    @Override
    protected void displayDetails(String indentation) {
        System.out.println(indentation + "Folder: " + getName()
                + " (" + calculateSize() + " bytes)");
        for (StorageItem item : items) {
            item.displayDetails(indentation + "  ");
        }
    }

    private boolean containsFolder(Folder target) {
        for (StorageItem item : items) {
            if (item == target) {
                return true;
            }
            if (item instanceof Folder && ((Folder) item).containsFolder(target)) {
                return true;
            }
        }
        return false;
    }
}
