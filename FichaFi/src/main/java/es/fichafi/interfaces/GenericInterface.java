/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package es.fichafi.interfaces;

import java.util.List;

/**
 * Interfaz genérica para operaciones CRUD.
 *
 * @param <T> - El tipo de Objeto con el que trabaja la interfaz
 */
public interface GenericInterface<T>
    {
        /**
         * Añadir un Objeto pasado por parámetro.
         *
         * @param objeto - El Objeto a añadir.
         */
        void add(T objeto);

        /**
         * Añadir un Objeto por ID.
         *
         * @param ID - El ID del Objeto a añadir.
         */
        void addByID(Long ID);

        /**
         * Quitar un Objeto por parámetro.
         *
         * @param objeto - El Objeto a eliminar.
         */
        void remove(T objeto);

        /**
         * Quitar un Objeto por ID.
         *
         * @param ID - El ID del Objeto a quitar.
         */
        void removeByID(Long ID);

        /**
         * Obtener un Objeto por medio de su ID.
         *
         * @param ID - El ID del Objeto.
         * @return el Objeto en cuestión.
         */
        T getByID(Long ID);

        /**
         * Obtener la lista con todos los Objetos.
         *
         * @return - La lista con todos los Objetos.
         */
        List<T> getAll();

        /**
         * Obtener la lista con los Objetos que cumplan la condición del parámetro.
         *
         * @param atrib - La condición a cumplir.
         * @param value - El valor de la condicion.
         * @return - La lista con todos los Objetos que cumplan dicha condicion.
         */
        List<T> getBy(String atrib, String value);
    }