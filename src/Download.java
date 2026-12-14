public class Download {
    private final String fileName;
    private final int sizeMb;

    public Download(String fileName, int sizeMb) {
        if (fileName == null || fileName.trim().isEmpty()) {
            throw new IllegalArgumentException("File name cannot be empty.");
        }
        if (sizeMb <= 0) {
            throw new IllegalArgumentException("Size must be greater than zero.");
        }

        this.fileName = fileName;
        this.sizeMb = sizeMb;
    }

    public String getFileName() {
        return fileName;
    }

    public int getSizeMb() {
        return sizeMb;
    }

    @Override
    public String toString() {
        return fileName + " (" + sizeMb + " MB)";
    }
}