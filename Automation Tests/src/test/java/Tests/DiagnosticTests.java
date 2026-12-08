package Tests;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class DiagnosticTests extends EmployeeBaseTest {

    private static final String[] APPS = {"Accounting", "Invoicing", "Kitchen Display", "Documents",
            "Project", "Timesheets", "Planning"};
    private static final String[] SELECTORS = {".o_kanban_record", ".o_card", ".o_kanban_view", ".o_list_view",
            ".o_form_view", ".o_content", "table tbody tr", ".o_searchview", ".o_switch_view", ".o_control_panel button"};

    private Object js(String script) {
        return ((JavascriptExecutor) driver).executeScript(script);
    }

    @Test(description = "Diagnostics: collect what the employee-side screens look like")
    public void collectDiagnostics() throws Exception {
        StringBuilder sb = new StringBuilder();
        backend.openHome();
        List<WebElement> tiles = driver.findElements(By.cssSelector(".o_app"));
        sb.append("HOME MENU APPS:\n");
        for (WebElement t : tiles) {
            sb.append("  - ").append(t.getText().replace("\n", " ").trim()).append('\n');
        }

        for (String app : APPS) {
            sb.append("\n=== ").append(app).append(" ===\n");
            try {
                backend.openApp(app);
                Thread.sleep(3000);
                sb.append("navbar app name: ").append(js(
                        "var e=document.querySelector('.o_main_navbar .o_menu_brand');return e?e.innerText:'(none)';"))
                        .append('\n');
                sb.append("url: ").append(driver.getCurrentUrl()).append('\n');
                sb.append("title: ").append(driver.getTitle()).append('\n');
                for (String sel : SELECTORS) {
                    sb.append("count ").append(sel).append(" = ")
                            .append(js("return document.querySelectorAll('" + sel + "').length;")).append('\n');
                }
                sb.append("buttons/links in content: ").append(js(
                        "return Array.from(document.querySelectorAll('.o_content button, .o_content a'))"
                                + ".map(e=>e.innerText.trim()).filter(t=>t).slice(0,40).join(' | ');")).append('\n');
                sb.append("scroll: scrollHeight/clientHeight of .o_content = ").append(js(
                        "var e=document.querySelector('.o_content');return e?e.scrollHeight+'/'+e.clientHeight:'no .o_content';"))
                        .append('\n');
                sb.append("visible text (first 1200 chars):\n").append(js(
                        "var e=document.querySelector('.o_action_manager')||document.body;"
                                + "return e.innerText.substring(0,1200);")).append('\n');
            } catch (Exception e) {
                sb.append("COULD NOT OPEN: ").append(e.getClass().getSimpleName()).append('\n');
            }
        }

        Path dir = Path.of("diagnostics");
        Files.createDirectories(dir);
        Files.writeString(dir.resolve("report.txt"), sb.toString());
        System.out.println(sb);
    }
}
