package de.verdox.polylwjgl3.gl.functions;

import java.nio.*;

import org.lwjgl.system.*;

public interface glGetQueryObjectuiv {

    public void nglGetQueryObjectuiv(int id, int pname, long params);

/**
 * <a href="https://docs.gl/es3/glGetQueryObject">Reference Page</a>
 */
    public void glGetQueryObjectuiv(@NativeType("GLuint") int id, @NativeType("GLenum") int pname, @NativeType("GLuint *") IntBuffer params);

/**
 * Array version of: {@link #glGetQueryObjectuiv GetQueryObjectuiv}
 *
 * @see <a href="https://docs.gl/es3/glGetQueryObject">Reference Page</a>
 */
    public void glGetQueryObjectuiv(@NativeType("GLuint") int id, @NativeType("GLenum") int pname, @NativeType("GLuint *") int[] params);

}
