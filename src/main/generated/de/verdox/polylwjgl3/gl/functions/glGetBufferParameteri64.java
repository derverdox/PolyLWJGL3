package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glGetBufferParameteri64 {

/**
 * <a href="https://docs.gl/es3/glGetBufferParameter">Reference Page</a>
 */
@NativeType("void")
    public long glGetBufferParameteri64(@NativeType("GLenum") int target, @NativeType("GLenum") int pname);

}
