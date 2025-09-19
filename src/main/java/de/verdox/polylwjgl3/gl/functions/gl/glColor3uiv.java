package de.verdox.polylwjgl3.gl.functions.gl;

import org.lwjgl.system.NativeType;

import java.nio.IntBuffer;

public interface glColor3uiv {

    /**
     * Unsafe version of: {@link #glColor3uiv Color3uiv}
     */
    void nglColor3uiv(long v);

    /**
     * Pointer version of {@link #glColor3ui Color3ui}.
     *
     * @param v the color buffer
     * @see <a href="https://docs.gl/gl3/glColor">Reference Page</a> - <em>This function is deprecated and unavailable in the Core profile</em>
     */
    void glColor3uiv(@NativeType("GLuint const *") IntBuffer v);

    /**
     * Array version of: {@link #glColor3uiv Color3uiv}
     *
     * @see <a href="https://docs.gl/gl3/glColor">Reference Page</a> - <em>This function is deprecated and unavailable in the Core profile</em>
     */
    default void glColor3uiv(@NativeType("GLuint const *") int[] v) {
        glColor3uiv(IntBuffer.wrap(v));
    }

}
