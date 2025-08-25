package com.tarea.productos2.database;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import com.tarea.productos2.database.models.Alertas;
import com.tarea.productos2.database.models.Ingrediente;
import com.tarea.productos2.database.models.IngredienteUsuario;
import com.tarea.productos2.database.models.ItemListaCompra;
import com.tarea.productos2.database.models.ListaCompra;
import com.tarea.productos2.database.models.Usuario;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    // Database Version
    private static final int DATABASE_VERSION = 8;

    // Database Name
    private static final String DATABASE_NAME = "productos_db";

    public DatabaseHelper(@Nullable Context context) {
        super(context, DATABASE_NAME,null,  DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(Usuario.CREATE_TABLE);
        db.execSQL(Ingrediente.CREATE_TABLE);
        db.execSQL(ListaCompra.CREATE_TABLE);
        db.execSQL(ItemListaCompra.CREATE_TABLE);
        db.execSQL(IngredienteUsuario.CREATE_TABLE);
        db.execSQL(Alertas.CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + Usuario.TABLE_NAME);
        db.execSQL("DROP TABLE IF EXISTS " + Ingrediente.TABLE_NAME);
        db.execSQL("DROP TABLE IF EXISTS " + ListaCompra.TABLE_NAME);
        db.execSQL("DROP TABLE IF EXISTS " + ItemListaCompra.TABLE_NAME);
        db.execSQL("DROP TABLE IF EXISTS " + IngredienteUsuario.TABLE_NAME);
        db.execSQL("DROP TABLE IF EXISTS " + Alertas.TABLE_NAME);

        onCreate(db);
    }
 //-----------------USUARIOS
    public long InsertUsuario(String nombre, String fechaNacimiento, String genero
                                    , String correo, String contrasena, String tipoUsuario) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put(Usuario.COLUMN_NOMBRE, nombre);
        values.put(Usuario.COLUMN_FECHANACIMIENTO, fechaNacimiento);
        values.put(Usuario.COLUMN_GENERO, genero);
        values.put(Usuario.COLUMN_CORREO, correo);
        values.put(Usuario.COLUMN_CONTRASENA, contrasena);
        values.put(Usuario.COLUMN_TIPOUSUARIO, tipoUsuario);

        long id = db.insert(Usuario.TABLE_NAME, null, values);

        db.close();

        return id;
    }

    public Usuario getUsuarioById(int id) {
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(Usuario.TABLE_NAME,
                new String[]{Usuario.COLUMN_ID, Usuario.COLUMN_NOMBRE, Usuario.COLUMN_CORREO,
                        Usuario.COLUMN_CONTRASENA, Usuario.COLUMN_FECHANACIMIENTO, Usuario.COLUMN_GENERO,
                        Usuario.COLUMN_TIPOUSUARIO},
                Usuario.COLUMN_ID + "=?",
                new String[]{String.valueOf(id)}, null, null, null, null);

        if (cursor != null )
            cursor.moveToFirst();

        @SuppressLint("Range")
        Usuario usuario = new Usuario(
                cursor.getInt(cursor.getColumnIndex(Usuario.COLUMN_ID)),
                cursor.getString(cursor.getColumnIndex(Usuario.COLUMN_NOMBRE)),
                cursor.getString(cursor.getColumnIndex(Usuario.COLUMN_FECHANACIMIENTO)),
                cursor.getString(cursor.getColumnIndex(Usuario.COLUMN_GENERO)),
                cursor.getString(cursor.getColumnIndex(Usuario.COLUMN_CORREO)),
                cursor.getString(cursor.getColumnIndex(Usuario.COLUMN_CONTRASENA)),
                cursor.getString(cursor.getColumnIndex(Usuario.COLUMN_TIPOUSUARIO))
                );

        cursor.close();

        return usuario;
    }

    public Usuario getUsuarioByCorreo(String correo) {
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(Usuario.TABLE_NAME,
                new String[]{Usuario.COLUMN_ID, Usuario.COLUMN_NOMBRE, Usuario.COLUMN_CORREO,
                        Usuario.COLUMN_CONTRASENA, Usuario.COLUMN_FECHANACIMIENTO, Usuario.COLUMN_GENERO,
                        Usuario.COLUMN_TIPOUSUARIO},
                Usuario.COLUMN_CORREO + "=?",
                new String[]{String.valueOf(correo)}, null, null, null, null);

        if (cursor != null )
            cursor.moveToFirst();
        if(cursor.getCount() == 0){
            return null;
        }

        @SuppressLint("Range")
        Usuario usuario = new Usuario(
                cursor.getInt(cursor.getColumnIndex(Usuario.COLUMN_ID)),
                cursor.getString(cursor.getColumnIndex(Usuario.COLUMN_NOMBRE)),
                cursor.getString(cursor.getColumnIndex(Usuario.COLUMN_FECHANACIMIENTO)),
                cursor.getString(cursor.getColumnIndex(Usuario.COLUMN_GENERO)),
                cursor.getString(cursor.getColumnIndex(Usuario.COLUMN_CORREO)),
                cursor.getString(cursor.getColumnIndex(Usuario.COLUMN_CONTRASENA)),
                cursor.getString(cursor.getColumnIndex(Usuario.COLUMN_TIPOUSUARIO))
        );

        cursor.close();

        return usuario;
    }

    @SuppressLint("Range")
    public List<Usuario> getAllUsuarios() {
        List<Usuario> usuarios = new ArrayList<>();

        String selectQuery = "SELECT  * FROM " + Usuario.TABLE_NAME;

        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                Usuario usuario = new Usuario();
                usuario.setIdUsuario(cursor.getInt(cursor.getColumnIndex(Usuario.COLUMN_ID)));
                usuario.setNombre(cursor.getString(cursor.getColumnIndex(Usuario.COLUMN_NOMBRE)));
                usuario.setContrasena(cursor.getString(cursor.getColumnIndex(Usuario.COLUMN_CONTRASENA)));
                usuario.setCorreo(cursor.getString(cursor.getColumnIndex(Usuario.COLUMN_CORREO)));
                usuario.setFechaNacimiento(cursor.getString(cursor.getColumnIndex(Usuario.COLUMN_FECHANACIMIENTO)));
                usuario.setTipoUsuario(cursor.getString(cursor.getColumnIndex(Usuario.COLUMN_TIPOUSUARIO)));
                usuario.setGenero(cursor.getString(cursor.getColumnIndex(Usuario.COLUMN_GENERO)));

                usuarios.add(usuario);
            } while (cursor.moveToNext());
        }

        db.close();

        return usuarios;
    }

    public int getUsuariosCount() {
        String countQuery = "SELECT  * FROM " + Usuario.TABLE_NAME;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(countQuery, null);

        int count = cursor.getCount();
        cursor.close();

        return count;
    }

    public int updateUsuario(Usuario usuario) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(Usuario.COLUMN_NOMBRE, usuario.getNombre());
        values.put(Usuario.COLUMN_FECHANACIMIENTO, usuario.getFechaNacimiento());
        values.put(Usuario.COLUMN_GENERO, usuario.getGenero());
        values.put(Usuario.COLUMN_CORREO, usuario.getCorreo());
        values.put(Usuario.COLUMN_CONTRASENA, usuario.getContrasena());
        values.put(Usuario.COLUMN_TIPOUSUARIO, usuario.getTipoUsuario());

        // updating row
        return db.update(Usuario.TABLE_NAME, values, Usuario.COLUMN_ID + " = ?",
                new String[]{String.valueOf(usuario.getIdUsuario())});
    }

    public void deleteUsuario(Usuario usuario) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(Usuario.TABLE_NAME, Usuario.COLUMN_ID + " = ?",
                new String[]{String.valueOf(usuario.getIdUsuario())});
        db.close();
    }






    //-----------------INGREDIENTES --------------------------------------------------------
    public long InsertIngrediente(String nombreIngrediente, String tipoAlimento, String categoria,
                                  String fotoBuenEstado, String fotoMalEstado, int umbralBuenEstado, int umbralMalEstado) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put(Ingrediente.COLUMN_NOMBRE, nombreIngrediente);
        values.put(Ingrediente.COLUMN_TIPOALIMENTO, tipoAlimento);
        values.put(Ingrediente.COLUMN_CATEGORIA, categoria);
        values.put(Ingrediente.COLUMN_FOTOBUENESTADO, fotoBuenEstado);
        values.put(Ingrediente.COLUMN_FOTOMALESTADO, fotoMalEstado);
        values.put(Ingrediente.COLUMN_UMBRALBUENESTADO, umbralBuenEstado);
        values.put(Ingrediente.COLUMN_UMBRALMALESTADO, umbralMalEstado);

        long id = db.insert(Ingrediente.TABLE_NAME, null, values);
        db.close();
        return id;
    }

    public Ingrediente getIngredienteById(int id) {
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(Ingrediente.TABLE_NAME,
                new String[]{Ingrediente.COLUMN_ID,Ingrediente.COLUMN_NOMBRE, Ingrediente.COLUMN_CATEGORIA,
                                Ingrediente.COLUMN_TIPOALIMENTO, Ingrediente.COLUMN_FOTOBUENESTADO,
                                Ingrediente.COLUMN_FOTOMALESTADO, Ingrediente.COLUMN_UMBRALBUENESTADO,
                                Ingrediente.COLUMN_UMBRALMALESTADO
                },
                Ingrediente.COLUMN_ID + "=?",
                new String[]{String.valueOf(id)}, null, null, null, null);

        if (cursor != null )
            cursor.moveToFirst();

        @SuppressLint("Range")
        Ingrediente ingrediente = new Ingrediente(
                cursor.getInt(cursor.getColumnIndex(Ingrediente.COLUMN_ID)),
                cursor.getString(cursor.getColumnIndex(Ingrediente.COLUMN_NOMBRE)),
                cursor.getString(cursor.getColumnIndex(Ingrediente.COLUMN_TIPOALIMENTO)),
                cursor.getString(cursor.getColumnIndex(Ingrediente.COLUMN_CATEGORIA)),
                cursor.getString(cursor.getColumnIndex(Ingrediente.COLUMN_FOTOBUENESTADO)),
                cursor.getString(cursor.getColumnIndex(Ingrediente.COLUMN_FOTOMALESTADO)),
                cursor.getInt(cursor.getColumnIndex(Ingrediente.COLUMN_UMBRALBUENESTADO)),
                cursor.getInt(cursor.getColumnIndex(Ingrediente.COLUMN_UMBRALMALESTADO))
        );
        cursor.close();
        return ingrediente;
    }

    @SuppressLint("Range")
    public List<Ingrediente> getAlIngredientes() {
        List<Ingrediente> ingredientes = new ArrayList<>();

        String selectQuery = "SELECT  * FROM " + Ingrediente.TABLE_NAME;

        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                Ingrediente ingrediente = new Ingrediente();
                ingrediente.setIdIngrediente(cursor.getInt(cursor.getColumnIndex(Ingrediente.COLUMN_ID)));
                ingrediente.setNombreIngrediente(cursor.getString(cursor.getColumnIndex(Ingrediente.COLUMN_NOMBRE)));
                ingrediente.setCategoria(cursor.getString(cursor.getColumnIndex(Ingrediente.COLUMN_CATEGORIA)));
                ingrediente.setTipoAlimento(cursor.getString(cursor.getColumnIndex(Ingrediente.COLUMN_TIPOALIMENTO)));
                ingrediente.setFotoBuenEstado(cursor.getString(cursor.getColumnIndex(Ingrediente.COLUMN_FOTOBUENESTADO)));
                ingrediente.setFotoMalEstado(cursor.getString(cursor.getColumnIndex(Ingrediente.COLUMN_FOTOMALESTADO)));
                ingrediente.setUmbralBuenEstado(cursor.getInt(cursor.getColumnIndex(Ingrediente.COLUMN_UMBRALBUENESTADO)));
                ingrediente.setUmbralMalEstado(cursor.getInt(cursor.getColumnIndex(Ingrediente.COLUMN_UMBRALMALESTADO)));

                ingredientes.add(ingrediente);
            } while (cursor.moveToNext());
        }
        db.close();
        return ingredientes;
    }

    public int getIngredientesCount() {
        String countQuery = "SELECT  * FROM " + Ingrediente.TABLE_NAME;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(countQuery, null);

        int count = cursor.getCount();
        cursor.close();

        return count;
    }

    public int updateIngrediente(Ingrediente ingrediente) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(Ingrediente.COLUMN_NOMBRE, ingrediente.getNombreIngrediente());
        values.put(Ingrediente.COLUMN_CATEGORIA, ingrediente.getCategoria());
        values.put(Ingrediente.COLUMN_TIPOALIMENTO, ingrediente.getTipoAlimento());
        values.put(Ingrediente.COLUMN_FOTOBUENESTADO, ingrediente.getFotoBuenEstado());
        values.put(Ingrediente.COLUMN_FOTOMALESTADO, ingrediente.getFotoMalEstado());
        values.put(Ingrediente.COLUMN_UMBRALBUENESTADO, ingrediente.getUmbralBuenEstado());
        values.put(Ingrediente.COLUMN_UMBRALMALESTADO, ingrediente.getUmbralMalEstado());

        // updating row
        return db.update(Ingrediente.TABLE_NAME, values, Ingrediente.COLUMN_ID + " = ?",
                new String[]{String.valueOf(ingrediente.getIdIngrediente())});
    }

    public void deleteIngrediente(Ingrediente ingrediente) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(Ingrediente.TABLE_NAME, Ingrediente.COLUMN_ID + " = ?",
                new String[]{String.valueOf(ingrediente.getIdIngrediente())});
        db.close();
    }





    //-----------------LISTA COMPRAS -------------------------
    public long InsertListaCompra(String nombre, int idUsuario) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put(ListaCompra.COLUMN_NOMBRE, nombre);
        values.put(ListaCompra.COLUMN_IDUSUARIO, idUsuario);

        long id = db.insert(ListaCompra.TABLE_NAME, null, values);

        db.close();

        return id;
    }

    public ListaCompra getListaCompraById(int id) {
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(ListaCompra.TABLE_NAME,
                new String[]{ListaCompra.COLUMN_ID, ListaCompra.COLUMN_NOMBRE, ListaCompra.COLUMN_IDUSUARIO
                },
                ListaCompra.COLUMN_ID + "=?",
                new String[]{String.valueOf(id)}, null, null, null, null);

        if (cursor != null )
            cursor.moveToFirst();

        @SuppressLint("Range")
        ListaCompra listaCompra = new ListaCompra(
                cursor.getInt(cursor.getColumnIndex(ListaCompra.COLUMN_ID)),
                cursor.getString(cursor.getColumnIndex(ListaCompra.COLUMN_NOMBRE)),
                cursor.getInt(cursor.getColumnIndex(ListaCompra.COLUMN_IDUSUARIO))
        );

        cursor.close();

        return listaCompra;
    }

    @SuppressLint("Range")
    public List<ListaCompra> getAllListaCompra() {
        List<ListaCompra> listaCompras = new ArrayList<>();

        String selectQuery = "SELECT  * FROM " + ListaCompra.TABLE_NAME;

        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                ListaCompra listaCompra = new ListaCompra();
                listaCompra.setIdUsuario(cursor.getInt(cursor.getColumnIndex(ListaCompra.COLUMN_IDUSUARIO)));
                listaCompra.setNombre(cursor.getString(cursor.getColumnIndex(ListaCompra.COLUMN_NOMBRE)));
                listaCompra.setIdListaCompra(cursor.getInt(cursor.getColumnIndex(ListaCompra.COLUMN_ID)));

                listaCompras.add(listaCompra);
            } while (cursor.moveToNext());
        }

        db.close();

        return listaCompras;
    }

    @SuppressLint("Range")
    public List<ListaCompra> getAllListaCompraPorUsuario(int idUsuario) {
        List<ListaCompra> listaCompras = new ArrayList<>();

        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.query(ListaCompra.TABLE_NAME,
                new String[]{ListaCompra.COLUMN_ID, ListaCompra.COLUMN_NOMBRE, ListaCompra.COLUMN_IDUSUARIO
                },
                ListaCompra.COLUMN_IDUSUARIO + "=?",
                new String[]{String.valueOf(idUsuario)}, null, null, null, null);

        if (cursor != null )
            cursor.moveToFirst();

        String selectQuery = "SELECT  * FROM " + ListaCompra.TABLE_NAME;

        if (cursor.moveToFirst()) {
            do {
                ListaCompra listaCompra = new ListaCompra();
                listaCompra.setIdUsuario(cursor.getInt(cursor.getColumnIndex(ListaCompra.COLUMN_IDUSUARIO)));
                listaCompra.setNombre(cursor.getString(cursor.getColumnIndex(ListaCompra.COLUMN_NOMBRE)));
                listaCompra.setIdListaCompra(cursor.getInt(cursor.getColumnIndex(ListaCompra.COLUMN_ID)));

                listaCompras.add(listaCompra);
            } while (cursor.moveToNext());
        }

        db.close();

        return listaCompras;
    }

    public int getListaComprasCount() {
        String countQuery = "SELECT  * FROM " + ListaCompra.TABLE_NAME;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(countQuery, null);

        int count = cursor.getCount();
        cursor.close();

        return count;
    }

    public int updateListaCompra(ListaCompra listaCompra) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(ListaCompra.COLUMN_NOMBRE, listaCompra.getNombre());

        return db.update(ListaCompra.TABLE_NAME, values, ListaCompra.COLUMN_ID + " = ?",
                new String[]{String.valueOf(listaCompra.getIdListaCompra())});
    }

    public void deleteListaCompra(ListaCompra listaCompra) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(ListaCompra.TABLE_NAME, ListaCompra.COLUMN_ID + " = ?",
                new String[]{String.valueOf(listaCompra.getIdListaCompra())});
        db.close();
    }








    //-----------------ITEM LISTA COMPRA -------------------------
    public long InsertItemListaCompra(int idListaCompra, int idIngrediente, int cantidad, String unidad, int comprado) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put(ItemListaCompra.COLUMN_IDLISTACOMPRA, idListaCompra);
        values.put(ItemListaCompra.COLUMN_IDINGREDIENTE, idIngrediente);
        values.put(ItemListaCompra.COLUMN_CANTIDAD, cantidad);
        values.put(ItemListaCompra.COLUMN_UNIDAD, unidad);
        values.put(ItemListaCompra.COLUMN_COMPRADO, comprado);


        long id = db.insert(ItemListaCompra.TABLE_NAME, null, values);

        db.close();

        return id;
    }

    public ItemListaCompra getItemListaCompraById(int id) {
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(ItemListaCompra.TABLE_NAME,
                new String[]{ItemListaCompra.COLUMN_ID, ItemListaCompra.COLUMN_IDLISTACOMPRA, ItemListaCompra.COLUMN_IDINGREDIENTE,
                        ItemListaCompra.COLUMN_CANTIDAD, ItemListaCompra.COLUMN_UNIDAD, ItemListaCompra.COLUMN_COMPRADO
                },
                ItemListaCompra.COLUMN_ID + "=?",
                new String[]{String.valueOf(id)}, null, null, null, null);

        if (cursor != null )
            cursor.moveToFirst();

        @SuppressLint("Range")
        ItemListaCompra itemListaCompra = new ItemListaCompra(
                cursor.getInt(cursor.getColumnIndex(ItemListaCompra.COLUMN_ID)),
                cursor.getInt(cursor.getColumnIndex(ItemListaCompra.COLUMN_IDLISTACOMPRA)),
                cursor.getInt(cursor.getColumnIndex(ItemListaCompra.COLUMN_IDINGREDIENTE)),
                cursor.getInt(cursor.getColumnIndex(ItemListaCompra.COLUMN_CANTIDAD)),
                cursor.getString(cursor.getColumnIndex(ItemListaCompra.COLUMN_UNIDAD)),
                cursor.getInt(cursor.getColumnIndex(ItemListaCompra.COLUMN_COMPRADO))
        );

        cursor.close();

        return itemListaCompra;
    }


    @SuppressLint("Range")
    public List<ItemListaCompra> getAllListaCompraPorLista(int idListaCompra) {
        List<ItemListaCompra> itemsListaCompra = new ArrayList<>();

        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.query(ItemListaCompra.TABLE_NAME,
                new String[]{ItemListaCompra.COLUMN_ID, ItemListaCompra.COLUMN_IDLISTACOMPRA, ItemListaCompra.COLUMN_IDINGREDIENTE,
                        ItemListaCompra.COLUMN_CANTIDAD, ItemListaCompra.COLUMN_UNIDAD, ItemListaCompra.COLUMN_COMPRADO
                },
                ItemListaCompra.COLUMN_IDLISTACOMPRA + "=?",
                new String[]{String.valueOf(idListaCompra)}, null, null, null, null);


        if (cursor.moveToFirst()) {
            do {
                ItemListaCompra itemListaCompra = new ItemListaCompra();
                itemListaCompra.setIdItemLista(cursor.getInt(cursor.getColumnIndex(ItemListaCompra.COLUMN_ID)));
                itemListaCompra.setIdListaCompra(cursor.getInt(cursor.getColumnIndex(ItemListaCompra.COLUMN_IDLISTACOMPRA)));
                itemListaCompra.setIdIngrediente(cursor.getInt(cursor.getColumnIndex(ItemListaCompra.COLUMN_IDINGREDIENTE)));
                itemListaCompra.setCantidad(cursor.getInt(cursor.getColumnIndex(ItemListaCompra.COLUMN_CANTIDAD)));
                itemListaCompra.setUnidad(cursor.getString(cursor.getColumnIndex(ItemListaCompra.COLUMN_UNIDAD)));
                itemListaCompra.setComprado(cursor.getInt(cursor.getColumnIndex(ItemListaCompra.COLUMN_COMPRADO)));

                itemsListaCompra.add(itemListaCompra);
            } while (cursor.moveToNext());
        }

        db.close();

        return itemsListaCompra;
    }
    public int updateItemListaCompra(ItemListaCompra itemListaCompra) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(ItemListaCompra.COLUMN_ID, itemListaCompra.getIdItemLista());
        values.put(ItemListaCompra.COLUMN_IDLISTACOMPRA, itemListaCompra.getIdListaCompra());
        values.put(ItemListaCompra.COLUMN_IDINGREDIENTE, itemListaCompra.getIdIngrediente());
        values.put(ItemListaCompra.COLUMN_CANTIDAD, itemListaCompra.getCantidad());
        values.put(ItemListaCompra.COLUMN_UNIDAD, itemListaCompra.getUnidad());
        values.put(ItemListaCompra.COLUMN_COMPRADO, itemListaCompra.getComprado());

        return db.update(ItemListaCompra.TABLE_NAME, values, ItemListaCompra.COLUMN_ID + " = ?",
                new String[]{String.valueOf(itemListaCompra.getIdItemLista())});
    }

    public void deleteItemListaCompra(ItemListaCompra itemListaCompra) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(ListaCompra.TABLE_NAME, ListaCompra.COLUMN_ID + " = ?",
                new String[]{String.valueOf(itemListaCompra.getIdItemLista())});
        db.close();
    }







    //-----------------INGREDIENTE USUARIO -------------------------
    public long InsertIngredienteUsuario(int idIngrediente, int idUsuario, String fechaCaducidad, int cantidad, String unidad, String ubicacion) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put(IngredienteUsuario.COLUMN_IDINGREDIENTE, idIngrediente);
        values.put(IngredienteUsuario.COLUMN_IDUSUARIO, idUsuario);
        values.put(IngredienteUsuario.COLUMN_FECHACADUCIDAD, fechaCaducidad);
        values.put(IngredienteUsuario.COLUMN_CANTIDAD, cantidad);
        values.put(IngredienteUsuario.COLUMN_UNIDAD, unidad);
        values.put(IngredienteUsuario.COLUMN_UBICACION, ubicacion);


        long id = db.insert(IngredienteUsuario.TABLE_NAME, null, values);

        db.close();

        return id;
    }

    public IngredienteUsuario getIngredienteUsuarioById(int id) {
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(IngredienteUsuario.TABLE_NAME,
                new String[]{IngredienteUsuario.COLUMN_ID, IngredienteUsuario.COLUMN_IDINGREDIENTE, IngredienteUsuario.COLUMN_IDUSUARIO,
                        IngredienteUsuario.COLUMN_CANTIDAD, IngredienteUsuario.COLUMN_UNIDAD, IngredienteUsuario.COLUMN_UBICACION,
                        IngredienteUsuario.COLUMN_FECHACADUCIDAD
                },
                IngredienteUsuario.COLUMN_ID + "=?",
                new String[]{String.valueOf(id)}, null, null, null, null);

        if (cursor != null )
            cursor.moveToFirst();

        @SuppressLint("Range")
        IngredienteUsuario ingredienteUsuario = new IngredienteUsuario(
                cursor.getInt(cursor.getColumnIndex(IngredienteUsuario.COLUMN_ID)),
                cursor.getInt(cursor.getColumnIndex(IngredienteUsuario.COLUMN_IDINGREDIENTE)),
                cursor.getInt(cursor.getColumnIndex(IngredienteUsuario.COLUMN_IDUSUARIO)),
                cursor.getString(cursor.getColumnIndex(IngredienteUsuario.COLUMN_FECHACADUCIDAD)),
                cursor.getInt(cursor.getColumnIndex(IngredienteUsuario.COLUMN_CANTIDAD)),
                cursor.getString(cursor.getColumnIndex(IngredienteUsuario.COLUMN_UNIDAD)),
                cursor.getString(cursor.getColumnIndex(IngredienteUsuario.COLUMN_UBICACION))
        );

        cursor.close();

        return ingredienteUsuario;
    }


    @SuppressLint("Range")
    public List<IngredienteUsuario> getIngredienteUsuarioPorUsuario(int idUsuario) {
        List<IngredienteUsuario> ingredientesUsuario = new ArrayList<>();

        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.query(IngredienteUsuario.TABLE_NAME,
                new String[]{IngredienteUsuario.COLUMN_ID, IngredienteUsuario.COLUMN_IDINGREDIENTE, IngredienteUsuario.COLUMN_IDUSUARIO,
                        IngredienteUsuario.COLUMN_CANTIDAD, IngredienteUsuario.COLUMN_UNIDAD, IngredienteUsuario.COLUMN_UBICACION,
                        IngredienteUsuario.COLUMN_FECHACADUCIDAD
                },
                IngredienteUsuario.COLUMN_IDUSUARIO + "=?",
                new String[]{String.valueOf(idUsuario)}, null, null, null, null);

        if (cursor.moveToFirst()) {
            do {
                IngredienteUsuario ingredienteUsuario = new IngredienteUsuario();
                ingredienteUsuario.setIdIngredienteUsuario(cursor.getInt(cursor.getColumnIndex(IngredienteUsuario.COLUMN_ID)));
                ingredienteUsuario.setIdIngrediente(cursor.getInt(cursor.getColumnIndex(IngredienteUsuario.COLUMN_IDINGREDIENTE)));
                ingredienteUsuario.setIdUsuario(cursor.getInt(cursor.getColumnIndex(IngredienteUsuario.COLUMN_IDUSUARIO)));
                ingredienteUsuario.setCantidad(cursor.getInt(cursor.getColumnIndex(IngredienteUsuario.COLUMN_CANTIDAD)));
                ingredienteUsuario.setUnidad(cursor.getString(cursor.getColumnIndex(IngredienteUsuario.COLUMN_UNIDAD)));
                ingredienteUsuario.setFechaCaducidad(cursor.getString(cursor.getColumnIndex(IngredienteUsuario.COLUMN_FECHACADUCIDAD)));
                ingredienteUsuario.setUbicacion(cursor.getString(cursor.getColumnIndex(IngredienteUsuario.COLUMN_UBICACION)));

                ingredientesUsuario.add(ingredienteUsuario);
            } while (cursor.moveToNext());
        }

        db.close();

        return ingredientesUsuario;
    }
    public int updateIngredienteUsuario(IngredienteUsuario ingredienteUsuario) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(IngredienteUsuario.COLUMN_ID, ingredienteUsuario.getIdIngredienteUsuario());
        values.put(IngredienteUsuario.COLUMN_IDINGREDIENTE, ingredienteUsuario.getIdIngrediente());
        values.put(IngredienteUsuario.COLUMN_IDUSUARIO, ingredienteUsuario.getIdUsuario());
        values.put(IngredienteUsuario.COLUMN_CANTIDAD, ingredienteUsuario.getCantidad());
        values.put(IngredienteUsuario.COLUMN_UNIDAD, ingredienteUsuario.getUnidad());
        values.put(IngredienteUsuario.COLUMN_FECHACADUCIDAD, ingredienteUsuario.getFechaCaducidad());
        values.put(IngredienteUsuario.COLUMN_UBICACION, ingredienteUsuario.getUbicacion());

        return db.update(IngredienteUsuario.TABLE_NAME, values, IngredienteUsuario.COLUMN_ID + " = ?",
                new String[]{String.valueOf(ingredienteUsuario.getIdIngredienteUsuario())});
    }

    public void deleteIngredienteUsuario(IngredienteUsuario ingredienteUsuario) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(IngredienteUsuario.TABLE_NAME, IngredienteUsuario.COLUMN_ID + " = ?",
                new String[]{String.valueOf(ingredienteUsuario.getIdIngredienteUsuario())});
        db.close();
    }



    //-----------------ALERTAS  -------------------------
    public long insertALerta(int idUsuario, int idIngredienteUsuario, String nombreIngrediente, String fechaCaducidad, String fechaNotificacion, int leido) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put(Alertas.COLUMN_IDUSUARIO, idUsuario);
        values.put(Alertas.COLUMN_IDINGREDIENTEUSUARIO, idIngredienteUsuario);
        values.put(Alertas.COLUMN_NOMBREINGREDIENTE, nombreIngrediente);
        values.put(Alertas.COLUMN_FECHACADUCIDAD, fechaCaducidad);
        values.put(Alertas.COLUMN_FECHANOTIFICACION, fechaNotificacion);
        values.put(Alertas.COLUMN_LEIDO, leido);


        long id = db.insert(Alertas.TABLE_NAME, null, values);

        db.close();

        return id;
    }

    public Alertas getAlerta(int id) {
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(Alertas.TABLE_NAME,
                new String[]{Alertas.COLUMN_ID, Alertas.COLUMN_IDUSUARIO, Alertas.COLUMN_IDINGREDIENTEUSUARIO,
                        Alertas.COLUMN_NOMBREINGREDIENTE, Alertas.COLUMN_FECHACADUCIDAD, Alertas.COLUMN_FECHANOTIFICACION,
                        Alertas.COLUMN_LEIDO
                },
                Alertas.COLUMN_ID + "=?",
                new String[]{String.valueOf(id)}, null, null, null, null);

        if (cursor != null )
            cursor.moveToFirst();

        @SuppressLint("Range")
        Alertas alerta = new Alertas(
                cursor.getInt(cursor.getColumnIndex(Alertas.COLUMN_ID)),
                cursor.getInt(cursor.getColumnIndex(Alertas.COLUMN_IDUSUARIO)),
                cursor.getInt(cursor.getColumnIndex(Alertas.COLUMN_IDINGREDIENTEUSUARIO)),
                cursor.getString(cursor.getColumnIndex(Alertas.COLUMN_NOMBREINGREDIENTE)),
                cursor.getString(cursor.getColumnIndex(Alertas.COLUMN_FECHACADUCIDAD)),
                cursor.getString(cursor.getColumnIndex(Alertas.COLUMN_FECHANOTIFICACION)),
                cursor.getInt(cursor.getColumnIndex(Alertas.COLUMN_LEIDO))
        );

        cursor.close();

        return alerta;
    }


    @SuppressLint("Range")
    public List<Alertas> getAlertasPorUsuario(int idUsuario) {
        List<Alertas> alertas = new ArrayList<>();

        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.query(Alertas.TABLE_NAME,
                new String[]{Alertas.COLUMN_ID, Alertas.COLUMN_IDUSUARIO, Alertas.COLUMN_IDINGREDIENTEUSUARIO,
                        Alertas.COLUMN_NOMBREINGREDIENTE, Alertas.COLUMN_FECHACADUCIDAD, Alertas.COLUMN_FECHANOTIFICACION,
                        Alertas.COLUMN_LEIDO
                },
                Alertas.COLUMN_IDUSUARIO + "=?",
                new String[]{String.valueOf(idUsuario)}, null, null, null, null);

        if (cursor.moveToFirst()) {
            do {
                Alertas alerta = new Alertas(
                        cursor.getInt(cursor.getColumnIndex(Alertas.COLUMN_ID)),
                        cursor.getInt(cursor.getColumnIndex(Alertas.COLUMN_IDUSUARIO)),
                        cursor.getInt(cursor.getColumnIndex(Alertas.COLUMN_IDINGREDIENTEUSUARIO)),
                        cursor.getString(cursor.getColumnIndex(Alertas.COLUMN_NOMBREINGREDIENTE)),
                        cursor.getString(cursor.getColumnIndex(Alertas.COLUMN_FECHACADUCIDAD)),
                        cursor.getString(cursor.getColumnIndex(Alertas.COLUMN_FECHANOTIFICACION)),
                        cursor.getInt(cursor.getColumnIndex(Alertas.COLUMN_LEIDO))
                );

                alertas.add(alerta);
            } while (cursor.moveToNext());
        }

        db.close();

        return alertas;
    }
    public int updateAlerta(Alertas alerta) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(Alertas.COLUMN_ID, alerta.getIdIngredienteUsuario());
        values.put(Alertas.COLUMN_IDUSUARIO, alerta.getIdUsuario());
        values.put(Alertas.COLUMN_IDINGREDIENTEUSUARIO, alerta.getIdIngredienteUsuario());
        values.put(Alertas.COLUMN_NOMBREINGREDIENTE, alerta.getNombreIngrediente());
        values.put(Alertas.COLUMN_FECHACADUCIDAD, alerta.getFechaCaducidad());
        values.put(Alertas.COLUMN_FECHANOTIFICACION, alerta.getFechaNotificacion());
        values.put(Alertas.COLUMN_LEIDO, alerta.getLeido());

        return db.update(Alertas.TABLE_NAME, values, Alertas.COLUMN_ID + " = ?",
                new String[]{String.valueOf(alerta.getIdAlerta())});
    }

    public void deleteIngredienteUsuario(Alertas alerta) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(Alertas.TABLE_NAME, Alertas.COLUMN_ID + " = ?",
                new String[]{String.valueOf(alerta.getIdAlerta())});
        db.close();
    }

}
