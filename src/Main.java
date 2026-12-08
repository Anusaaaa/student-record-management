import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import java.io.*;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public class Main {
    static final String DATA_FILE = "students.txt";

    public static void main(String[] args) throws Exception {
        int port = Integer.parseInt(System.getenv().getOrDefault("PORT", "8080"));
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);

        server.createContext("/", exchange -> {
            byte[] page = Files.readAllBytes(Paths.get("web/index.html"));
            exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
            exchange.sendResponseHeaders(200, page.length);
            exchange.getResponseBody().write(page);
            exchange.close();
        });

        server.createContext("/save", exchange -> {
            if (!exchange.getRequestMethod().equalsIgnoreCase("POST")) {
                send(exchange, 405, "Please use the form.");
                return;
            }

            String body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
            Map<String, String> data = readForm(body);
            String[] fields = {"name", "usn", "semester", "section", "branch",
                               "activities", "clubs", "leaveReason", "marks",
                               "cgpa", "achievements", "other"};

            StringBuilder line = new StringBuilder();
            for (int i = 0; i < fields.length; i++) {
                if (i > 0) line.append("|");
                line.append(clean(data.getOrDefault(fields[i], "")));
            }

            Files.writeString(Paths.get(DATA_FILE), line + System.lineSeparator(),
                    StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);

            exchange.getResponseHeaders().set("Location", "/records");
            exchange.sendResponseHeaders(303, -1);
            exchange.close();
        });

        server.createContext("/records", exchange -> {
            StringBuilder html = new StringBuilder();
            html.append("<!DOCTYPE html><html><head><meta charset='UTF-8'><title>Student Records</title>");
            html.append("<meta name='viewport' content='width=device-width, initial-scale=1'>");
            html.append("<style>body{font-family:Arial;margin:30px;background:#f5f6fa;color:#222}h1{color:#243b64}");
            html.append("table{border-collapse:collapse;width:100%;background:white}th,td{border:1px solid #ddd;padding:9px;text-align:left;vertical-align:top}");
            html.append("th{background:#e8edf5}a{display:inline-block;margin:15px 0;color:#174ea6}</style></head><body>");
            html.append("<h1>Saved Student Records</h1><a href='/'>+ Add another student</a>");
            html.append("<div style='overflow-x:auto'><table><tr><th>Name</th><th>USN</th><th>Semester</th><th>Section</th><th>Branch</th>");
            html.append("<th>Activities</th><th>Clubs</th><th>Leave reason</th><th>Marks</th><th>CGPA</th><th>Achievements</th><th>Other</th></tr>");

            Path path = Paths.get(DATA_FILE);
            if (Files.exists(path)) {
                for (String line : Files.readAllLines(path, StandardCharsets.UTF_8)) {
                    String[] values = line.split("\\\\|", -1);
                    html.append("<tr>");
                    for (String value : values) html.append("<td>").append(escape(value)).append("</td>");
                    html.append("</tr>");
                }
            }
            html.append("</table></div></body></html>");
            send(exchange, 200, html.toString());
        });

        server.start();
        System.out.println("Student Record Management System running on port " + port);
    }

    static Map<String, String> readForm(String body) throws Exception {
        Map<String, String> map = new HashMap<>();
        for (String part : body.split("&")) {
            String[] pair = part.split("=", 2);
            String key = URLDecoder.decode(pair[0], "UTF-8");
            String value = pair.length > 1 ? URLDecoder.decode(pair[1], "UTF-8") : "";
            map.put(key, value);
        }
        return map;
    }

    static String clean(String value) {
        return value.replace("|", "/").replace("\n", " ").replace("\r", " ");
    }

    static String escape(String value) {
        return value.replace("&", "&amp;").replace("<", "&lt;")
                    .replace(">", "&gt;").replace("\"", "&quot;");
    }

    static void send(HttpExchange exchange, int status, String message) throws IOException {
        byte[] bytes = message.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
        exchange.sendResponseHeaders(status, bytes.length);
        exchange.getResponseBody().write(bytes);
        exchange.close();
    }
}
