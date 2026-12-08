package unsia.kuliah.tugas1_pb;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etWeight, etHeight;
    private TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etWeight = findViewById(R.id.etWeight);
        etHeight = findViewById(R.id.etHeight);
        tvResult = findViewById(R.id.tvResult);
    }

    public void calculateBMI(View view) {
        String weightStr = etWeight.getText().toString();
        String heightStr = etHeight.getText().toString();

        if (weightStr.isEmpty() || heightStr.isEmpty()) {
            tvResult.setText("Mohon isi berat dan tinggi badan!");
            return;
        }

        double weight = Double.parseDouble(weightStr);
        double heightCm = Double.parseDouble(heightStr);

        double heightM = heightCm / 100;
        double bmi = weight / (heightM * heightM);

        String category;
        if (bmi < 18.5) {
            category = "Kurus (Underweight)";
        } else if (bmi >= 18.5 && bmi < 24.9) {
            category = "Normal (Ideal)";
        } else if (bmi >= 25.0 && bmi < 29.9) {
            category = "Kelebihan Berat Badan (Overweight)";
        } else {
            category = "Obesitas (Obese)";
        }

        String resultText = String.format("BMI Anda: %.1f\nKategori: %s", bmi, category);
        tvResult.setText(resultText);
    }
}