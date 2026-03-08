package Utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import models.User;

import java.util.Arrays;
import java.util.List;

public class JsonUtil {

    private static final ObjectMapper mapper = new ObjectMapper();

    public static List<User> parseUsers(String json) {

        try {
            User[] users = mapper.readValue(json, User[].class);
            return Arrays.asList(users);

        } catch (Exception e) {
            throw new RuntimeException("Failed to parse users", e);
        }
    }
}