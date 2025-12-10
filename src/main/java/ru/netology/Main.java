package ru.netology;

public class Main {
    public static void main(String[] args) {
        Post post = new Post();
        post.name = "Иван";
        post.passport = "4444 @ 444444";
        post.patronymic = "Ивановна";
        post.phone = "+7 (999)-999-99-99";
        post.surname = "Иванов";
        post.subscription = true;

        FormData birthday = new FormData();
        birthday.day = 13;
        birthday.month = 6;
        birthday.year = 1999;

        post.birthday = birthday; // <- Эта строка должна быть здесь, перед закрывающей скобкой main()

    }// <- Вот эта закрывающая скобка означает конец метода main()
}