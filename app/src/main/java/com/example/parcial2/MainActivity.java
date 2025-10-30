package com.example.parcial2;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.parcial2.adaptadores.TarkovMapAdapter;
import com.example.parcial2.clases.TarkovMap;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private TarkovMapAdapter adapter;
    private List<TarkovMap> mapList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        
        mapList = createMapList();
        
        adapter = new TarkovMapAdapter(this, mapList);
        recyclerView.setAdapter(adapter);
    }
    
    private List<TarkovMap> createMapList() {
        List<TarkovMap> maps = new ArrayList<>();
        
        maps.add(new TarkovMap(
            "Factory",
            "Industrial",
            "https://static.wikia.nocookie.net/escapefromtarkov_gamepedia/images/1/1a/Factory-Day_Banner.png/revision/latest/scale-to-width-down/300?cb=20250317202758",
            "Factory es el mapa más pequeño y más intenso de Tarkov. Un complejo industrial cerrado con combates rápidos y brutales.",
            "Gate 0, Gate 3, Cellar, Office Window",
            "Oficinas de segundo piso, Forklift area",
            "Alto",
            "Lleva armadura pesada. Cuidado con los jugadores equipados. Evita quedarte en espacios abiertos."
        ));
        
        maps.add(new TarkovMap(
            "Customs",
            "Urbano/Industrial",
            "https://static.wikia.nocookie.net/escapefromtarkov_gamepedia/images/9/9f/Customs_Banner.png/revision/latest/scale-to-width-down/300?cb=20250317202750",
            "Customs es un área aduanera con zonas urbanas e industriales. Uno de los mapas más populares para principiantes.",
            "Crossroads, ZB-1011, ZB-1012, RUAF Roadblock, Dorms V-Ex",
            "Dorms (ambos edificios), Gas Station, Construction",
            "Medio",
            "Consigue llaves de los dormitorios. Cuidado con snipers en Construction. El puente es un punto caliente."
        ));
        
        maps.add(new TarkovMap(
            "Woods",
            "Boscoso",
            "https://static.wikia.nocookie.net/escapefromtarkov_gamepedia/images/3/3e/Banner_woods.png/revision/latest/scale-to-width-down/300?cb=20250317202806",
            "Woods es un extenso bosque con el campamento de madereros y zonas de combate de larga distancia.",
            "UN Roadblock, Outskirts, RUAF Gate, Bridge Car",
            "Lumber Mill, Sawmill, Attachment Cabin, USEC Camp",
            "Medio",
            "Lleva un rifle de largo alcance. Cuidado con Shturman en Sawmill. Muévete entre árboles para cubrirte."
        ));
        
        maps.add(new TarkovMap(
            "Interchange",
            "Urbano - Centro Comercial",
            "https://static.wikia.nocookie.net/escapefromtarkov_gamepedia/images/3/3e/Banner_interchange.png/revision/latest/scale-to-width-down/300?cb=20250317202742",
            "Interchange es un enorme centro comercial con estacionamientos subterráneos y tiendas llenas de loot.",
            "Emercom Checkpoint, Railway Exfil, Hole in the Fence, Power Station V-Ex",
            "Techlight, Rasmussen, KIBA, ULTRA Medical, Mantis",
            "Alto",
            "Lleva una linterna. Activa la energía para mejores extracciones. KIBA requiere dos llaves. Cuidado con camperos."
        ));
        
        maps.add(new TarkovMap(
            "Shoreline",
            "Costero/Resort",
            "https://static.wikia.nocookie.net/escapefromtarkov_gamepedia/images/d/d5/Banner_shoreline.png/revision/latest/scale-to-width-down/300?cb=20250317202832",
            "Shoreline presenta una costa con un resort de lujo de varios pisos lleno de loot valioso.",
            "Tunnel, Road to Customs, CCP Temporary, Pier Boat, Rock Passage",
            "Resort (East & West Wing), Pier, Health Resort Admin, Village",
            "Alto",
            "Necesitas muchas llaves del Resort. Cuidado con snipers en las colinas. El Resort es extremadamente peligroso."
        ));
        
        maps.add(new TarkovMap(
            "Reserve",
            "Militar",
            "https://static.wikia.nocookie.net/escapefromtarkov_gamepedia/images/f/f4/Reserve.png/revision/latest/scale-to-width-down/300?cb=20250317202816",
            "Reserve es una base militar con búnkeres subterráneos, hangares y abundante equipo militar.",
            "Hermetic Door, Cliff Descent, Sewer, D-2, Train",
            "Marked Rooms, Drop Down Room, KPRL, Raiders spawn",
            "Alto",
            "Activar D-2 requiere energía. El tren es una exfil temporal. Glukhar y sus guardias son peligrosos. Muchos raiders."
        ));
        
        maps.add(new TarkovMap(
            "Lighthouse",
            "Costero/Industrial",
            "https://static.wikia.nocookie.net/escapefromtarkov_gamepedia/images/d/dc/Banner_lighthouse.png/revision/latest/scale-to-width-down/300?cb=20250317202824",
            "Lighthouse combina áreas costeras con chalets de lujo e instalaciones industriales. Incluye el campamento de Rogue.",
            "Road to Military Base, Coastal Drive, Northern Checkpoint, Tunnel",
            "Rogue Camp, Water Treatment, Chalet, Resort Area",
            "Muy Alto",
            "Los Rogues son extremadamente letales y disparan desde lejos. Necesitas equipo de nivel alto. Evita combates abiertos."
        ));
        
        maps.add(new TarkovMap(
            "Streets of Tarkov",
            "Urbano",
            "https://static.wikia.nocookie.net/escapefromtarkov_gamepedia/images/4/41/Banner_streets.png/revision/latest/scale-to-width-down/300?cb=20250317202733",
            "Streets es el mapa urbano más grande, con calles de la ciudad de Tarkov, edificios y combates a media distancia.",
            "Climate Controlled Storage, Sewer, Primorsky Ave Taxi V-Ex, Scav Checkpoint",
            "Lexos, Cinema, Burger Spot, Kaban's office, Concordia",
            "Muy Alto",
            "Mapa muy complejo. Muchos ángulos de combate. Kaban es un boss fuerte. Cuidado con snipers en edificios altos."
        ));
        
        maps.add(new TarkovMap(
            "The Lab",
            "Laboratorio Subterráneo",
            "https://static.wikia.nocookie.net/escapefromtarkov_gamepedia/images/d/d7/TheLabBanner.png/revision/latest/scale-to-width-down/300?cb=20250317202710",
            "The Lab es un complejo de investigación subterráneo. Requiere una tarjeta de acceso para entrar. Loot de máximo nivel.",
            "Cargo Elevator, Hangar Gate, Sewer, Parking Gate",
            "Armory, Server Room, Manager's Office, Testing Area, Raiders",
            "Extremo",
            "Necesitas Lab keycard para entrar. Muchos raiders y posible presencia de hackers. Solo para jugadores avanzados."
        ));
        
        return maps;
    }
}