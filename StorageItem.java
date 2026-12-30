public abstract class StorageItem {
    private final String name;

    public StorageItem(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name.trim();
    }

    public String getName() {
        return name;
    }

    public abstract long calculateSize();

    protected abstract void displayDetails(String indentation);

    public void displayDetails() {
        displayDetails("");
    }
}
