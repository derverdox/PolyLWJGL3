package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glClearBufferfi {

/**
 * <a href="https://docs.gl/es3/glClearBufferfi">Reference Page</a>
 */
    public void glClearBufferfi(@NativeType("GLenum") int buffer, @NativeType("GLint") int drawbuffer, @NativeType("GLfloat") float depth, @NativeType("GLint") int stencil);

}
