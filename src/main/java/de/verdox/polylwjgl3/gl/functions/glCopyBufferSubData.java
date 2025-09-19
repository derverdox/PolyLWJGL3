package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glCopyBufferSubData {

/**
 * <a href="https://docs.gl/es3/glCopyBufferSubData">Reference Page</a>
 */
    public void glCopyBufferSubData(@NativeType("GLenum") int readTarget, @NativeType("GLenum") int writeTarget, @NativeType("GLintptr") long readOffset, @NativeType("GLintptr") long writeOffset, @NativeType("GLsizeiptr") long size);

}
