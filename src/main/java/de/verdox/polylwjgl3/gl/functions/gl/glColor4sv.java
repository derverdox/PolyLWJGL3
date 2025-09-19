package de.verdox.polylwjgl3.gl.functions.gl;

import org.lwjgl.system.NativeType;

import java.nio.ShortBuffer;

public interface glColor4sv {

    /**
     * Unsafe version of: {@link #glColor4sv Color4sv}
     */
    void nglColor4sv(long v);

    /**
     * Pointer version of {@link #glColor4s Color4s}.
     *
     * @param v the color buffer
     * @see <a href="https://docs.gl/gl3/glColor">Reference Page</a> - <em>This function is deprecated and unavailable in the Core profile</em>
     */
    void glColor4sv(@NativeType("GLshort const *") ShortBuffer v);

    /**
     * Array version of: {@link #glColor4sv Color4sv}
     *
     * @see <a href="https://docs.gl/gl3/glColor">Reference Page</a> - <em>This function is deprecated and unavailable in the Core profile</em>
     */
    default void glColor4sv(@NativeType("GLshort const *") short[] v) {
        glColor4sv(ShortBuffer.wrap(v));
    }

}
