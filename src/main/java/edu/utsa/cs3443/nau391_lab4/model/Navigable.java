package edu.utsa.cs3443.nau391_lab4.model;
/**
 * Represents an entity capable of navigating
 * to a specified destination at a given speed.
 *
 * Classes implementing this interface must define
 * how navigation behavior is handled.
 *
 * @author Cameron Hall
 */
public interface Navigable {

    /**
     * Navigates the entity to a specified destination.
     *
     * @param destination the target location
     * @param speed the speed at which to travel
     */
    void navigateTo(String destination, double speed);
}
