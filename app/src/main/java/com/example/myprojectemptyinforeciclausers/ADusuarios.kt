package com.example.myprojectemptyinforeciclausers

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView


class ADusuarios(
    private val lista: List<Usuarios>,
    private val listener: OnItemClickListener
) : RecyclerView.Adapter<ADusuarios.ViewHolder>() {


    interface OnItemClickListener {
        fun onEdit(usuarios: Usuarios)
        fun onDelete(usuarios: Usuarios)
    }


    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvId: TextView = view.findViewById(R.id.txvId)
        val tvNombreCompleto: TextView = view.findViewById(R.id.txtNombres)
        val tvGenero: TextView = view.findViewById(R.id.txvGenero)
        val tvTipoNumero: TextView = view.findViewById(R.id.txvCedula)
        val tvEdad: TextView = view.findViewById(R.id.txtEdad)
        val tvDireccion: TextView = view.findViewById(R.id.txtDireccion)
        val tvTelefono: TextView = view.findViewById(R.id.txtTelefono)




        val btnEditar: ImageButton = view.findViewById(R.id.btnEditar)
        val btnEliminar: ImageButton = view.findViewById(R.id.btnEliminar)
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.info_usuarios, parent, false)
        return ViewHolder(view)
    }


    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val e = lista[position]
        holder.tvId.text = "ID: ${e.id}"
        holder.tvNombreCompleto.text = "${e.nombre} ${e.apellido}"
        holder.tvGenero.text = "Género: ${e.genero}"


        holder.tvTipoNumero.text = "${e.tipoId}: ${e.numeroIde}"
        holder.tvEdad.text = "Edad: ${e.edad}"
        holder.tvTelefono.text = "Tel: ${e.telefono}"
        holder.tvDireccion.text = "Dir: ${e.direccion}"


        holder.btnEditar.setOnClickListener { listener.onEdit(e) }
        holder.btnEliminar.setOnClickListener { listener.onDelete(e) }
    }


    override fun getItemCount(): Int = lista.size
}