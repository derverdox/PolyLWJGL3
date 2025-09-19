package de.verdox.polylwjgl3.gl.functions.gl;

import org.lwjgl.system.NativeType;

import java.nio.ShortBuffer;

public interface glColor4usv {

    /**
     * Unsafe version of: {@link #glColor4usv Color4usv}
     */
    void nglColor4usv(long v);

    /**
     * Pointer version of {@link #glColor4us Color4us}.
     *
     * @param v the color buffer
     * @see <a href="https://docs.gl/gl3/glColor">Reference Page</a> - <em>This function is deprecated and unavailable in the Core profile</em>
     */
    void glColor4usv(@NativeType("GLushort const *") ShortBuffer v);

    /**
     * Array version of: {@link #glColor4usv Color4usv}
     *
     * @see <a href="https://docs.gl/gl3/glColor">Reference Page</a> - <em>This function is deprecated and unavailable in the Core profile</em>
     */
    default void glColor4usv(@NativeType("GLushort const *") short[] v) {
        glColor4usv(ShortBuffer.wrap(v));
    }

}
