/**
1. You found the highest, lowest, and average price of a stream that never ends, without an array. Explain how that is possible.
This is possible because we keep running the totals (sum, high, low) and we update them with each new price, meaning we never need to store the stream itself. 
2. A classmate initializes lowestPrice = 0 in the constructor and has no first-tick case. What will their program print for Low, and why?
Low will print $0.00 every tick, meaning since no stock price is below 0, the 0 won't get replaced.
3. What happens if you forget to read the next line at the bottom of the loop in MonitorRunner?
Since the read is at the top of the loop skipping it fails to compile and reprocessing the old line counts the same stale price again, skewing the average.
4. Why are currentPrice, highestPrice, and the others instance variables instead of local variables inside processTick?
These variables are instance variables instead of local variables as local variables are reset on every call to processTick, meaning high, low, and sum must be instance variables to be accurate. 
5. Could you find the median price this way, with only tracking variables? Why or why not?
No, the median price requires the position of every price in relativity to one another, which the variables themselves do not track. 

 */



public class MarketMonitor {
    private double currentPrice;
    private double tickChange;
    private double lowestPrice;
    private double highestPrice;
    private int totalTicks;
    private double priceSum;
    
    public MarketMonitor(){
    totalTicks=0;
    currentPrice=0; tickChange=0; highestPrice=0; lowestPrice=0; priceSum=0;

}

public void processTick(String line) {
    int space = line.indexOf(" ");
    currentPrice = Double.parseDouble(line.substring(0, space));
    tickChange = Double.parseDouble(line.substring(space + 1));
    totalTicks++;
    priceSum+=currentPrice;

    if (totalTicks == 1) {
        highestPrice = currentPrice;
        lowestPrice = currentPrice;
    } else if (currentPrice > highestPrice){
        highestPrice = currentPrice;
    } else if (currentPrice < lowestPrice) {
        lowestPrice = currentPrice;
    }
}

public double getCurrentPrice(){
    return currentPrice;
}

public double getHighestPrice(){
    return highestPrice;
}

public double getLowestPrice(){
    return lowestPrice;
}

public int getTotalTicks(){
    return totalTicks;
}
public double getAveragePrice(){
    if (totalTicks == 0) {
        return 0.0;
    }
    return priceSum/totalTicks;
}

    public String toString() {
        return String.format("Tick %d | Price: $%,.2f (%+.2f) | High: $%,.2f | Low: $%,.2f | Avg: $%,.2f",
                totalTicks, currentPrice, tickChange, highestPrice, lowestPrice, getAveragePrice());
    }
}