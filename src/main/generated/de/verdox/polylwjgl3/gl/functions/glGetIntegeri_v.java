package de.verdox.polylwjgl3.gl.functions;

import java.nio.*;

import org.lwjgl.system.*;

public interface glGetIntegeri_v {

    public void nglGetIntegeri_v(int target, int index, long data);

/**
 * <a href="https://docs.gl/es3/glGetIntegeri_v">Reference Page</a>
 */
    public void glGetIntegeri_v(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLint *") IntBuffer data);

/**
 * Array version of: {@link #glGetIntegeri_v GetIntegeri_v}
 *
 * @see <a href="https://docs.gl/es3/glGetIntegeri_v">Reference Page</a>
 */
    public void glGetIntegeri_v(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLint *") int[] data);

}
