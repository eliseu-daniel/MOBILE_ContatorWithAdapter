package daniel.eliseu.contator2acme;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

public class ContatoArrayAdapter extends ArrayAdapter<Contato> {
    private  int layout;
    private LayoutInflater layoutInflater;

    public ContatoArrayAdapter(Activity activity, int layout, Contato[] dados){
        super(activity, layout, dados);
        layoutInflater = (LayoutInflater) activity.getSystemService((Context.LAYOUT_INFLATER_SERVICE));
        this.layout = layout;

    }

    public View getView(int posicao, View linha, ViewGroup parent){
        ViewHolder viewHolder;

        if(linha == null){
            //Criar nova linha
            linha = layoutInflater.inflate(layout, null);
            viewHolder = new ViewHolder();

            viewHolder.txtNome = linha.findViewById(R.id.txtNome);
            viewHolder.txtCelular = linha.findViewById(R.id.txtCelular);
            linha.setTag(viewHolder);
        }else{
            viewHolder = (ViewHolder) linha.getTag();
        }

        Contato contato = getItem(posicao);

        viewHolder.txtNome.setText(contato.getNome());
        viewHolder.txtCelular.setText(contato.getTelefone());

        return linha;
    }

    class ViewHolder {
        TextView txtNome;
        TextView txtCelular;
    }

}
