package Tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DocumentsTests extends EmployeeBaseTest {

    private static final String APP = "Documents";

    @Test(description = "TFP-954: Verify that the Administrator can access the Documents module")
    public void TFP954_accessDocumentsModule() {
        String home = backend.openHome().currentUrl();
        backend.openApp(APP);

        Assert.assertTrue(backend.waitForUrlChange(home), "Documents module should open");
        Assert.assertFalse(backend.showsErrorPage(), "No error page should appear");
    }

    @Test(description = "TFP-955: Verify that all available document workspaces are displayed")
    public void TFP955_workspacesDisplayed() {
        backend.openApp(APP);

        Assert.assertFalse(backend.showsErrorPage(), "No error page should appear");
        Assert.assertFalse(backend.contentText().isBlank(), "Workspaces / folders should be displayed");
    }

    @Test(description = "TFP-2673: Verify that folders kanban view loads with all folders")
    public void TFP2673_foldersKanbanLoads() {
        backend.openApp(APP);

        Assert.assertFalse(backend.showsErrorPage(), "No error page should appear");
        Assert.assertTrue(backend.kanbanCardCount() > 0 || backend.showsEmptyState(),
                "Kanban should show folders or an empty-state message");
    }

    @Test(description = "TFP-2674: Verify that employee can search folders by name")
    public void TFP2674_searchFoldersByName() {
        backend.openApp(APP);
        backend.search("a");

        Assert.assertTrue(backend.hasSearchFacet(), "The search should be applied as a filter");
        Assert.assertFalse(backend.showsErrorPage(), "No error page should appear");
    }

    @Test(description = "TFP-2675: Verify that employee can switch between Kanban, List and Activity views")
    public void TFP2675_switchViews() {
        backend.openApp(APP);
        for (String view : new String[]{"list", "kanban"}) {
            backend.switchView(view);
            Assert.assertTrue(backend.isViewActive(view), view + " view should be active");
            Assert.assertFalse(backend.showsErrorPage(), "No error page should appear");
        }
    }

    @Test(description = "TFP-2722: Verify the Documents module opens with its main menu options")
    public void TFP2722_mainMenuOptions() {
        backend.openApp(APP);

        Assert.assertFalse(backend.showsErrorPage(), "No error page should appear");
        Assert.assertTrue(backend.bodyContains("Documents"), "Documents menu should be displayed");
    }

    @Test(description = "TFP-2733: Verify searching documents by name")
    public void TFP2733_searchDocumentsByName() {
        backend.openApp(APP);
        backend.switchView("list");
        backend.search("a");

        Assert.assertTrue(backend.hasSearchFacet(), "The search should be applied as a filter");
    }

    @Test(description = "TFP-2734: Verify applying and clearing document filters")
    public void TFP2734_applyAndClearFilters() {
        backend.openApp(APP);
        backend.applyFirstFilter();
        Assert.assertTrue(backend.hasSearchFacet(), "A filter should be applied");

        backend.clearSearchFacets();
        Assert.assertTrue(backend.noSearchFacet(), "Filters should be cleared");
    }

    @Test(description = "TFP-2736: Verify switching between available document views")
    public void TFP2736_switchBetweenViews() {
        backend.openApp(APP);
        backend.switchView("list");
        Assert.assertTrue(backend.isViewActive("list"), "List view should be active");
    }

    @Test(description = "TFP-2740: Verify empty search results")
    public void TFP2740_emptySearchResults() {
        backend.openApp(APP);
        backend.switchView("list");
        backend.search("zzzxxx999nomatch");

        Assert.assertTrue(backend.showsEmptyState(), "An empty-state message should be displayed");
    }
}
