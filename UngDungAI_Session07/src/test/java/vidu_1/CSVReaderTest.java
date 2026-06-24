package vidu_1;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class CSVReaderTest {

    @Test
    public void testReadCSV_ValidFile() {
        String filePath = "src/main/java/data/Data.csv";
        List<SinhVienDTO> result = CSVReader.readCSV(filePath);

        assertNotNull(result);
        assertEquals(10, result.size(), "Data.csv should contain exactly 10 students");

        // Verify first student
        SinhVienDTO first = result.get(0);
        assertEquals(1, first.getId());
        assertEquals("Nguyễn Văn An", first.getFullName());
        assertEquals("Nam", first.getGender());
        assertEquals("21/12/2002", first.getDateOfBirth());
        assertEquals("Hà Nội", first.getHometown());
        assertEquals("CNTT1", first.getClassName());

        // Verify last student
        SinhVienDTO last = result.get(9);
        assertEquals(10, last.getId());
        assertEquals("Trần Ngọc Phúc", last.getFullName());
        assertEquals("Nam", last.getGender());
        assertEquals("29/12/2002", last.getDateOfBirth());
        assertEquals("Tuyên Quang", last.getHometown());
        assertEquals("CNTT3", last.getClassName());
    }

    @Test
    public void testReadCSV_NonExistentFile() {
        String filePath = "src/main/java/data/NonExistent.csv";
        List<SinhVienDTO> result = CSVReader.readCSV(filePath);

        assertNotNull(result);
        assertTrue(result.isEmpty(), "Reading a non-existent file should return an empty list");
    }

    @Test
    public void testSinhVienDTOGetterSetter() {
        SinhVienDTO sv = new SinhVienDTO();
        sv.setId(99);
        sv.setFullName("John Doe");
        sv.setGender("Other");
        sv.setDateOfBirth("01/01/2000");
        sv.setHometown("New York");
        sv.setClassName("CS101");

        assertEquals(99, sv.getId());
        assertEquals("John Doe", sv.getFullName());
        assertEquals("Other", sv.getGender());
        assertEquals("01/01/2000", sv.getDateOfBirth());
        assertEquals("New York", sv.getHometown());
        assertEquals("CS101", sv.getClassName());
        
        String toStringVal = sv.toString();
        assertTrue(toStringVal.contains("id=99"));
        assertTrue(toStringVal.contains("fullName='John Doe'"));
    }
}
