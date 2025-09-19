package de.verdox.polylwjgl3.gl.functions;

import java.nio.*;

import org.lwjgl.system.*;

public interface glClearBufferiv {

    public void nglClearBufferiv(int buffer, int drawbuffer, long value);

/**
 * <a href="https://docs.gl/es3/glClearBuffer">Reference Page</a>
 */
    public void glClearBufferiv(@NativeType("GLenum") int buffer, @NativeType("GLint") int drawbuffer, @NativeType("GLint const *") IntBuffer value);

/**
 * Array version of: {@link #glClearBufferiv ClearBufferiv}
 *
 * @see <a href="https://docs.gl/es3/glClearBuffer">Reference Page</a>
 */
    public void glClearBufferiv(@NativeType("GLenum") int buffer, @NativeType("GLint") int drawbuffer, @NativeType("GLint const *") int[] value);

}
