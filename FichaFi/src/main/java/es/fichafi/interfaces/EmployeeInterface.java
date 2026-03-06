/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package es.fichafi.interfaces;

import java.util.List;

import es.fichafi.entities.Employee;

/**
 *
 * Interfaz de acciones para gestionar los Empleados.
 */
public interface EmployeeInterface extends GenericInterface<Employee>
    {
        /**
         * Añadir un Empleado.
         *
         * @param employee - El Empleado a añadir.
         */
        @Override
        void add(Employee employee);

        /**
         * Añadir un Empleado por su ID.
         *
         * @param ID - El ID del Empleado a añadir.
         */
        @Override
        void addByID(Long ID);

        /**
         * Quitar un Empleado.
         *
         * @param employee - El Empleado a eliminar.
         */
        @Override
        void remove(Employee employee);

        /**
         * Quitar un Empleado por su ID.
         *
         * @param ID - El ID del Empleado a eliminar.
         */
        @Override
        void removeByID(Long ID);

        /**
         * Obtener un Empleado por medio de su ID.
         *
         * @param ID - El ID del Empleado.
         * @return - El Empleado correspondiente al ID.
         */
        @Override
        Employee getByID(Long ID);

        /**
         * Obtener la lista con todos los Empleados.
         *
         * @return - La lista con todos los Empleados.
         */
        @Override
        List<Employee> getAll();

        /**
         * Obtener la lista con los Empleados que cumplan la condición del parámetro.
         *
         * @param atrib - La condición a cumplir.
         * @param value - El valor de la condición.
         * @return - La lista con todos los Empleados que cumplan dicha condición.
         */
        @Override
        List<Employee> getBy(String atrib, String value);
    }