package ricardosornosa.a2025_2026dam2bpmdmsqlite.helpers;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

import com.j256.ormlite.android.apptools.OrmLiteSqliteOpenHelper;
import com.j256.ormlite.dao.Dao;
import com.j256.ormlite.support.ConnectionSource;
import com.j256.ormlite.table.TableUtils;

import java.sql.SQLException;

import ricardosornosa.a2025_2026dam2bpmdmsqlite.models.ProductoModel;
import ricardosornosa.a2025_2026dam2bpmdmsqlite.settings.Configuracion;

public class ProductoHelper extends OrmLiteSqliteOpenHelper {

    private Dao<ProductoModel, Integer> productoDao;

    public ProductoHelper(Context context) {
        super(context, Configuracion.DB_NAME, null, Configuracion.DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase database, ConnectionSource connectionSource) {
        try {
            TableUtils.createTable(connectionSource, ProductoModel.class);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void onUpgrade(SQLiteDatabase database, ConnectionSource connectionSource, int oldVersion, int newVersion) {
    }

    public Dao<ProductoModel, Integer> getProductoDao() throws SQLException {
        if (productoDao == null) {
            productoDao = getDao(ProductoModel.class);
        }
        return productoDao;
    }
}
