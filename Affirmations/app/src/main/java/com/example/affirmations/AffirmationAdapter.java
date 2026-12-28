package com.example.affirmations;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class AffirmationAdapter extends
        RecyclerView.Adapter<AffirmationAdapter.AffirmationViewHolder> {

    private final ArrayList<Affirmation> affirmations;

    public AffirmationAdapter(ArrayList<Affirmation> affirmations) {
        this.affirmations = affirmations;
    }

    public static class AffirmationViewHolder
            extends RecyclerView.ViewHolder {

        ImageView itemImage;
        TextView itemTitle;

        public AffirmationViewHolder(@NonNull View itemView) {
            super(itemView);

            itemImage = itemView.findViewById(R.id.item_image);
            itemTitle = itemView.findViewById(R.id.item_title);
        }
    }

    @NonNull
    @Override
    public AffirmationViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_affirmation, parent, false);

        return new AffirmationViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull AffirmationViewHolder holder, int position) {

        Affirmation affirmation = affirmations.get(position);

        holder.itemImage.setImageResource(
                affirmation.getImageResourceId());

        holder.itemTitle.setText(
                affirmation.getStringResourceId());
    }

    @Override
    public int getItemCount() {
        return affirmations.size();
    }
}