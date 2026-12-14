import java.util.Scanner

data class MenuItem(
    val title: String,
    val action: () -> Unit
)

object InputHelper {
    private val scanner = Scanner(System.`in`)

    fun readLine(): String {
        return scanner.nextLine()
    }

    fun readNonEmptyLine(prompt: String, emptyErrorMessage: String): String {
        while (true) {
            println(prompt)
            val input = scanner.nextLine().trim()
            if (input.isNotEmpty()) {
                return input
            }
            println(emptyErrorMessage)
        }
    }
}

class Menu(private val header: String) {
    private val items = mutableListOf<MenuItem>()

    fun addItem(title: String, action: () -> Unit) {
        items.add(MenuItem(title, action))
    }

    fun run() {
        while (true) {
            println("\n$header")
            items.forEachIndexed { index, item ->
                println("$index. ${item.title}")
            }

            val rawInput = InputHelper.readLine().trim()
            val selectedIndex = rawInput.toIntOrNull()

            if (selectedIndex == null) {
                println("Следует вводить цифру. Попробуйте снова.")
                continue
            }

            if (selectedIndex !in items.indices) {
                println("Такой цифры нет на экране. Введите корректный символ.")
                continue
            }

            items[selectedIndex].action()
            break
        }
    }
}