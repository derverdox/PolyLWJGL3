package de.verdox.polylwjgl3.gl.functions.gl;

import org.lwjgl.system.NativeType;

import java.nio.FloatBuffer;

public interface glClearNamedFramebufferfv {

    /**
     * Unsafe version of: {@link #glClearNamedFramebufferfv ClearNamedFramebufferfv}
     */
    void nglClearNamedFramebufferfv(int framebuffer, int buffer, int drawbuffer, long value);

    /**
     * DSA version of {@link GL30C#glClearBufferfv ClearBufferfv}.
     *
     * @param framebuffer the framebuffer name
     * @param buffer      the buffer to clear. One of:<br><table><tr><td>{@link GL11#GL_COLOR COLOR}</td><td>{@link GL11#GL_DEPTH DEPTH}</td></tr></table>
     * @param drawbuffer  the draw buffer to clear
     * @param value       for color buffers, a pointer to a four-element vector specifying R, G, B and A values to clear the buffer to. For depth buffers, a pointer to a
     *                    single depth value to clear the buffer to.
     * @see <a href="https://docs.gl/gl4/glClearFramebuffer">Reference Page</a>
     */
    void glClearNamedFramebufferfv(@NativeType("GLuint") int framebuffer, @NativeType("GLenum") int buffer, @NativeType("GLint") int drawbuffer, @NativeType("GLfloat const *") FloatBuffer value);

    /**
     * Array version of: {@link #glClearNamedFramebufferfv ClearNamedFramebufferfv}
     *
     * @see <a href="https://docs.gl/gl4/glClearFramebuffer">Reference Page</a>
     */
    default void glClearNamedFramebufferfv(@NativeType("GLuint") int framebuffer, @NativeType("GLenum") int buffer, @NativeType("GLint") int drawbuffer, @NativeType("GLfloat const *") float[] value) {
        glClearNamedFramebufferfv(framebuffer, buffer, drawbuffer, FloatBuffer.wrap(value));
    }

}
