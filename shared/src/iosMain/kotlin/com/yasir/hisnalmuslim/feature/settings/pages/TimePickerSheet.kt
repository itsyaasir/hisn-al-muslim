package com.yasir.hisnalmuslim.feature.settings.pages

import com.yasir.hisnalmuslim.core.platform.topViewController
import kotlinx.cinterop.ExperimentalForeignApi
import platform.Foundation.NSCalendar
import platform.Foundation.NSCalendarUnitHour
import platform.Foundation.NSCalendarUnitMinute
import platform.Foundation.NSDate
import platform.UIKit.NSLayoutConstraint
import platform.UIKit.UIAction
import platform.UIKit.UIBarButtonItem
import platform.UIKit.UIBarButtonSystemItem
import platform.UIKit.UIColor
import platform.UIKit.UIDatePicker
import platform.UIKit.UIDatePickerMode
import platform.UIKit.UIDatePickerStyle
import platform.UIKit.UINavigationController
import platform.UIKit.UISheetPresentationControllerDetent
import platform.UIKit.UIViewController
import platform.UIKit.navigationItem
import platform.UIKit.sheetPresentationController
import platform.UIKit.systemBackgroundColor

private const val SHEET_HEIGHT = 300.0

/** The system time wheels in a short bottom sheet; [onSelected] runs only on Done. */
@OptIn(ExperimentalForeignApi::class)
internal fun presentTimePicker(currentMinutes: Int, onSelected: (Int) -> Unit) {
    val presenter = topViewController() ?: return
    val calendar = NSCalendar.currentCalendar
    val picker = UIDatePicker().apply {
        datePickerMode = UIDatePickerMode.UIDatePickerModeTime
        preferredDatePickerStyle = UIDatePickerStyle.UIDatePickerStyleWheels
        calendar.dateBySettingHour(
            h = (currentMinutes / 60).toLong(),
            minute = (currentMinutes % 60).toLong(),
            second = 0,
            ofDate = NSDate(),
            options = 0u,
        )?.let { date = it }
        translatesAutoresizingMaskIntoConstraints = false
    }

    val content = UIViewController()
    content.view.backgroundColor = UIColor.systemBackgroundColor
    content.view.addSubview(picker)
    val safeArea = content.view.safeAreaLayoutGuide
    NSLayoutConstraint.activateConstraints(
        listOf(
            picker.centerXAnchor.constraintEqualToAnchor(safeArea.centerXAnchor),
            picker.centerYAnchor.constraintEqualToAnchor(safeArea.centerYAnchor),
        ),
    )
    content.navigationItem.leftBarButtonItem = UIBarButtonItem(
        barButtonSystemItem = UIBarButtonSystemItem.UIBarButtonSystemItemCancel,
        primaryAction = UIAction.actionWithHandler { content.dismissViewControllerAnimated(true, null) },
    )
    content.navigationItem.rightBarButtonItem = UIBarButtonItem(
        barButtonSystemItem = UIBarButtonSystemItem.UIBarButtonSystemItemDone,
        primaryAction = UIAction.actionWithHandler {
            val time = calendar.components(NSCalendarUnitHour or NSCalendarUnitMinute, fromDate = picker.date)
            onSelected((time.hour * 60 + time.minute).toInt())
            content.dismissViewControllerAnimated(true, null)
        },
    )

    val sheet = UINavigationController(rootViewController = content)
    sheet.sheetPresentationController?.detents = listOf(
        UISheetPresentationControllerDetent.customDetentWithIdentifier(null) { SHEET_HEIGHT },
    )
    presenter.presentViewController(sheet, animated = true, completion = null)
}
