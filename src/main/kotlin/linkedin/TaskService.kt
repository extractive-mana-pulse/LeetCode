package linkedin

class TaskService(private val repository: TaskRepository) {

    fun createTask(title: String, priority: Priority = Priority.MEDIUM): Task =
        repository.add(title.trim(), priority)

    fun complete(id: Int): Task {
        val task = repository.findById(id) ?: error("Task $id not found")
        val completed = task.copy(done = true)
        repository.update(completed)
        return completed
    }

    fun pending(): List<Task> =
        repository.findAll()
            .filterNot { it.done }
            .sortedByDescending { it.priority }

    fun summary(): String {
        val all = repository.findAll()
        val done = all.count { it.done }
        return "$done/${all.size} tasks completed"
    }
}
