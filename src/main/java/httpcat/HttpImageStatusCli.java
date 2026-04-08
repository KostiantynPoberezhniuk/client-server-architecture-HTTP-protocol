package httpcat;

import java.util.Scanner;

public class HttpImageStatusCli {
    public void askStatus() {
        System.out.println("Enter HTTP status code");
        Scanner scanner = new Scanner(System.in);
        String line = scanner.nextLine().trim();
        int code;
        try {
            code = Integer.parseInt(line);
        } catch (NumberFormatException e) {
            System.out.println("Please enter valid number");
            return;
        }
        HttpStatusImageDownloader downloader = new HttpStatusImageDownloader();
        try {
            downloader.downloadStatusImage(code);
        } catch (Exception e) {
            System.out.println("There is not image for HTTP status " + code);
        }
    }
}
