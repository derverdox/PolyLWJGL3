package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glRenderbufferStorageMultisample {

/**
 * <a href="https://docs.gl/es3/glRenderbufferStorageMultisample">Reference Page</a>
 */
    public void glRenderbufferStorageMultisample(@NativeType("GLenum") int target, @NativeType("GLsizei") int samples, @NativeType("GLenum") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height);

}
