package com.example.sicam_appdev;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.sicam_appdev.databinding.ItemStationCardBinding;

import java.util.ArrayList;
import java.util.List;

public class StationAdapter extends RecyclerView.Adapter<StationAdapter.StationViewHolder> {

    public interface OnStationClickListener {
        void onStationClick(Workstation station);
    }

    private static final int COLOR_READY = Color.parseColor("#2E7D32");        // green
    private static final int COLOR_NEEDS_CHECK = Color.parseColor("#FFA000");  // amber
    private static final int COLOR_ISSUE = Color.parseColor("#C62828");        // red
    private static final int COLOR_DEFAULT = Color.parseColor("#616161");      // gray fallback

    private final List<Workstation> items = new ArrayList<>();
    private final OnStationClickListener listener;

    public StationAdapter(OnStationClickListener listener) {
        this.listener = listener;
    }

    public void setItems(List<Workstation> newItems) {
        items.clear();
        if (newItems != null) {
            items.addAll(newItems);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public StationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemStationCardBinding rowBinding = ItemStationCardBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new StationViewHolder(rowBinding);
    }

    @Override
    public void onBindViewHolder(@NonNull StationViewHolder holder, int position) {
        Workstation station = items.get(position);

        holder.binding.tvCardStationName.setText(
                station.getStationCode() + " • " + station.getLabRoom());

        holder.binding.tvCardStatus.setText("Status: " + station.getStatus());
        holder.binding.tvCardStatus.setTextColor(colorForStatus(station.getStatus()));

        holder.binding.tvCardNote.setText(station.getIssueNote());

        holder.itemView.setOnClickListener(v -> listener.onStationClick(station));
    }

    private int colorForStatus(String status) {
        if ("Ready".equalsIgnoreCase(status)) return COLOR_READY;
        if ("Needs Check".equalsIgnoreCase(status)) return COLOR_NEEDS_CHECK;
        if ("Issue Logged".equalsIgnoreCase(status)) return COLOR_ISSUE;
        return COLOR_DEFAULT;
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class StationViewHolder extends RecyclerView.ViewHolder {
        final ItemStationCardBinding binding;

        StationViewHolder(ItemStationCardBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}