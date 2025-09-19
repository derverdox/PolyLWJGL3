package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glUniformBlockBinding {

/**
 * <a href="https://docs.gl/es3/glUniformBlockBinding">Reference Page</a>
 */
    public void glUniformBlockBinding(@NativeType("GLuint") int program, @NativeType("GLuint") int uniformBlockIndex, @NativeType("GLuint") int uniformBlockBinding);

}
