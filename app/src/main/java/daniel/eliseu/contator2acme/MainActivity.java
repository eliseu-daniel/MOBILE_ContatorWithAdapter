package daniel.eliseu.contator2acme;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.Serializable;

public class MainActivity extends AppCompatActivity {

    private ListView lsvContatos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        lsvContatos = (ListView) findViewById(R.id.lsvContatos);

        Contato[] contatos = {
          new Contato(1, "Eliseu", "(11)11111-1111"),
          new Contato(2, "Gabsy", "(22)22222-2222"),
          new Contato(3, "Mayk", "(33)33333-3333"),
          new Contato(4, "Talita", "(44)44444-4444"),
          new Contato(5, "Suelen", "(55)55555-5555"),
          new Contato(6, "Ester", "(66)66666-6666"),
          new Contato(7, "Jason", "(77)77777-7777")
        };

        ContatoArrayAdapter adaptador = new ContatoArrayAdapter(MainActivity.this, R.layout.item_contato, contatos);

        lsvContatos.setAdapter(adaptador);

        lsvContatos.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                Intent dados = new Intent(MainActivity.this, FormContatoActivity.class);

                Contato contatoSelecionado = (Contato) adapterView.getItemAtPosition(i);
                dados.putExtra("objContato", contatoSelecionado);
                startActivity(dados);
            }
        });
    }
}