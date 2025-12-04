package com.example.ex09112;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText eT_top;
    EditText eT_bottom;
    TextView tV_answer;
    double num1;
    double num2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        eT_top = findViewById(R.id.eT_top);
        eT_bottom = findViewById(R.id.eT_bottom);
        tV_answer = findViewById(R.id.tV_answer);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.operators,menu);
        return super.onCreateOptionsMenu(menu);
    }

    private boolean validInput() {
        try {
            Double.parseDouble(eT_top.getText().toString());
            Double.parseDouble(eT_bottom.getText().toString());
        }
        catch (NumberFormatException e) {
            return false;
        }
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (validInput()) {
            int id = item.getItemId();
            num1 = Double.parseDouble(eT_top.getText().toString());
            num2 = Double.parseDouble(eT_bottom.getText().toString());
            if (id == R.id.add) {
                tV_answer.setText((num1+num2)+"");
            }
            else if (id == R.id.subtract) {
                tV_answer.setText((num1-num2)+"");
            }
            else if (id == R.id.multiply) {
                tV_answer.setText((num1*num2)+"");
            }
            else if (id == R.id.divide) {
                tV_answer.setText((num1/num2)+"");
            }
            else {
                eT_top.getText().clear();
                eT_bottom.getText().clear();
                tV_answer.setText("");
            }
        }
        return super.onOptionsItemSelected(item);
    }
}