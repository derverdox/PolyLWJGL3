package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glUniform1ui {

/**
 * <a href="https://docs.gl/es3/glUniform">Reference Page</a>
 */
    public void glUniform1ui(@NativeType("GLint") int location, @NativeType("GLuint") int v0);

}
