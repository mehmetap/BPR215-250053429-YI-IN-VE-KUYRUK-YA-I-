public class BrowserHistory {
    private final LinkedStack<String> backStack;
    private final LinkedStack<String> forwardStack;
    private String currentPage;

    public BrowserHistory(String startingPage) {
        validateUrl(startingPage);

        backStack = new LinkedStack<>();
        forwardStack = new LinkedStack<>();
        currentPage = startingPage;
    }

    public void visit(String url) {
        validateUrl(url);

        backStack.push(currentPage);
        currentPage = url;
        forwardStack.clear();
    }

    public boolean back() {
        if (backStack.isEmpty()) {
            return false;
        }

        forwardStack.push(currentPage);
        currentPage = backStack.pop();
        return true;
    }

    public boolean forward() {
        if (forwardStack.isEmpty()) {
            return false;
        }

        backStack.push(currentPage);
        currentPage = forwardStack.pop();
        return true;
    }

    public void printState() {
        System.out.println(
                "Current page: " + currentPage
                        + " | backStack: " + backStack
                        + " | forwardStack: " + forwardStack
        );
    }

    private void validateUrl(String url) {
        if (url == null || !url.startsWith("https://")) {
            throw new IllegalArgumentException(
                    "URL must not be null and must start with https://"
            );
        }
    }
}