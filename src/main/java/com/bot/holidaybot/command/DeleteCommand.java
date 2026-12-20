package com.bot.holidaybot.command;

import com.bot.holidaybot.bot.TelegramBot;
import com.bot.holidaybot.service.HolidayService;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.Message;

/**
 * Команда /delete — удалить праздник по номеру из /holidays.
 */
@Component
public class DeleteCommand implements Command {
    private final TelegramBot bot;
    private final HolidayService service;

    public DeleteCommand(TelegramBot bot, HolidayService service) {
        this.bot = bot;
        this.service = service;
    }

    @Override public String getName() { return "/delete"; }
    @Override public String getDescription() { return "Удалить праздник"; }

    @Override
    public void execute(Message message, String[] args) {
        if (args.length == 0) {
            bot.sendMessage(message.getChatId(), "Формат: /delete 3");
            return;
        }
        int index;
        try {
            index = Integer.parseInt(args[0]);
        } catch (NumberFormatException e) {
            bot.sendMessage(message.getChatId(), "Номер должен быть числом");
            return;
        }
        boolean ok = service.delete(index-1);
        bot.sendMessage(message.getChatId(),
                ok ? "Праздник №" + index + " удалён" : "Праздника с таким номером нет");
    }
}