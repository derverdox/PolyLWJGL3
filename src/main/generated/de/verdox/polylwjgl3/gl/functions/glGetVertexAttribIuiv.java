package de.verdox.polylwjgl3.gl.functions;

import java.nio.*;

import org.lwjgl.system.*;

public interface glGetVertexAttribIuiv {

    public void nglGetVertexAttribIuiv(int index, int pname, long params);

/**
 * <a href="https://docs.gl/es3/glGetVertexAttrib">Reference Page</a>
 */
    public void glGetVertexAttribIuiv(@NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("GLuint *") IntBuffer params);

/**
 * Array version of: {@link #glGetVertexAttribIuiv GetVertexAttribIuiv}
 *
 * @see <a href="https://docs.gl/es3/glGetVertexAttrib">Reference Page</a>
 */
    public void glGetVertexAttribIuiv(@NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("GLuint *") int[] params);

}
