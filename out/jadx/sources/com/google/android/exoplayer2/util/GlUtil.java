package com.google.android.exoplayer2.util;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.GLU;
import android.opengl.Matrix;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
public final class GlUtil {

    /* JADX INFO: renamed from: a */
    public static final int[] f80487a = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12326, 0, 12344};

    /* JADX INFO: renamed from: b */
    public static final int[] f80488b = {12352, 4, 12324, 10, 12323, 10, 12322, 10, 12321, 2, 12325, 0, 12326, 0, 12344};

    /* JADX INFO: renamed from: c */
    private static final int[] f80489c = {12445, 13120, 12344, 12344};

    /* JADX INFO: renamed from: d */
    private static final int[] f80490d = {12344};

    /* JADX INFO: loaded from: classes14.dex */
    @RequiresApi
    private static final class Api17 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static EGLContext m73710a(EGLContext eGLContext, EGLDisplay eGLDisplay, int i3, int[] iArr) throws GlException {
            EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplay, m73718i(eGLDisplay, iArr), eGLContext, new int[]{12440, i3, 12344}, 0);
            if (eGLContextEglCreateContext != null) {
                GlUtil.m73701d();
                return eGLContextEglCreateContext;
            }
            EGL14.eglTerminate(eGLDisplay);
            throw new GlException("eglCreateContext() failed to create a valid context. The device may not support EGL version " + i3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        public static EGLDisplay m73711b() throws GlException {
            EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
            GlUtil.m73702e(!eGLDisplayEglGetDisplay.equals(EGL14.EGL_NO_DISPLAY), "No EGL display.");
            GlUtil.m73702e(EGL14.eglInitialize(eGLDisplayEglGetDisplay, new int[1], 0, new int[1], 0), "Error in eglInitialize.");
            GlUtil.m73701d();
            return eGLDisplayEglGetDisplay;
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        public static EGLSurface m73712c(EGLDisplay eGLDisplay, int[] iArr, int[] iArr2) throws GlException {
            EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, m73718i(eGLDisplay, iArr), iArr2, 0);
            GlUtil.m73700c("Error creating surface");
            return eGLSurfaceEglCreatePbufferSurface;
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        public static EGLSurface m73713d(EGLDisplay eGLDisplay, Object obj, int[] iArr, int[] iArr2) throws GlException {
            EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplay, m73718i(eGLDisplay, iArr), obj, iArr2, 0);
            GlUtil.m73700c("Error creating surface");
            return eGLSurfaceEglCreateWindowSurface;
        }

        @DoNotInline
        /* JADX INFO: renamed from: e */
        public static void m73714e(@Nullable EGLDisplay eGLDisplay, @Nullable EGLContext eGLContext) throws GlException {
            if (eGLDisplay == null) {
                return;
            }
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            GlUtil.m73700c("Error releasing context");
            if (eGLContext != null) {
                EGL14.eglDestroyContext(eGLDisplay, eGLContext);
                GlUtil.m73700c("Error destroying context");
            }
            EGL14.eglReleaseThread();
            GlUtil.m73700c("Error releasing thread");
            EGL14.eglTerminate(eGLDisplay);
            GlUtil.m73700c("Error terminating display");
        }

        @DoNotInline
        /* JADX INFO: renamed from: f */
        public static void m73715f(@Nullable EGLDisplay eGLDisplay, @Nullable EGLSurface eGLSurface) throws GlException {
            if (eGLDisplay == null || eGLSurface == null) {
                return;
            }
            EGL14.eglDestroySurface(eGLDisplay, eGLSurface);
            GlUtil.m73700c("Error destroying surface");
        }

        @DoNotInline
        /* JADX INFO: renamed from: g */
        public static void m73716g(int i3, int i4, int i5) throws GlException {
            GlUtil.m73702e(!Util.m74015c(EGL14.eglGetCurrentContext(), EGL14.EGL_NO_CONTEXT), "No current context");
            int[] iArr = new int[1];
            GLES20.glGetIntegerv(36006, iArr, 0);
            if (iArr[0] != i3) {
                GLES20.glBindFramebuffer(36160, i3);
            }
            GlUtil.m73701d();
            GLES20.glViewport(0, 0, i4, i5);
            GlUtil.m73701d();
        }

        @DoNotInline
        /* JADX INFO: renamed from: h */
        public static void m73717h(EGLDisplay eGLDisplay, EGLContext eGLContext, EGLSurface eGLSurface, int i3, int i4, int i5) throws GlException {
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, eGLContext);
            GlUtil.m73700c("Error making context current");
            m73716g(i3, i4, i5);
        }

        @DoNotInline
        /* JADX INFO: renamed from: i */
        private static EGLConfig m73718i(EGLDisplay eGLDisplay, int[] iArr) throws GlException {
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            if (EGL14.eglChooseConfig(eGLDisplay, iArr, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
                return eGLConfigArr[0];
            }
            throw new GlException("eglChooseConfig failed.");
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public static final class GlException extends Exception {
        public GlException(String str) {
            super(str);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m73699b(int i3, int i4) throws GlException {
        GLES20.glBindTexture(i3, i4);
        m73701d();
        GLES20.glTexParameteri(i3, 10240, 9729);
        m73701d();
        GLES20.glTexParameteri(i3, 10241, 9729);
        m73701d();
        GLES20.glTexParameteri(i3, 10242, 33071);
        m73701d();
        GLES20.glTexParameteri(i3, 10243, 33071);
        m73701d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static void m73700c(String str) throws GlException {
        int iEglGetError = EGL14.eglGetError();
        m73702e(iEglGetError == 12288, str + ", error code: " + iEglGetError);
    }

    /* JADX INFO: renamed from: d */
    public static void m73701d() throws GlException {
        StringBuilder sb = new StringBuilder();
        boolean z2 = false;
        while (true) {
            int iGlGetError = GLES20.glGetError();
            if (iGlGetError == 0) {
                break;
            }
            if (z2) {
                sb.append('\n');
            }
            sb.append("glError: ");
            sb.append(GLU.gluErrorString(iGlGetError));
            z2 = true;
        }
        if (z2) {
            throw new GlException(sb.toString());
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m73702e(boolean z2, String str) throws GlException {
        if (!z2) {
            throw new GlException(str);
        }
    }

    /* JADX INFO: renamed from: f */
    private static FloatBuffer m73703f(int i3) {
        return ByteBuffer.allocateDirect(i3 * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
    }

    /* JADX INFO: renamed from: g */
    public static FloatBuffer m73704g(float[] fArr) {
        return (FloatBuffer) m73703f(fArr.length).put(fArr).flip();
    }

    /* JADX INFO: renamed from: h */
    public static int m73705h() throws GlException {
        int iM73706i = m73706i();
        m73699b(36197, iM73706i);
        return iM73706i;
    }

    /* JADX INFO: renamed from: i */
    private static int m73706i() throws GlException {
        m73702e(!Util.m74015c(EGL14.eglGetCurrentContext(), EGL14.EGL_NO_CONTEXT), "No current context");
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        m73701d();
        return iArr[0];
    }

    /* JADX INFO: renamed from: j */
    public static boolean m73707j(Context context) {
        String strEglQueryString;
        int i3 = Util.f80617a;
        if (i3 < 24) {
            return false;
        }
        if (i3 >= 26 || !("samsung".equals(Util.f80619c) || "XT1650".equals(Util.f80620d))) {
            return (i3 >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) && (strEglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && strEglQueryString.contains("EGL_EXT_protected_content");
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m73708k() {
        String strEglQueryString;
        return Util.f80617a >= 17 && (strEglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && strEglQueryString.contains("EGL_KHR_surfaceless_context");
    }

    /* JADX INFO: renamed from: l */
    public static void m73709l(float[] fArr) {
        Matrix.setIdentityM(fArr, 0);
    }
}
