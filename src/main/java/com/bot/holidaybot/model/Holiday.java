package com.bot.holidaybot.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Holiday {
    private final LocalDate date;
    private final String name;

    public Holiday(LocalDate date, String name) {
        this.date = date;
        this.name = name;
    }

    public LocalDate getDate() { return date; }
    public String getName() { return name; }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        return date.format(fmt) + " — " + name;
    }
}