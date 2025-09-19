package de.verdox.polylwjgl3.gl.functions.gl;

import org.lwjgl.system.NativeType;

public interface glCheckNamedFramebufferStatus {

    /**
     * DSA version of {@link GL30C#glCheckFramebufferStatus CheckFramebufferStatus}.
     *
     * @param framebuffer the framebuffer name
     * @param target      the target of the framebuffer completeness check. One of:<br><table><tr><td>{@link GL30#GL_FRAMEBUFFER FRAMEBUFFER}</td><td>{@link GL30#GL_READ_FRAMEBUFFER READ_FRAMEBUFFER}</td><td>{@link GL30#GL_DRAW_FRAMEBUFFER DRAW_FRAMEBUFFER}</td></tr></table>
     * @see <a href="https://docs.gl/gl4/glCheckFramebufferStatus">Reference Page</a>
     */
    @NativeType("GLenum")
    int glCheckNamedFramebufferStatus(@NativeType("GLuint") int framebuffer, @NativeType("GLenum") int target);

}
