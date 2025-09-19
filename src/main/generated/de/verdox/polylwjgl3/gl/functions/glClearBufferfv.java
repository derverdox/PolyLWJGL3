package de.verdox.polylwjgl3.gl.functions;

import java.nio.*;

import org.lwjgl.system.*;

public interface glClearBufferfv {

    public void nglClearBufferfv(int buffer, int drawbuffer, long value);

/**
 * <a href="https://docs.gl/es3/glClearBuffer">Reference Page</a>
 */
    public void glClearBufferfv(@NativeType("GLenum") int buffer, @NativeType("GLint") int drawbuffer, @NativeType("GLfloat const *") FloatBuffer value);

/**
 * Array version of: {@link #glClearBufferfv ClearBufferfv}
 *
 * @see <a href="https://docs.gl/es3/glClearBuffer">Reference Page</a>
 */
    public void glClearBufferfv(@NativeType("GLenum") int buffer, @NativeType("GLint") int drawbuffer, @NativeType("GLfloat const *") float[] value);

}
