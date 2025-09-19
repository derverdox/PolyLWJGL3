package de.verdox.polylwjgl3.gl.functions;

import java.nio.*;

import org.lwjgl.system.*;

public interface glGetUniformBlockIndex {

    public int nglGetUniformBlockIndex(int program, long uniformBlockName);

/**
 * <a href="https://docs.gl/es3/glGetUniformBlockIndex">Reference Page</a>
 */
@NativeType("GLuint")
    public int glGetUniformBlockIndex(@NativeType("GLuint") int program, @NativeType("GLchar const *") ByteBuffer uniformBlockName);

/**
 * <a href="https://docs.gl/es3/glGetUniformBlockIndex">Reference Page</a>
 */
@NativeType("GLuint")
    public int glGetUniformBlockIndex(@NativeType("GLuint") int program, @NativeType("GLchar const *") CharSequence uniformBlockName);

}
