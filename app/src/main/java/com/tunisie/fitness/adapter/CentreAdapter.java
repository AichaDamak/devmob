package com.tunisie.fitness.adapter;

import android.view.*;
import android.widget.*;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.tunisie.fitness.R;
import com.tunisie.fitness.model.Centre;
import java.util.List;

public class CentreAdapter extends RecyclerView.Adapter<CentreAdapter.ViewHolder> {

    private List<Centre> centres;
    private OnItemClickListener listener;

    // Interface pour gérer le clic sur une carte
    public interface OnItemClickListener {
        void onItemClick(Centre centre);
    }

    public CentreAdapter(List<Centre> centres, OnItemClickListener listener) {
        this.centres = centres;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_centre, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Centre c = centres.get(position);
        holder.tvNom.setText(c.nom);
        holder.tvVille.setText(c.ville);
        holder.tvType.setText(c.type);
        // Charger l'image avec Glide
        Glide.with(holder.itemView.getContext())
                .load(c.imageUrl)
                .placeholder(R.drawable.ic_placeholder)
                .centerCrop()
                .into(holder.imgCentre);

        holder.itemView.setOnClickListener(v -> listener.onItemClick(c));
    }

    @Override
    public int getItemCount() { return centres.size(); }

    // Mettre à jour la liste
    public void setCentres(List<Centre> nouvelleListe) {
        this.centres = nouvelleListe;
        notifyDataSetChanged();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgCentre;
        TextView tvNom, tvVille, tvType;
        ViewHolder(View v) {
            super(v);
            imgCentre = v.findViewById(R.id.imgCentre);
            tvNom = v.findViewById(R.id.tvNom);
            tvVille = v.findViewById(R.id.tvVille);
            tvType = v.findViewById(R.id.tvType);
        }
    }
}


