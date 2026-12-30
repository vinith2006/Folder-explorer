public class FolderExplorer {
    public static void main(String[] args) {
        try {
            Folder root = new Folder("Projects");
            Folder javaFolder = new Folder("Java");
            Folder notesFolder = new Folder("Notes");

            root.addItem(new File("README.txt", 120));
            root.addItem(javaFolder);
            javaFolder.addItem(new File("FolderExplorer.java", 900));
            javaFolder.addItem(new File("StorageItem.java", 450));
            javaFolder.addItem(notesFolder);
            notesFolder.addItem(new File("ideas.txt", 80));

            root.displayDetails();
            System.out.println();
            System.out.println("Total size: " + root.calculateSize() + " bytes");

            // Demonstrate handling the custom invalid-size exception.
            try {
                new File("invalid.txt", -1);
            } catch (InvalidFileSizeException exception) {
                System.out.println("Could not create file: " + exception.getMessage());
            }
        } catch (InvalidFileSizeException | IllegalArgumentException exception) {
            System.out.println("Folder Explorer error: " + exception.getMessage());
        }
    }
}
