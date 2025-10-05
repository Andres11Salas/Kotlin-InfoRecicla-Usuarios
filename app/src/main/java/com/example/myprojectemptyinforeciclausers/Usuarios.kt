package com.example.myprojectemptyinforeciclausers

import java.util.Date

data class Usuarios (
    val id: Int,
    val correo: String,
    val password:String,
    val remember_token,
    val email_verified_at:
    val nombre: String,
    val apellido: String,
    val rol: Enum['Ciudadano', 'GestorECA', 'Administrador'],
    val tipo_documento: Enum['Cédula de Ciudadania', 'Cédula de Extranjería', 'Tarjeta de Identidad', 'Pasaporte'],
    val numero_documento: String,
    val telefono: String,
    val recibe_notificaciones: Boolean,
    val fecha_nacimiento: Date,
    val avatar_url: String,
    val nombre_usuario: String,
    val genero: Enum<'Masculino', 'Femenino', 'Otro'>,
    val localidad: String,
    val estado: Enum['activo', 'inactivo', 'bloqueado'],
    val creado: DateTime,
    val actualizado: DateTime
    )
