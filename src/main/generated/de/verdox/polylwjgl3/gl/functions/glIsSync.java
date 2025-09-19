package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glIsSync {

    public boolean nglIsSync(long sync);

/**
 * <a href="https://docs.gl/es3/glIsSync">Reference Page</a>
 */
@NativeType("GLboolean")
    public boolean glIsSync(@NativeType("GLsync") long sync);

}
