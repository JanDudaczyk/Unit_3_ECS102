
public class MonitorRunner {
    public static void main(String[] args) throws Exception{
        PriceFeed feed = new PriceFeed("AAPL");
        MarketMonitor monitor = new MarketMonitor();
        int count = 0;

        try {
            while (count!=50) {
                String line = feed.readLine();
                monitor.processTick(line);
                System.out.println(monitor);
                Thread.sleep(5000);
                count++;
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}