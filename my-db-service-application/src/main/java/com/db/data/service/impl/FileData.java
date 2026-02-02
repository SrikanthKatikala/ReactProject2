package com.db.data.service.impl;

import com.db.data.entity.JobVacancy;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.FileInputStream;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class FileData {


    public void saveJobsFromExcel() {
        try (InputStream is = new FileInputStream("C:\\Users\\KatikalaSrikanth\\Downloads\\CIC Open positions 12 DEC 2025.xlsx")) {
            Workbook workbook = new XSSFWorkbook(is);
            Sheet sheet = workbook.getSheetAt(1); // second sheet
            List<JobVacancy> jobs = new ArrayList<>();

            for (int i = 1; i <= sheet.getLastRowNum(); i++) { // skip header
                Row row = sheet.getRow(i);
                if (row == null) continue;

                JobVacancy job = new JobVacancy();
                job.setJobId(getCellValue(row.getCell(0)).toString());
                job.setPractice(getCellValue(row.getCell(1)));
                job.setJobRole(getCellValue(row.getCell(2)));
                job.setBand(getCellValue(row.getCell(3)));
                job.setPrimaryLocation(getCellValue(row.getCell(4)));

                job.setStatus("ACTIVE");
                job.setCreatedBy("ADMIN");
                job.setCreatedDate(LocalDateTime.now());
                job.setModifiedBy("ADMIN");
                job.setModifiedDate(LocalDateTime.now());

                jobs.add(job);
            }

//            repository.saveAll(jobs);
            workbook.close();

            System.out.println("Data imported successfully from Excel file!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Helper to handle different cell types
    private String getCellValue(Cell cell) {
        if (cell == null) return "";
        switch (cell.getCellType()) {
            case STRING: return cell.getStringCellValue();
            case NUMERIC: return String.valueOf((long) cell.getNumericCellValue());
            case BOOLEAN: return String.valueOf(cell.getBooleanCellValue());
            default: return "";
        }
    }

}
