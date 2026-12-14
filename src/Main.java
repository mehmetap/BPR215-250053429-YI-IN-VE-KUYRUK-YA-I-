public class Main {
    public static void main(String[] args) {
        System.out.println("BPR215 Ödev 1 | mehmetcan sütsatan| 250053429.");

        BrowserHistory history =
                new BrowserHistory("https://home.example.com");
        history.printState();

        String[] pages = {
                "https://search.example.com",
                "https://news.example.com",
                "https://video.example.com",
                "https://mail.example.com"
        };

        for (int pageIndex = 0; pageIndex < pages.length; pageIndex++) {
            history.visit(pages[pageIndex]);
            history.printState();
        }

        history.back();
        history.printState();

        history.back();
        history.printState();

        history.forward();
        history.printState();

        history.visit("https://shop.example.com");
        history.printState();

        boolean movedBack;
        do {
            movedBack = history.back();
            history.printState();
        } while (movedBack);

        try {
            history.visit("h ttp://invalid.example.com");
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        }
        history.printState();

        DownloadManager downloadManager = new DownloadManager();

        Download[] firstDownloads = {
                new Download("Alpha.pdf", 12),
                new Download("Beta.png", 8),
                new Download("Charlie.docx", 5),
                new Download("Delta.zip", 20),
                new Download("Echo.mp3", 7),
                new Download("Foxtrot.txt", 2)
        };

        for (int downloadIndex = 0;
             downloadIndex < firstDownloads.length;
             downloadIndex++) {
            downloadManager.add(firstDownloads[downloadIndex]);
            downloadManager.printState();
        }

        for (int downloadNumber = 0; downloadNumber < 3; downloadNumber++) {
            downloadManager.processNext();
            downloadManager.printState();
        }

        Download[] laterDownloads = {
                new Download("Golf.csv", 4),
                new Download("Hotel.jpg", 11),
                new Download("India.pdf", 15)
        };

        for (int downloadIndex = 0;
             downloadIndex < laterDownloads.length;
             downloadIndex++) {
            downloadManager.add(laterDownloads[downloadIndex]);
            downloadManager.printState();
        }

        for (int downloadNumber = 0; downloadNumber < 6; downloadNumber++) {
            downloadManager.processNext();
            downloadManager.printState();
        }

        downloadManager.processNext();
        downloadManager.printState();
    }
}
