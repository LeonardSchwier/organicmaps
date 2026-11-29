package app.organicmaps.bookmarks

import android.annotation.SuppressLint
import android.app.Application
import androidx.lifecycle.SavedStateHandle
import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34], application = Application::class)
class BookmarksListViewModelTest {
    // Simulates an activity recreated by the system: only the saved state survives.
    @SuppressLint("RestrictedApi")
    @Test
    fun areaSelectionSurvivesRecreation() {
        val handle = SavedStateHandle()
        val viewModel = BookmarksListViewModel(handle)
        viewModel.setMode(true)
        viewModel.trackIds.add(3)
        viewModel.areaIds.add(3)

        val restoredHandle = SavedStateHandle.createHandle(handle.savedStateProvider().saveState(), null)
        val restored = BookmarksListViewModel(restoredHandle)

        assertEquals(setOf(3L), restored.trackIds)
        assertEquals(setOf(3L), restored.areaIds)
        assertEquals(2, restored.selectedCount)
    }

    @Test
    fun selectedIdsAreKeptPerItemType() {
        val viewModel = BookmarksListViewModel(SavedStateHandle())

        assertSame(viewModel.bookmarkIds, viewModel.idsOf(BookmarkListAdapter.TYPE_BOOKMARK))
        assertSame(viewModel.trackIds, viewModel.idsOf(BookmarkListAdapter.TYPE_TRACK))
        assertSame(viewModel.areaIds, viewModel.idsOf(BookmarkListAdapter.TYPE_AREA))
        assertThrows(IllegalArgumentException::class.java) { viewModel.idsOf(BookmarkListAdapter.TYPE_SECTION) }
    }

    @Test
    fun leavingSelectionModeDropsAreas() {
        val viewModel = BookmarksListViewModel(SavedStateHandle())
        viewModel.setMode(true)
        viewModel.areaIds.add(1)
        assertEquals(1, viewModel.selectedCount)

        viewModel.setMode(false)

        assertTrue(viewModel.areaIds.isEmpty())
        assertEquals(0, viewModel.selectedCount)
    }
}
