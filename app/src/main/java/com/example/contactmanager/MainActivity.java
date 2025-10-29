package com.example.contactmanager; // Nhớ đổi tên package

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    ContactAdapter contactAdapter;
    List<Contact> allContactsList; // Danh sách GỐC (chứa tất cả)
    ContactRepository repository;
    EditText etSearch;
    FloatingActionButton fabAdd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Kết nối file Java với layout activity_main.xml
        setContentView(R.layout.activity_main);

        // Ánh xạ view
        recyclerView = findViewById(R.id.recycler_view_contacts);
        etSearch = findViewById(R.id.et_search);
        fabAdd = findViewById(R.id.fab_add_contact);

        repository = new ContactRepository();
        allContactsList = new ArrayList<>();

        // 1. Cài đặt RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        // Khởi tạo Adapter với 1 danh sách rỗng ban đầu
        contactAdapter = new ContactAdapter(this, new ArrayList<>());
        recyclerView.setAdapter(contactAdapter);

        // 2. Sự kiện cho nút + (FAB)
        fabAdd.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddContactActivity.class);
            startActivity(intent);
        });

        // 3. Sự kiện cho ô Tìm kiếm (realtime)
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // Không cần làm gì
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // Khi text thay đổi, gọi hàm lọc
                filterContacts(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {
                // Không cần làm gì
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Hàm onResume được gọi mỗi khi quay lại màn hình này
        // (ví dụ: sau khi thêm mới ở AddContactActivity)
        loadContactsAndRefreshList();
    }

    // Hàm tải dữ liệu từ SharedPreferences và làm mới RecyclerView
    private void loadContactsAndRefreshList() {
        // Tải danh sách GỐC từ repository
        allContactsList = repository.loadContacts(this);
        // Lọc và hiển thị
        filterContacts(etSearch.getText().toString());
    }

    // Hàm lọc danh sách dựa trên query
    private void filterContacts(String query) {
        List<Contact> filteredList = new ArrayList<>();
        String lowerCaseQuery = query.toLowerCase();

        // Duyệt qua danh sách GỐC
        for (Contact contact : allContactsList) {
            // Nếu tên của contact chứa chuỗi tìm kiếm (không phân biệt hoa thường)
            if (contact.getName().toLowerCase().contains(lowerCaseQuery)) {
                filteredList.add(contact); // Thêm vào danh sách đã lọc
            }
        }

        // Cập nhật Adapter với danh sách ĐÃ LỌC
        contactAdapter.updateData(filteredList);
    }
}