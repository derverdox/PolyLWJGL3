package de.verdox.polylwjgl3.gl.functions;

import java.nio.*;

import org.lwjgl.system.*;

public interface glGetQueryiv {

    public void nglGetQueryiv(int target, int pname, long params);

/**
 * <a href="https://docs.gl/es3/glGetQuery">Reference Page</a>
 */
    public void glGetQueryiv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params);

/**
 * Array version of: {@link #glGetQueryiv GetQueryiv}
 *
 * @see <a href="https://docs.gl/es3/glGetQuery">Reference Page</a>
 */
    public void glGetQueryiv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params);

}
