package androidx.media3.common.util;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.GLES30;
import android.opengl.GLU;
import android.opengl.Matrix;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes14.dex */
@UnstableApi
public final class GlUtil {

    /* JADX INFO: renamed from: a */
    public static final int[] f39874a = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12326, 0, 12344};

    /* JADX INFO: renamed from: b */
    public static final int[] f39875b = {12352, 4, 12324, 10, 12323, 10, 12322, 10, 12321, 2, 12325, 0, 12326, 0, 12344};

    /* JADX INFO: renamed from: c */
    private static final int[] f39876c = {12445, 13120, 12344, 12344};

    /* JADX INFO: renamed from: d */
    private static final int[] f39877d = {12344};

    /* JADX INFO: loaded from: classes10.dex */
    @RequiresApi
    private static final class Api17 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static void m32723a(String str) throws GlException {
            int iEglGetError = EGL14.eglGetError();
            if (iEglGetError == 12288) {
                return;
            }
            throw new GlException(str + ", error code: 0x" + Integer.toHexString(iEglGetError));
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        public static EGLContext m32724b(EGLContext eGLContext, EGLDisplay eGLDisplay, int i3, int[] iArr) throws GlException {
            EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplay, m32733k(eGLDisplay, iArr), eGLContext, new int[]{12440, i3, 12344}, 0);
            if (eGLContextEglCreateContext != null) {
                GlUtil.m32713b();
                return eGLContextEglCreateContext;
            }
            EGL14.eglTerminate(eGLDisplay);
            throw new GlException("eglCreateContext() failed to create a valid context. The device may not support EGL version " + i3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        public static EGLSurface m32725c(EGLDisplay eGLDisplay, int[] iArr, int[] iArr2) throws GlException {
            EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, m32733k(eGLDisplay, iArr), iArr2, 0);
            m32723a("Error creating a new EGL Pbuffer surface");
            return eGLSurfaceEglCreatePbufferSurface;
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        public static EGLSurface m32726d(EGLDisplay eGLDisplay, Object obj, int[] iArr, int[] iArr2) throws GlException {
            EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplay, m32733k(eGLDisplay, iArr), obj, iArr2, 0);
            m32723a("Error creating a new EGL surface");
            return eGLSurfaceEglCreateWindowSurface;
        }

        @DoNotInline
        /* JADX INFO: renamed from: e */
        public static void m32727e(@Nullable EGLDisplay eGLDisplay, @Nullable EGLContext eGLContext) throws GlException {
            if (eGLDisplay == null) {
                return;
            }
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            m32723a("Error releasing context");
            if (eGLContext != null) {
                EGL14.eglDestroyContext(eGLDisplay, eGLContext);
                m32723a("Error destroying context");
            }
            EGL14.eglReleaseThread();
            m32723a("Error releasing thread");
            EGL14.eglTerminate(eGLDisplay);
            m32723a("Error terminating display");
        }

        @DoNotInline
        /* JADX INFO: renamed from: f */
        public static void m32728f(@Nullable EGLDisplay eGLDisplay, @Nullable EGLSurface eGLSurface) throws GlException {
            if (eGLDisplay == null || eGLSurface == null) {
                return;
            }
            EGL14.eglDestroySurface(eGLDisplay, eGLSurface);
            m32723a("Error destroying surface");
        }

        @DoNotInline
        /* JADX INFO: renamed from: g */
        public static void m32729g(EGLDisplay eGLDisplay, EGLContext eGLContext, EGLSurface eGLSurface, int i3, int i4, int i5) throws GlException {
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, eGLContext);
            m32723a("Error making context current");
            GlUtil.m32718g(i3, i4, i5);
        }

        @DoNotInline
        /* JADX INFO: renamed from: h */
        public static int m32730h() throws GlException {
            int[] iArr = new int[1];
            EGL14.eglQueryContext(EGL14.eglGetDisplay(0), EGL14.eglGetCurrentContext(), 12440, iArr, 0);
            GlUtil.m32713b();
            return iArr[0];
        }

        @DoNotInline
        /* JADX INFO: renamed from: i */
        public static EGLContext m32731i() {
            return EGL14.eglGetCurrentContext();
        }

        @DoNotInline
        /* JADX INFO: renamed from: j */
        public static EGLDisplay m32732j() throws GlException {
            EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
            GlUtil.m32714c(!eGLDisplayEglGetDisplay.equals(EGL14.EGL_NO_DISPLAY), "No EGL display.");
            GlUtil.m32714c(EGL14.eglInitialize(eGLDisplayEglGetDisplay, new int[1], 0, new int[1], 0), "Error in eglInitialize.");
            GlUtil.m32713b();
            return eGLDisplayEglGetDisplay;
        }

        @DoNotInline
        /* JADX INFO: renamed from: k */
        private static EGLConfig m32733k(EGLDisplay eGLDisplay, int[] iArr) throws GlException {
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            if (EGL14.eglChooseConfig(eGLDisplay, iArr, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
                return eGLConfigArr[0];
            }
            throw new GlException("eglChooseConfig failed.");
        }

        @DoNotInline
        /* JADX INFO: renamed from: l */
        public static boolean m32734l(String str) {
            String strEglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373);
            return strEglQueryString != null && strEglQueryString.contains(str);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @RequiresApi
    private static final class Api18 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static long m32735a() throws GlException {
            long jGlFenceSync = GLES30.glFenceSync(37143, 0);
            GlUtil.m32713b();
            GLES20.glFlush();
            GlUtil.m32713b();
            return jGlFenceSync;
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        public static void m32736b(long j3) throws GlException {
            GLES30.glDeleteSync(j3);
            GlUtil.m32713b();
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        public static void m32737c(long j3) throws GlException {
            GLES30.glWaitSync(j3, 0, -1L);
            GlUtil.m32713b();
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class GlException extends Exception {
        public GlException(String str) {
            super(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m32712a(int i3, int i4) throws GlException {
        GLES20.glBindTexture(i3, i4);
        m32713b();
        GLES20.glTexParameteri(i3, 10240, 9729);
        m32713b();
        GLES20.glTexParameteri(i3, 10241, 9729);
        m32713b();
        GLES20.glTexParameteri(i3, 10242, 33071);
        m32713b();
        GLES20.glTexParameteri(i3, 10243, 33071);
        m32713b();
    }

    /* JADX INFO: renamed from: b */
    public static void m32713b() throws GlException {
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
            String strGluErrorString = GLU.gluErrorString(iGlGetError);
            if (strGluErrorString == null) {
                strGluErrorString = "error code: 0x" + Integer.toHexString(iGlGetError);
            }
            sb.append("glError: ");
            sb.append(strGluErrorString);
            z2 = true;
        }
        if (z2) {
            throw new GlException(sb.toString());
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m32714c(boolean z2, String str) throws GlException {
        if (!z2) {
            throw new GlException(str);
        }
    }

    /* JADX INFO: renamed from: d */
    private static FloatBuffer m32715d(int i3) {
        return ByteBuffer.allocateDirect(i3 * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
    }

    /* JADX INFO: renamed from: e */
    public static FloatBuffer m32716e(float[] fArr) {
        return (FloatBuffer) m32715d(fArr.length).put(fArr).flip();
    }

    /* JADX INFO: renamed from: f */
    public static int m32717f() throws GlException {
        int iM32719h = m32719h();
        m32712a(36197, iM32719h);
        return iM32719h;
    }

    /* JADX INFO: renamed from: g */
    public static void m32718g(int i3, int i4, int i5) throws GlException {
        int[] iArr = new int[1];
        GLES20.glGetIntegerv(36006, iArr, 0);
        if (iArr[0] != i3) {
            GLES20.glBindFramebuffer(36160, i3);
        }
        m32713b();
        GLES20.glViewport(0, 0, i4, i5);
        m32713b();
    }

    /* JADX INFO: renamed from: h */
    private static int m32719h() throws GlException {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        m32713b();
        return iArr[0];
    }

    /* JADX INFO: renamed from: i */
    public static boolean m32720i(Context context) {
        int i3 = Util.f39943a;
        if (i3 < 24) {
            return false;
        }
        if (i3 < 26 && ("samsung".equals(Util.f39945c) || "XT1650".equals(Util.f39946d))) {
            return false;
        }
        if (i3 >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) {
            return Api17.m32734l("EGL_EXT_protected_content");
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m32721j() {
        return Util.f39943a >= 17 && Api17.m32734l("EGL_KHR_surfaceless_context");
    }

    /* JADX INFO: renamed from: k */
    public static void m32722k(float[] fArr) {
        Matrix.setIdentityM(fArr, 0);
    }
}
