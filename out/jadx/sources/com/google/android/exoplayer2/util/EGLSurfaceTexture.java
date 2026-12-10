package com.google.android.exoplayer2.util;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import androidx.annotation.RequiresApi;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes5.dex */
@RequiresApi
@Deprecated
public final class EGLSurfaceTexture implements SurfaceTexture.OnFrameAvailableListener, Runnable {

    /* JADX INFO: renamed from: j */
    private static final int[] f80445j = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};

    /* JADX INFO: renamed from: b */
    private final Handler f80446b;

    /* JADX INFO: renamed from: c */
    private final int[] f80447c;

    /* JADX INFO: renamed from: d */
    private final TextureImageListener f80448d;

    /* JADX INFO: renamed from: f */
    private EGLDisplay f80449f;

    /* JADX INFO: renamed from: g */
    private EGLContext f80450g;

    /* JADX INFO: renamed from: h */
    private EGLSurface f80451h;

    /* JADX INFO: renamed from: i */
    private SurfaceTexture f80452i;

    /* JADX INFO: loaded from: classes.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface SecureMode {
    }

    /* JADX INFO: loaded from: classes.dex */
    public interface TextureImageListener {
        /* JADX INFO: renamed from: a */
        void m73654a();
    }

    public EGLSurfaceTexture(Handler handler) {
        this(handler, null);
    }

    public EGLSurfaceTexture(Handler handler, TextureImageListener textureImageListener) {
        this.f80446b = handler;
        this.f80448d = textureImageListener;
        this.f80447c = new int[1];
    }

    /* JADX INFO: renamed from: a */
    private static EGLConfig m73645a(EGLDisplay eGLDisplay) throws GlUtil.GlException {
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr = new int[1];
        boolean zEglChooseConfig = EGL14.eglChooseConfig(eGLDisplay, f80445j, 0, eGLConfigArr, 0, 1, iArr, 0);
        GlUtil.m73702e(zEglChooseConfig && iArr[0] > 0 && eGLConfigArr[0] != null, Util.m73963D("eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", Boolean.valueOf(zEglChooseConfig), Integer.valueOf(iArr[0]), eGLConfigArr[0]));
        return eGLConfigArr[0];
    }

    /* JADX INFO: renamed from: b */
    private static EGLContext m73646b(EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i3) throws GlUtil.GlException {
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig, EGL14.EGL_NO_CONTEXT, i3 == 0 ? new int[]{12440, 2, 12344} : new int[]{12440, 2, 12992, 1, 12344}, 0);
        GlUtil.m73702e(eGLContextEglCreateContext != null, "eglCreateContext failed");
        return eGLContextEglCreateContext;
    }

    /* JADX INFO: renamed from: c */
    private static EGLSurface m73647c(EGLDisplay eGLDisplay, EGLConfig eGLConfig, EGLContext eGLContext, int i3) throws GlUtil.GlException {
        EGLSurface eGLSurfaceEglCreatePbufferSurface;
        if (i3 == 1) {
            eGLSurfaceEglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
        } else {
            eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, i3 == 2 ? new int[]{12375, 1, 12374, 1, 12992, 1, 12344} : new int[]{12375, 1, 12374, 1, 12344}, 0);
            GlUtil.m73702e(eGLSurfaceEglCreatePbufferSurface != null, "eglCreatePbufferSurface failed");
        }
        GlUtil.m73702e(EGL14.eglMakeCurrent(eGLDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContext), "eglMakeCurrent failed");
        return eGLSurfaceEglCreatePbufferSurface;
    }

    /* JADX INFO: renamed from: d */
    private void m73648d() {
        TextureImageListener textureImageListener = this.f80448d;
        if (textureImageListener != null) {
            textureImageListener.m73654a();
        }
    }

    /* JADX INFO: renamed from: e */
    private static void m73649e(int[] iArr) throws GlUtil.GlException {
        GLES20.glGenTextures(1, iArr, 0);
        GlUtil.m73701d();
    }

    /* JADX INFO: renamed from: f */
    private static EGLDisplay m73650f() throws GlUtil.GlException {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        GlUtil.m73702e(eGLDisplayEglGetDisplay != null, "eglGetDisplay failed");
        int[] iArr = new int[2];
        GlUtil.m73702e(EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1), "eglInitialize failed");
        return eGLDisplayEglGetDisplay;
    }

    /* JADX INFO: renamed from: g */
    public SurfaceTexture m73651g() {
        return (SurfaceTexture) Assertions.m73586e(this.f80452i);
    }

    /* JADX INFO: renamed from: h */
    public void m73652h(int i3) throws GlUtil.GlException {
        EGLDisplay eGLDisplayM73650f = m73650f();
        this.f80449f = eGLDisplayM73650f;
        EGLConfig eGLConfigM73645a = m73645a(eGLDisplayM73650f);
        EGLContext eGLContextM73646b = m73646b(this.f80449f, eGLConfigM73645a, i3);
        this.f80450g = eGLContextM73646b;
        this.f80451h = m73647c(this.f80449f, eGLConfigM73645a, eGLContextM73646b, i3);
        m73649e(this.f80447c);
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f80447c[0]);
        this.f80452i = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    public void m73653i() {
        this.f80446b.removeCallbacks(this);
        try {
            SurfaceTexture surfaceTexture = this.f80452i;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                GLES20.glDeleteTextures(1, this.f80447c, 0);
            }
        } finally {
            EGLDisplay eGLDisplay = this.f80449f;
            if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                EGLDisplay eGLDisplay2 = this.f80449f;
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface2 = this.f80451h;
            if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.f80449f, this.f80451h);
            }
            EGLContext eGLContext = this.f80450g;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(this.f80449f, eGLContext);
            }
            if (Util.f80617a >= 19) {
                EGL14.eglReleaseThread();
            }
            EGLDisplay eGLDisplay3 = this.f80449f;
            if (eGLDisplay3 != null && !eGLDisplay3.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglTerminate(this.f80449f);
            }
            this.f80449f = null;
            this.f80450g = null;
            this.f80451h = null;
            this.f80452i = null;
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f80446b.post(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        m73648d();
        SurfaceTexture surfaceTexture = this.f80452i;
        if (surfaceTexture != null) {
            try {
                surfaceTexture.updateTexImage();
            } catch (RuntimeException unused) {
            }
        }
    }
}
