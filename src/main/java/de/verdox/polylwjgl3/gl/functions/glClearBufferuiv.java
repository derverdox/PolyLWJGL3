package de.verdox.polylwjgl3.gl.functions;

import java.nio.*;

import org.lwjgl.system.*;

public interface glClearBufferuiv {

    public void nglClearBufferuiv(int buffer, int drawbuffer, long value);

/**
 * <a href="https://docs.gl/es3/glClearBuffer">Reference Page</a>
 */
    public void glClearBufferuiv(@NativeType("GLenum") int buffer, @NativeType("GLint") int drawbuffer, @NativeType("GLuint const *") IntBuffer value);

/**
 * Array version of: {@link #glClearBufferuiv ClearBufferuiv}
 *
 * @see <a href="https://docs.gl/es3/glClearBuffer">Reference Page</a>
 */
    public void glClearBufferuiv(@NativeType("GLenum") int buffer, @NativeType("GLint") int drawbuffer, @NativeType("GLuint const *") int[] value);

}
