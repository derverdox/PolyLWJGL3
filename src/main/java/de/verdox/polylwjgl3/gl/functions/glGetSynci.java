package de.verdox.polylwjgl3.gl.functions;

import java.nio.*;

import org.jetbrains.annotations.*;
import org.lwjgl.system.*;

public interface glGetSynci {

/**
 * <a href="https://docs.gl/es3/glGetSync">Reference Page</a>
 */
@NativeType("void")
    public int glGetSynci(@NativeType("GLsync") long sync, @NativeType("GLenum") int pname, @Nullable @NativeType("GLsizei *") IntBuffer length);

}
