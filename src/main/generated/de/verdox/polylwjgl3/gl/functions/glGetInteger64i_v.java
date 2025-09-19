package de.verdox.polylwjgl3.gl.functions;

import java.nio.*;

import org.lwjgl.system.*;

public interface glGetInteger64i_v {

    public void nglGetInteger64i_v(int target, int index, long data);

/**
 * <a href="https://docs.gl/es3/glGetInteger">Reference Page</a>
 */
    public void glGetInteger64i_v(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLint64 *") LongBuffer data);

/**
 * Array version of: {@link #glGetInteger64i_v GetInteger64i_v}
 *
 * @see <a href="https://docs.gl/es3/glGetInteger">Reference Page</a>
 */
    public void glGetInteger64i_v(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLint64 *") long[] data);

}
