package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glGetInteger64i {

/**
 * <a href="https://docs.gl/es3/glGetInteger">Reference Page</a>
 */
@NativeType("void")
    public long glGetInteger64i(@NativeType("GLenum") int target, @NativeType("GLuint") int index);

}
