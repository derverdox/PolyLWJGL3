package de.verdox.polylwjgl3.gl.functions.gl;

import org.lwjgl.system.NativeType;

import java.nio.ShortBuffer;

public interface glColor3usv {

    /**
     * Unsafe version of: {@link #glColor3usv Color3usv}
     */
    void nglColor3usv(long v);

    /**
     * Pointer version of {@link #glColor3us Color3us}.
     *
     * @param v the color buffer
     * @see <a href="https://docs.gl/gl3/glColor">Reference Page</a> - <em>This function is deprecated and unavailable in the Core profile</em>
     */
    void glColor3usv(@NativeType("GLushort const *") ShortBuffer v);

    /**
     * Array version of: {@link #glColor3usv Color3usv}
     *
     * @see <a href="https://docs.gl/gl3/glColor">Reference Page</a> - <em>This function is deprecated and unavailable in the Core profile</em>
     */
    default void glColor3usv(@NativeType("GLushort const *") short[] v) {
        glColor3usv(ShortBuffer.wrap(v));
    }

}
