package linkedin

interface TaskRepository {
    fun add(title: String, priority: Priority): Task
    fun findById(id: Int): Task?
    fun findAll(): List<Task>
    fun update(task: Task)
}

class InMemoryTaskRepository : TaskRepository {
    private val tasks = linkedMapOf<Int, Task>()
    private var nextId = 1

    override fun add(title: String, priority: Priority): Task {
        val task = Task(id = nextId++, title = title, priority = priority)
        tasks[task.id] = task
        return task
    }

    override fun findById(id: Int): Task? = tasks[id]

    override fun findAll(): List<Task> = tasks.values.toList()

    override fun update(task: Task) {
        tasks[task.id] = task
    }
}
