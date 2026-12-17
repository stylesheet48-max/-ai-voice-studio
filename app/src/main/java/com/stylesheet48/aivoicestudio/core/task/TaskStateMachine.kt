package com.stylesheet48.aivoicestudio.core.task

/**
 * Validates queue state transitions independently of Android services and persistence.
 */
object TaskStateMachine {
    private val allowedTransitions = mapOf(
        TaskStatus.CREATED to setOf(TaskStatus.QUEUED, TaskStatus.CANCELLED),
        TaskStatus.QUEUED to setOf(TaskStatus.RUNNING, TaskStatus.CANCELLED),
        TaskStatus.RUNNING to setOf(
            TaskStatus.PAUSED,
            TaskStatus.COMPLETED,
            TaskStatus.FAILED,
            TaskStatus.CANCELLED
        ),
        TaskStatus.PAUSED to setOf(TaskStatus.RUNNING, TaskStatus.CANCELLED),
        TaskStatus.FAILED to setOf(TaskStatus.QUEUED, TaskStatus.CANCELLED),
        TaskStatus.COMPLETED to emptySet(),
        TaskStatus.CANCELLED to emptySet()
    )

    fun canTransition(from: TaskStatus, to: TaskStatus): Boolean =
        to in allowedTransitions.getValue(from)

    fun transition(task: AiTask, to: TaskStatus, nowEpochMillis: Long): AiTask {
        require(canTransition(task.status, to)) {
            "Invalid task transition: ${task.status} -> $to"
        }

        return task.copy(
            status = to,
            updatedAtEpochMillis = nowEpochMillis,
            completedAtEpochMillis = if (
                to == TaskStatus.COMPLETED ||
                to == TaskStatus.FAILED ||
                to == TaskStatus.CANCELLED
            ) nowEpochMillis else null,
            progressPercent = if (to == TaskStatus.COMPLETED) 100 else task.progressPercent
        )
    }
}
