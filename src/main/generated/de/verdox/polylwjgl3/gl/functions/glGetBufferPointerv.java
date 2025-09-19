package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.*;
import org.lwjgl.system.*;

public interface glGetBufferPointerv {

    public void nglGetBufferPointerv(int target, int pname, long params);

/**
 * <a href="https://docs.gl/es3/glGetBufferPointerv">Reference Page</a>
 */
    public void glGetBufferPointerv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("void **") PointerBuffer params);

}
