package de.verdox.polylwjgl3.gl.functions.gl;

import org.lwjgl.system.NativeType;

import java.nio.IntBuffer;

public interface glCreateVertexArrays {

    /**
     * Unsafe version of: {@link #glCreateVertexArrays CreateVertexArrays}
     *
     * @param n the number of vertex array object names to create
     */
    void nglCreateVertexArrays(int n, long arrays);

    /**
     * Returns {@code n} previously unused vertex array object names in {@code arrays}.
     *
     * @param arrays the buffer in which to return the created vertex array object names
     * @see <a href="https://docs.gl/gl4/glCreateVertexArrays">Reference Page</a>
     */
    void glCreateVertexArrays(@NativeType("GLuint *") IntBuffer arrays);

    /**
     * Returns {@code n} previously unused vertex array object names in {@code arrays}.
     *
     * @see <a href="https://docs.gl/gl4/glCreateVertexArrays">Reference Page</a>
     */
    @NativeType("void")
    int glCreateVertexArrays();

    /**
     * Array version of: {@link #glCreateVertexArrays CreateVertexArrays}
     *
     * @see <a href="https://docs.gl/gl4/glCreateVertexArrays">Reference Page</a>
     */
    default void glCreateVertexArrays(@NativeType("GLuint *") int[] arrays) {
        glCreateVertexArrays(IntBuffer.wrap(arrays));
    }

}
