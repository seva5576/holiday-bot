package com.bot.holidaybot.command;

import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.Message;

import java.util.List;
import java.util.HashMap;
import java.util.Map;

/**
 * Разбирает текст сообщения и вызывает нужную команду.
 * Автоматически получает все реализации Command через Spring DI.
 */
@Component
public class CommandHandler {
    private final Map<String, Command> commands = new HashMap<>();

    /**
     * Конструктор принимает все бины, реализующие Command,
     * и регистрирует их по имени команды.
     */
    public CommandHandler(List<Command> commandList) {
        for (Command c : commandList) {
            commands.put(c.getName(), c);
        }
    }

    /**
     * Обработка входящего сообщения.
     */
    public void handle(Message message) {
        String text = message.getText().trim();
        String[] parts = text.split("\\s+");
        Command command = commands.get(parts[0]);
        if (command == null) {
            return; // неизвестная команда — игнорируем
        }
        String[] args = new String[parts.length - 1];
        System.arraycopy(parts, 1, args, 0, args.length);
        command.execute(message, args);
    }
}