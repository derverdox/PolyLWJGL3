package de.verdox.polylwjgl3.gl.functions;

import java.nio.*;

import org.lwjgl.system.*;

public interface glGetFragDataLocation {

    public int nglGetFragDataLocation(int program, long name);

/**
 * <a href="https://docs.gl/es3/glGetFragDataLocation">Reference Page</a>
 */
@NativeType("GLint")
    public int glGetFragDataLocation(@NativeType("GLuint") int program, @NativeType("GLchar const *") ByteBuffer name);

/**
 * <a href="https://docs.gl/es3/glGetFragDataLocation">Reference Page</a>
 */
@NativeType("GLint")
    public int glGetFragDataLocation(@NativeType("GLuint") int program, @NativeType("GLchar const *") CharSequence name);

}
