package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class Jobpage extends BasePage {

    public Jobpage(WebDriver driver) {
        super(driver);
    }

    // Locators
    By postNewJob = By.xpath("//button[contains(text(),'Post New Job')]");
    By jobTitle = By.id("title");
    By location = By.id("location");
    By company = By.xpath("//button[contains(.,'Select company')]");
    By jobType = By.id("type-trigger");
    By workType = By.id("workType-trigger");
    By minExp = By.id("experienceMin");
    By maxExp = By.id("experienceMax");
    By openings = By.id("numberOfOpenings");
    By hiringTimeline = By.id("estimatedDuration-trigger");
    By desc = By.id("description");
    By skills = By.id("skills");
    By minSalary = By.id("salary-min");
    By maxSalary = By.id("salary-max");
    By currency = By.id("currency-trigger");
    By benefits = By.id("benefits");
    By deadline = By.xpath("//button[contains(.,'Pick a date')]");
    By interviewRounds = By.id("interviewRounds-trigger");
    By createJobBtn = By.xpath("//button[contains(text(),'Create Job')]");

    // Methods

    public void openJobsModule(){
        driver.get("https://demo-hire-accel.v-accel.ai/dashboard/jobs");
    }

    public void clickPostNewJob(){
        click(postNewJob);
    }

    public void enterJobTitle(String title){
        type(jobTitle,title);
    }

    public void enterLocation(String loc){
        type(location,loc);
        By suggestion = By.xpath("//*[contains(text(),'Chennai')]");
        jsClick(suggestion);
    }

    public void selectCompany(String comp){
        selectDropdown(company,comp);
    }

    public void selectJobType(String type){
        selectDropdown(jobType,type);
    }

    public void selectWorkType(String type){
        selectDropdown(workType,type);
    }

    public void enterMinExp(String exp){
        type(minExp,exp);
    }

    public void enterMaxExp(String exp){
        type(maxExp,exp);
    }

    public void enterOpenings(String num){
        clearAndType(openings,num);
    }

    public void selectHiringTimeline(String timeline){
        selectDropdown(hiringTimeline,timeline);
    }

    public void enterDescription(String text){
        type(desc,text);
    }

    public void enterSkills(String skill){
        type(skills,skill);
    }

    public void enterMinSalary(String salary){
        type(minSalary,salary);
    }

    public void enterMaxSalary(String salary){
        type(maxSalary,salary);
    }

    public void selectCurrency(String curr){
        selectDropdown(currency,curr);
    }

    public void enterBenefits(String perk){
        driver.findElement(By.xpath("//body")).sendKeys(Keys.ESCAPE);
        scrollTo(benefits);
        type(benefits,perk);
    }

    public void selectApplicationDeadline(){
        jsClick(deadline);
        By day = By.xpath("//button[not(@disabled) and text()='22']");
        click(day);
    }

    public void selectInterviewRounds(String rounds){
        scrollTo(interviewRounds);
        selectDropdown(interviewRounds,rounds);
    }

    public void clickCreateJob(){
        driver.findElement(By.xpath("//body")).sendKeys(Keys.ESCAPE);
        scrollTo(createJobBtn);
        jsClick(createJobBtn);
    }
}









