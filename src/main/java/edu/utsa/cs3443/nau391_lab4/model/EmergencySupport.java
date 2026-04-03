package edu.utsa.cs3443.nau391_lab4.model;
/**
 * Represents an entity capable of providing emergency assistance.
 *
 * Any class implementing this interface must define how
 * it deploys aid in response to a disaster or emergency.
 * @author Cameron Hall
 */
public interface EmergencySupport {

    /**
     * Deploys emergency aid.
     *
     * The implementation determines the type and manner
     * of aid deployment.
     */
    void deployAid();
}
