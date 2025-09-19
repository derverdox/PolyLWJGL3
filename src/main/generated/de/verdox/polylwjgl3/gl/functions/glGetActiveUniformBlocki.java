package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glGetActiveUniformBlocki {

/**
 * <a href="https://docs.gl/es3/glGetActiveUniformBlock">Reference Page</a>
 */
@NativeType("void")
    public int glGetActiveUniformBlocki(@NativeType("GLuint") int program, @NativeType("GLuint") int uniformBlockIndex, @NativeType("GLenum") int pname);

}
