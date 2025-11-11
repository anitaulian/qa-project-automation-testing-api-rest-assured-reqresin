package body;


import org.json.JSONObject;

public class CreateUserBody {

    /**
     * 🔹 Build request body JSON untuk endpoint POST /register
     * @param username username yang akan dibuat
     * @param email email user
     * @param password password user
     * @return JSONObject siap dikirim ke API
     */
    public JSONObject getBodyCreateUser(String username, String email, String password)  {
        JSONObject body = new JSONObject();
        body.put("username", username);
        body.put("email", email);
        body.put("password", password);
        return body;
    }
}
