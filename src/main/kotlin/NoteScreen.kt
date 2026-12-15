class NoteScreen(private val archive: Archive) {

    fun start() {
        while (true) {
            var shouldReturn = false
            val menu = Menu("Список заметок в архиве «${archive.name}»:")

            menu.addItem("Создать заметку") {
                createNote()
            }

            archive.notes.forEach { note ->
                menu.addItem(note.title) {
                    openNoteScreen(note)
                }
            }

            menu.addItem("Выход") {
                shouldReturn = true
            }

            menu.run()

            if (shouldReturn) {
                break
            }
        }
    }

    private fun createNote() {
        val title = InputHelper.readNonEmptyLine(
            prompt = "Введите название заметки:",
            emptyErrorMessage = "Название заметки не может быть пустым."
        )
        val content = InputHelper.readNonEmptyLine(
            prompt = "Введите текст заметки:",
            emptyErrorMessage = "Текст заметки не может быть пустым."
        )
        archive.notes.add(Note(title, content))
        println("Заметка «$title» добавлена.")
    }

    private fun openNoteScreen(note: Note) {
        while (true) {
            var shouldReturn = false
            val menu = Menu("Заметка «${note.title}»:")

            menu.addItem("Вывести текст заметки") {
                println("\n--- ${note.title} ---")
                println(note.content)
                println("-------------------")
            }

            menu.addItem("Выход") {
                shouldReturn = true
            }

            menu.run()

            if (shouldReturn) {
                break
            }
        }
    }
}