package ricardosornosa.a2025_2026dam2bpmdmsqlite;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.View;

import com.j256.ormlite.dao.Dao;

import java.sql.SQLException;
import java.util.ArrayList;

import ricardosornosa.a2025_2026dam2bpmdmsqlite.adapters.ProductoAdapter;
import ricardosornosa.a2025_2026dam2bpmdmsqlite.databinding.ActivityMainBinding;
import ricardosornosa.a2025_2026dam2bpmdmsqlite.helpers.ProductoHelper;
import ricardosornosa.a2025_2026dam2bpmdmsqlite.models.ProductoModel;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;

    private ProductoHelper helper;
    private Dao<ProductoModel, Integer> productoDao;
    private ArrayList<ProductoModel> productoList;

    private ProductoAdapter adapter;
    private RecyclerView.LayoutManager lm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        setSupportActionBar(binding.toolbar);

        productoList = new ArrayList<>();
        helper = new ProductoHelper(MainActivity.this);
        try {
            productoDao = helper.getProductoDao();

            // LEER DE LA BASE DE LA DATOS
            productoList.addAll(productoDao.queryForAll());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        adapter = new ProductoAdapter(this,
                R.layout.producto_view_model, productoList);
        lm = new LinearLayoutManager(this);

        binding.contentMain.contenedorMain.setAdapter(adapter);
        binding.contentMain.contenedorMain.setLayoutManager(lm);

        binding.fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ProductoModel p = new ProductoModel("Pan", 50, 3, 150);
                try {

                    // ESCRIBIR EN LA BASE DE DATOS
                    // productoDao.create(p);
                    // productoList.clear();
                    // productoList.addAll(productoDao.queryForAll());

                    // OTRA OPCIÓN
                    productoDao.create(p);
                    int id = productoDao.extractId(p);
                    p.setId(id);
                    productoList.add(p);
                    adapter.notifyItemInserted(productoList.size() - 1);
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
        });
    }
}