package app.organicmaps.bookmarks

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import app.organicmaps.R
import app.organicmaps.sdk.bookmarks.data.BookmarkManager
import app.organicmaps.utils.Graphics

/**
 * Shares the track row: the selection, the color circle, the eye and the more button work the same way.
 */
internal class AreaViewHolder(itemView: View) : Holders.TrackViewHolder(itemView) {
    private val icon: ImageView = itemView.findViewById(R.id.iv__bookmark_color)
    private val name: TextView = itemView.findViewById(R.id.tv__bookmark_name)
    private val subtitle: TextView = itemView.findViewById(R.id.tv__bookmark_distance)
    private val eye: ImageView = itemView.findViewById(R.id.eye)

    override fun bind(position: SectionPosition, sectionsDataSource: BookmarkListAdapter.SectionsDataSource) {
        val areaId = sectionsDataSource.getAreaId(position)
        val area = checkNotNull(BookmarkManager.INSTANCE.getAreaInfo(areaId)) { "Area $areaId no longer exists" }
        val context = itemView.context
        name.text = area.name.ifEmpty { context.getString(R.string.unnamed_area) }
        subtitle.visibility = View.GONE
        icon.setImageDrawable(Graphics.drawCircle(area.color, R.dimen.track_circle_size, context.resources))
        eye.setImageResource(if (area.isVisible) R.drawable.ic_show else R.drawable.ic_hide)
        eye.contentDescription = context.getString(if (area.isVisible) R.string.hide else R.string.show)
    }
}
