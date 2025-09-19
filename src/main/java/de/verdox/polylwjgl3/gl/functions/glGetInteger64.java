package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glGetInteger64 {

/**
 * <a href="https://docs.gl/es3/glGetInteger64v">Reference Page</a>
 */
@NativeType("void")
    public long glGetInteger64(@NativeType("GLenum") int pname);

}
