package Tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class ProjectsTests extends EmployeeBaseTest {

    private static final String APP = "Project";

    @Test(description = "TFP-2676: Verify that employee can view all project cards in Kanban")
    public void TFP2676_projectCardsInKanban() {
        backend.openApp(APP);
        backend.switchView("kanban");

        Assert.assertTrue(backend.kanbanCardCount() > 0, "Project cards should be displayed");
    }

    @Test(description = "TFP-2741: Verify that employee can open Projects and inspect the main navigation menus")
    public void TFP2741_openProjectsAndMenus() {
        backend.openApp(APP);

        Assert.assertFalse(backend.showsErrorPage(), "No error page should appear");
        Assert.assertTrue(backend.bodyContains("Project"), "Project menus should be displayed");
    }

    @Test(description = "TFP-2754: Verify searching for a project by name")
    public void TFP2754_searchProjectByName() {
        backend.openApp(APP);
        backend.search("a");

        Assert.assertTrue(backend.hasSearchFacet(), "The search should be applied as a filter");
    }

    @Test(description = "TFP-2755: Verify applying and clearing project filters")
    public void TFP2755_applyAndClearFilters() {
        backend.openApp(APP);
        backend.applyFirstFilter();
        Assert.assertTrue(backend.hasSearchFacet(), "A filter should be applied");

        backend.clearSearchFacets();
        Assert.assertTrue(backend.noSearchFacet(), "Filters should be cleared");
    }

    @Test(description = "TFP-2757: Verify switching between available project views")
    public void TFP2757_switchProjectViews() {
        backend.openApp(APP);
        backend.switchView("list");
        Assert.assertTrue(backend.isViewActive("list"), "List view should be active");

        backend.switchView("kanban");
        Assert.assertTrue(backend.isViewActive("kanban"), "Kanban view should be active");
    }

    @Test(description = "TFP-2759: Verify project data persists after refresh")
    public void TFP2759_projectDataPersistsAfterRefresh() {
        backend.openApp(APP);
        int before = backend.kanbanCardCount();
        backend.refresh();

        Assert.assertTrue(before > 0, "Projects should be listed before refreshing");
        Assert.assertEquals(backend.kanbanCardCount(), before, "Same projects should be listed after refreshing");
    }

    @Test(description = "TFP-2760: Verify an empty project search result")
    public void TFP2760_emptyProjectSearch() {
        backend.openApp(APP);
        backend.search("zzzxxx999nomatch");

        Assert.assertTrue(backend.showsEmptyState(), "An empty-state message should be displayed");
    }
}
