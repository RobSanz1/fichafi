/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package es.fichafi.interfaces;

import java.util.List;

import es.fichafi.entities.Log;

/**
 *
 * Interfaz de acciones para gestionar las Fichas (Logs).
 */
public interface LogInterface extends GenericInterface<Log>
    {
        /**
         * Añadir una Ficha.
         *
         * @param log - La Ficha a añadir.
         */
        @Override
        void add(Log log);

        /**
         * Añadir una Ficha por su ID.
         *
         * @param ID - El ID de la Ficha a añadir.
         */
        @Override
        void addByID(Long ID);

        /**
         * Quitar una Ficha.
         *
         * @param log - La Ficha a eliminar.
         */
        @Override
        void remove(Log log);

        /**
         * Quitar una Ficha por su ID.
         *
         * @param ID - El ID de la Ficha a eliminar.
         */
        @Override
        void removeByID(Long ID);

        /**
         * Obtener una Ficha por medio de su ID.
         *
         * @param ID - El ID de la Ficha.
         * @return - La Ficha correspondiente al ID.
         */
        @Override
        Log getByID(Long ID);

        /**
         * Obtener la lista con todas las Fichas.
         *
         * @return - La lista con todas las Fichas.
         */
        @Override
        List<Log> getAll();

        /**
         * Obtener la lista con las Fichas que cumplan la condición del parámetro.
         *
         * @param atrib - La condición a cumplir.
         * @param value - El valor de la condición.
         * @return - La lista con todas las Fichas que cumplan dicha condición.
         */
        @Override
        List<Log> getBy(String atrib, String value);
    }
