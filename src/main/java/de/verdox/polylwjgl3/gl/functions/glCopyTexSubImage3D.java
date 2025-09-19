package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glCopyTexSubImage3D {

/**
 * <a href="https://docs.gl/es3/glCopyTexSubImage3D">Reference Page</a>
 */
    public void glCopyTexSubImage3D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLint") int zoffset, @NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height);

}
