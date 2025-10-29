package reader;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class fileReader {

    private List<String> lines;

    public fileReader(InputStream inputStream) throws IOException {
        loadLinesFromStream(inputStream);
    }

    public void setFile(InputStream inputStream) throws IOException {
        loadLinesFromStream(inputStream);
    }

    private void loadLinesFromStream(InputStream inputStream) throws IOException {
        lines = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
            String line;
            while ((line = reader.readLine()) != null)
                lines.add(line);
        }
    }

    public int cantLineas() {
        return lines.size();
    }

    public int cantCol(String delimiter) {
        if (!lines.isEmpty())
            return lines.get(0).split(delimiter).length;
        return 0;
    }

    public void print() {
        lines.forEach(System.out::println);
    }

    public String[][] loadFile(String delimiter) {
        int rows = cantLineas();
        int cols = cantCol(delimiter);
        String[][] result = new String[rows][cols];

        for (int rowIdx = 0; rowIdx < rows; rowIdx++) {
            String[] lineCols = lines.get(rowIdx).split(delimiter);
            System.arraycopy(lineCols, 0, result[rowIdx], 0, lineCols.length);
        }

        return result;
    }
}
