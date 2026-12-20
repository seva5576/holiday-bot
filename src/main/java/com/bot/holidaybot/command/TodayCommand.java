package com.bot.holidaybot.command;

import com.bot.holidaybot.bot.TelegramBot;
import com.bot.holidaybot.model.Holiday;
import com.bot.holidaybot.service.HolidayService;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.Message;

import java.util.List;

/**
 * Команда /today — праздники в текущий день.
 */
@Component
public class TodayCommand implements Command {
    private final TelegramBot bot;
    private final HolidayService service;

    public TodayCommand(TelegramBot bot, HolidayService service) {
        this.bot = bot;
        this.service = service;
    }

    @Override public String getName() { return "/today"; }
    @Override public String getDescription() { return "Праздники сегодня"; }

    @Override
    public void execute(Message message, String[] args) {
        List<Holiday> list = service.getToday();
        String text = list.isEmpty()
                ? "Сегодня праздников нет 😔"
                : "Праздники сегодня:\n" + format(list);
        bot.sendMessage(message.getChatId(), text);
    }

    private String format(List<Holiday> list) {
        StringBuilder sb = new StringBuilder();
        for (Holiday h : list) sb.append("• ").append(h).append("\n");
        return sb.toString();
    }
}