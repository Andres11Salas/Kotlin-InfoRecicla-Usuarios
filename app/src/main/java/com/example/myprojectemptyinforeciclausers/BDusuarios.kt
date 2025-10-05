package com.example.myprojectemptyinforeciclausers

import android.content.Context
import android.content.ContentValues
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import kotlin.Int

class BDusuarios(context: Context): SQLiteOpenHelper(context, "DbUsuarios.db", null, 1) {
    override fun onCreate(db: SQLiteDatabase?) {

        val create = """
        CREATE TABLE tblUsaurios(
            apeid: Int NOT NULL DEFAULT 'uuid()',
            apecorreo: STRING NOT NULL,
            apepassword: STRING NOT NULL,
            aperemember_token: STRING DEFAULT NULL,
            apeemail_verified_at: TIMESTAMP DEFAULT NULL,
            apenombre: STRING NOT NULL,
            apeapellido: STRING NOT NULL,
            aperol: ENUM['Ciudadano', 'GestorECA', 'Administrador'] NOT NULL,
            apetipo_documento: ENUM['Cédula de Ciudadania', 'Cédula de Extranjería', 'Tarjeta de Identidad', 'Pasaporte'] NOT NULL,
            apenumero_documento: STRING DEFAULT NULL,
            apetelefono: STRING DEFAULT NULL,
            aperecibe_notificaciones: BOOLEAN NOT NULL DEFAULT 1,
            apefecha_nacimiento: DATE DEFAULT NULL,
            apeavatar_url: STRING DEFAULT NULL,
            apenombre_usuario: STRING DEFAULT NULL,
            apegenero: ENUM<'Masculino', 'Femenino', 'Otro'> DEFAULT NULL,
            apelocalidad: STRING DEFAULT NULL,
            apeestado: ENUM['activo', 'inactivo', 'bloqueado'] NOT NULL DEFAULT 'activo',
            apecreado: DATETIME NOT NULL DEFAULT current_timestamp(),
            apeactualizado: DATETIME NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp()
        )
        """.trimIndent()
        db?.execSQL(create)
    }

    override fun onUpgrade(
        db: SQLiteDatabase?,
        oldVersion: Int,
        newVersion: Int
    ) {
        db?.execSQL("DROP TABLE IF EXISTS tblUsuarios")
        onCreate(db)
    }

    //insercion de registros
    fun insertar(
        id: Int NOT NULL DEFAULT 'uuid()',
        correo: String,
        password: String,
        remember_token: String,
        email_verified_at: Timestamp,
        nombre: String,
        apellido: String,
        rol: Enum['Ciudadano', 'GestorECA', 'Administrador'],
        tipo_documento: Enum['Cédula de Ciudadania', 'Cédula de Extranjería', 'Tarjeta de Identidad', 'Pasaporte'] NOT NULL,
        numero_documento: String,
        telefono: String,
        recibe_notificaciones: Boolean,
        fecha_nacimiento: Date,
        avatar_url: String,
        nombre_usuario: String,
        genero: Enum<'Masculino', 'Femenino', 'Otro'>,
        localidad: String,
        estado: Enum['activo', 'inactivo', 'bloqueado'],
        creado: DateTime,
        actualizado: DateTime
    ): Long {

        val db = writableDatabase
        val cv = ContentValues().apply {
            put("id", id)
            put("correo", correo)
            put("password", password)
            put("remember_token", remember_token)
            put("email_verified_at", email_verified_at)
            put("nombre", nombre)
            put("apellido", apellido)
            put("rol", rol)
            put("tipo_documento", tipo_documento)
            put("numero_documento", numero_documento)
            put("telefono", telefono)
            put("recibe_notificaciones", recibe_notificaciones)
            put("fecha_nacimiento", fecha_nacimiento)
            put("avatar_url", avatar_url)
            put("nombre_usuario", nombre_usuario)
            put("genero", genero)
            put("localidad", localidad)
            put("estado", estado)
            put("creado", creado)
            put("actualizado", actualizado)
        }
        val id = db.insert("tblUsuarios", null, cv)
        db.close()
        return id
    }

    //listar los aprendices
    fun listar(): List<Usuarios> {
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM tblUsuarios", null)

        val lista = mutableListOf<Usuarios>()

        while (cursor.moveToFirst()) {
            lista.add(
                Usuarios(
                    id = cursor.getString(0),
                    correo = cursor.getString(1),
                    password = cursor.getString(2),
                    remember_token = cursor.getString(3),
                    email_verified_at = cursor.getTimeStamp(4),
                    nombre = cursor.getString(5),
                    apellido = cursor.getString(6),
                    rol = cursor.getEnum(7),
                    tipo_documento = cursor.getEnum(8),
                    numero_documento = cursor.getString(9),
                    telefono = cursor.getString(10),
                    recibe_notificaciones = cursor.getTinyint(11),
                    fecha_nacimiento = cursor.getDate(12),
                    avatar_url = cursor.getString(13),
                    nombre_usuario = cursor.getString(14),
                    genero = cursor.getEnum(15),
                    localidad = cursor.getString(16),
                    estado = cursor.getEnum(17),
                    creado = cursor.getDatetime(18),
                    actualizado = cursor.getDatetime(19)
                )
            )
        }
        cursor.close()
        return lista
    }

    //actualizar
    fun editar(id: Int, correo: String, password: String, remember_token: String, email_verified_at: Timestamp, nombre: String, apellido: String, rol: Enum['Ciudadano', 'GestorECA', 'Administrador'], tipo_documento: Enum['Cédula de Ciudadania', 'Cédula de Extranjería', 'Tarjeta de Identidad', 'Pasaporte'] NOT NULL, numero_documento: String, telefono: String, recibe_notificaciones: Boolean, fecha_nacimiento: Date, avatar_url: String, nombre_usuario: String, genero: Enum<'Masculino', 'Femenino', 'Otro'>, localidad: String, estado: Enum['activo', 'inactivo', 'bloqueado'], creado: DateTime, actualizado: DateTime): Int {

        val db = writableDatabase
        val values = ContentValues().apply {
            put("correo", correo)
            put("password", password)
            put("remember_token", remember_token)
            put("email_verified_at", email_verified_at)
            put("nombre", nombre)
            put("apellido", apellido)
            put("rol", rol)
            put("tipo_documento", tipo_documento)
            put("numero_documento", numero_documento)
            put("telefono", telefono)
            put("recibe_notificaciones", recibe_notificaciones)
            put("fecha_nacimiento", fecha_nacimiento)
            put("avatar_url", avatar_url)
            put("nombre_usuario", nombre_usuario)
            put("genero", genero)
            put("localidad", localidad)
            put("estado", estado)
            put("creado", creado)
            put("actualizado", actualizado)
        }
        return db.update("tblUsuarios", values, "id=?", arrayOf(id.toString()))
    }

    //eliminar

    fun eliminar(id: Int): Int {
        val db = writableDatabase
        return db.delete("tblUsuarios", "id=?", arrayOf(id.toString()))
    }

}