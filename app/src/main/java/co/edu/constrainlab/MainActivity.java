package co.edu.constrainlab;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText to, subject, message;
    Button send, irCompra;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        to = findViewById(R.id.to);
        subject = findViewById(R.id.subject);
        message = findViewById(R.id.message);

        send = findViewById(R.id.send);
        irCompra = findViewById(R.id.irCompra);

        send.setOnClickListener(v -> {

            String correo = to.getText().toString();
            String asunto = subject.getText().toString();
            String mensaje = message.getText().toString();

            Toast.makeText(this,
                    "Correo enviado a: " + correo,
                    Toast.LENGTH_LONG).show();
        });

        irCompra.setOnClickListener(v -> {

            Intent intent = new Intent(MainActivity.this, CompraActivity.class);
            startActivity(intent);

        });
    }
}