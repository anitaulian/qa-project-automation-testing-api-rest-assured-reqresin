package body;

import org.json.JSONObject;

public class CreateUserAsIsBody {

    public JSONObject getBodyCreateUserAsIsBody (String email, String password) {
        JSONObject body = new JSONObject();
        body.put("email", email);
        body.put("password", password);
        return body;
    }
}
