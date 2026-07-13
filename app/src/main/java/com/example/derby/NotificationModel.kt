package com.example.derby

data class NotificationModel(
    val profileImage: Int,
    val badgeImage: Int,
    var title: String,
    var time: String? = null,
    var type: NotificationType,
    var status: ActionStatus = ActionStatus.PENDING,
    val userName: String
)

enum class NotificationType {
    REQUEST,
    INFO
}

enum class ActionStatus {
    PENDING,
    ACCEPTED,
    DECLINED
}