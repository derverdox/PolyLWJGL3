package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glGetVertexAttribIui {

/**
 * <a href="https://docs.gl/es3/glGetVertexAttrib">Reference Page</a>
 */
@NativeType("void")
    public int glGetVertexAttribIui(@NativeType("GLuint") int index, @NativeType("GLenum") int pname);

}
