package httpcat;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;

public class HttpStatusImageDownloader {

    private final HttpStatusChecker checker = new HttpStatusChecker();

    public void downloadStatusImage(int code) throws Exception {
        String imageUrl = checker.getStatusImage(code);

        URL url = new URL(imageUrl);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();

        int status = connection.getResponseCode();
        if (status != HttpURLConnection.HTTP_OK) {
            connection.disconnect();
            throw new Exception("connection not found" + status);
        }

        Path target = Path.of("").toAbsolutePath().resolve(code + ".jpg");

        try (InputStream in = connection.getInputStream();
             OutputStream out = Files.newOutputStream(target)) {
            in.transferTo(out);
        } finally {
            connection.disconnect();
        }
    }
}
