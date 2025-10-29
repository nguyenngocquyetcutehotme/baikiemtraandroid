package com.example.contactmanager;

import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText; // Đảm bảo import đúng

import de.hdodenhof.circleimageview.CircleImageView;

public class AddContactActivity extends AppCompatActivity {

    // (Sử dụng TextInputEditText nếu bạn dùng TextInputLayout)
    TextInputEditText etName, etPhone, etEmail;
    Button btnSave, btnSelectImage;
    CircleImageView ivAddAvatar;

    ContactRepository repository;

    private Uri selectedAvatarUri = null; // Biến để lưu Uri ảnh đã chọn

    // Launcher để mở thư viện ảnh
    ActivityResultLauncher<String> mGetContent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_contact);

        // Ánh xạ các view cũ
        etName = findViewById(R.id.et_name);
        etPhone = findViewById(R.id.et_phone);
        etEmail = findViewById(R.id.et_email);
        btnSave = findViewById(R.id.btn_save);

        // Ánh xạ các view MỚI
        ivAddAvatar = findViewById(R.id.iv_add_avatar);
        btnSelectImage = findViewById(R.id.btn_select_image);

        repository = new ContactRepository();

        // 1. Đăng ký launcher để nhận kết quả (ảnh)
        mGetContent = registerForActivityResult(new ActivityResultContracts.GetContent(),
                new ActivityResultCallback<Uri>() {
                    @Override
                    public void onActivityResult(Uri uri) {
                        // Callback này được gọi khi người dùng chọn 1 ảnh
                        if (uri != null) {
                            selectedAvatarUri = uri;
                            ivAddAvatar.setImageURI(uri); // Hiển thị ảnh đã chọn
                        }
                    }
                });

        // 2. Gán sự kiện cho nút "Chọn ảnh"
        btnSelectImage.setOnClickListener(v -> {
            // Mở thư viện để chọn ảnh
            // Chúng ta không cần xin quyền (permission) khi dùng GetContent
            mGetContent.launch("image/*");
        });

        // 3. Gán sự kiện cho nút "Lưu" (như cũ)
        btnSave.setOnClickListener(v -> {
            saveContact();
        });
    }

    private void saveContact() {
        String name = etName.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String email = etEmail.getText().toString().trim();

        if (name.isEmpty() || phone.isEmpty()) {
            Toast.makeText(this, "Tên và SĐT không được để trống", Toast.LENGTH_SHORT).show();
            return;
        }

        // Lấy Uri ảnh đã chọn (dưới dạng String)
        String avatarUriString = (selectedAvatarUri != null) ? selectedAvatarUri.toString() : null;

        // Tạo đối tượng Contact mới VỚI avatarUri
        Contact newContact = new Contact(name, phone, email, avatarUriString);

        // Dùng repository để thêm và lưu
        repository.addContact(this, newContact);

        Toast.makeText(this, "Đã lưu liên hệ", Toast.LENGTH_SHORT).show();
        finish();
    }
}