package com.example.agendacontactos

fun main()
{
    val agenda = Agenda();
    var opcion: Int;

    do
    {
        println("Agenda");
        println("1. Añadir contacto");
        println("2. Mostrar todos los contactos");
        println("3. Busca contacto");
        println("4. Salir");
        println("Elige una opción: ");
        opcion = readln().toIntOrNull()?:0;

        when (opcion)
        {
            1 ->
            {
                println("Ingresa el nombre: ");
                val nombre = readln();
                println("Ingresa el teléfono: ");
                val telefono = readln();
                agenda.agregarcontacto(nombre, telefono);
            }
            2 ->
            {
                agenda.mostrarContactos();
            }
            3 ->
            {
                println("Ingresa el nombre a buscar: ");
                val nombre = readln();
                val contacto = agenda.buscarcontacto(nombre);
                if(contacto !=null)
                {
                    println("Contacto encontrado ${contacto.nombre} - ${contacto.telefono} ");
                }
                else
                {
                    println("No se encontró nada ");
                }
            }
            4 ->
            {
                println("Salir");
            }

        }
    }
    while (opcion!=4)
}

class Agenda
{
    private val contactos=mutableListOf<Contacto>();

    fun agregarcontacto(nombre :String, telefono: String)
    {
        val nuevo = Contacto(nombre, telefono);
        contactos.add(nuevo);
        println("SE agregó el contacto");
    }
    fun mostrarContactos()
    {
        if (contactos.isEmpty())
        {
            println("No hay cntactos en la agenda");
        }
        else
        {
            println("Listas de contactos:");
            contactos.forEachIndexed { index, contacto -> println("${index + 1}.${contacto.nombre}-${contacto.telefono}")
            };
        }
    }

    fun buscarcontacto(nombre: String): Contacto?
    {
        return contactos.find{it.nombre.equals(nombre,true)};
    }
}
