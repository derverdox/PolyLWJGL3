package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glGetUniformui {

/**
 * <a href="https://docs.gl/es3/glGetUniform">Reference Page</a>
 */
@NativeType("void")
    public int glGetUniformui(@NativeType("GLuint") int program, @NativeType("GLint") int location);

}
