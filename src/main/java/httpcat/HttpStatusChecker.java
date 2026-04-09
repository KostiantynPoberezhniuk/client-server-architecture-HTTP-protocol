package httpcat;

import java.net.HttpURLConnection;
import java.net.URL;

public class HttpStatusChecker {

    public String getStatusImage(int code) throws Exception {
        String imageUrl = "https://http.cat/" + code + ".jpg";
        URL url = new URL(imageUrl);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("HEAD");

        int status = connection.getResponseCode();
        connection.disconnect();

        if (status == HttpURLConnection.HTTP_NOT_FOUND) {
            throw new Exception("image with code: " + code + ", not found ");
        }
        if (status != HttpURLConnection.HTTP_OK) {
            throw new Exception("connection not found" + status);
        }

        return imageUrl;
    }
}
