package TestComponent;

import java.util.HashMap;
import java.util.Map;

public class TestContext {

    // Thread-safe storage for parallel execution
    private static ThreadLocal<Map<String, Object>> context =
            ThreadLocal.withInitial(HashMap::new);

    // Store any dynamic value (ID, token, etc.)
    public static void set(String key, Object value) {
        context.get().put(key, value);
    }

    // Get stored value
    public static Object get(String key) {
        return context.get().get(key);
    }

    // Optional: clear after test execution
    public static void clear() {
        context.remove();
    }
}
