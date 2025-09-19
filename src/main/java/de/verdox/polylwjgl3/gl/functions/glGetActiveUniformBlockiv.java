package de.verdox.polylwjgl3.gl.functions;

import java.nio.*;

import org.lwjgl.system.*;

public interface glGetActiveUniformBlockiv {

    public void nglGetActiveUniformBlockiv(int program, int uniformBlockIndex, int pname, long params);

/**
 * <a href="https://docs.gl/es3/glGetActiveUniformBlock">Reference Page</a>
 */
    public void glGetActiveUniformBlockiv(@NativeType("GLuint") int program, @NativeType("GLuint") int uniformBlockIndex, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params);

/**
 * Array version of: {@link #glGetActiveUniformBlockiv GetActiveUniformBlockiv}
 *
 * @see <a href="https://docs.gl/es3/glGetActiveUniformBlock">Reference Page</a>
 */
    public void glGetActiveUniformBlockiv(@NativeType("GLuint") int program, @NativeType("GLuint") int uniformBlockIndex, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params);

}
