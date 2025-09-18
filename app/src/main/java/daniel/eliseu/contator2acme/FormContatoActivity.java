package daniel.eliseu.contator2acme;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class FormContatoActivity extends AppCompatActivity {
    EditText edtCodigo, edtNome, edtCelular;
    Button btnVoltar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form_contato);

        edtCodigo = (EditText) findViewById(R.id.edtCodigo);
        edtNome = (EditText) findViewById(R.id.edtNome);
        edtCelular = (EditText) findViewById(R.id.edtCelular);
        btnVoltar = (Button) findViewById(R.id.btnVoltar);

        Intent receberDados = getIntent();
        if(receberDados.hasExtra("objContato")) {
            Contato contato = (Contato) receberDados.getSerializableExtra("objContato");
            edtCodigo.setText(String.valueOf(contato.getCodigo()));
            edtNome.setText(String.valueOf(contato.getNome()));
            edtCelular.setText(String.valueOf(contato.getTelefone()));
        }

        btnVoltar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent voltar = new Intent(FormContatoActivity.this, MainActivity.class);
                startActivity(voltar);
                FormContatoActivity.this.finish();
            }
        });

    }
}