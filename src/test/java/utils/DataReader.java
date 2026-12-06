package utils;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.*;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public final class DataReader {

    private DataReader() {}

    public static List<Map<String, String>> readCsv(String path) throws IOException {
        List<String> lines = Files.readAllLines(Path.of(path));
        String[] headers = lines.get(0).split(",");
        List<Map<String, String>> rows = new ArrayList<>();
        for (String line : lines.subList(1, lines.size())) {
            if (line.isBlank()) continue;
            String[] values = line.split(",", -1);
            Map<String, String> row = new LinkedHashMap<>();
            for (int i = 0; i < headers.length; i++) {
                row.put(headers[i].trim(), i < values.length ? values[i].trim() : "");
            }
            rows.add(row);
        }
        return rows;
    }

    public static List<Map<String, String>> readXls(String path) throws IOException {
        List<Map<String, String>> rows = new ArrayList<>();
        DataFormatter fmt = new DataFormatter();
        try (FileInputStream in = new FileInputStream(path);
             Workbook wb = new HSSFWorkbook(in)) {
            Sheet sheet = wb.getSheetAt(0);
            Row header = sheet.getRow(0);
            for (int r = 1; r <= sheet.getLastRowNum(); r++) {
                Row row = sheet.getRow(r);
                if (row == null) continue;
                Map<String, String> map = new LinkedHashMap<>();
                for (int c = 0; c < header.getLastCellNum(); c++) {
                    map.put(fmt.formatCellValue(header.getCell(c)),
                            fmt.formatCellValue(row.getCell(c)));
                }
                rows.add(map);
            }
        }
        return rows;
    }

    public static Object[][] toProvider(List<Map<String, String>> rows) {
        Object[][] data = new Object[rows.size()][1];
        for (int i = 0; i < rows.size(); i++) {
            data[i][0] = rows.get(i);
        }
        return data;
    }
}
