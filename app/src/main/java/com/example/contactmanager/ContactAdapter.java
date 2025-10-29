package com.example.contactmanager;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide; // Import Glide

import java.util.List;
import de.hdodenhof.circleimageview.CircleImageView; // Import CircleImageView

public class ContactAdapter extends RecyclerView.Adapter<ContactAdapter.ContactViewHolder> {

    private Context context;
    private List<Contact> contactList;

    public ContactAdapter(Context context, List<Contact> contactList) {
        this.context = context;
        this.contactList = contactList;
    }

    @NonNull
    @Override
    public ContactViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_contact, parent, false);
        return new ContactViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ContactViewHolder holder, int position) {
        Contact contact = contactList.get(position);
        holder.tvName.setText(contact.getName());
        holder.tvPhone.setText(contact.getPhone());


        if (contact.getEmail() != null && !contact.getEmail().isEmpty()) {
            holder.tvEmail.setText(contact.getEmail());
            holder.tvEmail.setVisibility(View.VISIBLE);
        } else {
            holder.tvEmail.setVisibility(View.GONE);
        }


        String avatarUri = contact.getAvatarUri();
        if (avatarUri != null && !avatarUri.isEmpty()) {
            Glide.with(context)
                    .load(Uri.parse(avatarUri)) // Tải ảnh từ Uri
                    .placeholder(R.mipmap.ic_launcher_round) // Ảnh giữ chỗ
                    .error(R.mipmap.ic_launcher_round) // Ảnh khi lỗi
                    .into(holder.ivAvatar); // Đặt vào ImageView
        } else {

            holder.ivAvatar.setImageResource(R.mipmap.ic_launcher_round);
        }
    }

    @Override
    public int getItemCount() {
        return contactList.size();
    }


    public static class ContactViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvPhone, tvEmail;
        CircleImageView ivAvatar;

        public ContactViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_contact_name);
            tvPhone = itemView.findViewById(R.id.tv_contact_phone);
            tvEmail = itemView.findViewById(R.id.tv_contact_email);
            ivAvatar = itemView.findViewById(R.id.iv_avatar); // Ánh xạ
        }
    }

    public void updateData(List<Contact> newList) {
        this.contactList = newList;
        notifyDataSetChanged();
    }
}