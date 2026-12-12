package com.yasir.hisnalmuslim.core.designsystem

import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.VectorGroup
import androidx.compose.ui.graphics.vector.VectorPath
import com.adamglin.PhosphorIcons
import com.adamglin.phosphoricons.Fill
import com.adamglin.phosphoricons.Regular
import com.adamglin.phosphoricons.fill.BookmarkSimple as FillBookmarkSimple
import com.adamglin.phosphoricons.fill.BookmarksSimple as FillBookmarksSimple
import com.adamglin.phosphoricons.fill.ClockCounterClockwise as FillClockCounterClockwise
import com.adamglin.phosphoricons.fill.GearSix as FillGearSix
import com.adamglin.phosphoricons.fill.House as FillHouse
import com.adamglin.phosphoricons.regular.ArrowCounterClockwise
import com.adamglin.phosphoricons.regular.ArrowLeft
import com.adamglin.phosphoricons.regular.ArrowsClockwise
import com.adamglin.phosphoricons.regular.Bed
import com.adamglin.phosphoricons.regular.Bell
import com.adamglin.phosphoricons.regular.BellRinging
import com.adamglin.phosphoricons.regular.BookOpen
import com.adamglin.phosphoricons.regular.BookOpenText
import com.adamglin.phosphoricons.regular.BookmarkSimple
import com.adamglin.phosphoricons.regular.BookmarksSimple
import com.adamglin.phosphoricons.regular.Broom
import com.adamglin.phosphoricons.regular.CaretLeft
import com.adamglin.phosphoricons.regular.CaretRight
import com.adamglin.phosphoricons.regular.Clock
import com.adamglin.phosphoricons.regular.ClockCounterClockwise
import com.adamglin.phosphoricons.regular.Copy
import com.adamglin.phosphoricons.regular.DotsThreeVertical
import com.adamglin.phosphoricons.regular.Eye
import com.adamglin.phosphoricons.regular.GearSix
import com.adamglin.phosphoricons.regular.House
import com.adamglin.phosphoricons.regular.Image
import com.adamglin.phosphoricons.regular.Info
import com.adamglin.phosphoricons.regular.MagnifyingGlass
import com.adamglin.phosphoricons.regular.Moon
import com.adamglin.phosphoricons.regular.MusicNote
import com.adamglin.phosphoricons.regular.Palette
import com.adamglin.phosphoricons.regular.Question
import com.adamglin.phosphoricons.regular.ShareNetwork
import com.adamglin.phosphoricons.regular.SkipForward
import com.adamglin.phosphoricons.regular.Sun
import com.adamglin.phosphoricons.regular.TextAa
import com.adamglin.phosphoricons.regular.Translate
import com.adamglin.phosphoricons.regular.Trash
import com.adamglin.phosphoricons.regular.User
import com.adamglin.phosphoricons.regular.X

/**
 * Every icon the app draws, from Phosphor (regular weight, with the fill weight for selected
 * tabs). Screens use these names rather than a library's, so the set can change in one place.
 */
object AppIcons {
    // Tabs: outlined when idle, filled when selected.
    val Home: ImageVector get() = PhosphorIcons.Regular.House
    val HomeSelected: ImageVector get() = PhosphorIcons.Fill.FillHouse
    val History: ImageVector get() = PhosphorIcons.Regular.ClockCounterClockwise
    val HistorySelected: ImageVector get() = PhosphorIcons.Fill.FillClockCounterClockwise
    val Favorites: ImageVector get() = PhosphorIcons.Regular.BookmarksSimple
    val FavoritesSelected: ImageVector get() = PhosphorIcons.Fill.FillBookmarksSimple
    val Settings: ImageVector get() = PhosphorIcons.Regular.GearSix
    val SettingsSelected: ImageVector get() = PhosphorIcons.Fill.FillGearSix

    // Actions
    val Search: ImageVector get() = PhosphorIcons.Regular.MagnifyingGlass
    val Close: ImageVector get() = PhosphorIcons.Regular.X
    val Delete: ImageVector get() = PhosphorIcons.Regular.Trash
    val ClearAll: ImageVector get() = PhosphorIcons.Regular.Broom
    val Refresh: ImageVector get() = PhosphorIcons.Regular.ArrowsClockwise
    val Reset: ImageVector get() = PhosphorIcons.Regular.ArrowCounterClockwise
    val Share: ImageVector get() = PhosphorIcons.Regular.ShareNetwork
    val Copy: ImageVector get() = PhosphorIcons.Regular.Copy
    val More: ImageVector get() = PhosphorIcons.Regular.DotsThreeVertical
    val Next: ImageVector get() = PhosphorIcons.Regular.SkipForward
    val Bookmark: ImageVector get() = PhosphorIcons.Regular.BookmarkSimple
    val BookmarkFilled: ImageVector get() = PhosphorIcons.Fill.FillBookmarkSimple

    // Directional icons flip in right-to-left layouts.
    val Back: ImageVector by lazy { PhosphorIcons.Regular.ArrowLeft.autoMirrored() }
    val ChevronBack: ImageVector by lazy { PhosphorIcons.Regular.CaretLeft.autoMirrored() }
    val ChevronForward: ImageVector by lazy { PhosphorIcons.Regular.CaretRight.autoMirrored() }

    // Content and settings
    val Read: ImageVector get() = PhosphorIcons.Regular.BookOpen
    val Stories: ImageVector get() = PhosphorIcons.Regular.BookOpenText
    val Translate: ImageVector get() = PhosphorIcons.Regular.Translate
    val Palette: ImageVector get() = PhosphorIcons.Regular.Palette
    val TextSize: ImageVector get() = PhosphorIcons.Regular.TextAa
    val Schedule: ImageVector get() = PhosphorIcons.Regular.Clock
    val Notifications: ImageVector get() = PhosphorIcons.Regular.Bell
    val NotificationsActive: ImageVector get() = PhosphorIcons.Regular.BellRinging
    val DarkMode: ImageVector get() = PhosphorIcons.Regular.Moon
    val Sun: ImageVector get() = PhosphorIcons.Regular.Sun
    val Visibility: ImageVector get() = PhosphorIcons.Regular.Eye
    val Person: ImageVector get() = PhosphorIcons.Regular.User
    val Info: ImageVector get() = PhosphorIcons.Regular.Info
    val Question: ImageVector get() = PhosphorIcons.Regular.Question
    val Image: ImageVector get() = PhosphorIcons.Regular.Image
    val Music: ImageVector get() = PhosphorIcons.Regular.MusicNote
    val Sleep: ImageVector get() = PhosphorIcons.Regular.Bed
}

/** A copy of this icon that Compose mirrors in right-to-left layouts. */
private fun ImageVector.autoMirrored(): ImageVector {
    val builder = ImageVector.Builder(
        name = name,
        defaultWidth = defaultWidth,
        defaultHeight = defaultHeight,
        viewportWidth = viewportWidth,
        viewportHeight = viewportHeight,
        tintColor = tintColor,
        tintBlendMode = tintBlendMode,
        autoMirror = true,
    )
    fun copyChildren(group: VectorGroup) {
        group.forEach { node ->
            when (node) {
                is VectorPath -> builder.addPath(
                    pathData = node.pathData,
                    pathFillType = node.pathFillType,
                    name = node.name,
                    fill = node.fill,
                    fillAlpha = node.fillAlpha,
                    stroke = node.stroke,
                    strokeAlpha = node.strokeAlpha,
                    strokeLineWidth = node.strokeLineWidth,
                    strokeLineCap = node.strokeLineCap,
                    strokeLineJoin = node.strokeLineJoin,
                    strokeLineMiter = node.strokeLineMiter,
                    trimPathStart = node.trimPathStart,
                    trimPathEnd = node.trimPathEnd,
                    trimPathOffset = node.trimPathOffset,
                )
                is VectorGroup -> {
                    builder.addGroup(
                        name = node.name,
                        rotate = node.rotation,
                        pivotX = node.pivotX,
                        pivotY = node.pivotY,
                        scaleX = node.scaleX,
                        scaleY = node.scaleY,
                        translationX = node.translationX,
                        translationY = node.translationY,
                        clipPathData = node.clipPathData,
                    )
                    copyChildren(node)
                    builder.clearGroup()
                }
            }
        }
    }
    copyChildren(root)
    return builder.build()
}
