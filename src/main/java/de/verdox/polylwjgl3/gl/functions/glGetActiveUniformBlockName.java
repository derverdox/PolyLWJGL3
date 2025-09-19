package de.verdox.polylwjgl3.gl.functions;

import java.nio.*;

import org.jetbrains.annotations.*;
import org.lwjgl.system.*;

public interface glGetActiveUniformBlockName {

    public void nglGetActiveUniformBlockName(int program, int uniformBlockIndex, int bufSize, long length, long uniformBlockName);

/**
 * <a href="https://docs.gl/es3/glGetActiveUniformBlockName">Reference Page</a>
 */
    public void glGetActiveUniformBlockName(@NativeType("GLuint") int program, @NativeType("GLuint") int uniformBlockIndex, @Nullable @NativeType("GLsizei *") IntBuffer length, @NativeType("GLchar *") ByteBuffer uniformBlockName);

/**
 * <a href="https://docs.gl/es3/glGetActiveUniformBlockName">Reference Page</a>
 */
@NativeType("void")
    public String glGetActiveUniformBlockName(@NativeType("GLuint") int program, @NativeType("GLuint") int uniformBlockIndex, @NativeType("GLsizei") int bufSize);

/**
 * <a href="https://docs.gl/es3/glGetActiveUniformBlockName">Reference Page</a>
 */
@NativeType("void")
    public String glGetActiveUniformBlockName(@NativeType("GLuint") int program, @NativeType("GLuint") int uniformBlockIndex);

/**
 * Array version of: {@link #glGetActiveUniformBlockName GetActiveUniformBlockName}
 *
 * @see <a href="https://docs.gl/es3/glGetActiveUniformBlockName">Reference Page</a>
 */
    public void glGetActiveUniformBlockName(@NativeType("GLuint") int program, @NativeType("GLuint") int uniformBlockIndex, @Nullable @NativeType("GLsizei *") int[] length, @NativeType("GLchar *") ByteBuffer uniformBlockName);

}
