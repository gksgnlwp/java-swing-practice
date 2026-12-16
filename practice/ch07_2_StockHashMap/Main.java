import java.util.HashMap;
import java.util.Scanner;

class StockHashMap {
    private HashMap<String, Integer> stockMap = new HashMap<String, Integer>();
    private Scanner scanner = new Scanner(System.in);

    public StockHashMap() { }

    // 사용자로부터 여러 주식 종목과 주가 입력
    private void read() {
        System.out.println("input name and price (samsung 75000)");
        while(true) {
            System.out.print("name price>>");
            String stockName = scanner.next();
            if(stockName.equals("quit"))
                break;
            int stockPrice = scanner.nextInt();
            stockMap.put(stockName, stockPrice);
        }
    }

    // 종목을 입력받고 주가 검색
    private void search() {
        System.out.println("search");
        while(true) {
            System.out.print("name>>");
            String stockName = scanner.next();
            if(stockName.equals("quit"))
                break;
            Integer stockPrice = stockMap.get(stockName);
            if(stockPrice == null)
                System.out.println(stockName + "is not available.");
            else
                System.out.println(stockName + " " + stockPrice + " won");
        }
    }

    public void run() {
        read(); // 사용자로부터 여러 주식 종목과 주가 입력
        search();
    }
}

public class Main {
    public static void main(String[] args) {
        StockHashMap app = new StockHashMap();
        app.run();
    }
}
