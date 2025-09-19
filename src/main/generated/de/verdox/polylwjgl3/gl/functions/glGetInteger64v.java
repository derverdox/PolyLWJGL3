package de.verdox.polylwjgl3.gl.functions;

import java.nio.*;

import org.lwjgl.system.*;

public interface glGetInteger64v {

    public void nglGetInteger64v(int pname, long data);

/**
 * <a href="https://docs.gl/es3/glGetInteger64v">Reference Page</a>
 */
    public void glGetInteger64v(@NativeType("GLenum") int pname, @NativeType("GLint64 *") LongBuffer data);

/**
 * Array version of: {@link #glGetInteger64v GetInteger64v}
 *
 * @see <a href="https://docs.gl/es3/glGetInteger64v">Reference Page</a>
 */
    public void glGetInteger64v(@NativeType("GLenum") int pname, @NativeType("GLint64 *") long[] data);

}
