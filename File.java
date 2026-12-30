public class File extends StorageItem {
    private final long size;

    public File(String name, long size) throws InvalidFileSizeException {
        super(name);
        if (size < 0) {
            throw new InvalidFileSizeException("File size cannot be negative.");
        }
        this.size = size;
    }

    public long getSize() {
        return size;
    }

    @Override
    public long calculateSize() {
        return size;
    }

    @Override
    protected void displayDetails(String indentation) {
        System.out.println(indentation + "File: " + getName() + " (" + size + " bytes)");
    }
}
