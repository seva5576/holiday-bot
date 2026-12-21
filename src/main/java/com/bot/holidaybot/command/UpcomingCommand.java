package com.bot.holidaybot.command;

import com.bot.holidaybot.bot.TelegramBot;
import com.bot.holidaybot.model.Holiday;
import com.bot.holidaybot.service.HolidayService;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.Message;

import java.util.List;

/**
 * Команда /upcoming — ближайшие праздники (по умолчанию 5).
 */
@Component
public class UpcomingCommand implements Command {
    private final TelegramBot bot;
    private final HolidayService service;

    public UpcomingCommand(TelegramBot bot, HolidayService service) {
        this.bot = bot;
        this.service = service;
    }

    @Override public String getName() { return "/upcoming"; }
    @Override public String getDescription() { return "Ближайшие праздники"; }

    @Override
    public void execute(Message message, String[] args) {
        int limit = 5;
        if (args.length > 0) {
            try {
                limit = Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {
                bot.sendMessage(message.getChatId(),
                        "Некорректное число. Пример: /upcoming 3");
                return;
            }
        }
        if (limit < 1) {                                              // <-- новое
            bot.sendMessage(message.getChatId(),
                    "Число должно быть положительным");
            return;
        }
        List<Holiday> list = service.getUpcoming(limit);
        if (list.isEmpty()) {
            bot.sendMessage(message.getChatId(), "Ближайших праздников не найдено");
            return;
        }
        StringBuilder sb = new StringBuilder("Ближайшие праздники:\n");
        for (Holiday h : list) sb.append("• ").append(h).append("\n");
        bot.sendMessage(message.getChatId(), sb.toString());
    }
}