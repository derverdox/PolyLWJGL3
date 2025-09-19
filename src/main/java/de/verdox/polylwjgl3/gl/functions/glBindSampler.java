package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glBindSampler {

/**
 * <a href="https://docs.gl/es3/glBindSampler">Reference Page</a>
 */
    public void glBindSampler(@NativeType("GLuint") int unit, @NativeType("GLuint") int sampler);

}
