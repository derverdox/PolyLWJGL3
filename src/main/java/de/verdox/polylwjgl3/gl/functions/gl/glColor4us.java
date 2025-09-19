package de.verdox.polylwjgl3.gl.functions.gl;

import org.lwjgl.system.NativeType;

public interface glColor4us {

    /**
     * Unsigned short version of {@link #glColor4b Color4b}
     *
     * @param red   the red component of the current color
     * @param green the green component of the current color
     * @param blue  the blue component of the current color
     * @param alpha the alpha component of the current color
     * @see <a href="https://docs.gl/gl3/glColor">Reference Page</a> - <em>This function is deprecated and unavailable in the Core profile</em>
     */
    void glColor4us(@NativeType("GLushort") short red, @NativeType("GLushort") short green, @NativeType("GLushort") short blue, @NativeType("GLushort") short alpha);

}
