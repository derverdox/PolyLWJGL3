package de.verdox.polylwjgl3.gl.functions.gl;

import org.lwjgl.system.NativeType;

import java.nio.IntBuffer;

public interface glCreateFramebuffers {

    /**
     * Unsafe version of: {@link #glCreateFramebuffers CreateFramebuffers}
     *
     * @param n the number of framebuffer names to create
     */
    void nglCreateFramebuffers(int n, long framebuffers);

    /**
     * Returns {@code n} previously unused framebuffer names in {@code framebuffers}, each representing a new framebuffer object.
     *
     * @param framebuffers the buffer in which to store the framebuffer names
     * @see <a href="https://docs.gl/gl4/glCreateFramebuffers">Reference Page</a>
     */
    void glCreateFramebuffers(@NativeType("GLuint *") IntBuffer framebuffers);

    /**
     * Returns {@code n} previously unused framebuffer names in {@code framebuffers}, each representing a new framebuffer object.
     *
     * @see <a href="https://docs.gl/gl4/glCreateFramebuffers">Reference Page</a>
     */
    @NativeType("void")
    int glCreateFramebuffers();

    /**
     * Array version of: {@link #glCreateFramebuffers CreateFramebuffers}
     *
     * @see <a href="https://docs.gl/gl4/glCreateFramebuffers">Reference Page</a>
     */
    default void glCreateFramebuffers(@NativeType("GLuint *") int[] framebuffers) {
        glCreateFramebuffers(IntBuffer.wrap(framebuffers));
    }

}
