package com.bot.holidaybot.command;

import org.telegram.telegrambots.meta.api.objects.Message;

public interface Command {
    String getName();
    String getDescription();
    void execute(Message message, String[] args);
}