package de.verdox.polylwjgl3.gl.functions.gl;

import org.lwjgl.system.NativeType;

import java.nio.IntBuffer;

public interface glCreateRenderbuffers {

    /**
     * Unsafe version of: {@link #glCreateRenderbuffers CreateRenderbuffers}
     *
     * @param n the number of renderbuffer names to create
     */
    void nglCreateRenderbuffers(int n, long renderbuffers);

    /**
     * Returns {@code n} previously unused renderbuffer names in {@code renderbuffers}, each representing a new renderbuffer object.
     *
     * @param renderbuffers the buffer in which to store the created renderbuffer names
     * @see <a href="https://docs.gl/gl4/glCreateRenderbuffers">Reference Page</a>
     */
    void glCreateRenderbuffers(@NativeType("GLuint *") IntBuffer renderbuffers);

    /**
     * Returns {@code n} previously unused renderbuffer names in {@code renderbuffers}, each representing a new renderbuffer object.
     *
     * @see <a href="https://docs.gl/gl4/glCreateRenderbuffers">Reference Page</a>
     */
    @NativeType("void")
    int glCreateRenderbuffers();

    /**
     * Array version of: {@link #glCreateRenderbuffers CreateRenderbuffers}
     *
     * @see <a href="https://docs.gl/gl4/glCreateRenderbuffers">Reference Page</a>
     */
    default void glCreateRenderbuffers(@NativeType("GLuint *") int[] renderbuffers) {
        glCreateRenderbuffers(IntBuffer.wrap(renderbuffers));
    }

}
