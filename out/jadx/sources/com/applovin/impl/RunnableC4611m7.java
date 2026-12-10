package com.applovin.impl;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;

/* JADX INFO: renamed from: com.applovin.impl.m7 */
/* JADX INFO: loaded from: classes5.dex */
public final class RunnableC4611m7 implements SurfaceTexture.OnFrameAvailableListener, Runnable {

    /* JADX INFO: renamed from: h */
    private static final int[] f56267h = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};

    /* JADX INFO: renamed from: a */
    private final Handler f56268a;

    /* JADX INFO: renamed from: b */
    private final int[] f56269b;

    /* JADX INFO: renamed from: c */
    private EGLDisplay f56270c;

    /* JADX INFO: renamed from: d */
    private EGLContext f56271d;

    /* JADX INFO: renamed from: f */
    private EGLSurface f56272f;

    /* JADX INFO: renamed from: g */
    private SurfaceTexture f56273g;

    /* JADX INFO: renamed from: com.applovin.impl.m7$b */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class b extends RuntimeException {
        private b(String str) {
            super(str);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.m7$c */
    /* JADX INFO: loaded from: classes2.dex */
    public interface c {
    }

    public RunnableC4611m7(Handler handler) {
        this(handler, null);
    }

    public RunnableC4611m7(Handler handler, c cVar) {
        this.f56268a = handler;
        this.f56269b = new int[1];
    }

    /* JADX INFO: renamed from: a */
    private static EGLConfig m49667a(EGLDisplay eGLDisplay) {
        EGLConfig eGLConfig;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr = new int[1];
        boolean zEglChooseConfig = EGL14.eglChooseConfig(eGLDisplay, f56267h, 0, eGLConfigArr, 0, 1, iArr, 0);
        if (!zEglChooseConfig || iArr[0] <= 0 || (eGLConfig = eGLConfigArr[0]) == null) {
            throw new b(AbstractC5288xp.m53934a("eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", Boolean.valueOf(zEglChooseConfig), Integer.valueOf(iArr[0]), eGLConfigArr[0]));
        }
        return eGLConfig;
    }

    /* JADX INFO: renamed from: a */
    private static EGLContext m49668a(EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i3) {
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig, EGL14.EGL_NO_CONTEXT, i3 == 0 ? new int[]{12440, 2, 12344} : new int[]{12440, 2, 12992, 1, 12344}, 0);
        if (eGLContextEglCreateContext != null) {
            return eGLContextEglCreateContext;
        }
        throw new b("eglCreateContext failed");
    }

    /* JADX INFO: renamed from: a */
    private static EGLSurface m49669a(EGLDisplay eGLDisplay, EGLConfig eGLConfig, EGLContext eGLContext, int i3) {
        EGLSurface eGLSurfaceEglCreatePbufferSurface;
        if (i3 == 1) {
            eGLSurfaceEglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
        } else {
            eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, i3 == 2 ? new int[]{12375, 1, 12374, 1, 12992, 1, 12344} : new int[]{12375, 1, 12374, 1, 12344}, 0);
            if (eGLSurfaceEglCreatePbufferSurface == null) {
                throw new b("eglCreatePbufferSurface failed");
            }
        }
        if (EGL14.eglMakeCurrent(eGLDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContext)) {
            return eGLSurfaceEglCreatePbufferSurface;
        }
        throw new b("eglMakeCurrent failed");
    }

    /* JADX INFO: renamed from: a */
    private void m49670a() {
    }

    /* JADX INFO: renamed from: a */
    private static void m49671a(int[] iArr) {
        GLES20.glGenTextures(1, iArr, 0);
        AbstractC4129aa.m45836a();
    }

    /* JADX INFO: renamed from: b */
    private static EGLDisplay m49672b() {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        if (eGLDisplayEglGetDisplay == null) {
            throw new b("eglGetDisplay failed");
        }
        int[] iArr = new int[2];
        if (EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
            return eGLDisplayEglGetDisplay;
        }
        throw new b("eglInitialize failed");
    }

    /* JADX INFO: renamed from: a */
    public void m49673a(int i3) {
        EGLDisplay eGLDisplayM49672b = m49672b();
        this.f56270c = eGLDisplayM49672b;
        EGLConfig eGLConfigM49667a = m49667a(eGLDisplayM49672b);
        EGLContext eGLContextM49668a = m49668a(this.f56270c, eGLConfigM49667a, i3);
        this.f56271d = eGLContextM49668a;
        this.f56272f = m49669a(this.f56270c, eGLConfigM49667a, eGLContextM49668a, i3);
        m49671a(this.f56269b);
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f56269b[0]);
        this.f56273g = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(this);
    }

    /* JADX INFO: renamed from: c */
    public SurfaceTexture m49674c() {
        return (SurfaceTexture) AbstractC4198b1.m46363a(this.f56273g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public void m49675d() {
        this.f56268a.removeCallbacks(this);
        try {
            SurfaceTexture surfaceTexture = this.f56273g;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                GLES20.glDeleteTextures(1, this.f56269b, 0);
            }
        } finally {
            EGLDisplay eGLDisplay = this.f56270c;
            if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                EGLDisplay eGLDisplay2 = this.f56270c;
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface2 = this.f56272f;
            if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.f56270c, this.f56272f);
            }
            EGLContext eGLContext = this.f56271d;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(this.f56270c, eGLContext);
            }
            if (AbstractC5288xp.f60487a >= 19) {
                EGL14.eglReleaseThread();
            }
            EGLDisplay eGLDisplay3 = this.f56270c;
            if (eGLDisplay3 != null && !eGLDisplay3.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglTerminate(this.f56270c);
            }
            this.f56270c = null;
            this.f56271d = null;
            this.f56272f = null;
            this.f56273g = null;
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f56268a.post(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        m49670a();
        SurfaceTexture surfaceTexture = this.f56273g;
        if (surfaceTexture != null) {
            try {
                surfaceTexture.updateTexImage();
            } catch (RuntimeException unused) {
            }
        }
    }
}
