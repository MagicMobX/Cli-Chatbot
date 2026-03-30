import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Chatai {

    static String API_KEY = "API_KEY_HERE";

    public static void main(String[] args) throws Exception {

       Scanner sc = new Scanner(System.in);

System.out.print("Prompt: ");
String prompt = sc.nextLine();

        
        prompt = prompt.replace("\"", "");

        URL url = new URL("api request url here");

        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("POST");

        conn.setRequestProperty("Authorization", "Bearer " + API_KEY);
        conn.setRequestProperty("Content-Type", "application/json");

        conn.setDoOutput(true);

        String json = "{"
                + "\"model\":\"llama-3.1-8b-instant\","
                + "\"messages\":[{\"role\":\"user\",\"content\":\"" + prompt + "\"}]"
                + "}";

        OutputStream os = conn.getOutputStream();
        os.write(json.getBytes(StandardCharsets.UTF_8));
        os.close();

        BufferedReader br = new BufferedReader(
                new InputStreamReader(conn.getInputStream())
        );

        String line;
        String response = "";

        while ((line = br.readLine()) != null) {
            response += line;
        }

       int start = response.indexOf("content\":\"") + 10;
int end = response.indexOf("\"}", start);

String data = response.substring(start, end);


data = data.replace("\\n", "\n");

System.out.println("\nReply:\n");
System.out.println(data);
    }
}