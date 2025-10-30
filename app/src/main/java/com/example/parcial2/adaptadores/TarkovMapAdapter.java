package com.example.parcial2.adaptadores;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.parcial2.DetailActivity;
import com.example.parcial2.R;
import com.example.parcial2.clases.TarkovMap;
import com.squareup.picasso.Picasso;

import java.util.List;

import de.hdodenhof.circleimageview.CircleImageView;

public class TarkovMapAdapter extends RecyclerView.Adapter<TarkovMapAdapter.MapViewHolder> {
    
    private Context context;
    private List<TarkovMap> mapList;
    
    public TarkovMapAdapter(Context context, List<TarkovMap> mapList) {
        this.context = context;
        this.mapList = mapList;
    }
    
    @NonNull
    @Override
    public MapViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_tarkov_map, parent, false);
        return new MapViewHolder(view);
    }
    
    @Override
    public void onBindViewHolder(@NonNull MapViewHolder holder, int position) {
        TarkovMap map = mapList.get(position);
        
        holder.tvMapName.setText(map.getName());
        holder.tvEnvironment.setText(map.getEnvironment());
        
        Picasso.get()
                .load(map.getImageUrl())
                .placeholder(R.drawable.ic_launcher_background)
                .error(R.drawable.ic_launcher_background)
                .into(holder.imgMap);
        
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, DetailActivity.class);
                intent.putExtra("map", map);
                context.startActivity(intent);
            }
        });
    }
    
    @Override
    public int getItemCount() {
        return mapList.size();
    }
    
    public static class MapViewHolder extends RecyclerView.ViewHolder {
        
        CircleImageView imgMap;
        TextView tvMapName;
        TextView tvEnvironment;
        
        public MapViewHolder(@NonNull View itemView) {
            super(itemView);
            
            imgMap = itemView.findViewById(R.id.imgMap);
            tvMapName = itemView.findViewById(R.id.tvMapName);
            tvEnvironment = itemView.findViewById(R.id.tvEnvironment);
        }
    }
}
