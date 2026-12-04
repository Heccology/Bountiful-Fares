package net.hecco.bountifulfares.registry.util;

import net.minecraft.client.gui.Gui;

public class BFHeartTypes
{
    static {
        Gui.HeartType.values();
    }

    public static Gui.HeartType BF_RESTORATION;
    public static Gui.HeartType BF_SUSTENTATION;

    /*
        To add a new heart overlay sprite, simply create a new 'public static' like the commented out code shows.
        GuiHeartsMixin has more info on this process - you'll reference your new variable there.
    */
}
