package de.verdox.polylwjgl3.gl.functions.gl;

import org.lwjgl.system.NativeType;

import java.nio.DoubleBuffer;

public interface glEvalCoord2dv {

    /**
     * Unsafe version of: {@link #glEvalCoord2dv EvalCoord2dv}
     */
    void nglEvalCoord2dv(long u);

    /**
     * Pointer version of {@link #glEvalCoord2d EvalCoord2d}.
     *
     * @param u the domain coordinate buffer
     * @see <a href="https://docs.gl/gl3/glEvalCoord">Reference Page</a> - <em>This function is deprecated and unavailable in the Core profile</em>
     */
    void glEvalCoord2dv(@NativeType("GLdouble const *") DoubleBuffer u);

    /**
     * Array version of: {@link #glEvalCoord2dv EvalCoord2dv}
     *
     * @see <a href="https://docs.gl/gl3/glEvalCoord">Reference Page</a> - <em>This function is deprecated and unavailable in the Core profile</em>
     */
    default void glEvalCoord2dv(@NativeType("GLdouble const *") double[] u) {
        glEvalCoord2dv(DoubleBuffer.wrap(u));
    }

}
