package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glProgramParameteri {

/**
 * <a href="https://docs.gl/es3/glProgramParameteri">Reference Page</a>
 */
    public void glProgramParameteri(@NativeType("GLuint") int program, @NativeType("GLenum") int pname, @NativeType("GLint") int value);

}
