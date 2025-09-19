package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glGetQueryObjectui {

/**
 * <a href="https://docs.gl/es3/glGetQueryObject">Reference Page</a>
 */
@NativeType("void")
    public int glGetQueryObjectui(@NativeType("GLuint") int id, @NativeType("GLenum") int pname);

}
