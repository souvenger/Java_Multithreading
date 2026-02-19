package RandomQuestiosn;

import java.util.*;
import java.util.concurrent.*;

public class WebCrawlerDFS {

    // Thread-safe set to track visited URLs
    private final Set<String> visited = ConcurrentHashMap.newKeySet();

    // Thread pool
    private final ExecutorService executor;

    public WebCrawlerDFS(int threads) {
        this.executor = Executors.newFixedThreadPool(threads);
    }

    public void crawl(String startUrl) {
        dfs(startUrl);
        // Shutdown after all tasks are submitted
//        executor.shutdown();
//        try {
//            executor.awaitTermination(5, TimeUnit.SECONDS);
//        } catch (InterruptedException e) {
//            Thread.currentThread().interrupt();
//        }
    }

    private void dfs(String url) {
        // Atomic check + add
        if (visited.contains(url)){
            return; // already visited
        }
        visited.add(url);

        System.out.println(Thread.currentThread().getName() + " visiting " + url);

        // Submit DFS task
        for (String link : getLinks(url)) {
            executor.submit(()->dfs(link));
        }
    }

    // Dummy link extractor
    private List<String> getLinks(String url) {
        // Mock graph
        Map<String, List<String>> web = Map.of(
                "A", List.of("B", "C"),
                "B", List.of("D", "E"),
                "C", List.of("F"),
                "D", List.of(),
                "E", List.of("F"),
                "F", List.of()
        );
        return web.getOrDefault(url, List.of());
    }

    public static void main(String[] args) {
        WebCrawlerDFS crawler = new WebCrawlerDFS(4);
        crawler.crawl("A");
    }
}
