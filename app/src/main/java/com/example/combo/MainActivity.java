package com.example.combo;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener, AdapterView.OnItemSelectedListener {
    EditText edit1, edit2;
    Spinner combito;
    Button botoncito;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        String cadenitas[] = {"seleccionada", "suma", "resta", "multiplica", "divide"};
        ArrayAdapter adaptadito;

        edit1 = findViewById(R.id.edit1);
        edit2 = findViewById(R.id.edit2);

        botoncito = findViewById(R.id.boton);
        botoncito.setOnClickListener(this);

        combito = findViewById(R.id.combo);
        combito.setOnItemSelectedListener(this);

        adaptadito = new ArrayAdapter(this,
                android.R.layout.simple_spinner_item,
                cadenitas);
        combito.setAdapter(adaptadito);
    }

    @Override
    public void onClick(View v) {

    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {
        super.onPointerCaptureChanged(hasCapture);
    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        String cadenita = parent.getItemAtPosition(position).toString();
        if (cadenita.equals("suma") || cadenita.equals("resta") || cadenita.equals("multiplica") || cadenita.equals("divide")) {
            Clasesita objetito = new Clasesita();
            objetito.setDatito1(Integer.parseInt(edit1.getText().toString()));
            objetito.setDatito2(Integer.parseInt(edit2.getText().toString()));
            if (cadenita.equals("suma")){
                Toast.makeText(this, "resultado " + objetito.sumita(), Toast.LENGTH_SHORT).show();
            }
            else if (cadenita.equals("resta")){
                Toast.makeText(this, "resultado " + objetito.restita(), Toast.LENGTH_SHORT).show();
            }
            else if (cadenita.equals("multiplica")){
                Toast.makeText(this, "resultado " + objetito.multiplicacioncita(), Toast.LENGTH_SHORT).show();
            }
            else {
                Toast.makeText(this, "resultado " + objetito.divisioncita(), Toast.LENGTH_SHORT).show();
            }
        }
    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {

    }
}