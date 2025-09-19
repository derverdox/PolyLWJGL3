package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glFramebufferTextureLayer {

/**
 * <a href="https://docs.gl/es3/glFramebufferTextureLayer">Reference Page</a>
 */
    public void glFramebufferTextureLayer(@NativeType("GLenum") int target, @NativeType("GLenum") int attachment, @NativeType("GLuint") int texture, @NativeType("GLint") int level, @NativeType("GLint") int layer);

}
