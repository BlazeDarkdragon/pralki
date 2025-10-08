package com.example.pralki;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {


    public  int wlaczenia=0;
    public int opcje;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    public void wlacz(View view)
    {

        TextView textView=findViewById(R.id.stan);
        Button button2=findViewById(R.id.wlaczanie);
        button2.setText("Wyłącz");
        textView.setText("Odkurzacz włączony");
        wlaczenia = wlaczenia + 1;

        if (wlaczenia%2==0)
        {
            button2.setText("Włącz");
            textView.setText("Odkurzacz wyłączony");
        }
    }
    public void zatwierdz(View view)
    {
        Button button=findViewById(R.id.zatwierdzanie);
        TextView textView2=findViewById(R.id.pranie);
        EditText editText=findViewById(R.id.numer);

        opcje=Integer.parseInt(editText.getText().toString());

        if (opcje>0 && opcje<13)
        {
            textView2.setText("Numer prania: "+opcje);
        }else
        {
            Toast.makeText(this, "Licza spoza zasięgu", Toast.LENGTH_LONG).show();
        }
    }


}