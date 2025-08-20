package com.example.rentlyappbd;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class AvailableRentalAdapter extends RecyclerView.Adapter<AvailableRentalAdapter.ViewHolder> {

    private final List<RentalItem> rentalItems;
    private final Context context;

    public AvailableRentalAdapter(Context context, List<RentalItem> rentalItems) {
        this.context = context;
        this.rentalItems = rentalItems;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_rental_available, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        RentalItem item = rentalItems.get(position);
        holder.imageView.setImageResource(item.getImageResource());
        holder.titleView.setText(item.getTitle());
        holder.locationView.setText(item.getLocation());
        holder.priceView.setText(item.getPrice());
    }

    @Override
    public int getItemCount() {
        return rentalItems.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        TextView titleView, locationView, priceView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.item_image_available);
            titleView = itemView.findViewById(R.id.item_title_available);
            locationView = itemView.findViewById(R.id.item_location_available);
            priceView = itemView.findViewById(R.id.item_price_available);
        }
    }
}