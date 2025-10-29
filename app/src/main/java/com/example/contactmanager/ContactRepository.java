package com.example.contactmanager; // Nhớ đổi tên package

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class ContactRepository {
    private static final String PREFS_NAME = "ContactPrefs";
    private static final String CONTACTS_KEY = "Contacts";
    private Gson gson = new Gson();

    // Hàm lấy SharedPreferences
    private SharedPreferences getPrefs(Context context) {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    // Hàm LƯU danh sách
    public void saveContacts(Context context, List<Contact> contacts) {
        SharedPreferences.Editor editor = getPrefs(context).edit();
        // Chuyển List<Contact> thành chuỗi JSON
        String jsonContacts = gson.toJson(contacts);
        editor.putString(CONTACTS_KEY, jsonContacts);
        editor.apply();
    }

    // Hàm TẢI danh sách
    public List<Contact> loadContacts(Context context) {
        String jsonContacts = getPrefs(context).getString(CONTACTS_KEY, null);

        if (jsonContacts == null) {
            return new ArrayList<>(); // Trả về danh sách rỗng nếu chưa có gì
        }

        // Chuyển chuỗi JSON về lại List<Contact>
        Type type = new TypeToken<ArrayList<Contact>>() {}.getType();
        return gson.fromJson(jsonContacts, type);
    }

    // Hàm THÊM 1 liên hệ (theo yêu cầu đề bài)
    public void addContact(Context context, Contact contact) {
        List<Contact> contacts = loadContacts(context); // Lấy danh sách cũ
        contacts.add(contact); // Thêm liên hệ mới vào
        saveContacts(context, contacts); // Lưu danh sách mới đè lên
    }
}