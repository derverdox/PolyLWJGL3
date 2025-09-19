package de.verdox.polylwjgl3.gl.functions.gl;

import org.lwjgl.system.NativeType;

import java.nio.DoubleBuffer;

public interface glColor4dv {

    /**
     * Unsafe version of: {@link #glColor4dv Color4dv}
     */
    void nglColor4dv(long v);

    /**
     * Pointer version of {@link #glColor4d Color4d}.
     *
     * @param v the color buffer
     * @see <a href="https://docs.gl/gl3/glColor">Reference Page</a> - <em>This function is deprecated and unavailable in the Core profile</em>
     */
    void glColor4dv(@NativeType("GLdouble const *") DoubleBuffer v);

    /**
     * Array version of: {@link #glColor4dv Color4dv}
     *
     * @see <a href="https://docs.gl/gl3/glColor">Reference Page</a> - <em>This function is deprecated and unavailable in the Core profile</em>
     */
    default void glColor4dv(@NativeType("GLdouble const *") double[] v) {
        glColor4dv(DoubleBuffer.wrap(v));
    }

}
