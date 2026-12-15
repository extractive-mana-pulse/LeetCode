package linkedin

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertTrue

class TaskServiceTest {
    private val service = TaskService(InMemoryTaskRepository())

    @Test
    fun `pending tasks are sorted by priority`() {
        service.createTask("low", Priority.LOW)
        service.createTask("high", Priority.HIGH)
        service.createTask("medium")

        assertEquals(listOf("high", "medium", "low"), service.pending().map { it.title })
    }

    @Test
    fun `completing a task removes it from pending`() {
        val task = service.createTask("write code")

        assertTrue(service.complete(task.id).done)
        assertTrue(service.pending().isEmpty())
        assertEquals("1/1 tasks completed", service.summary())
    }

    @Test
    fun `completing unknown task fails`() {
        assertFailsWith<IllegalStateException> { service.complete(42) }
    }
}
