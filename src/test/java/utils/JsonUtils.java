package utils;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.List;

public class JsonUtils {

    public static Object[][] getJsonData(String filepath) throws IOException {
        Type dataType = new TypeToken<List<LinkedHashMap<String, Object>>>() {}.getType();
        try (FileReader reader = new FileReader(filepath)) {
            List<LinkedHashMap<String, Object>> data = new Gson().fromJson(reader, dataType);
            if (data == null) {
                throw new IllegalArgumentException("JSON data must be an array of objects: " + filepath);
            }

            Object[][] result = new Object[data.size()][];
            for (int row = 0; row < data.size(); row++) {
                result[row] = new Object[] {data.get(row)};
            }
            return result;
        }
    }
}
