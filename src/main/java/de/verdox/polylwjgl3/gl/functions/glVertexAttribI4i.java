package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glVertexAttribI4i {

/**
 * <a href="https://docs.gl/es3/glVertexAttrib">Reference Page</a>
 */
    public void glVertexAttribI4i(@NativeType("GLuint") int index, @NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLint") int z, @NativeType("GLint") int w);

}
