package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glGetVertexAttribIi {

/**
 * <a href="https://docs.gl/es3/glGetVertexAttrib">Reference Page</a>
 */
@NativeType("void")
    public int glGetVertexAttribIi(@NativeType("GLuint") int index, @NativeType("GLenum") int pname);

}
