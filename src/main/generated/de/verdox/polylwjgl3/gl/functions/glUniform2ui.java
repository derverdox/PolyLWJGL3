package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glUniform2ui {

/**
 * <a href="https://docs.gl/es3/glUniform">Reference Page</a>
 */
    public void glUniform2ui(@NativeType("GLint") int location, @NativeType("GLuint") int v0, @NativeType("GLuint") int v1);

}
