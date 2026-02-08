package com.example.appstore;


public class Item {
    int number;
    String name, type, info;
    int iconResId; // جديد: رقم المورد للأيقونة

    public Item(int number, String name, String type, String info, int iconResId) {
        this.number = number;
        this.name = name;
        this.type = type;
        this.info = info;
        this.iconResId = iconResId;
    }
}