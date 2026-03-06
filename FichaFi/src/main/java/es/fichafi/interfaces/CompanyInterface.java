/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package es.fichafi.interfaces;

import java.util.List;

import es.fichafi.entities.Company;

/**
 *
 * Interfaz de acciones para gestionar las Compañías.
 */
public interface CompanyInterface extends GenericInterface<Company>
    {
        /**
         * Añadir una Compañía.
         *
         * @param company - La Compañía a añadir.
         */
        @Override
        void add(Company company);

        /**
         * Añadir una Compañía por su ID.
         *
         * @param ID - El ID de la Compañía a añadir.
         */
        @Override
        void addByID(Long ID);

        /**
         * Quitar una Compañía.
         *
         * @param company - La Compañía a eliminar.
         */
        @Override
        void remove(Company company);

        /**
         * Quitar una Compañía por su ID.
         *
         * @param ID - El ID de la Compañía a eliminar.
         */
        @Override
        void removeByID(Long ID);

        /**
         * Obtener una Compañía por medio de su ID.
         *
         * @param ID - El ID de la Compañía.
         * @return - La Compañía correspondiente al ID.
         */
        @Override
        Company getByID(Long ID);

        /**
         * Obtener la lista con todas las Compañías.
         *
         * @return - La lista con todas las Compañías.
         */
        @Override
        List<Company> getAll();

        /**
         * Obtener la lista con las Compañías que cumplan la condición del parámetro.
         *
         * @param atrib - La condición a cumplir.
         * @param value - El valor de la condición.
         * @return - La lista con todas las Compañías que cumplan dicha condición.
         */
        @Override
        List<Company> getBy(String atrib, String value);
    }