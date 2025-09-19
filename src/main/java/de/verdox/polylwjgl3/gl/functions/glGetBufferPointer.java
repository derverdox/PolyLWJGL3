package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glGetBufferPointer {

/**
 * <a href="https://docs.gl/es3/glGetBufferPointerv">Reference Page</a>
 */
@NativeType("void")
    public long glGetBufferPointer(@NativeType("GLenum") int target, @NativeType("GLenum") int pname);

}
