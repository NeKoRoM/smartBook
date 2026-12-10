package com.yandex.mobile.ads.impl;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
@RequiresApi
public final class m10 implements SurfaceTexture.OnFrameAvailableListener, Runnable {

    /* JADX INFO: renamed from: h */
    private static final int[] f155319h = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};

    /* JADX INFO: renamed from: b */
    private final Handler f155320b;

    /* JADX INFO: renamed from: c */
    private final int[] f155321c = new int[1];

    /* JADX INFO: renamed from: d */
    @Nullable
    private EGLDisplay f155322d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private EGLContext f155323e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private EGLSurface f155324f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private SurfaceTexture f155325g;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.m10$a */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class C22034a extends RuntimeException {
        private C22034a(String str) {
            super(str);
        }
    }

    public m10(Handler handler) {
        this.f155320b = handler;
    }

    /* JADX INFO: renamed from: a */
    public final SurfaceTexture m138744a() {
        SurfaceTexture surfaceTexture = this.f155325g;
        surfaceTexture.getClass();
        return surfaceTexture;
    }

    /* JADX INFO: renamed from: a */
    public final void m138745a(int i3) {
        EGLConfig eGLConfig;
        EGLSurface eGLSurfaceEglCreatePbufferSurface;
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        if (eGLDisplayEglGetDisplay == null) {
            throw new C22034a("eglGetDisplay failed");
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
            throw new C22034a("eglInitialize failed");
        }
        this.f155322d = eGLDisplayEglGetDisplay;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr2 = new int[1];
        boolean zEglChooseConfig = EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, f155319h, 0, eGLConfigArr, 0, 1, iArr2, 0);
        if (!zEglChooseConfig || iArr2[0] <= 0 || (eGLConfig = eGLConfigArr[0]) == null) {
            Object[] objArr = {Boolean.valueOf(zEglChooseConfig), Integer.valueOf(iArr2[0]), eGLConfigArr[0]};
            int i4 = u12.f159069a;
            throw new C22034a(String.format(Locale.US, "eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", objArr));
        }
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(this.f155322d, eGLConfig, EGL14.EGL_NO_CONTEXT, i3 == 0 ? new int[]{12440, 2, 12344} : new int[]{12440, 2, 12992, 1, 12344}, 0);
        if (eGLContextEglCreateContext == null) {
            throw new C22034a("eglCreateContext failed");
        }
        this.f155323e = eGLContextEglCreateContext;
        EGLDisplay eGLDisplay = this.f155322d;
        if (i3 == 1) {
            eGLSurfaceEglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
        } else {
            eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, i3 == 2 ? new int[]{12375, 1, 12374, 1, 12992, 1, 12344} : new int[]{12375, 1, 12374, 1, 12344}, 0);
            if (eGLSurfaceEglCreatePbufferSurface == null) {
                throw new C22034a("eglCreatePbufferSurface failed");
            }
        }
        if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext)) {
            throw new C22034a("eglMakeCurrent failed");
        }
        this.f155324f = eGLSurfaceEglCreatePbufferSurface;
        GLES20.glGenTextures(1, this.f155321c, 0);
        oa0.m139391a();
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f155321c[0]);
        this.f155325g = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final void m138746b() {
        this.f155320b.removeCallbacks(this);
        try {
            SurfaceTexture surfaceTexture = this.f155325g;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                GLES20.glDeleteTextures(1, this.f155321c, 0);
            }
        } finally {
            EGLDisplay eGLDisplay = this.f155322d;
            if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                EGLDisplay eGLDisplay2 = this.f155322d;
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface2 = this.f155324f;
            if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.f155322d, this.f155324f);
            }
            EGLContext eGLContext = this.f155323e;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(this.f155322d, eGLContext);
            }
            if (u12.f159069a >= 19) {
                EGL14.eglReleaseThread();
            }
            EGLDisplay eGLDisplay3 = this.f155322d;
            if (eGLDisplay3 != null && !eGLDisplay3.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglTerminate(this.f155322d);
            }
            this.f155322d = null;
            this.f155323e = null;
            this.f155324f = null;
            this.f155325g = null;
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f155320b.post(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        SurfaceTexture surfaceTexture = this.f155325g;
        if (surfaceTexture != null) {
            try {
                surfaceTexture.updateTexImage();
            } catch (RuntimeException unused) {
            }
        }
    }
}
