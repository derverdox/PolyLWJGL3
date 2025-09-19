package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glTexStorage2D {

/**
 * <a href="https://docs.gl/es3/glTexStorage2D">Reference Page</a>
 */
    public void glTexStorage2D(@NativeType("GLenum") int target, @NativeType("GLsizei") int levels, @NativeType("GLenum") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height);

}
