package com.example.arbolgenealogico;

import android.os.Bundle;


import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.maps.CameraUpdate;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class MainActivity extends AppCompatActivity  implements OnMapReadyCallback {

    private GoogleMap myMap;
    // private Button btnSiguiente;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager().findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);
    }

    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        myMap = googleMap;

        //Agregamos las ubicaciones de mi parte
        //LatLng santaCruz=new LatLng(-17.78629, -63.18117);
        LatLng miCasa = new LatLng(-17.631468969809685, -63.16802307811158);
        LatLng casaFamiliaArzaZapata = new LatLng(-17.634022920729485, -63.16418654994432);
        LatLng casaTiaDaniela = new LatLng(-17.631555553447075, -63.16680194389625);
        LatLng casaTiaPriscila = new LatLng(-17.633905110371106, -63.16452771842947);
        LatLng casaTiaMaribel = new LatLng(-17.637907420623538, -63.16162604435986);
        LatLng casaTiaGabriela = new LatLng(-17.71402920557198, -63.166404919135395);
        LatLng casaAbuelosRomero = new LatLng(-34.63312947645028, -58.50022985976221);
        LatLng casaTioEduardoRomero = new LatLng(-34.6235071400818, -58.49708428831554);
        LatLng casaTiaMarga = new LatLng(-16.45724133978315, -68.14973306533507);
        LatLng casaTioWilly = new LatLng(-16.499120343020046, -68.12857604605622);
        LatLng casaTiaRocko = new LatLng(40.72062475338736, -74.00086598545514);

        //Para mi casa
        myMap.moveCamera(CameraUpdateFactory.newLatLng(miCasa));
        MarkerOptions options = new MarkerOptions().position(miCasa).title("Casa Romero Arza");
        options.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_GREEN));
        myMap.addMarker(options);

        //Para la casa de mis abuelos y tia sara (parte de mi mama)
        myMap.moveCamera(CameraUpdateFactory.newLatLng(casaFamiliaArzaZapata));
        MarkerOptions options2 = new MarkerOptions().position(casaFamiliaArzaZapata).title("Casa Tia y abuelos por parte de madre");
        options2.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_CYAN));
        myMap.addMarker(options2);

        //Para la casa de mi tia daniela (hermana de mi mama)
        myMap.moveCamera(CameraUpdateFactory.newLatLng(casaTiaDaniela));
        MarkerOptions options3 = new MarkerOptions().position(casaTiaDaniela).title("Casa Tia Daniela, hermana de mi mamá");
        options3.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_MAGENTA));
        myMap.addMarker(options3);

        //Para la casa de mi tia prisicila (hermana de mi mama)
        myMap.moveCamera(CameraUpdateFactory.newLatLng(casaTiaPriscila));
        MarkerOptions options4 = new MarkerOptions().position(casaTiaPriscila).title("Casa Tia Priscila, hermana de mi mamá");
        options4.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_ROSE));
        myMap.addMarker(options4);

        //Para la casa de mi tia Maribel (hermana de mi Abuela)
        myMap.moveCamera(CameraUpdateFactory.newLatLng(casaTiaMaribel));
        MarkerOptions options5 = new MarkerOptions().position(casaTiaMaribel).title("Casa Tia Maribel, hermana de mi abuela");
        options5.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_RED));
        myMap.addMarker(options5);

        //Para la casa de mi tia gabriela (prima hermana de mi papa)
        myMap.moveCamera(CameraUpdateFactory.newLatLng(casaTiaGabriela));
        MarkerOptions options6 = new MarkerOptions().position(casaTiaGabriela).title("Casa Tia Gabriela, prima hermana de mi papá");
        options6.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET));
        myMap.addMarker(options6);

        //Para casa de mis abuelos (padres de mi papa)
        myMap.moveCamera(CameraUpdateFactory.newLatLng(casaAbuelosRomero));
        MarkerOptions options7 = new MarkerOptions().position(casaAbuelosRomero).title("Casa Romero Lujan, mis abuelitos por parte de papá");
        options7.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_ORANGE));
        myMap.addMarker(options7);

        //Para la casa de mi tio Eduardo (hermano de mi papa)
        myMap.moveCamera(CameraUpdateFactory.newLatLng(casaTioEduardoRomero));
        MarkerOptions options8 = new MarkerOptions().position(casaTioEduardoRomero).title("Casa Tio Eduardo, hermano de mi papá");
        options8.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_BLUE));
        myMap.addMarker(options8);

        //Para la casa de mi tia Marga (hermana de mi Abuelo, Tia de mi papa)
        myMap.moveCamera(CameraUpdateFactory.newLatLng(casaTiaMarga));
        MarkerOptions options9 = new MarkerOptions().position(casaTiaMarga).title("Casa Tia Marga, hermana de mi abuelo Romero");
        options9.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_YELLOW));
        myMap.addMarker(options9);

        //Para la casa de mi tio Willy (hermano de mi abuelo)
        myMap.moveCamera(CameraUpdateFactory.newLatLng(casaTioWilly));
        MarkerOptions options10 = new MarkerOptions().position(casaTioWilly).title("Casa Tio Willy, hermano de mi Abuelo Romero");
        options10.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_GREEN));
        myMap.addMarker(options10);

        //Para la casa de mi tia Rocko(hermana de mi abuelo)
        myMap.moveCamera(CameraUpdateFactory.newLatLng(casaTiaRocko));
        MarkerOptions options11 = new MarkerOptions().position(casaTiaRocko).title("Casa Tia Rocko, hermana de mi abuelo Romero");
        options11.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_GREEN));
        myMap.addMarker(options11);

    }
    @Override
    public void onPointerCaptureChanged(boolean hasCapture){
        super.onPointerCaptureChanged(hasCapture);
    }
}