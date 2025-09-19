package de.verdox.polylwjgl3.gl.functions;

import java.nio.*;

import org.lwjgl.system.*;

public interface glGetInternalformativ {

    public void nglGetInternalformativ(int target, int internalformat, int pname, int bufSize, long params);

/**
 * <a href="https://docs.gl/es3/glGetInternalformat">Reference Page</a>
 */
    public void glGetInternalformativ(@NativeType("GLenum") int target, @NativeType("GLenum") int internalformat, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params);

/**
 * Array version of: {@link #glGetInternalformativ GetInternalformativ}
 *
 * @see <a href="https://docs.gl/es3/glGetInternalformat">Reference Page</a>
 */
    public void glGetInternalformativ(@NativeType("GLenum") int target, @NativeType("GLenum") int internalformat, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params);

}
