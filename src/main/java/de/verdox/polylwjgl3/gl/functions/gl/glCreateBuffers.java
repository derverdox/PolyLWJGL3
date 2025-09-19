package de.verdox.polylwjgl3.gl.functions.gl;

import org.lwjgl.system.NativeType;

import java.nio.IntBuffer;

public interface glCreateBuffers {

    /**
     * Unsafe version of: {@link #glCreateBuffers CreateBuffers}
     *
     * @param n the number of buffer names to create
     */
    void nglCreateBuffers(int n, long buffers);

    /**
     * Returns {@code n} previously unused buffer names in {@code buffers}, each representing a new buffer object initialized as if it had been bound to an
     * unspecified target.
     *
     * @param buffers the buffer in which to return the names
     * @see <a href="https://docs.gl/gl4/glCreateBuffers">Reference Page</a>
     */
    void glCreateBuffers(@NativeType("GLuint *") IntBuffer buffers);

    /**
     * Returns {@code n} previously unused buffer names in {@code buffers}, each representing a new buffer object initialized as if it had been bound to an
     * unspecified target.
     *
     * @see <a href="https://docs.gl/gl4/glCreateBuffers">Reference Page</a>
     */
    @NativeType("void")
    int glCreateBuffers();

    /**
     * Array version of: {@link #glCreateBuffers CreateBuffers}
     *
     * @see <a href="https://docs.gl/gl4/glCreateBuffers">Reference Page</a>
     */
    default void glCreateBuffers(@NativeType("GLuint *") int[] buffers) {
        glCreateBuffers(IntBuffer.wrap(buffers));
    }

}
