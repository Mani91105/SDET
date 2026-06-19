package org.example;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;

import java.io.FileInputStream;
import java.io.IOException;

public class ExcelReading extends BaseClass {

    public static void main(String[] args) throws IOException, InterruptedException {

        invokeBrowser("chrome");

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        Thread.sleep(3000); // wait for page load

        FileInputStream fis = new FileInputStream("./src/test/java/util/Logindata1.xlsx");

        XSSFWorkbook workbook = new XSSFWorkbook(fis);
        XSSFSheet sheet = workbook.getSheet("Info");

        int rows = sheet.getPhysicalNumberOfRows();
        System.out.println("Total no of records: " + rows);

        int columns = sheet.getRow(0).getPhysicalNumberOfCells();
        System.out.println("Total no of columns: " + columns);

        for (int i = 1; i < rows; i++) {

            for (int j = 0; j < columns; j++) {

                String value = sheet.getRow(i).getCell(j).getStringCellValue();
                System.out.println(value);

                if (j == 0) {
                    driver.findElement(By.name("username")).sendKeys(value);
                }

                if (j == 1) {
                    driver.findElement(By.name("password")).sendKeys(value);
                }
            }

            driver.findElement(By.xpath("//button[@type='submit']")).click();
            Thread.sleep(2000);

            // clear fields for next iteration
            driver.findElement(By.name("username")).clear();
            driver.findElement(By.name("password")).clear();
        }

        workbook.close();
        fis.close();

        // closeBrowser();
    }
}