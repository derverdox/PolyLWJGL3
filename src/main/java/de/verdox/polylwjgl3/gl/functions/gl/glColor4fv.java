package de.verdox.polylwjgl3.gl.functions.gl;

import org.lwjgl.system.NativeType;

import java.nio.FloatBuffer;

public interface glColor4fv {

    /**
     * Unsafe version of: {@link #glColor4fv Color4fv}
     */
    void nglColor4fv(long v);

    /**
     * Pointer version of {@link #glColor4f Color4f}.
     *
     * @param v the color buffer
     * @see <a href="https://docs.gl/gl3/glColor">Reference Page</a> - <em>This function is deprecated and unavailable in the Core profile</em>
     */
    void glColor4fv(@NativeType("GLfloat const *") FloatBuffer v);

    /**
     * Array version of: {@link #glColor4fv Color4fv}
     *
     * @see <a href="https://docs.gl/gl3/glColor">Reference Page</a> - <em>This function is deprecated and unavailable in the Core profile</em>
     */
    default void glColor4fv(@NativeType("GLfloat const *") float[] v) {
        glColor4fv(FloatBuffer.wrap(v));
    }

}
