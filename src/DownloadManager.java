public class DownloadManager {
    private final CircularArrayQueue<Download> downloads;
    private int pendingMb;

    public DownloadManager() {
        downloads = new CircularArrayQueue<>();
        pendingMb = 0;
    }

    public void add(Download download) {
        if (download == null) {
            throw new IllegalArgumentException("Download cannot be null.");
        }

        downloads.enqueue(download);
        pendingMb += download.getSizeMb();
    }

    public void processNext() {
        if (downloads.isEmpty()) {
            System.out.println("Bekleyen indirme yok.");
            return;
        }

        Download download = downloads.dequeue();
        pendingMb -= download.getSizeMb();

        System.out.println(
                download.getFileName() + " indirildi ("
                        + download.getSizeMb() + " MB)."
        );
    }

    public int getPendingMb() {
        return pendingMb;
    }

    public void printState() {
        System.out.println(
                "Kuyruk: " + downloads
                        + " | size: " + downloads.size()
                        + " | capacity: " + downloads.capacity()
                        + " | pendingMb: " + pendingMb
        );
    }
}