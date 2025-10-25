package com.cs.service;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.cs.entity.Person;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

@Service
public class ExcelService {

	public List<Person> readPeopleFromExcel(InputStream is) {
		List<Person> people = new ArrayList<>();
		try (Workbook workbook = new XSSFWorkbook(is)) {
			Sheet sheet = workbook.getSheetAt(0);

			for (Row row : sheet) {
				if (row.getRowNum() == 0)
					continue;

				Person p = new Person();
				p.setFirstName(row.getCell(1).getStringCellValue());
				p.setLastName(row.getCell(2).getStringCellValue());
				p.setGender(row.getCell(3).getStringCellValue());
				p.setCountry(row.getCell(4).getStringCellValue());
				p.setAge((int) row.getCell(5).getNumericCellValue());
				p.setDate(row.getCell(6).getStringCellValue());
				p.setId((int) row.getCell(7).getNumericCellValue());

				people.add(p);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return people;
	}
}
