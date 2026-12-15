class ArchiveScreen {
    private val archives = mutableListOf<Archive>()

    fun start() {
        while (true) {
            var shouldExit = false
            val menu = Menu("Список архивов:")

            menu.addItem("Создать архив") {
                createArchive()
            }

            archives.forEach { archive ->
                menu.addItem(archive.name) {
                    NoteScreen(archive).start()
                }
            }

            menu.addItem("Выход") {
                shouldExit = true
            }

            menu.run()

            if (shouldExit) {
                println("Работа программы завершена.")
                break
            }
        }
    }

    private fun createArchive() {
        val name = InputHelper.readNonEmptyLine(
            prompt = "Введите название нового архива:",
            emptyErrorMessage = "Название архива не может быть пустым."
        )
        archives.add(Archive(name))
        println("Архив «$name» создан.")
    }
}