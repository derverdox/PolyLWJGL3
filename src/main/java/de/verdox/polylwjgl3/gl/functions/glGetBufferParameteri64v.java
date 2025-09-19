package de.verdox.polylwjgl3.gl.functions;

import java.nio.*;

import org.lwjgl.system.*;

public interface glGetBufferParameteri64v {

    public void nglGetBufferParameteri64v(int target, int pname, long params);

/**
 * <a href="https://docs.gl/es3/glGetBufferParameter">Reference Page</a>
 */
    public void glGetBufferParameteri64v(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint64 *") LongBuffer params);

/**
 * Array version of: {@link #glGetBufferParameteri64v GetBufferParameteri64v}
 *
 * @see <a href="https://docs.gl/es3/glGetBufferParameter">Reference Page</a>
 */
    public void glGetBufferParameteri64v(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint64 *") long[] params);

}
