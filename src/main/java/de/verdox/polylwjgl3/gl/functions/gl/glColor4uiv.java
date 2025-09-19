package de.verdox.polylwjgl3.gl.functions.gl;

import org.lwjgl.system.NativeType;

import java.nio.IntBuffer;

public interface glColor4uiv {

    /**
     * Unsafe version of: {@link #glColor4uiv Color4uiv}
     */
    void nglColor4uiv(long v);

    /**
     * Pointer version of {@link #glColor4ui Color4ui}.
     *
     * @param v the color buffer
     * @see <a href="https://docs.gl/gl3/glColor">Reference Page</a> - <em>This function is deprecated and unavailable in the Core profile</em>
     */
    void glColor4uiv(@NativeType("GLuint const *") IntBuffer v);

    /**
     * Array version of: {@link #glColor4uiv Color4uiv}
     *
     * @see <a href="https://docs.gl/gl3/glColor">Reference Page</a> - <em>This function is deprecated and unavailable in the Core profile</em>
     */
    default void glColor4uiv(@NativeType("GLuint const *") int[] v) {
        glColor4uiv(IntBuffer.wrap(v));
    }

}
