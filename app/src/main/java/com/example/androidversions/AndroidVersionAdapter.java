package com.example.androidversions;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class AndroidVersionAdapter extends RecyclerView.Adapter<AndroidVersionAdapter.VersionViewHolder> {

    private List<AndroidVersion> versionList;

    public AndroidVersionAdapter(List<AndroidVersion> versionList) {
        this.versionList = versionList;
    }

    @NonNull
    @Override
    public VersionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_android_version, parent, false);
        return new VersionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VersionViewHolder holder, int position) {
        AndroidVersion currentItem = versionList.get(position);

        holder.imgLogo.setImageResource(currentItem.getImageResId());
        holder.txtCodeName.setText(currentItem.getCodeName());
        holder.txtVersion.setText("Version: " + currentItem.getVersion());

        // تلوين الأسطر بشكل متبادل (مهمة متقدمة)
        if (position % 2 == 0) {
            holder.cardView.setCardBackgroundColor(Color.parseColor("#E8F5E9")); // لون أخضر فاتح جداً
        } else {
            holder.cardView.setCardBackgroundColor(Color.parseColor("#FFFFFF")); // لون أبيض
        }

        // التعامل مع نقرة العنصر لعرض Toast
        holder.itemView.setOnClickListener(v -> {
            String message = "You selected: " + currentItem.getCodeName() + " (" + currentItem.getVersion() + ")";
            Toast.makeText(v.getContext(), message, Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return versionList.size();
    }

    static class VersionViewHolder extends RecyclerView.ViewHolder {
        CardView cardView;
        ImageView imgLogo;
        TextView txtCodeName, txtVersion;

        public VersionViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView = itemView.findViewById(R.id.cardView);
            imgLogo = itemView.findViewById(R.id.imgLogo);
            txtCodeName = itemView.findViewById(R.id.txtCodeName);
            txtVersion = itemView.findViewById(R.id.txtVersion);
        }
    }
}