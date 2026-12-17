package com.stylesheet48.aivoicestudio.core.task

/**
 * Domain-level task models. Persistence and execution engines will be added in later increments.
 */
enum class TaskStatus {
    CREATED,
    QUEUED,
    RUNNING,
    PAUSED,
    COMPLETED,
    FAILED,
    CANCELLED
}

enum class TaskPriority {
    HIGH,
    NORMAL,
    LOW
}

/**
 * The selected retry policy is intentionally not defaulted until the product decision is confirmed.
 */
enum class TaskRetryPolicy {
    MANUAL,
    AUTO_THREE_TIMES,
    ADAPTIVE
}

enum class AiTaskType {
    VOICE_GENERATION,
    CUSTOM_VOICE_TRAINING,
    AUDIO_PROCESSING,
    PROJECT_RENDER
}

data class AiTask(
    val id: String,
    val type: AiTaskType,
    val status: TaskStatus = TaskStatus.CREATED,
    val priority: TaskPriority = TaskPriority.NORMAL,
    val attemptCount: Int = 0,
    val createdAtEpochMillis: Long,
    val updatedAtEpochMillis: Long = createdAtEpochMillis,
    val completedAtEpochMillis: Long? = null,
    val progressPercent: Int = 0,
    val safeErrorCode: String? = null
) {
    init {
        require(id.isNotBlank()) { "Task id must not be blank." }
        require(attemptCount >= 0) { "Attempt count cannot be negative." }
        require(progressPercent in 0..100) { "Progress must be between 0 and 100." }
    }
}

object TaskHistoryPolicy {
    const val RETENTION_DAYS: Int = 7
}
