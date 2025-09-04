package edu.pmdm.fishingplanetwiki;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import java.lang.reflect.Type;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.text.Normalizer;
import java.util.List;
import java.util.regex.Pattern;

public class FishListActivity extends AppCompatActivity {
    //Aquí vamos a guardar los peces cargados del JSON
    private List<Fish> fishList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_fish_list);
        EditText searchEditText = findViewById(R.id.searchEditText);
        RecyclerView recyclerView = findViewById(R.id.recyclerViewFish);

        //Tenemos que decir que los elementos se mostraran de arriba a abajo
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        //Cargamos los peces del json en la lista
        fishList = loadFishData(this);



        //Ahora declaramos una instancia de FishAdapter que recibe por parametros fishList y this a modo de contexto

        FishAdapter adapter = new FishAdapter(fishList, this);
        recyclerView.setAdapter(adapter);


        //Escuchar texto, cuando el texto cambia se ejecuta esto
        searchEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String query = s.toString().toLowerCase();
                List<Fish> resultados = buscarCombinado(fishList, query);
                adapter.updateFishList(resultados);
            }

            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void afterTextChanged(Editable s) {}
        });

        searchEditText.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public boolean onEditorAction(TextView v, int actionId, android.view.KeyEvent event) {
                if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                    // Ocultar teclado
                    InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                    if (imm != null) {
                        imm.hideSoftInputFromWindow(searchEditText.getWindowToken(), 0);
                    }

                    // (Opcional) Puedes forzar el filtrado también aquí si no quieres depender solo del TextWatcher
                    String query = searchEditText.getText().toString().toLowerCase();
                    List<Fish> resultados = buscarCombinado(fishList, query);
                    adapter.updateFishList(resultados);

                    return true; // Acción manejada
                }
                return false;
            }
        });

    }

    private List<Fish> loadFishData(Context context) {
        try {
            //Aqui abrimos el JSON como si lo sacaramos de una caja
            AssetManager assetManager = context.getAssets();
            InputStream is = assetManager.open("fish_data.json");

            //Creamos ahora un BufferedReader para leer el archivo como texto (UTF-8)
            BufferedReader reader = new BufferedReader(new InputStreamReader(is,"UTF-8"));

            //Usamos un StringBuilder para juntar todo el contenido del archivo
            StringBuilder builder = new StringBuilder();
            String linea;

            //leemos linea por linea hasta que no queden mas lineas
            while((linea = reader.readLine()) != null){
                builder.append(linea);
            }

            //Ahora convertimos lo leido a String
            String json = builder.toString();

            //Cerramos el lector para liberar memoria
            reader.close();

            //Ahora usaremos Gson que es capaz de leer texto en formato JSON y lo puede convertir en java
            Gson gson = new Gson();
            // Le decimos a Gson: quiero que conviertas el JSON en una lista de objetos Fish
            Type listType = new TypeToken<List<Fish>>() {}.getType();

            //Ahora le pedimos que lo que lea en json lo convierta en una lista de objetos Fish.
            return gson.fromJson(json, listType);

        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    private List<Fish> buscarCombinado(List<Fish> lista, String query) {
        List<Fish> resultados = new java.util.ArrayList<>();

        // Quitamos acentos y pasamos a minúsculas el texto de búsqueda
        String querySinAcentos = quitarAcentos(query);

        for (Fish fish : lista) {
            // También quitamos acentos del nombre del pez
            String nombreSinAcentos = quitarAcentos(fish.getName());

            // Comparamos ambos textos sin acentos
            if (nombreSinAcentos.contains(querySinAcentos)) {
                resultados.add(fish);
            }
        }

        return resultados;
    }

    // Esta función quita acentos y convierte a texto plano
    private String quitarAcentos(String texto) {
        String normalizado = Normalizer.normalize(texto, Normalizer.Form.NFD);
        Pattern patron = Pattern.compile("\\p{InCombiningDiacriticalMarks}+");
        return patron.matcher(normalizado).replaceAll("").toLowerCase();
    }
    }


