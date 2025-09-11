import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class UserHandler implements HttpHandler {
    private List<User> users = new ArrayList<>();
    private Long nextId = 1L;

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        String method = exchange.getRequestMethod();
        if ("GET".equals(method)) {
            String response = users.toString();
            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, response.getBytes().length);
            OutputStream os = exchange.getResponseBody();
            os.write(response.getBytes());
            os.close();
        }
        else if ("POST".equals(method)) {
            InputStreamReader isr = new InputStreamReader(
                exchange.getRequestBody(), StandardCharsets.UTF_8);
            BufferedReader br = new BufferedReader(isr);
            int b;
            StringBuilder buf = new StringBuilder();
            while ((b = br.read()) != -1) {
                buf.append((char) b);
            }
            br.close();
            isr.close();
            System.out.println(buf);
            User newUser = new User();
            newUser.setId(nextId++);
            String[] parts = buf.toString().replace("{", "").replace("}", "").replace("\"", "").split(",");
            for (String part : parts) {
                String[] keyValue = part.split(":");
                if (keyValue[0].trim().equals("name")) {
                    newUser.setName(keyValue[1].trim());
                } else if (keyValue[0].trim().equals("email")) {
                    newUser.setEmail(keyValue[1].trim());
                }
            }
            users.add(newUser);
            System.out.println("New user added: " + newUser);
            String response = "Request body received.";
            exchange.sendResponseHeaders(201, response.length());
            OutputStream os = exchange.getResponseBody();
            os.write(response.getBytes());
            os.close();
        }
        else if ("DELETE".equals(method)) {
            String path = exchange.getRequestURI().getPath();
            String[] segments = path.split("/");
            if (segments.length > 2 && segments[1].equals("api") && segments[2].equals("users")) {
                String userId = segments[3];
                System.out.println("User ID to delete: " + userId);
                users.removeIf(user -> user.getId().toString().equals(userId));
                String response = "User " + userId + " deleted.";
                exchange.sendResponseHeaders(201, response.length());
                OutputStream os = exchange.getResponseBody();
                os.write(response.getBytes());
                os.close();
            }
            else {
                String response = "Invalid DELETE request.";
                exchange.sendResponseHeaders(400, response.length());
                OutputStream os = exchange.getResponseBody();
                os.write(response.getBytes());
                os.close();
            }
        }
    }
}
