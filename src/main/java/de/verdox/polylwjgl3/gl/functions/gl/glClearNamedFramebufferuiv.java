package de.verdox.polylwjgl3.gl.functions.gl;

import org.lwjgl.system.NativeType;

import java.nio.IntBuffer;

public interface glClearNamedFramebufferuiv {

    /**
     * Unsafe version of: {@link #glClearNamedFramebufferuiv ClearNamedFramebufferuiv}
     */
    void nglClearNamedFramebufferuiv(int framebuffer, int buffer, int drawbuffer, long value);

    /**
     * DSA version of {@link GL30C#glClearBufferuiv ClearBufferuiv}.
     *
     * @param framebuffer the framebuffer name
     * @param buffer      the buffer to clear. Must be:<br><table><tr><td>{@link GL11#GL_COLOR COLOR}</td></tr></table>
     * @param drawbuffer  the draw buffer to clear
     * @param value       a pointer to a four-element vector specifying R, G, B and A values to clear the buffer to
     * @see <a href="https://docs.gl/gl4/glClearFramebuffer">Reference Page</a>
     */
    void glClearNamedFramebufferuiv(@NativeType("GLuint") int framebuffer, @NativeType("GLenum") int buffer, @NativeType("GLint") int drawbuffer, @NativeType("GLint const *") IntBuffer value);

    /**
     * Array version of: {@link #glClearNamedFramebufferuiv ClearNamedFramebufferuiv}
     *
     * @see <a href="https://docs.gl/gl4/glClearFramebuffer">Reference Page</a>
     */
    default void glClearNamedFramebufferuiv(@NativeType("GLuint") int framebuffer, @NativeType("GLenum") int buffer, @NativeType("GLint") int drawbuffer, @NativeType("GLint const *") int[] value) {
        glClearNamedFramebufferuiv(framebuffer, buffer, drawbuffer, IntBuffer.wrap(value));
    }

}
