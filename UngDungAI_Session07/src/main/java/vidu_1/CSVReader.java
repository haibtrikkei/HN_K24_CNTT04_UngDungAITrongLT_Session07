package vidu_1;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class CSVReader {

    /**
     * Converts a CSV file into a List of SinhVienDTO.
     * Missing fields or empty values are mapped to null.
     * 
     * @param filePath the path to the CSV file
     * @return List of SinhVienDTO
     */
    public static List<SinhVienDTO> readCSV(String filePath) {
        List<SinhVienDTO> list = new ArrayList<>();
        
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(filePath), StandardCharsets.UTF_8))) {
            
            String line;
            // Read and skip the header line
            String header = br.readLine();
            if (header == null) {
                return list;
            }
            
            while ((line = br.readLine()) != null) {
                // Skip empty lines
                if (line.trim().isEmpty()) {
                    continue;
                }
                
                // Use limit -1 to preserve trailing empty cells
                String[] fields = line.split(",", -1);
                
                Integer id = getFieldAsInteger(fields, 0);
                String fullName = getFieldAsString(fields, 1);
                String gender = getFieldAsString(fields, 2);
                String dateOfBirth = getFieldAsString(fields, 3);
                String hometown = getFieldAsString(fields, 4);
                String className = getFieldAsString(fields, 5);
                
                SinhVienDTO sv = new SinhVienDTO(id, fullName, gender, dateOfBirth, hometown, className);
                list.add(sv);
            }
        } catch (IOException e) {
            System.err.println("Error reading the file: " + e.getMessage());
            e.printStackTrace();
        }
        
        return list;
    }

    /**
     * Helper to get a field value as a trimmed String.
     * Returns null if the index is out of bounds or the value is empty.
     */
    private static String getFieldAsString(String[] fields, int index) {
        if (index < fields.length) {
            String val = fields[index];
            return (val == null || val.trim().isEmpty()) ? null : val.trim();
        }
        return null;
    }

    /**
     * Helper to get a field value as an Integer.
     * Returns null if the value is empty, invalid, or missing.
     */
    private static Integer getFieldAsInteger(String[] fields, int index) {
        String val = getFieldAsString(fields, index);
        if (val == null) {
            return null;
        }
        try {
            return Integer.parseInt(val);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public static void main(String[] args) {
        String filePath = "src/main/java/data/Data.csv";
        System.out.println("Đang đọc dữ liệu từ file: " + filePath);
        
        List<SinhVienDTO> students = readCSV(filePath);
        
        System.out.println("--- Kết quả đọc File CSV ---");
        for (SinhVienDTO sv : students) {
            System.out.println(sv);
        }
    }
}
