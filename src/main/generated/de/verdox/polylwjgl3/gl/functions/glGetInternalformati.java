package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glGetInternalformati {

/**
 * <a href="https://docs.gl/es3/glGetInternalformat">Reference Page</a>
 */
@NativeType("void")
    public int glGetInternalformati(@NativeType("GLenum") int target, @NativeType("GLenum") int internalformat, @NativeType("GLenum") int pname);

}
