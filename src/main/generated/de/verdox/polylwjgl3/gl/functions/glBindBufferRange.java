package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glBindBufferRange {

/**
 * <a href="https://docs.gl/es3/glBindBufferRange">Reference Page</a>
 */
    public void glBindBufferRange(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLuint") int buffer, @NativeType("GLintptr") long offset, @NativeType("GLsizeiptr") long size);

}
