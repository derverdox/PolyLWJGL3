package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glFlushMappedBufferRange {

/**
 * <a href="https://docs.gl/es3/glFlushMappedBufferRange">Reference Page</a>
 */
    public void glFlushMappedBufferRange(@NativeType("GLenum") int target, @NativeType("GLintptr") long offset, @NativeType("GLsizeiptr") long length);

}
