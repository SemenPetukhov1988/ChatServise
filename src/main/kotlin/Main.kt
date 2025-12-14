package ru.netology

class Message(
    val id: Int,
    val text: String,
    val isRead: Boolean
) {
    override fun toString(): String {
        return "$text"
    }

}


class Chat(
    val id: Int,
    val message: MutableList<Message> = mutableListOf()
) {
    override fun toString(): String {
        return " Номер : $id "
    }
}

class ChatServise {
    val chats: MutableMap<Int, Chat> = mutableMapOf()
// Удаление сообщения в чата

    fun DeleteAllMesssagwForChat (id : Int) {
        val chat = chats[id] ?: throw IllegalArgumentException("Чат с таким номером не существует")
        chat.message.clear()


    }
    // удаление чата
    fun DeleteChat(id: Int) {
       if (!chats.containsKey(id)) {
           throw IllegalArgumentException ("Чата с там номером не существует ")

       }
        chats.remove(id)
    }

    //  создание чата
    fun CreateChat(id: Int): Chat {
        // создать чат c уникальным ID
        val chat = Chat(id)
        // поместить чат в спикок
        chats[id] = chat
        return chat

    }

    // выводим чаты на экран
    fun GetChat() {
        // преобразуем карту в вписок
        val chats = chats.values.toList()
        println("Список чатов : ")
        chats.forEach { chat -> println(chat) }

    }

    fun CreateMessageForChat(idChat: Int, text: String, isRead: Boolean): Message {
        // ищем нужный чат и клалем его в переменную
        val chat = chats[idChat] ?: throw IllegalArgumentException("Чата с таки номером не существует ")
        // создаем сообщение
        val massege = Message(idChat +1, text, isRead = isRead)
        chat.message.add(massege)
        return massege


    }
    // вывод сообщений для конкретного чата

    fun GetAllMessageForChat(id: Int) {
        val chat = chats[id] ?: throw IllegalArgumentException("Чат с таким нномером не найден ")
        // кладем в переменную нужные сообщения
        val message = chat.message.toList()
        message.forEach { message -> println(message) }

    }

    // получаем список чатов где есть непрочитанные сообщения
    fun GetChatsIsNotRead() {
        val chatsWithUnreadMessages = mutableListOf<Chat>()
        for ((ad, chat) in chats) {
            if (chat.message.any { !it.isRead }) {
                chatsWithUnreadMessages.add(chat)
            }
        }
        if (chatsWithUnreadMessages.isEmpty()) {
            println("Чата с непротичианными сообщениями не найдено ")

        } else {
            chatsWithUnreadMessages.forEach { chat ->
                println(chat)
            }
        }
    }
}


fun main() {
    val servise = ChatServise()
    // создали 2 чата
    servise.CreateChat(1)
    servise.CreateChat(2)
    servise.CreateMessageForChat(1, "Мое первое сообщение", false)
    servise.CreateMessageForChat(1, "Второе сообщение", true)
    servise.GetChatsIsNotRead()
    servise.GetAllMessageForChat(1)


}