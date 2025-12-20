package com.intellexa.logic;

public class Brain {

    public String processInput(String input) {
        if (input == null || input.trim().isEmpty()) {
            return "Please say something!";
        }

        String lowerInput = input.trim().toLowerCase();

        if (lowerInput.contains("hello") || lowerInput.contains("hi")) {
            return "Hello there! How can I help you today?";
        } else if (lowerInput.contains("how are you")) {
            return "I am just a computer program, but I am functioning perfectly!";
        } else if (lowerInput.contains("time")) {
            return "The current time is " + java.time.LocalTime.now().toString();
        } else if (lowerInput.contains("date")) {
            return "Today is " + java.time.LocalDate.now().toString();
        } else if (lowerInput.contains("name")) {
            return "My name is Intellexa. Nice to meet you!";
        } else if (lowerInput.contains("bye") || lowerInput.contains("exit")) {
            return "Goodbye! Have a great day.";
        } else if (lowerInput.contains("help")) {
            return "I can tell you the time, date, my name, or just chat. Try saying 'Hello'!";
        } else {
            return "I'm sorry, I don't understand that. Could you please rephrase?";
        }
    }
}
