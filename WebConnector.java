package animesuggestiongenerator;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class WebConnector {

    protected String extractData(String genreId, String searchWord) {

        String response = "";

        try {
            String urlString;

            if (genreId.equals("0")) {
                urlString = "https://api.jikan.moe/v4/anime?q=" + searchWord + "&limit=10";
            } else {
                urlString = "https://api.jikan.moe/v4/anime?genres=" + genreId +
                        "&order_by=score&sort=desc&limit=10";
            }

            URL url = new URL(urlString);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();

            connection.setRequestMethod("GET");

            if (connection.getResponseCode() == 200) {

                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(connection.getInputStream())
                );

                String line;

                while ((line = reader.readLine()) != null) {
                    response += line;
                }

                reader.close();
            }

        } catch (Exception e) {
            return "none";
        }

        return response;
    }

    protected String extractData(String searchWord) {
        return extractData("0", searchWord);
    }
}