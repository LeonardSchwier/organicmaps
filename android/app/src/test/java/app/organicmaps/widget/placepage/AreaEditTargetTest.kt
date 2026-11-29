package app.organicmaps.widget.placepage

import app.organicmaps.sdk.bookmarks.data.AreaInfo
import app.organicmaps.sdk.bookmarks.data.BookmarkCategory
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.Mockito.`when`

class AreaEditTargetTest {
    private val area = AreaInfo(
        areaId = 1,
        categoryId = CATEGORY_ID,
        name = "Field",
        description = "Notes",
        color = 0xFF112233.toInt(),
        isVisible = true,
    )
    private val sameCategory = category(CATEGORY_ID)

    @Test
    fun unchangedAreaIsNotDirty() {
        assertFalse(AreaEditTarget(area).isDirty("Field", "Notes", sameCategory))
    }

    @Test
    fun everyEditedFieldMakesAreaDirty() {
        assertTrue(AreaEditTarget(area).isDirty("Meadow", "Notes", sameCategory))
        assertTrue(AreaEditTarget(area).isDirty("Field", "", sameCategory))
        assertTrue(AreaEditTarget(area).isDirty("Field", "Notes", category(CATEGORY_ID + 1)))
        assertTrue(AreaEditTarget(area).apply { color = 0xFF000000.toInt() }.isDirty("Field", "Notes", sameCategory))
        assertTrue(AreaEditTarget(area).apply { stagedVisibility = false }.isDirty("Field", "Notes", sameCategory))
    }

    private fun category(id: Long): BookmarkCategory = mock(BookmarkCategory::class.java).also {
        `when`(it.id).thenReturn(id)
    }

    private companion object {
        const val CATEGORY_ID = 10L
    }
}
