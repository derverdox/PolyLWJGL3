package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glIsVertexArray {

/**
 * <a href="https://docs.gl/es3/glIsVertexArray">Reference Page</a>
 */
@NativeType("GLboolean")
    public boolean glIsVertexArray(@NativeType("GLuint") int array);

}
