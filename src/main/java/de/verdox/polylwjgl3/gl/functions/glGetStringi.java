package de.verdox.polylwjgl3.gl.functions;

import org.jetbrains.annotations.*;
import org.lwjgl.system.*;

public interface glGetStringi {

    public long nglGetStringi(int name, int index);

/**
 * <a href="https://docs.gl/es3/glGetStringi">Reference Page</a>
 */
@Nullable
@NativeType("GLubyte const *")
    public String glGetStringi(@NativeType("GLenum") int name, @NativeType("GLuint") int index);

}
