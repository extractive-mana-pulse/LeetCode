package linkedin

/**
 * Small demo app for practising IntelliJ IDEA navigation:
 *
 *  - Code completion   : type `service.` / `Priority.` below and let IDEA suggest members
 *  - Code navigation   : Cmd+B on `TaskService`, `createTask`, `Priority`; Cmd+Alt+B on
 *                        `TaskRepository` to jump to `InMemoryTaskRepository`
 *  - Project-wide search: Cmd+Shift+F for "pending", Alt+F7 (Find Usages) on `Task.done`
 */
fun main() {
    val service = TaskService(InMemoryTaskRepository())

    service.createTask("Update LinkedIn profile", Priority.HIGH)
    service.createTask("Practice IntelliJ shortcuts")
    service.createTask("Read Kotlin docs", Priority.LOW)

    println("Pending before:")
    service.pending().forEach { println("  [${it.priority}] #${it.id} ${it.title}") }

    service.complete(1)

    println("Pending after:")
    service.pending().forEach { println("  [${it.priority}] #${it.id} ${it.title}") }

    println(service.summary())
}
