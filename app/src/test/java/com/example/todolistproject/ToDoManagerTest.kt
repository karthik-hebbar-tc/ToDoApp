package com.example.todolistproject
import com.example.todolistproject.ui.theme.ToDoManager
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class ToDoManagerTest {

    private lateinit var manager: ToDoManager

    @Before
    fun setup() {
        // This runs before each test to give a fresh instance
        manager = ToDoManager()
    }

    @Test
    fun `addTask should add valid non-empty task`() {
        val result = manager.addTask("Buy milk")

        assertTrue("Task should be added successfully", result)
        assertEquals(1, manager.tasks.size)
        assertEquals("Buy milk", manager.tasks[0])
    }

    @Test
    fun `addTask should trim spaces`() {
        manager.addTask("   Clean room   ")

        assertEquals("Clean room", manager.tasks.first())
    }

    @Test
    fun `addTask should not add empty or blank task`() {
        val result = manager.addTask("   ")

        assertFalse("Blank task should not be added", result)
        assertTrue("Task list should still be empty", manager.tasks.isEmpty())
    }

    @Test
    fun `removeTask should delete existing task`() {
        manager.addTask("Read book")
        val removed = manager.removeTask("Read book")

        assertTrue("Existing task should be removed", removed)
        assertTrue(manager.tasks.isEmpty())
    }

    @Test
    fun `removeTask should return false if task not found`() {
        manager.addTask("Task A")
        val result = manager.removeTask("Task B")

        assertFalse(result)
        assertEquals(1, manager.tasks.size)
    }

    @Test
    fun `clearAll should remove all tasks`() {
        manager.addTask("A")
        manager.addTask("B")

        manager.clearAll()

        assertTrue(manager.tasks.isEmpty())
    }
}
