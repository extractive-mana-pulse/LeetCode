package org.example

fun main() {
    print("Please enter a number: ")

    executeWithRetry(
        retryAttempts = 5,
        onRetry = {
            println("Oops, that wasn't a valid input. Please try again.")
        },
        onAction = {
            val number = readln().toInt()
            println("Here's your squared number: ${number * number}")
        }
    )
}


fun executeWithRetry(retryAttempts: Int, onRetry: () -> Unit, onAction: () -> Unit) {

}