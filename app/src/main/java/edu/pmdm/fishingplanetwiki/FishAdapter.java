package edu.pmdm.fishingplanetwiki;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.Gson;

import java.util.List;

public class FishAdapter extends RecyclerView.Adapter<FishAdapter.FishViewHolder>{

    //Esta es la lista de peces que queremos mostrar
    private List<Fish> fishList;

    //Contexto para inflar vistas y acceder a imágenes
    private Context context;

    //Constructor del  adaptador: recibe la lista y el contexto

    public FishAdapter(List<Fish> fishList, Context context) {
        this.fishList = fishList;
        this.context = context;
    }

    // Este metodo se llama cuando se necesita una NUEVA tarjeta
    @NonNull
    @Override
    public FishAdapter.FishViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        //Aqui inflamos el layout item_fish.xml para usarlo como vista
        View view = LayoutInflater.from(context).inflate(R.layout.item_fish,parent,false);
        return new FishViewHolder(view);
    }

    //Este metodo pone los datos del pez en la targeta correspondiente
    @Override
    public void onBindViewHolder(@NonNull FishAdapter.FishViewHolder holder, int position) {
        //Obtenenemos el pez de esa posicion
        Fish fish = fishList.get(position);

        //Mostramos el nombre del pez
        holder.nameTextView.setText(fish.getName());

        // Buscamos la imagen del pez por nombre (debe estar en drawable)
        int imageId = context.getResources().getIdentifier(
                fish.getImage(), "drawable", context.getPackageName());

        if (imageId != 0) {
            holder.imageView.setImageResource(imageId); // Si existe, la usamos
        } else {
            holder.imageView.setImageResource(R.drawable.ic_launcher_background); // Imagen por defecto
        }

        holder.itemView.setOnClickListener(v->{
            // 1. Creamos un Intent para cambiar de pantalla
            Intent intent = new Intent(context, FishDetailActivity.class);

            // 2. Convertimos el pez a JSON para enviarlo como texto
            Gson gson = new Gson();
            String json = gson.toJson(fishList.get(position));

            // 3. Añadimos el JSON como "extra" con la clave "fish"
            intent.putExtra("fish", json);

            // 4. Iniciamos la nueva pantalla
            context.startActivity(intent);
        });
    }

    //Esto es lo primero que mira android en esta clase para saber cuantos peces hay en la lista
    @Override
    public int getItemCount() {
        return fishList.size();
    }

    // Esta clase representa la "tarjeta" (vista) de un pez
    public class FishViewHolder  extends RecyclerView.ViewHolder{
        ImageView imageView;
        TextView nameTextView;

        public FishViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.fishImage); // Imagen del pez
            nameTextView = itemView.findViewById(R.id.fishName); // Nombre del pez
        }
    }
    public void updateFishList(List<Fish> nuevaLista) {
        this.fishList = nuevaLista;
        notifyDataSetChanged();
    }

}
