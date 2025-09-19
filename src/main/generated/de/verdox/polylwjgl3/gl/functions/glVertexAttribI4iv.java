package de.verdox.polylwjgl3.gl.functions;

import java.nio.*;

import org.lwjgl.system.*;

public interface glVertexAttribI4iv {

    public void nglVertexAttribI4iv(int index, long v);

/**
 * <a href="https://docs.gl/es3/glVertexAttrib">Reference Page</a>
 */
    public void glVertexAttribI4iv(@NativeType("GLuint") int index, @NativeType("GLint const *") IntBuffer v);

/**
 * Array version of: {@link #glVertexAttribI4iv VertexAttribI4iv}
 *
 * @see <a href="https://docs.gl/es3/glVertexAttrib">Reference Page</a>
 */
    public void glVertexAttribI4iv(@NativeType("GLuint") int index, @NativeType("GLint const *") int[] v);

}
