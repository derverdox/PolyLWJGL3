package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glIsQuery {

/**
 * <a href="https://docs.gl/es3/glIsQuery">Reference Page</a>
 */
@NativeType("GLboolean")
    public boolean glIsQuery(@NativeType("GLuint") int id);

}
