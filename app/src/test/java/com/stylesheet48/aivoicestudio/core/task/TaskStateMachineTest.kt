package com.stylesheet48.aivoicestudio.core.task

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class TaskStateMachineTest {
    @Test
    fun queuedTaskCanStart() {
        assertTrue(TaskStateMachine.canTransition(TaskStatus.QUEUED, TaskStatus.RUNNING))
    }

    @Test
    fun completedTaskCannotRestart() {
        assertFalse(TaskStateMachine.canTransition(TaskStatus.COMPLETED, TaskStatus.RUNNING))
    }

    @Test
    fun failedTaskCanBeQueuedForManualRetry() {
        assertTrue(TaskStateMachine.canTransition(TaskStatus.FAILED, TaskStatus.QUEUED))
    }

    @Test
    fun cancelledTaskIsTerminal() {
        assertFalse(TaskStateMachine.canTransition(TaskStatus.CANCELLED, TaskStatus.QUEUED))
    }

    @Test
    fun completionSetsProgressToOneHundred() {
        val task = AiTask(
            id = "test-task",
            type = AiTaskType.VOICE_GENERATION,
            status = TaskStatus.RUNNING,
            createdAtEpochMillis = 1L,
            progressPercent = 65
        )

        val completed = TaskStateMachine.transition(task, TaskStatus.COMPLETED, 2L)

        assertTrue(completed.progressPercent == 100)
        assertTrue(completed.completedAtEpochMillis == 2L)
    }
}
