package body;

import org.json.JSONObject;

public class UpdateUserBodyAsIs {

    /**
     * 🔹 Build JSON request body untuk endpoint PUT /users/{id}
     * @param name nama user
     * @param job pekerjaan user
     * @return JSONObject siap dikirim ke API
     */
    public JSONObject getBodyUpdateUserAsIs(String name, String job) {
        JSONObject body = new JSONObject();
        body.put("name", name);
        body.put("job", job);
        return body;
    }
}
