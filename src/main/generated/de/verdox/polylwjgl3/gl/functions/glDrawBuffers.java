package de.verdox.polylwjgl3.gl.functions;

import java.nio.*;

import org.lwjgl.system.*;

public interface glDrawBuffers {

    public void nglDrawBuffers(int n, long bufs);

/**
 * <a href="https://docs.gl/es3/glDrawBuffers">Reference Page</a>
 */
    public void glDrawBuffers(@NativeType("GLenum const *") IntBuffer bufs);

/**
 * <a href="https://docs.gl/es3/glDrawBuffers">Reference Page</a>
 */
    public void glDrawBuffers(@NativeType("GLenum const *") int buf);

/**
 * Array version of: {@link #glDrawBuffers DrawBuffers}
 *
 * @see <a href="https://docs.gl/es3/glDrawBuffers">Reference Page</a>
 */
    public void glDrawBuffers(@NativeType("GLenum const *") int[] bufs);

}
