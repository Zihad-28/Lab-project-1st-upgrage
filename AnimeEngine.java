package animesuggestiongenerator;

public class AnimeEngine extends WebConnector {

    public void showSuggestions(String input) {

        if (input == null || input.trim().isEmpty()) {
            System.out.println("Please enter a genre or keyword.");
            return;
        }

        String genreId = "0";
        String keyword = input.toLowerCase().trim();

        if (keyword.equals("action")) genreId = "1";
        else if (keyword.equals("adventure")) genreId = "2";
        else if (keyword.equals("comedy")) genreId = "4";
        else if (keyword.equals("fantasy")) genreId = "10";
        else if (keyword.equals("horror")) genreId = "14";
        else if (keyword.equals("music")) genreId = "19";
        else if (keyword.equals("harem")) genreId = "35";
        else if (keyword.equals("sports")) genreId = "30";
        else if (keyword.equals("isekai")) genreId = "62";

        System.out.println("\nSearching for: " + input);

        String data;

        if (genreId.equals("0")) {
            data = extractData(keyword);
        } else {
            data = extractData(genreId, keyword);
        }

        if (data.equals("") || data.equals("none")) {
            System.out.println("No results found.");
            return;
        }

        System.out.println("\n--- Top Suggestions ---");

        String[] parts = data.split("\"title_english\":\"");

        int count = 1;

        for (int i = 1; i < parts.length; i++) {

            String title = parts[i].split("\"")[0];

            if (!title.equals("null") && !title.isEmpty()) {
                System.out.println(count + ". " + title);
                count++;
            }

            if (count > 5) break;
        }
    }
}