package day14;

import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

public class connectToServer {
    static void main() throws MalformedURLException {
        try {
            URL myurl = new URL("https://wikipedia.org/wiki/ ");
            HttpURLConnection connection = (HttpURLConnection) myurl.openConnection();
            connection.connect();
            System.out.println(connection.getResponseCode());
        } catch (Exception e){

        }

    }
}
