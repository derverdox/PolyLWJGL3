package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glBindBufferBase {

/**
 * <a href="https://docs.gl/es3/glBindBufferBase">Reference Page</a>
 */
    public void glBindBufferBase(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLuint") int buffer);

}
