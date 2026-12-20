package com.bot.holidaybot.command;

import com.bot.holidaybot.bot.TelegramBot;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.Message;

@Component
public class HelpCommand implements Command {
    private final TelegramBot bot;

    public HelpCommand(TelegramBot bot) {
        this.bot = bot;
    }

    @Override public String getName() { return "/help"; }
    @Override public String getDescription() { return "Справка"; }

    @Override
    public void execute(Message message, String[] args) {
        String help = "Доступные команды:\n" +
                "/start — Запуск бота\n" +
                "/help — Эта справка\n" +
                "/today — Праздники сегодня\n" +
                "/upcoming [число] — Ближайшие N праздников (по умолчанию 5)\n" +
                "/holidays — Все праздники\n" +
                "/search <название> — Поиск праздника\n" +
                "/add <дата> <название> — Добавить праздник\n" +
                "/delete <номер> — Удалить праздник";
        bot.sendMessage(message.getChatId(), help);
    }
}