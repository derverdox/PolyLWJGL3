package de.verdox.polylwjgl3.gl.accessor.gles20;

import com.badlogic.gdx.Gdx;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.PointerBuffer;
import org.lwjgl.system.NativeType;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.ShortBuffer;
import java.util.Arrays;

public class GdxGLES20AccessorImpl implements GLES20Accessor {

    public static final String NOT_AVAILABLE_IN_GDX_BACKEND = "Not available in Gdx backend";

    @Override
    public void glActiveTexture(@NativeType("GLenum") int texture) {
        Gdx.gl20.glActiveTexture(texture);
    }

    @Override
    public void glAttachShader(@NativeType("GLuint") int program, @NativeType("GLuint") int shader) {
        Gdx.gl20.glAttachShader(program, shader);
    }

    @Override
    public void nglBindAttribLocation(int program, int index, long name) {
        Gdx.gl20.glBindAttribLocation(program, index, String.valueOf(name));
    }

    @Override
    public void glBindAttribLocation(@NativeType("GLuint") int program, @NativeType("GLuint") int index, @NativeType("GLchar const *") ByteBuffer name) {
        Gdx.gl20.glBindAttribLocation(program, index, String.valueOf(name));
    }

    @Override
    public void glBindAttribLocation(@NativeType("GLuint") int program, @NativeType("GLuint") int index, @NativeType("GLchar const *") CharSequence name) {
        Gdx.gl20.glBindAttribLocation(program, index, String.valueOf(name));
    }

    @Override
    public void glBindBuffer(@NativeType("GLenum") int target, @NativeType("GLuint") int buffer) {
        Gdx.gl20.glBindBuffer(target, buffer);
    }

    @Override
    public void glBindFramebuffer(@NativeType("GLenum") int target, @NativeType("GLuint") int framebuffer) {
        Gdx.gl20.glBindFramebuffer(target, framebuffer);
    }

    @Override
    public void glBindRenderbuffer(@NativeType("GLenum") int target, @NativeType("GLuint") int renderbuffer) {
        Gdx.gl20.glBindRenderbuffer(target, renderbuffer);
    }

    @Override
    public void glBindTexture(@NativeType("GLenum") int target, @NativeType("GLuint") int texture) {
        Gdx.gl20.glBindTexture(target, texture);
    }

    @Override
    public void glBlendColor(@NativeType("GLfloat") float red, @NativeType("GLfloat") float green, @NativeType("GLfloat") float blue, @NativeType("GLfloat") float alpha) {
        Gdx.gl20.glBlendColor(red, green, blue, alpha);
    }

    @Override
    public void glBlendEquation(@NativeType("GLenum") int mode) {
        Gdx.gl20.glBlendEquation(mode);
    }

    @Override
    public void glBlendEquationSeparate(@NativeType("GLenum") int modeRGB, @NativeType("GLenum") int modeAlpha) {
        Gdx.gl20.glBlendEquationSeparate(modeRGB, modeAlpha);
    }

    @Override
    public void glBlendFunc(@NativeType("GLenum") int sfactor, @NativeType("GLenum") int dfactor) {
        Gdx.gl20.glBlendFunc(sfactor, dfactor);
    }

    @Override
    public void glBlendFuncSeparate(@NativeType("GLenum") int sfactorRGB, @NativeType("GLenum") int dfactorRGB, @NativeType("GLenum") int sfactorAlpha, @NativeType("GLenum") int dfactorAlpha) {
        Gdx.gl20.glBlendFuncSeparate(sfactorRGB, dfactorRGB, sfactorAlpha, dfactorAlpha);
    }

    @Override
    public void nglBufferData(int target, long size, long data, int usage) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glBufferData(@NativeType("GLenum") int target, @NativeType("GLsizeiptr") long size, @NativeType("GLenum") int usage) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glBufferData(@NativeType("GLenum") int target, @NativeType("void const *") ByteBuffer data, @NativeType("GLenum") int usage) {
        Gdx.gl20.glBufferData(target, data.position(), data, usage);
    }

    @Override
    public void glBufferData(@NativeType("GLenum") int target, @NativeType("void const *") ShortBuffer data, @NativeType("GLenum") int usage) {
        Gdx.gl20.glBufferData(target, data.position(), data, usage);
    }

    @Override
    public void glBufferData(@NativeType("GLenum") int target, @NativeType("void const *") IntBuffer data, @NativeType("GLenum") int usage) {
        Gdx.gl20.glBufferData(target, data.position(), data, usage);
    }

    @Override
    public void glBufferData(@NativeType("GLenum") int target, @NativeType("void const *") FloatBuffer data, @NativeType("GLenum") int usage) {
        Gdx.gl20.glBufferData(target, data.position(), data, usage);
    }

    @Override
    public void glBufferData(@NativeType("GLenum") int target, @NativeType("void const *") short[] data, @NativeType("GLenum") int usage) {
        Gdx.gl20.glBufferData(target, data.length, ShortBuffer.wrap(data), usage);
    }

    @Override
    public void glBufferData(@NativeType("GLenum") int target, @NativeType("void const *") int[] data, @NativeType("GLenum") int usage) {
        Gdx.gl20.glBufferData(target, data.length, IntBuffer.wrap(data), usage);
    }

    @Override
    public void glBufferData(@NativeType("GLenum") int target, @NativeType("void const *") float[] data, @NativeType("GLenum") int usage) {
        Gdx.gl20.glBufferData(target, data.length, FloatBuffer.wrap(data), usage);
    }

    @Override
    public void nglBufferSubData(int target, long offset, long size, long data) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glBufferSubData(@NativeType("GLenum") int target, @NativeType("GLintptr") long offset, @NativeType("void const *") ByteBuffer data) {
        Gdx.gl20.glBufferSubData(target, (int) offset, data.position(), data);
    }

    @Override
    public void glBufferSubData(@NativeType("GLenum") int target, @NativeType("GLintptr") long offset, @NativeType("void const *") ShortBuffer data) {
        Gdx.gl20.glBufferSubData(target, (int) offset, data.position(), data);
    }

    @Override
    public void glBufferSubData(@NativeType("GLenum") int target, @NativeType("GLintptr") long offset, @NativeType("void const *") IntBuffer data) {
        Gdx.gl20.glBufferSubData(target, (int) offset, data.position(), data);
    }

    @Override
    public void glBufferSubData(@NativeType("GLenum") int target, @NativeType("GLintptr") long offset, @NativeType("void const *") FloatBuffer data) {
        Gdx.gl20.glBufferSubData(target, (int) offset, data.position(), data);
    }

    @Override
    public void glBufferSubData(@NativeType("GLenum") int target, @NativeType("GLintptr") long offset, @NativeType("void const *") short[] data) {
        Gdx.gl20.glBufferSubData(target, (int) offset, data.length, ShortBuffer.wrap(data));
    }

    @Override
    public void glBufferSubData(@NativeType("GLenum") int target, @NativeType("GLintptr") long offset, @NativeType("void const *") int[] data) {
        Gdx.gl20.glBufferSubData(target, (int) offset, data.length, IntBuffer.wrap(data));
    }

    @Override
    public void glBufferSubData(@NativeType("GLenum") int target, @NativeType("GLintptr") long offset, @NativeType("void const *") float[] data) {
        Gdx.gl20.glBufferSubData(target, (int) offset, data.length, FloatBuffer.wrap(data));
    }

    @NativeType("GLenum")
    @Override
    public int glCheckFramebufferStatus(@NativeType("GLenum") int target) {
        return Gdx.gl20.glCheckFramebufferStatus(target);
    }

    @Override
    public void glClear(@NativeType("GLbitfield") int mask) {
        Gdx.gl20.glClear(mask);
    }

    @Override
    public void glClearColor(@NativeType("GLfloat") float red, @NativeType("GLfloat") float green, @NativeType("GLfloat") float blue, @NativeType("GLfloat") float alpha) {
        Gdx.gl20.glClearColor(red, green, blue, alpha);
    }

    @Override
    public void glClearDepthf(@NativeType("GLfloat") float d) {
        Gdx.gl20.glClearDepthf(d);
    }

    @Override
    public void glClearStencil(@NativeType("GLint") int s) {
        Gdx.gl20.glClearStencil(s);
    }

    @Override
    public void glColorMask(@NativeType("GLboolean") boolean red, @NativeType("GLboolean") boolean green, @NativeType("GLboolean") boolean blue, @NativeType("GLboolean") boolean alpha) {
        Gdx.gl20.glColorMask(red, green, blue, alpha);
    }

    @Override
    public void glCompileShader(@NativeType("GLuint") int shader) {
        Gdx.gl20.glCompileShader(shader);
    }

    @Override
    public void nglCompressedTexImage2D(int target, int level, int internalformat, int width, int height, int border, int imageSize, long data) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glCompressedTexImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @NativeType("GLsizei") int imageSize, @NativeType("void const *") long data) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glCompressedTexImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @Nullable @NativeType("void const *") ByteBuffer data) {
        Gdx.gl20.glCompressedTexImage2D(target, level, internalformat, width, height, border, data.position(), data);
    }

    @Override
    public void nglCompressedTexSubImage2D(int target, int level, int xoffset, int yoffset, int width, int height, int format, int imageSize, long data) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glCompressedTexSubImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLsizei") int imageSize, @NativeType("void const *") long data) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glCompressedTexSubImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("void const *") ByteBuffer data) {
        Gdx.gl20.glCompressedTexSubImage2D(target, level, xoffset, yoffset, width, height, format, data.position(), data);
    }

    @Override
    public void glCopyTexImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int internalformat, @NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border) {
        Gdx.gl20.glCopyTexImage2D(target, level, internalformat, x, y, width, height, border);
    }

    @Override
    public void glCopyTexSubImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height) {
        Gdx.gl20.glCopyTexSubImage2D(target, level, xoffset, yoffset, x, y, width, height);
    }

    @NativeType("GLuint")
    @Override
    public int glCreateProgram() {
        return Gdx.gl20.glCreateProgram();
    }

    @NativeType("GLuint")
    @Override
    public int glCreateShader(@NativeType("GLenum") int type) {
        return Gdx.gl20.glCreateShader(type);
    }

    @Override
    public void glCullFace(@NativeType("GLenum") int mode) {
        Gdx.gl20.glCullFace(mode);
    }

    @Override
    public void nglDeleteBuffers(int n, long buffers) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glDeleteBuffers(@NativeType("GLuint const *") IntBuffer buffers) {
        Gdx.gl20.glDeleteBuffers(buffers.position(), buffers);
    }

    @Override
    public void glDeleteBuffers(@NativeType("GLuint const *") int buffer) {
        Gdx.gl20.glDeleteBuffer(buffer);
    }

    @Override
    public void glDeleteBuffers(@NativeType("GLuint const *") int[] buffers) {
        glDeleteBuffers(IntBuffer.wrap(buffers));
    }

    @Override
    public void nglDeleteFramebuffers(int n, long framebuffers) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glDeleteFramebuffers(@NativeType("GLuint const *") IntBuffer framebuffers) {
        Gdx.gl20.glDeleteFramebuffers(framebuffers.position(), framebuffers);
    }

    @Override
    public void glDeleteFramebuffers(@NativeType("GLuint const *") int framebuffer) {
        Gdx.gl20.glDeleteFramebuffer(framebuffer);
    }

    @Override
    public void glDeleteFramebuffers(@NativeType("GLuint const *") int[] framebuffers) {
        glDeleteFramebuffers(IntBuffer.wrap(framebuffers));
    }

    @Override
    public void glDeleteProgram(@NativeType("GLuint") int program) {
        Gdx.gl20.glDeleteProgram(program);
    }

    @Override
    public void nglDeleteRenderbuffers(int n, long renderbuffers) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glDeleteRenderbuffers(@NativeType("GLuint const *") IntBuffer renderbuffers) {
        Gdx.gl20.glDeleteRenderbuffers(renderbuffers.position(), renderbuffers);
    }

    @Override
    public void glDeleteRenderbuffers(@NativeType("GLuint const *") int renderbuffer) {
        Gdx.gl20.glDeleteRenderbuffer(renderbuffer);
    }

    @Override
    public void glDeleteRenderbuffers(@NativeType("GLuint const *") int[] renderbuffers) {
        glDeleteRenderbuffers(IntBuffer.wrap(renderbuffers));
    }

    @Override
    public void glDeleteShader(@NativeType("GLuint") int shader) {
        Gdx.gl20.glDeleteShader(shader);
    }

    @Override
    public void nglDeleteTextures(int n, long textures) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glDeleteTextures(@NativeType("GLuint const *") IntBuffer textures) {
        Gdx.gl20.glDeleteTextures(textures.position(), textures);
    }

    @Override
    public void glDeleteTextures(@NativeType("GLuint const *") int texture) {
        Gdx.gl20.glDeleteTexture(texture);
    }

    @Override
    public void glDeleteTextures(@NativeType("GLuint const *") int[] textures) {
        glDeleteTextures(IntBuffer.wrap(textures));
    }

    @Override
    public void glDepthFunc(@NativeType("GLenum") int func) {
        Gdx.gl20.glDepthFunc(func);
    }

    @Override
    public void glDepthMask(@NativeType("GLboolean") boolean flag) {
        Gdx.gl20.glDepthMask(flag);
    }

    @Override
    public void glDepthRangef(@NativeType("GLfloat") float n, @NativeType("GLfloat") float f) {
        Gdx.gl20.glDepthRangef(n, f);
    }

    @Override
    public void glDetachShader(@NativeType("GLuint") int program, @NativeType("GLuint") int shader) {
        Gdx.gl20.glDetachShader(program, shader);
    }

    @Override
    public void glDisable(@NativeType("GLenum") int cap) {
        Gdx.gl20.glDisable(cap);
    }

    @Override
    public void glDisableVertexAttribArray(@NativeType("GLuint") int index) {
        Gdx.gl20.glDisableVertexAttribArray(index);
    }

    @Override
    public void glDrawArrays(@NativeType("GLenum") int mode, @NativeType("GLint") int first, @NativeType("GLsizei") int count) {
        Gdx.gl20.glDrawArrays(mode, first, count);
    }

    @Override
    public void nglDrawElements(int mode, int count, int type, long indices) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glDrawElements(@NativeType("GLenum") int mode, @NativeType("GLsizei") int count, @NativeType("GLenum") int type, @NativeType("void const *") long indices) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glDrawElements(@NativeType("GLenum") int mode, @NativeType("GLenum") int type, @NativeType("void const *") ByteBuffer indices) {
        Gdx.gl20.glDrawElements(mode, type, indices.position(), indices);
    }

    @Override
    public void glDrawElements(@NativeType("GLenum") int mode, @NativeType("void const *") ByteBuffer indices) {
        Gdx.gl20.glDrawElements(mode, indices.position(), indices);
    }

    @Override
    public void glDrawElements(@NativeType("GLenum") int mode, @NativeType("void const *") ShortBuffer indices) {
        Gdx.gl20.glDrawElements(mode, indices);
    }

    @Override
    public void glDrawElements(@NativeType("GLenum") int mode, @NativeType("void const *") IntBuffer indices) {
        Gdx.gl20.glDrawElements(mode, indices);
    }

    @Override
    public void glEnable(@NativeType("GLenum") int cap) {
        Gdx.gl20.glEnable(cap);
    }

    @Override
    public void glEnableVertexAttribArray(@NativeType("GLuint") int index) {
        Gdx.gl20.glEnableVertexAttribArray(index);
    }

    @Override
    public void glFinish() {
        Gdx.gl20.glFinish();
    }

    @Override
    public void glFlush() {
        Gdx.gl20.glFlush();
    }

    @Override
    public void glFramebufferRenderbuffer(@NativeType("GLenum") int target, @NativeType("GLenum") int attachment, @NativeType("GLenum") int renderbuffertarget, @NativeType("GLuint") int renderbuffer) {
        Gdx.gl20.glFramebufferRenderbuffer(target, attachment, renderbuffertarget, renderbuffer);
    }

    @Override
    public void glFramebufferTexture2D(@NativeType("GLenum") int target, @NativeType("GLenum") int attachment, @NativeType("GLenum") int textarget, @NativeType("GLuint") int texture, @NativeType("GLint") int level) {
        Gdx.gl20.glFramebufferTexture2D(target, attachment, textarget, texture, level);
    }

    @Override
    public void glFrontFace(@NativeType("GLenum") int mode) {
        Gdx.gl20.glFrontFace(mode);
    }

    @Override
    public void nglGenBuffers(int n, long buffers) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glGenBuffers(@NativeType("GLuint *") IntBuffer buffers) {
        Gdx.gl20.glGenBuffers(buffers.position(), buffers);
    }

    @NativeType("void")
    @Override
    public int glGenBuffers() {
        return Gdx.gl20.glGenBuffer();
    }

    @Override
    public void glGenBuffers(@NativeType("GLuint *") int[] buffers) {
        Gdx.gl20.glGenBuffers(buffers.length, IntBuffer.wrap(buffers));
    }

    @Override
    public void glGenerateMipmap(@NativeType("GLenum") int target) {
        Gdx.gl20.glGenerateMipmap(target);
    }

    @Override
    public void nglGenFramebuffers(int n, long framebuffers) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glGenFramebuffers(@NativeType("GLuint *") IntBuffer framebuffers) {
        Gdx.gl20.glGenFramebuffers(framebuffers.position(), framebuffers);
    }

    @NativeType("void")
    @Override
    public int glGenFramebuffers() {
        return Gdx.gl20.glGenFramebuffer();
    }

    @Override
    public void glGenFramebuffers(@NativeType("GLuint *") int[] framebuffers) {
        Gdx.gl20.glGenFramebuffers(framebuffers.length, IntBuffer.wrap(framebuffers));
    }

    @Override
    public void nglGenRenderbuffers(int n, long renderbuffers) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glGenRenderbuffers(@NativeType("GLuint *") IntBuffer renderbuffers) {
        Gdx.gl20.glGenRenderbuffers(renderbuffers.position(), renderbuffers);
    }

    @NativeType("void")
    @Override
    public int glGenRenderbuffers() {
        return Gdx.gl20.glGenRenderbuffer();
    }

    @Override
    public void glGenRenderbuffers(@NativeType("GLuint *") int[] renderbuffers) {
        glGenRenderbuffers(IntBuffer.wrap(renderbuffers));
    }

    @Override
    public void nglGenTextures(int n, long textures) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glGenTextures(@NativeType("GLuint *") IntBuffer textures) {
        Gdx.gl20.glGenTextures(textures.position(), textures);
    }

    @NativeType("void")
    @Override
    public int glGenTextures() {
        return Gdx.gl20.glGenTexture();
    }

    @Override
    public void glGenTextures(@NativeType("GLuint *") int[] textures) {
        Gdx.gl20.glGenTextures(textures.length, IntBuffer.wrap(textures));
    }

    @Override
    public void nglGetActiveAttrib(int program, int index, int bufSize, long length, long size, long type, long name) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glGetActiveAttrib(@NativeType("GLuint") int program, @NativeType("GLuint") int index, @Nullable @NativeType("GLsizei *") IntBuffer length, @NativeType("GLint *") IntBuffer size, @NativeType("GLenum *") IntBuffer type, @NativeType("GLchar *") ByteBuffer name) {
        Gdx.gl20.glGetActiveAttrib(program, index, length, size, type, name);
    }

    @NativeType("void")
    @Override
    public String glGetActiveAttrib(@NativeType("GLuint") int program, @NativeType("GLuint") int index, @NativeType("GLsizei") int bufSize, @NativeType("GLint *") IntBuffer size, @NativeType("GLenum *") IntBuffer type) {
        return Gdx.gl20.glGetActiveAttrib(program, index, size, type);
    }

    @NativeType("void")
    @Override
    public String glGetActiveAttrib(@NativeType("GLuint") int program, @NativeType("GLuint") int index, @NativeType("GLint *") IntBuffer size, @NativeType("GLenum *") IntBuffer type) {
        return Gdx.gl20.glGetActiveAttrib(program, index, size, type);
    }

    @Override
    public void glGetActiveAttrib(@NativeType("GLuint") int program, @NativeType("GLuint") int index, @Nullable @NativeType("GLsizei *") int[] length, @NativeType("GLint *") int[] size, @NativeType("GLenum *") int[] type, @NativeType("GLchar *") ByteBuffer name) {
        Gdx.gl20.glGetActiveAttrib(program, index, length, size, type, name);
    }

    @Override
    public void nglGetActiveUniform(int program, int index, int bufSize, long length, long size, long type, long name) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glGetActiveUniform(@NativeType("GLuint") int program, @NativeType("GLuint") int index, @Nullable @NativeType("GLsizei *") IntBuffer length, @NativeType("GLint *") IntBuffer size, @NativeType("GLenum *") IntBuffer type, @NativeType("GLchar *") ByteBuffer name) {
        Gdx.gl20.glGetActiveUniform(program, index, length, size, type, name);
    }

    @NativeType("void")
    @Override
    public String glGetActiveUniform(@NativeType("GLuint") int program, @NativeType("GLuint") int index, @NativeType("GLsizei") int bufSize, @NativeType("GLint *") IntBuffer size, @NativeType("GLenum *") IntBuffer type) {
        return Gdx.gl20.glGetActiveUniform(program, index, bufSize, size, type);
    }

    @NativeType("void")
    @Override
    public String glGetActiveUniform(@NativeType("GLuint") int program, @NativeType("GLuint") int index, @NativeType("GLint *") IntBuffer size, @NativeType("GLenum *") IntBuffer type) {
        return Gdx.gl20.glGetActiveUniform(program, index, size, type);
    }

    @Override
    public void glGetActiveUniform(@NativeType("GLuint") int program, @NativeType("GLuint") int index, @Nullable @NativeType("GLsizei *") int[] length, @NativeType("GLint *") int[] size, @NativeType("GLenum *") int[] type, @NativeType("GLchar *") ByteBuffer name) {
        Gdx.gl20.glGetActiveUniform(program, index, length, size, type, name);
    }

    @Override
    public void nglGetAttachedShaders(int program, int maxCount, long count, long shaders) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glGetAttachedShaders(@NativeType("GLuint") int program, @Nullable @NativeType("GLsizei *") IntBuffer count, @NativeType("GLuint *") IntBuffer shaders) {
        Gdx.gl20.glGetAttachedShaders(program, count, shaders);
    }

    @Override
    public void glGetAttachedShaders(@NativeType("GLuint") int program, @Nullable @NativeType("GLsizei *") int[] count, @NativeType("GLuint *") int[] shaders) {
        Gdx.gl20.glGetAttachedShaders(program, count, shaders);
    }

    @Override
    public int nglGetAttribLocation(int program, long name) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @NativeType("GLint")
    @Override
    public int glGetAttribLocation(@NativeType("GLuint") int program, @NativeType("GLchar const *") ByteBuffer name) {
        return Gdx.gl20.glGetAttribLocation(program, name);
    }

    @NativeType("GLint")
    @Override
    public int glGetAttribLocation(@NativeType("GLuint") int program, @NativeType("GLchar const *") CharSequence name) {
        return Gdx.gl20.glGetAttribLocation(program, name);
    }

    @Override
    public void nglGetBooleanv(int pname, long data) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glGetBooleanv(@NativeType("GLenum") int pname, @NativeType("GLboolean *") ByteBuffer data) {
        Gdx.gl20.glGetBooleanv(pname, data);
    }

    @NativeType("void")
    @Override
    public boolean glGetBoolean(@NativeType("GLenum") int pname) {
        return Gdx.gl20.glGetBoolean(pname);
    }

    @Override
    public void nglGetBufferParameteriv(int target, int pname, long params) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glGetBufferParameteriv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
        Gdx.gl20.glGetBufferParameteriv(target, pname, params);
    }

    @Override
    public void glGetBufferParameteriv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
        Gdx.gl20.glGetBufferParameteriv(target, pname, params);
    }

    @NativeType("void")
    @Override
    public int glGetBufferParameteri(@NativeType("GLenum") int target, @NativeType("GLenum") int pname) {
        return Gdx.gl20.glGetBufferParameteri(target, pname);
    }

    @NativeType("GLenum")
    @Override
    public int glGetError() {
        return Gdx.gl20.glGetError();
    }

    @Override
    public void nglGetFloatv(int pname, long data) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glGetFloatv(@NativeType("GLenum") int pname, @NativeType("GLfloat *") FloatBuffer data) {
        Gdx.gl20.glGetFloatv(pname, data);
    }

    @Override
    public void glGetFloatv(@NativeType("GLenum") int pname, @NativeType("GLfloat *") float[] data) {
        Gdx.gl20.glGetFloatv(pname, data);
    }

    @NativeType("void")
    @Override
    public float glGetFloat(@NativeType("GLenum") int pname) {
        return Gdx.gl20.glGetFloat(pname);
    }

    @Override
    public void nglGetFramebufferAttachmentParameteriv(int target, int attachment, int pname, long params) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glGetFramebufferAttachmentParameteriv(@NativeType("GLenum") int target, @NativeType("GLenum") int attachment, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
        Gdx.gl20.glGetFramebufferAttachmentParameteriv(target, attachment, pname, params);
    }

    @Override
    public void glGetFramebufferAttachmentParameteriv(@NativeType("GLenum") int target, @NativeType("GLenum") int attachment, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
        Gdx.gl20.glGetFramebufferAttachmentParameteriv(target, attachment, pname, params);
    }

    @NativeType("void")
    @Override
    public int glGetFramebufferAttachmentParameteri(@NativeType("GLenum") int target, @NativeType("GLenum") int attachment, @NativeType("GLenum") int pname) {
        return Gdx.gl20.glGetFramebufferAttachmentParameteri(target, attachment, pname);
    }

    @Override
    public void nglGetIntegerv(int pname, long data) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glGetIntegerv(@NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer data) {
        Gdx.gl20.glGetIntegerv(pname, data);
    }

    @Override
    public void glGetIntegerv(@NativeType("GLenum") int pname, @NativeType("GLint *") int[] data) {
        Gdx.gl20.glGetIntegerv(pname, data);
    }

    @NativeType("void")
    @Override
    public int glGetInteger(@NativeType("GLenum") int pname) {
        return Gdx.gl20.glGetInteger(pname);
    }

    @Override
    public void nglGetProgramiv(int program, int pname, long params) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glGetProgramiv(@NativeType("GLuint") int program, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
        Gdx.gl20.glGetProgramiv(program, pname, params);
    }

    @Override
    public void glGetProgramiv(@NativeType("GLuint") int program, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
        Gdx.gl20.glGetProgramiv(program, pname, params);
    }

    @NativeType("void")
    @Override
    public int glGetProgrami(@NativeType("GLuint") int program, @NativeType("GLenum") int pname) {
        return Gdx.gl20.glGetProgrami(program, pname);
    }

    @Override
    public void nglGetProgramInfoLog(int program, int bufSize, long length, long infoLog) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glGetProgramInfoLog(@NativeType("GLuint") int program, @Nullable @NativeType("GLsizei *") IntBuffer length, @NativeType("GLchar *") ByteBuffer infoLog) {
        Gdx.gl20.glGetProgramInfoLog(program, length, infoLog);
    }

    @NativeType("void")
    @Override
    public String glGetProgramInfoLog(@NativeType("GLuint") int program, @NativeType("GLsizei") int bufSize) {
        return Gdx.gl20.glGetProgramInfoLog(program, bufSize);
    }

    @NativeType("void")
    @Override
    public String glGetProgramInfoLog(@NativeType("GLuint") int program) {
        return Gdx.gl20.glGetProgramInfoLog(program);
    }

    @Override
    public void glGetProgramInfoLog(@NativeType("GLuint") int program, @Nullable @NativeType("GLsizei *") int[] length, @NativeType("GLchar *") ByteBuffer infoLog) {
        Gdx.gl20.glGetProgramInfoLog(program, length, infoLog);
    }

    @Override
    public void nglGetRenderbufferParameteriv(int target, int pname, long params) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glGetRenderbufferParameteriv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
        Gdx.gl20.glGetRenderbufferParameteriv(target, pname, params);
    }

    @Override
    public void glGetRenderbufferParameteriv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
        Gdx.gl20.glGetRenderbufferParameteriv(target, pname, params);
    }

    @NativeType("void")
    @Override
    public int glGetRenderbufferParameteri(@NativeType("GLenum") int target, @NativeType("GLenum") int pname) {
        return Gdx.gl20.glGetRenderbufferParameteri(target, pname);
    }

    @Override
    public void nglGetShaderiv(int shader, int pname, long params) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glGetShaderiv(@NativeType("GLuint") int shader, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
        Gdx.gl20.glGetShaderiv(shader, pname, params);
    }

    @Override
    public void glGetShaderiv(@NativeType("GLuint") int shader, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
        Gdx.gl20.glGetShaderiv(shader, pname, params);
    }

    @NativeType("void")
    @Override
    public int glGetShaderi(@NativeType("GLuint") int shader, @NativeType("GLenum") int pname) {
        return Gdx.gl20.glGetShaderi(shader, pname);
    }

    @Override
    public void nglGetShaderInfoLog(int shader, int bufSize, long length, long infoLog) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glGetShaderInfoLog(@NativeType("GLuint") int shader, @Nullable @NativeType("GLsizei *") IntBuffer length, @NativeType("GLchar *") ByteBuffer infoLog) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @NativeType("void")
    @Override
    public String glGetShaderInfoLog(@NativeType("GLuint") int shader, @NativeType("GLsizei") int bufSize) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @NativeType("void")
    @Override
    public String glGetShaderInfoLog(@NativeType("GLuint") int shader) {
        return Gdx.gl20.glGetShaderInfoLog(shader);
    }

    @Override
    public void glGetShaderInfoLog(@NativeType("GLuint") int shader, @Nullable @NativeType("GLsizei *") int[] length, @NativeType("GLchar *") ByteBuffer infoLog) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void nglGetShaderPrecisionFormat(int shadertype, int precisiontype, long range, long precision) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glGetShaderPrecisionFormat(@NativeType("GLenum") int shadertype, @NativeType("GLenum") int precisiontype, @NativeType("GLint *") IntBuffer range, @NativeType("GLint *") IntBuffer precision) {
        Gdx.gl20.glGetShaderPrecisionFormat(shadertype, precisiontype, range, precision);
    }

    @Override
    public void glGetShaderPrecisionFormat(@NativeType("GLenum") int shadertype, @NativeType("GLenum") int precisiontype, @NativeType("GLint *") int[] range, @NativeType("GLint *") int[] precision) {
        Gdx.gl20.glGetShaderPrecisionFormat(shadertype, precisiontype, range, precision);
    }

    @Override
    public void nglGetShaderSource(int shader, int bufSize, long length, long source) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glGetShaderSource(@NativeType("GLuint") int shader, @Nullable @NativeType("GLsizei *") IntBuffer length, @NativeType("GLchar *") ByteBuffer source) {
        Gdx.gl20.glGetShaderSource(shader, length, source);
    }

    @NativeType("void")
    @Override
    public String glGetShaderSource(@NativeType("GLuint") int shader, @NativeType("GLsizei") int bufSize) {
        return Gdx.gl20.glGetShaderSource(shader, bufSize);
    }

    @NativeType("void")
    @Override
    public String glGetShaderSource(@NativeType("GLuint") int shader) {
        return Gdx.gl20.glGetShaderSource(shader);
    }

    @Override
    public void glGetShaderSource(@NativeType("GLuint") int shader, @Nullable @NativeType("GLsizei *") int[] length, @NativeType("GLchar *") ByteBuffer source) {
        Gdx.gl20.glGetShaderSource(shader, length, source);
    }

    @Override
    public long nglGetString(int name) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Nullable
    @NativeType("GLubyte const *")
    @Override
    public String glGetString(@NativeType("GLenum") int name) {
        return Gdx.gl20.glGetString(name);
    }

    @Override
    public void nglGetTexParameterfv(int target, int pname, long params) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glGetTexParameterfv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLfloat *") FloatBuffer params) {
        Gdx.gl20.glGetTexParameterfv(target, pname, params);
    }

    @Override
    public void glGetTexParameterfv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLfloat *") float[] params) {
        Gdx.gl20.glGetTexParameterfv(target, pname, params);
    }

    @NativeType("void")
    @Override
    public float glGetTexParameterf(@NativeType("GLenum") int target, @NativeType("GLenum") int pname) {
        return Gdx.gl20.glGetTexParameterf(target, pname);
    }

    @Override
    public void nglGetTexParameteriv(int target, int pname, long params) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glGetTexParameteriv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
        Gdx.gl20.glGetTexParameteriv(target, pname, params);
    }

    @Override
    public void glGetTexParameteriv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
        Gdx.gl20.glGetTexParameteriv(target, pname, params);
    }

    @NativeType("void")
    @Override
    public int glGetTexParameteri(@NativeType("GLenum") int target, @NativeType("GLenum") int pname) {
        return Gdx.gl20.glGetTexParameterfv(target, pname);
    }

    @Override
    public void nglGetUniformfv(int program, int location, long params) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glGetUniformfv(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLfloat *") FloatBuffer params) {
        Gdx.gl20.glGetUniformfv(program, location, params);
    }

    @Override
    public void glGetUniformfv(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLfloat *") float[] params) {
        Gdx.gl20.glGetUniformfv(program, location, FloatBuffer.wrap(params));
    }

    @NativeType("void")
    @Override
    public float glGetUniformf(@NativeType("GLuint") int program, @NativeType("GLint") int location) {
        FloatBuffer buffer = FloatBuffer.wrap(new float[1]);
        Gdx.gl20.glGetUniformfv(program, location, buffer);
        return buffer.get();
    }

    @Override
    public void nglGetUniformiv(int program, int location, long params) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glGetUniformiv(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLint *") IntBuffer params) {
        Gdx.gl20.glGetUniformiv(program, location, params);
    }

    @Override
    public void glGetUniformiv(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLint *") int[] params) {
        Gdx.gl20.glGetUniformiv(program, location, IntBuffer.wrap(params));
    }

    @NativeType("void")
    @Override
    public int glGetUniformi(@NativeType("GLuint") int program, @NativeType("GLint") int location) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public int nglGetUniformLocation(int program, long name) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @NativeType("GLint")
    @Override
    public int glGetUniformLocation(@NativeType("GLuint") int program, @NativeType("GLchar const *") ByteBuffer name) {
        return Gdx.gl20.glGetUniformLocation(program, String.valueOf(name));
    }

    @NativeType("GLint")
    @Override
    public int glGetUniformLocation(@NativeType("GLuint") int program, @NativeType("GLchar const *") CharSequence name) {
        return Gdx.gl20.glGetUniformLocation(program, String.valueOf(name));
    }

    @Override
    public void nglGetVertexAttribfv(int index, int pname, long params) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glGetVertexAttribfv(@NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("GLfloat *") FloatBuffer params) {
        Gdx.gl20.glGetVertexAttribfv(index, pname, params);
    }

    @Override
    public void glGetVertexAttribfv(@NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("GLfloat *") float[] params) {
        Gdx.gl20.glGetVertexAttribfv(index, pname, FloatBuffer.wrap(params));
    }

    @Override
    public void nglGetVertexAttribiv(int index, int pname, long params) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glGetVertexAttribiv(@NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
        Gdx.gl20.glGetVertexAttribiv(index, pname, params);
    }

    @Override
    public void glGetVertexAttribiv(@NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
        Gdx.gl20.glGetVertexAttribiv(index, pname, IntBuffer.wrap(params));
    }

    @Override
    public void nglGetVertexAttribPointerv(int index, int pname, long pointer) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glGetVertexAttribPointerv(@NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("void **") PointerBuffer pointer) {
        Gdx.gl20.glGetVertexAttribPointerv(index, pname, pointer.getByteBuffer(pointer.sizeof()));
    }

    @NativeType("void")
    @Override
    public long glGetVertexAttribPointer(@NativeType("GLuint") int index, @NativeType("GLenum") int pname) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glHint(@NativeType("GLenum") int target, @NativeType("GLenum") int mode) {
        Gdx.gl20.glHint(target, mode);
    }

    @NativeType("GLboolean")
    @Override
    public boolean glIsBuffer(@NativeType("GLuint") int buffer) {
        return Gdx.gl20.glIsBuffer(buffer);
    }

    @NativeType("GLboolean")
    @Override
    public boolean glIsEnabled(@NativeType("GLenum") int cap) {
        return Gdx.gl20.glIsEnabled(cap);
    }

    @NativeType("GLboolean")
    @Override
    public boolean glIsFramebuffer(@NativeType("GLuint") int framebuffer) {
        return Gdx.gl20.glIsFramebuffer(framebuffer);
    }

    @NativeType("GLboolean")
    @Override
    public boolean glIsProgram(@NativeType("GLuint") int program) {
        return Gdx.gl20.glIsProgram(program);
    }

    @NativeType("GLboolean")
    @Override
    public boolean glIsRenderbuffer(@NativeType("GLuint") int renderbuffer) {
        return Gdx.gl20.glIsRenderbuffer(renderbuffer);
    }

    @NativeType("GLboolean")
    @Override
    public boolean glIsShader(@NativeType("GLuint") int shader) {
        return Gdx.gl20.glIsShader(shader);
    }

    @NativeType("GLboolean")
    @Override
    public boolean glIsTexture(@NativeType("GLuint") int texture) {
        return Gdx.gl20.glIsTexture(texture);
    }

    @Override
    public void glLineWidth(@NativeType("GLfloat") float width) {
        Gdx.gl20.glLineWidth(width);
    }

    @Override
    public void glLinkProgram(@NativeType("GLuint") int program) {
        Gdx.gl20.glLinkProgram(program);
    }

    @Override
    public void glPixelStorei(@NativeType("GLenum") int pname, @NativeType("GLint") int param) {
        Gdx.gl20.glPixelStorei(pname, param);
    }

    @Override
    public void glPolygonOffset(@NativeType("GLfloat") float factor, @NativeType("GLfloat") float units) {
        Gdx.gl20.glPolygonOffset(factor, units);
    }

    @Override
    public void nglReadPixels(int x, int y, int width, int height, int format, int type, long pixels) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glReadPixels(@NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") ByteBuffer pixels) {
        Gdx.gl20.glReadPixels(x, y, width, height, format, type, pixels);
    }

    @Override
    public void glReadPixels(@NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") long pixels) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glReadPixels(@NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") ShortBuffer pixels) {
        Gdx.gl20.glReadPixels(x, y, width, height, format, type, pixels);
    }

    @Override
    public void glReadPixels(@NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") IntBuffer pixels) {
        Gdx.gl20.glReadPixels(x, y, width, height, format, type, pixels);
    }

    @Override
    public void glReadPixels(@NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") FloatBuffer pixels) {
        Gdx.gl20.glReadPixels(x, y, width, height, format, type, pixels);
    }

    @Override
    public void glReadPixels(@NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") short[] pixels) {
        Gdx.gl20.glReadPixels(x, y, width, height, format, type, ShortBuffer.wrap(pixels));
    }

    @Override
    public void glReadPixels(@NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") int[] pixels) {
        Gdx.gl20.glReadPixels(x, y, width, height, format, type, IntBuffer.wrap(pixels));
    }

    @Override
    public void glReadPixels(@NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") float[] pixels) {
        Gdx.gl20.glReadPixels(x, y, width, height, format, type, FloatBuffer.wrap(pixels));
    }

    @Override
    public void glReleaseShaderCompiler() {
        Gdx.gl20.glReleaseShaderCompiler();
    }

    @Override
    public void glRenderbufferStorage(@NativeType("GLenum") int target, @NativeType("GLenum") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height) {
        Gdx.gl20.glRenderbufferStorage(target, internalformat, width, height);
    }

    @Override
    public void glSampleCoverage(@NativeType("GLfloat") float value, @NativeType("GLboolean") boolean invert) {
        Gdx.gl20.glSampleCoverage(value, invert);
    }

    @Override
    public void glScissor(@NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height) {
        Gdx.gl20.glScissor(x, y, width, height);
    }

    @Override
    public void nglShaderBinary(int count, long shaders, int binaryformat, long binary, int length) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glShaderBinary(@NativeType("GLuint const *") IntBuffer shaders, @NativeType("GLenum") int binaryformat, @NativeType("void const *") ByteBuffer binary) {
        Gdx.gl20.glShaderBinary(shaders.position(), shaders, binaryformat, binary, binary.position());
    }

    @Override
    public void glShaderBinary(@NativeType("GLuint const *") int[] shaders, @NativeType("GLenum") int binaryformat, @NativeType("void const *") ByteBuffer binary) {
        Gdx.gl20.glShaderBinary(shaders.length, IntBuffer.wrap(shaders), binaryformat, binary, binary.position());
    }

    @Override
    public void nglShaderSource(int shader, int count, long string, long length) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glShaderSource(@NativeType("GLuint") int shader, @NativeType("GLchar const * const *") PointerBuffer string, @Nullable @NativeType("GLint const *") IntBuffer length) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glShaderSource(@NativeType("GLuint") int shader, @NativeType("GLchar const * const *") CharSequence... string) {
        Gdx.gl20.glShaderSource(shader, Arrays.toString(string));
    }

    @Override
    public void glShaderSource(@NativeType("GLuint") int shader, @NativeType("GLchar const * const *") CharSequence string) {
        Gdx.gl20.glShaderSource(shader, String.valueOf(string));
    }

    @Override
    public void glShaderSource(@NativeType("GLuint") int shader, @NativeType("GLchar const * const *") PointerBuffer string, @Nullable @NativeType("GLint const *") int[] length) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glStencilFunc(@NativeType("GLenum") int func, @NativeType("GLint") int ref, @NativeType("GLuint") int mask) {
        Gdx.gl20.glStencilFunc(func, ref, mask);
    }

    @Override
    public void glStencilFuncSeparate(@NativeType("GLenum") int face, @NativeType("GLenum") int func, @NativeType("GLint") int ref, @NativeType("GLuint") int mask) {
        Gdx.gl20.glStencilFuncSeparate(face, func, ref, mask);
    }

    @Override
    public void glStencilMask(@NativeType("GLuint") int mask) {
        Gdx.gl20.glStencilMask(mask);
    }

    @Override
    public void glStencilMaskSeparate(@NativeType("GLenum") int face, @NativeType("GLuint") int mask) {
        Gdx.gl20.glStencilMaskSeparate(face, mask);
    }

    @Override
    public void glStencilOp(@NativeType("GLenum") int fail, @NativeType("GLenum") int zfail, @NativeType("GLenum") int zpass) {
        Gdx.gl20.glStencilOp(fail, zfail, zpass);
    }

    @Override
    public void glStencilOpSeparate(@NativeType("GLenum") int face, @NativeType("GLenum") int sfail, @NativeType("GLenum") int dpfail, @NativeType("GLenum") int dppass) {
        Gdx.gl20.glStencilOpSeparate(face, sfail, dpfail, dppass);
    }

    @Override
    public void nglTexImage2D(int target, int level, int internalformat, int width, int height, int border, int format, int type, long pixels) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glTexImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") ByteBuffer pixels) {
        Gdx.gl20.glTexImage2D(target, level, internalformat, width, height, border, format, type, pixels);
    }

    @Override
    public void glTexImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") long pixels) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glTexImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") ShortBuffer pixels) {
        Gdx.gl20.glTexImage2D(target, level, internalformat, width, height, border, format, type, pixels);
    }

    @Override
    public void glTexImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") IntBuffer pixels) {
        Gdx.gl20.glTexImage2D(target, level, internalformat, width, height, border, format, type, pixels);
    }

    @Override
    public void glTexImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") FloatBuffer pixels) {
        Gdx.gl20.glTexImage2D(target, level, internalformat, width, height, border, format, type, pixels);
    }

    @Override
    public void glTexImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") short[] pixels) {
        Gdx.gl20.glTexImage2D(target, level, internalformat, width, height, border, format, type, ShortBuffer.wrap(pixels));
    }

    @Override
    public void glTexImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") int[] pixels) {
        Gdx.gl20.glTexImage2D(target, level, internalformat, width, height, border, format, type, IntBuffer.wrap(pixels));
    }

    @Override
    public void glTexImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") float[] pixels) {
        Gdx.gl20.glTexImage2D(target, level, internalformat, width, height, border, format, type, FloatBuffer.wrap(pixels));
    }

    @Override
    public void glTexParameterf(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLfloat") float param) {
        Gdx.gl20.glTexParameterf(target, pname, param);
    }

    @Override
    public void nglTexParameterfv(int target, int pname, long params) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glTexParameterfv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLfloat const *") FloatBuffer params) {
        Gdx.gl20.glTexParameterfv(target, pname, params);
    }

    @Override
    public void glTexParameterfv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLfloat const *") float[] params) {
        Gdx.gl20.glTexParameterfv(target, pname, FloatBuffer.wrap(params));
    }

    @Override
    public void glTexParameteri(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint") int param) {
        Gdx.gl20.glTexParameteri(target, pname, param);
    }

    @Override
    public void nglTexParameteriv(int target, int pname, long params) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glTexParameteriv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint const *") IntBuffer params) {
        Gdx.gl20.glTexParameteriv(target, pname, params);
    }

    @Override
    public void glTexParameteriv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint const *") int[] params) {
        Gdx.gl20.glTexParameteriv(target, pname, IntBuffer.wrap(params));
    }

    @Override
    public void nglTexSubImage2D(int target, int level, int xoffset, int yoffset, int width, int height, int format, int type, long pixels) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glTexSubImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") ByteBuffer pixels) {
        Gdx.gl20.glTexSubImage2D(target, level, xoffset, yoffset, width, height, format, type, pixels);
    }

    @Override
    public void glTexSubImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") long pixels) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glTexSubImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") ShortBuffer pixels) {
        Gdx.gl20.glTexSubImage2D(target, level, xoffset, yoffset, width, height, format, type, pixels);
    }

    @Override
    public void glTexSubImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") IntBuffer pixels) {
        Gdx.gl20.glTexSubImage2D(target, level, xoffset, yoffset, width, height, format, type, pixels);
    }

    @Override
    public void glTexSubImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") FloatBuffer pixels) {
        Gdx.gl20.glTexSubImage2D(target, level, xoffset, yoffset, width, height, format, type, pixels);
    }

    @Override
    public void glTexSubImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") short[] pixels) {
        Gdx.gl20.glTexSubImage2D(target, level, xoffset, yoffset, width, height, format, type, ShortBuffer.wrap(pixels));
    }

    @Override
    public void glTexSubImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") int[] pixels) {
        Gdx.gl20.glTexSubImage2D(target, level, xoffset, yoffset, width, height, format, type, IntBuffer.wrap(pixels));
    }

    @Override
    public void glTexSubImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") float[] pixels) {
        Gdx.gl20.glTexSubImage2D(target, level, xoffset, yoffset, width, height, format, type, FloatBuffer.wrap(pixels));
    }

    @Override
    public void glUniform1f(@NativeType("GLint") int location, @NativeType("GLfloat") float v0) {
        Gdx.gl20.glUniform1f(location, v0);
    }

    @Override
    public void nglUniform1fv(int location, int count, long value) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glUniform1fv(@NativeType("GLint") int location, @NativeType("GLfloat const *") FloatBuffer value) {
        Gdx.gl20.glUniform1fv(location, value.position(), value);
    }

    @Override
    public void glUniform1fv(@NativeType("GLint") int location, @NativeType("GLfloat const *") float[] value) {
        Gdx.gl20.glUniform1fv(location, value.length, FloatBuffer.wrap(value));
    }

    @Override
    public void glUniform1i(@NativeType("GLint") int location, @NativeType("GLint") int v0) {
        Gdx.gl20.glUniform1i(location, v0);
    }

    @Override
    public void nglUniform1iv(int location, int count, long value) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glUniform1iv(@NativeType("GLint") int location, @NativeType("GLint const *") IntBuffer value) {
        Gdx.gl20.glUniform1iv(location, value.position(), value);
    }

    @Override
    public void glUniform1iv(@NativeType("GLint") int location, @NativeType("GLint const *") int[] value) {
        Gdx.gl20.glUniform1iv(location, value.length, IntBuffer.wrap(value));
    }

    @Override
    public void glUniform2f(@NativeType("GLint") int location, @NativeType("GLfloat") float v0, @NativeType("GLfloat") float v1) {
        Gdx.gl20.glUniform2f(location, v0, v1);
    }

    @Override
    public void nglUniform2fv(int location, int count, long value) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glUniform2fv(@NativeType("GLint") int location, @NativeType("GLfloat const *") FloatBuffer value) {
        Gdx.gl20.glUniform2fv(location, value.position(), value);
    }

    @Override
    public void glUniform2fv(@NativeType("GLint") int location, @NativeType("GLfloat const *") float[] value) {
        Gdx.gl20.glUniform2fv(location, value.length, FloatBuffer.wrap(value));
    }

    @Override
    public void glUniform2i(@NativeType("GLint") int location, @NativeType("GLint") int v0, @NativeType("GLint") int v1) {
        Gdx.gl20.glUniform2i(location, v0, v1);
    }

    @Override
    public void nglUniform2iv(int location, int count, long value) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glUniform2iv(@NativeType("GLint") int location, @NativeType("GLint const *") IntBuffer value) {
        Gdx.gl20.glUniform2iv(location, value.position(), value);
    }

    @Override
    public void glUniform2iv(@NativeType("GLint") int location, @NativeType("GLint const *") int[] value) {
        Gdx.gl20.glUniform2iv(location, value.length, IntBuffer.wrap(value));
    }

    @Override
    public void glUniform3f(@NativeType("GLint") int location, @NativeType("GLfloat") float v0, @NativeType("GLfloat") float v1, @NativeType("GLfloat") float v2) {
        Gdx.gl20.glUniform3f(location, v0, v1, v2);
    }

    @Override
    public void nglUniform3fv(int location, int count, long value) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glUniform3fv(@NativeType("GLint") int location, @NativeType("GLfloat const *") FloatBuffer value) {
        Gdx.gl20.glUniform3fv(location, value.position(), value);
    }

    @Override
    public void glUniform3fv(@NativeType("GLint") int location, @NativeType("GLfloat const *") float[] value) {
        Gdx.gl20.glUniform3fv(location, value.length, FloatBuffer.wrap(value));
    }

    @Override
    public void glUniform3i(@NativeType("GLint") int location, @NativeType("GLint") int v0, @NativeType("GLint") int v1, @NativeType("GLint") int v2) {
        Gdx.gl20.glUniform3i(location, v0, v1, v2);
    }

    @Override
    public void nglUniform3iv(int location, int count, long value) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glUniform3iv(@NativeType("GLint") int location, @NativeType("GLint const *") IntBuffer value) {
        Gdx.gl20.glUniform3iv(location, value.position(), value);
    }

    @Override
    public void glUniform3iv(@NativeType("GLint") int location, @NativeType("GLint const *") int[] value) {
        Gdx.gl20.glUniform3iv(location, value.length, IntBuffer.wrap(value));
    }

    @Override
    public void glUniform4f(@NativeType("GLint") int location, @NativeType("GLfloat") float v0, @NativeType("GLfloat") float v1, @NativeType("GLfloat") float v2, @NativeType("GLfloat") float v3) {
        Gdx.gl20.glUniform4f(location, v0, v1, v2, v3);
    }

    @Override
    public void nglUniform4fv(int location, int count, long value) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glUniform4fv(@NativeType("GLint") int location, @NativeType("GLfloat const *") FloatBuffer value) {
        Gdx.gl20.glUniform4fv(location, value.position(), value);
    }

    @Override
    public void glUniform4fv(@NativeType("GLint") int location, @NativeType("GLfloat const *") float[] value) {
        Gdx.gl20.glUniform4fv(location, value.length, FloatBuffer.wrap(value));
    }

    @Override
    public void glUniform4i(@NativeType("GLint") int location, @NativeType("GLint") int v0, @NativeType("GLint") int v1, @NativeType("GLint") int v2, @NativeType("GLint") int v3) {
        Gdx.gl20.glUniform4i(location, v0, v1, v2, v3);
    }

    @Override
    public void nglUniform4iv(int location, int count, long value) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glUniform4iv(@NativeType("GLint") int location, @NativeType("GLint const *") IntBuffer value) {
        Gdx.gl20.glUniform4iv(location, value.position(), value);
    }

    @Override
    public void glUniform4iv(@NativeType("GLint") int location, @NativeType("GLint const *") int[] value) {
        Gdx.gl20.glUniform4iv(location, value.length, IntBuffer.wrap(value));
    }

    @Override
    public void nglUniformMatrix2fv(int location, int count, boolean transpose, long value) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glUniformMatrix2fv(@NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") FloatBuffer value) {
        Gdx.gl20.glUniformMatrix2fv(location, value.position(), transpose, value);
    }

    @Override
    public void glUniformMatrix2fv(@NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") float[] value) {
        Gdx.gl20.glUniformMatrix2fv(location, value.length, transpose, FloatBuffer.wrap(value));
    }

    @Override
    public void nglUniformMatrix3fv(int location, int count, boolean transpose, long value) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glUniformMatrix3fv(@NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") FloatBuffer value) {
        Gdx.gl20.glUniformMatrix3fv(location, value.position(), transpose, value);
    }

    @Override
    public void glUniformMatrix3fv(@NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") float[] value) {
        Gdx.gl20.glUniformMatrix3fv(location, value.length, transpose, FloatBuffer.wrap(value));
    }

    @Override
    public void nglUniformMatrix4fv(int location, int count, boolean transpose, long value) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glUniformMatrix4fv(@NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") FloatBuffer value) {
        Gdx.gl20.glUniformMatrix4fv(location, value.position(), transpose, value);
    }

    @Override
    public void glUniformMatrix4fv(@NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") float[] value) {
        Gdx.gl20.glUniformMatrix4fv(location, value.length, transpose, FloatBuffer.wrap(value));
    }

    @Override
    public void glUseProgram(@NativeType("GLuint") int program) {
        Gdx.gl20.glUseProgram(program);
    }

    @Override
    public void glValidateProgram(@NativeType("GLuint") int program) {
        Gdx.gl20.glValidateProgram(program);
    }

    @Override
    public void glVertexAttrib1f(@NativeType("GLuint") int index, @NativeType("GLfloat") float x) {
        Gdx.gl20.glVertexAttrib1f(index, x);
    }

    @Override
    public void nglVertexAttrib1fv(int index, long v) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glVertexAttrib1fv(@NativeType("GLuint") int index, @NativeType("GLfloat const *") FloatBuffer v) {
        Gdx.gl20.glVertexAttrib1fv(index, v);
    }

    @Override
    public void glVertexAttrib1fv(@NativeType("GLuint") int index, @NativeType("GLfloat const *") float[] v) {
        Gdx.gl20.glVertexAttrib1fv(index, FloatBuffer.wrap(v));
    }

    @Override
    public void glVertexAttrib2f(@NativeType("GLuint") int index, @NativeType("GLfloat") float x, @NativeType("GLfloat") float y) {
        Gdx.gl20.glVertexAttrib2f(index, x, y);
    }

    @Override
    public void nglVertexAttrib2fv(int index, long v) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glVertexAttrib2fv(@NativeType("GLuint") int index, @NativeType("GLfloat const *") FloatBuffer v) {
        Gdx.gl20.glVertexAttrib2fv(index, v);
    }

    @Override
    public void glVertexAttrib2fv(@NativeType("GLuint") int index, @NativeType("GLfloat const *") float[] v) {
        Gdx.gl20.glVertexAttrib2fv(index, FloatBuffer.wrap(v));
    }

    @Override
    public void glVertexAttrib3f(@NativeType("GLuint") int index, @NativeType("GLfloat") float x, @NativeType("GLfloat") float y, @NativeType("GLfloat") float z) {
        Gdx.gl20.glVertexAttrib3f(index, x, y, z);
    }

    @Override
    public void nglVertexAttrib3fv(int index, long v) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glVertexAttrib3fv(@NativeType("GLuint") int index, @NativeType("GLfloat const *") FloatBuffer v) {
        Gdx.gl20.glVertexAttrib3fv(index, v);
    }

    @Override
    public void glVertexAttrib3fv(@NativeType("GLuint") int index, @NativeType("GLfloat const *") float[] v) {
        Gdx.gl20.glVertexAttrib3fv(index, FloatBuffer.wrap(v));
    }

    @Override
    public void glVertexAttrib4f(@NativeType("GLuint") int index, @NativeType("GLfloat") float x, @NativeType("GLfloat") float y, @NativeType("GLfloat") float z, @NativeType("GLfloat") float w) {
        Gdx.gl20.glVertexAttrib4f(index, x, y, z, w);
    }

    @Override
    public void nglVertexAttrib4fv(int index, long v) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glVertexAttrib4fv(@NativeType("GLuint") int index, @NativeType("GLfloat const *") FloatBuffer v) {
        Gdx.gl20.glVertexAttrib4fv(index, v);
    }

    @Override
    public void glVertexAttrib4fv(@NativeType("GLuint") int index, @NativeType("GLfloat const *") float[] v) {
        Gdx.gl20.glVertexAttrib4fv(index, FloatBuffer.wrap(v));
    }

    @Override
    public void nglVertexAttribPointer(int index, int size, int type, boolean normalized, int stride, long pointer) {
        throw new IllegalStateException(NOT_AVAILABLE_IN_GDX_BACKEND);
    }

    @Override
    public void glVertexAttribPointer(@NativeType("GLuint") int index, @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLsizei") int stride, @NativeType("void const *") ByteBuffer pointer) {
        Gdx.gl20.glVertexAttribPointer(index, size, type, normalized, stride, pointer);
    }

    @Override
    public void glVertexAttribPointer(@NativeType("GLuint") int index, @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLsizei") int stride, @NativeType("void const *") long pointer) {
        Gdx.gl20.glVertexAttribPointer(index, size, type, normalized, stride, (int) pointer);
    }

    @Override
    public void glVertexAttribPointer(@NativeType("GLuint") int index, @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLsizei") int stride, @NativeType("void const *") ShortBuffer pointer) {
        Gdx.gl20.glVertexAttribPointer(index, size, type, normalized, stride, pointer);
    }

    @Override
    public void glVertexAttribPointer(@NativeType("GLuint") int index, @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLsizei") int stride, @NativeType("void const *") IntBuffer pointer) {
        Gdx.gl20.glVertexAttribPointer(index, size, type, normalized, stride, pointer);
    }

    @Override
    public void glVertexAttribPointer(@NativeType("GLuint") int index, @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLsizei") int stride, @NativeType("void const *") FloatBuffer pointer) {
        Gdx.gl20.glVertexAttribPointer(index, size, type, normalized, stride, pointer);
    }

    @Override
    public void glViewport(@NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height) {
        Gdx.gl20.glViewport(x, y, width, height);
    }

}
