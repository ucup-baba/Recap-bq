import 'package:flutter/foundation.dart';
import 'package:home_widget/home_widget.dart';
import 'package:intl/intl.dart';
import '../../core/utils/logger.dart';

/// Service to handle syncing application data to Android/iOS Home Screen Widgets
class HomeWidgetService {
  HomeWidgetService._();
  static final HomeWidgetService instance = HomeWidgetService._();

  static const String androidWidgetName = 'PiketWidgetProvider';

  /// Update data shown on the homescreen widget
  Future<void> updatePiketWidget({
    required String taskName,
    required String status,
    required int streak,
  }) async {
    // Only run on mobile platforms (Android & iOS)
    if (kIsWeb ||
        (defaultTargetPlatform != TargetPlatform.android &&
            defaultTargetPlatform != TargetPlatform.iOS)) {
      return;
    }

    try {
      final now = DateFormat('HH:mm').format(DateTime.now());

      await HomeWidget.saveWidgetData<String>('widget_task_name', taskName);
      await HomeWidget.saveWidgetData<String>('widget_task_status', status);
      await HomeWidget.saveWidgetData<int>('widget_streak', streak);
      await HomeWidget.saveWidgetData<String>('widget_last_updated', now);

      await HomeWidget.updateWidget(
        name: androidWidgetName,
        androidName: androidWidgetName,
      );

      Logger.info(
        'HomeWidget updated: Task=$taskName, Status=$status, Streak=$streak at $now',
        'HomeWidgetService',
      );
    } catch (e, stack) {
      Logger.error('Failed to update HomeWidget', e, stack, 'HomeWidgetService');
    }
  }
}
