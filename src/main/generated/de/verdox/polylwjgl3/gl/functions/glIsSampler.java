package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glIsSampler {

/**
 * <a href="https://docs.gl/es3/glIsSampler">Reference Page</a>
 */
@NativeType("GLboolean")
    public boolean glIsSampler(@NativeType("GLuint") int sampler);

}
