package de.verdox.polylwjgl3.gl.functions.gl;

import org.lwjgl.system.NativeType;

import java.nio.DoubleBuffer;

public interface glEvalCoord1dv {

    /**
     * Unsafe version of: {@link #glEvalCoord1dv EvalCoord1dv}
     */
    void nglEvalCoord1dv(long u);

    /**
     * Pointer version of {@link #glEvalCoord1d EvalCoord1d}.
     *
     * @param u the domain coordinate buffer
     * @see <a href="https://docs.gl/gl3/glEvalCoord">Reference Page</a> - <em>This function is deprecated and unavailable in the Core profile</em>
     */
    void glEvalCoord1dv(@NativeType("GLdouble const *") DoubleBuffer u);

    /**
     * Array version of: {@link #glEvalCoord1dv EvalCoord1dv}
     *
     * @see <a href="https://docs.gl/gl3/glEvalCoord">Reference Page</a> - <em>This function is deprecated and unavailable in the Core profile</em>
     */
    default void glEvalCoord1dv(@NativeType("GLdouble const *") double[] u) {
        glEvalCoord1dv(DoubleBuffer.wrap(u));
    }

}
