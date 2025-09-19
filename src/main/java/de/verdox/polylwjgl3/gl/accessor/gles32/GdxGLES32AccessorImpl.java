package de.verdox.polylwjgl3.gl.accessor.gles32;

import de.verdox.polylwjgl3.gl.accessor.gles31.GdxGLE31AccessorImpl;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.PointerBuffer;
import org.lwjgl.opengles.GLDebugMessageCallbackI;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.ShortBuffer;

public class GdxGLES32AccessorImpl extends GdxGLE31AccessorImpl implements GLES32Accessor{
    @Override
    public void glBlendEquationSeparatei(int buf, int modeRGB, int modeAlpha) {

    }

    @Override
    public void glBlendEquationi(int buf, int mode) {

    }

    @Override
    public void glBlendFuncSeparatei(int buf, int srcRGB, int dstRGB, int srcAlpha, int dstAlpha) {

    }

    @Override
    public void glBlendFunci(int buf, int src, int dst) {

    }

    @Override
    public void glColorMaski(int index, boolean r, boolean g, boolean b, boolean a) {

    }

    @Override
    public void glCopyImageSubData(int srcName, int srcTarget, int srcLevel, int srcX, int srcY, int srcZ, int dstName, int dstTarget, int dstLevel, int dstX, int dstY, int dstZ, int srcWidth, int srcHeight, int srcDepth) {

    }

    @Override
    public void nglDebugMessageCallback(long callback, long userParam) {

    }

    @Override
    public void nglDebugMessageControl(int source, int type, int severity, int count, long ids, boolean enabled) {

    }

    @Override
    public void glDebugMessageControl(int source, int type, int severity, IntBuffer ids, boolean enabled) {

    }

    @Override
    public void glDebugMessageControl(int source, int type, int severity, int id, boolean enabled) {

    }

    @Override
    public void glDebugMessageControl(int source, int type, int severity, int[] ids, boolean enabled) {

    }

    @Override
    public void nglDebugMessageInsert(int source, int type, int id, int severity, int length, long message) {

    }

    @Override
    public void glDebugMessageInsert(int source, int type, int id, int severity, ByteBuffer message) {

    }

    @Override
    public void glDebugMessageInsert(int source, int type, int id, int severity, CharSequence message) {

    }

    @Override
    public void glDisablei(int target, int index) {

    }

    @Override
    public void nglDrawElementsBaseVertex(int mode, int count, int type, long indices, int basevertex) {

    }

    @Override
    public void glDrawElementsBaseVertex(int mode, int count, int type, long indices, int basevertex) {

    }

    @Override
    public void glDrawElementsBaseVertex(int mode, int type, ByteBuffer indices, int basevertex) {

    }

    @Override
    public void glDrawElementsBaseVertex(int mode, ByteBuffer indices, int basevertex) {

    }

    @Override
    public void glDrawElementsBaseVertex(int mode, ShortBuffer indices, int basevertex) {

    }

    @Override
    public void glDrawElementsBaseVertex(int mode, IntBuffer indices, int basevertex) {

    }

    @Override
    public void nglDrawElementsInstancedBaseVertex(int mode, int count, int type, long indices, int instancecount, int basevertex) {

    }

    @Override
    public void glDrawElementsInstancedBaseVertex(int mode, int count, int type, long indices, int instancecount, int basevertex) {

    }

    @Override
    public void glDrawElementsInstancedBaseVertex(int mode, int type, ByteBuffer indices, int instancecount, int basevertex) {

    }

    @Override
    public void glDrawElementsInstancedBaseVertex(int mode, ByteBuffer indices, int instancecount, int basevertex) {

    }

    @Override
    public void glDrawElementsInstancedBaseVertex(int mode, ShortBuffer indices, int instancecount, int basevertex) {

    }

    @Override
    public void glDrawElementsInstancedBaseVertex(int mode, IntBuffer indices, int instancecount, int basevertex) {

    }

    @Override
    public void nglDrawRangeElementsBaseVertex(int mode, int start, int end, int count, int type, long indices, int basevertex) {

    }

    @Override
    public void glDrawRangeElementsBaseVertex(int mode, int start, int end, int count, int type, long indices, int basevertex) {

    }

    @Override
    public void glDrawRangeElementsBaseVertex(int mode, int start, int end, int type, ByteBuffer indices, int basevertex) {

    }

    @Override
    public void glDrawRangeElementsBaseVertex(int mode, int start, int end, ByteBuffer indices, int basevertex) {

    }

    @Override
    public void glDrawRangeElementsBaseVertex(int mode, int start, int end, ShortBuffer indices, int basevertex) {

    }

    @Override
    public void glDrawRangeElementsBaseVertex(int mode, int start, int end, IntBuffer indices, int basevertex) {

    }

    @Override
    public void glEnablei(int target, int index) {

    }

    @Override
    public void glFramebufferTexture(int target, int attachment, int texture, int level) {

    }

    @Override
    public int nglGetDebugMessageLog(int count, int bufsize, long sources, long types, long ids, long severities, long lengths, long messageLog) {
        return 0;
    }

    @Override
    public int glGetDebugMessageLog(int count, @Nullable IntBuffer sources, @Nullable IntBuffer types, @Nullable IntBuffer ids, @Nullable IntBuffer severities, @Nullable IntBuffer lengths, @Nullable ByteBuffer messageLog) {
        return 0;
    }

    @Override
    public int glGetDebugMessageLog(int count, @Nullable int[] sources, @Nullable int[] types, @Nullable int[] ids, @Nullable int[] severities, @Nullable int[] lengths, @Nullable ByteBuffer messageLog) {
        return 0;
    }

    @Override
    public int glGetGraphicsResetStatus() {
        return 0;
    }

    @Override
    public void nglGetObjectLabel(int identifier, int name, int bufSize, long length, long label) {

    }

    @Override
    public void glGetObjectLabel(int identifier, int name, @Nullable IntBuffer length, ByteBuffer label) {

    }

    @Override
    public String glGetObjectLabel(int identifier, int name, int bufSize) {
        return "";
    }

    @Override
    public String glGetObjectLabel(int identifier, int name) {
        return "";
    }

    @Override
    public void glGetObjectLabel(int identifier, int name, @Nullable int[] length, ByteBuffer label) {

    }

    @Override
    public void nglGetObjectPtrLabel(long ptr, int bufSize, long length, long label) {

    }

    @Override
    public void glGetObjectPtrLabel(long ptr, @Nullable IntBuffer length, ByteBuffer label) {

    }

    @Override
    public String glGetObjectPtrLabel(long ptr, int bufSize) {
        return "";
    }

    @Override
    public String glGetObjectPtrLabel(long ptr) {
        return "";
    }

    @Override
    public void glGetObjectPtrLabel(long ptr, @Nullable int[] length, ByteBuffer label) {

    }

    @Override
    public long glGetPointer(int pname) {
        return 0;
    }

    @Override
    public void nglGetPointerv(int pname, long params) {

    }

    @Override
    public void glGetPointerv(int pname, PointerBuffer params) {

    }

    @Override
    public int glGetSamplerParameterIi(int sampler, int pname) {
        return 0;
    }

    @Override
    public void nglGetSamplerParameterIiv(int sampler, int pname, long params) {

    }

    @Override
    public void glGetSamplerParameterIiv(int sampler, int pname, IntBuffer params) {

    }

    @Override
    public void glGetSamplerParameterIiv(int sampler, int pname, int[] params) {

    }

    @Override
    public int glGetSamplerParameterIui(int sampler, int pname) {
        return 0;
    }

    @Override
    public void nglGetSamplerParameterIuiv(int sampler, int pname, long params) {

    }

    @Override
    public void glGetSamplerParameterIuiv(int sampler, int pname, IntBuffer params) {

    }

    @Override
    public void glGetSamplerParameterIuiv(int sampler, int pname, int[] params) {

    }

    @Override
    public int glGetTexParameterIi(int target, int pname) {
        return 0;
    }

    @Override
    public void nglGetTexParameterIiv(int target, int pname, long params) {

    }

    @Override
    public void glGetTexParameterIiv(int target, int pname, IntBuffer params) {

    }

    @Override
    public void glGetTexParameterIiv(int target, int pname, int[] params) {

    }

    @Override
    public int glGetTexParameterIui(int target, int pname) {
        return 0;
    }

    @Override
    public void nglGetTexParameterIuiv(int target, int pname, long params) {

    }

    @Override
    public void glGetTexParameterIuiv(int target, int pname, IntBuffer params) {

    }

    @Override
    public void glGetTexParameterIuiv(int target, int pname, int[] params) {

    }

    @Override
    public float glGetnUniformf(int program, int location) {
        return 0;
    }

    @Override
    public void nglGetnUniformfv(int program, int location, int bufSize, long params) {

    }

    @Override
    public void glGetnUniformfv(int program, int location, FloatBuffer params) {

    }

    @Override
    public void glGetnUniformfv(int program, int location, float[] params) {

    }

    @Override
    public void nglGetnUniformiv(int program, int location, int bufSize, long params) {

    }

    @Override
    public void nglGetnUniformuiv(int program, int location, int bufSize, long params) {

    }

    @Override
    public boolean glIsEnabledi(int target, int index) {
        return false;
    }

    @Override
    public void glMinSampleShading(float value) {

    }

    @Override
    public void nglObjectLabel(int identifier, int name, int length, long label) {

    }

    @Override
    public void glObjectLabel(int identifier, int name, ByteBuffer label) {

    }

    @Override
    public void glObjectLabel(int identifier, int name, CharSequence label) {

    }

    @Override
    public void nglObjectPtrLabel(long ptr, int length, long label) {

    }

    @Override
    public void glObjectPtrLabel(long ptr, ByteBuffer label) {

    }

    @Override
    public void glObjectPtrLabel(long ptr, CharSequence label) {

    }

    @Override
    public void glPatchParameteri(int pname, int value) {

    }

    @Override
    public void glPopDebugGroup() {

    }

    @Override
    public void nglPushDebugGroup(int source, int id, int length, long message) {

    }

    @Override
    public void glPushDebugGroup(int source, int id, ByteBuffer message) {

    }

    @Override
    public void glPushDebugGroup(int source, int id, CharSequence message) {

    }

    @Override
    public void nglReadnPixels(int x, int y, int width, int height, int format, int type, int bufSize, long pixels) {

    }

    @Override
    public void glReadnPixels(int x, int y, int width, int height, int format, int type, int bufSize, long pixels) {

    }

    @Override
    public void glReadnPixels(int x, int y, int width, int height, int format, int type, ByteBuffer pixels) {

    }

    @Override
    public void glReadnPixels(int x, int y, int width, int height, int format, int type, ShortBuffer pixels) {

    }

    @Override
    public void glReadnPixels(int x, int y, int width, int height, int format, int type, IntBuffer pixels) {

    }

    @Override
    public void glReadnPixels(int x, int y, int width, int height, int format, int type, FloatBuffer pixels) {

    }

    @Override
    public void glReadnPixels(int x, int y, int width, int height, int format, int type, short[] pixels) {

    }

    @Override
    public void glReadnPixels(int x, int y, int width, int height, int format, int type, int[] pixels) {

    }

    @Override
    public void glReadnPixels(int x, int y, int width, int height, int format, int type, float[] pixels) {

    }

    @Override
    public void nglSamplerParameterIiv(int sampler, int pname, long params) {

    }

    @Override
    public void glSamplerParameterIiv(int sampler, int pname, IntBuffer params) {

    }

    @Override
    public void glSamplerParameterIiv(int sampler, int pname, int[] params) {

    }

    @Override
    public void nglSamplerParameterIuiv(int sampler, int pname, long params) {

    }

    @Override
    public void glSamplerParameterIuiv(int sampler, int pname, IntBuffer params) {

    }

    @Override
    public void glSamplerParameterIuiv(int sampler, int pname, int[] params) {

    }

    @Override
    public void glTexBuffer(int target, int internalformat, int buffer) {

    }

    @Override
    public void glTexBufferRange(int target, int internalformat, int buffer, long offset, long size) {

    }

    @Override
    public void glTexParameterIi(int target, int pname, int param) {

    }

    @Override
    public void nglTexParameterIiv(int target, int pname, long params) {

    }

    @Override
    public void glTexParameterIiv(int target, int pname, IntBuffer params) {

    }

    @Override
    public void glTexParameterIiv(int target, int pname, int[] params) {

    }

    @Override
    public void glTexParameterIui(int target, int pname, int param) {

    }

    @Override
    public void nglTexParameterIuiv(int target, int pname, long params) {

    }

    @Override
    public void glTexParameterIuiv(int target, int pname, IntBuffer params) {

    }

    @Override
    public void glTexParameterIuiv(int target, int pname, int[] params) {

    }

    @Override
    public void glTexStorage3DMultisample(int target, int samples, int internalformat, int width, int height, int depth, boolean fixedsamplelocations) {

    }

    @Override
    public void glBlendBarrier() {

    }

    @Override
    public void glDebugMessageCallback(@Nullable GLDebugMessageCallbackI callback, long userParam) {

    }

    @Override
    public float glGetnUniformi(int program, int location) {
        return 0;
    }

    @Override
    public void glGetnUniformiv(int program, int location, FloatBuffer params) {

    }

    @Override
    public void glGetnUniformiv(int program, int location, float[] params) {

    }

    @Override
    public float glGetnUniformui(int program, int location) {
        return 0;
    }

    @Override
    public void glGetnUniformuiv(int program, int location, FloatBuffer params) {

    }

    @Override
    public void glGetnUniformuiv(int program, int location, float[] params) {

    }

    @Override
    public void glPrimitiveBoundingBox(float minX, float minY, float minZ, float minW, float maxX, float maxY, float maxZ, float maxW) {

    }

    @Override
    public void glSamplerParameterIi(int sampler, int pname, int param) {

    }

    @Override
    public void glSamplerParameterIui(int sampler, int pname, int param) {

    }
}
