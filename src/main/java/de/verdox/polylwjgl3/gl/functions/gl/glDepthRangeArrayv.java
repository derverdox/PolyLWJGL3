package de.verdox.polylwjgl3.gl.functions.gl;

import org.lwjgl.system.NativeType;

import java.nio.DoubleBuffer;

public interface glDepthRangeArrayv {

    /**
     * Unsafe version of: {@link #glDepthRangeArrayv DepthRangeArrayv}
     *
     * @param count the number of viewports whose depth range to update
     */
    void nglDepthRangeArrayv(int first, int count, long v);

    /**
     * Specifies mapping of depth values from normalized device coordinates to window coordinates for a specified set of viewports.
     *
     * @param first the index of the first viewport whose depth range to update
     * @param v     n array containing the near and far values for the depth range of each modified viewport
     * @see <a href="https://docs.gl/gl4/glDepthRangeArrayv">Reference Page</a>
     */
    void glDepthRangeArrayv(@NativeType("GLuint") int first, @NativeType("GLdouble const *") DoubleBuffer v);

    /**
     * Array version of: {@link #glDepthRangeArrayv DepthRangeArrayv}
     *
     * @see <a href="https://docs.gl/gl4/glDepthRangeArrayv">Reference Page</a>
     */
    default void glDepthRangeArrayv(@NativeType("GLuint") int first, @NativeType("GLdouble const *") double[] v) {
        glDepthRangeArrayv(first, DoubleBuffer.wrap(v));
    }

}
