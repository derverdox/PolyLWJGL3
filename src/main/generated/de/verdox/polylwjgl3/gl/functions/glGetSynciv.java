package de.verdox.polylwjgl3.gl.functions;

import java.nio.*;

import org.jetbrains.annotations.*;
import org.lwjgl.system.*;

public interface glGetSynciv {

    public void nglGetSynciv(long sync, int pname, int bufSize, long length, long values);

/**
 * <a href="https://docs.gl/es3/glGetSync">Reference Page</a>
 */
    public void glGetSynciv(@NativeType("GLsync") long sync, @NativeType("GLenum") int pname, @Nullable @NativeType("GLsizei *") IntBuffer length, @NativeType("GLint *") IntBuffer values);

/**
 * Array version of: {@link #glGetSynciv GetSynciv}
 *
 * @see <a href="https://docs.gl/es3/glGetSync">Reference Page</a>
 */
    public void glGetSynciv(@NativeType("GLsync") long sync, @NativeType("GLenum") int pname, @Nullable @NativeType("GLsizei *") int[] length, @NativeType("GLint *") int[] values);

}
