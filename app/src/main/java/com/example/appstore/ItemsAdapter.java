package com.example.appstore;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ItemsAdapter extends RecyclerView.Adapter<ItemsAdapter.Holder> {

    Context context;
    List<Item> list;

    public ItemsAdapter(Context context, List<Item> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.items, parent, false);
        return new Holder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder h, int pos) {
        Item i = list.get(pos);
        h.num.setText(String.valueOf(i.number));
        h.name.setText(i.name);
        h.type.setText(i.type);
        h.info.setText(i.info);
        h.icon.setImageResource(i.iconResId); // عرض الأيقونة

        h.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, Details.class);
            intent.putExtra("name", i.name);
            intent.putExtra("type", i.type);
            intent.putExtra("info", i.info);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class Holder extends RecyclerView.ViewHolder {
        TextView num, name, type, info;
        ImageView icon;

        Holder(View v) {
            super(v);
            num = v.findViewById(R.id.num);
            icon = v.findViewById(R.id.imgIcon);
            name = v.findViewById(R.id.txtName);
            type = v.findViewById(R.id.txtType);
            info = v.findViewById(R.id.txtInfo);
        }
    }
}