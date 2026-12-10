package androidx.media3.common.util;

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
@UnstableApi
public final class EGLSurfaceTexture implements SurfaceTexture.OnFrameAvailableListener, Runnable {

    /* JADX INFO: renamed from: j */
    private static final int[] f39853j = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};

    /* JADX INFO: renamed from: b */
    private final Handler f39854b;

    /* JADX INFO: renamed from: c */
    private final int[] f39855c;

    /* JADX INFO: renamed from: d */
    private final TextureImageListener f39856d;

    /* JADX INFO: renamed from: f */
    private EGLDisplay f39857f;

    /* JADX INFO: renamed from: g */
    private EGLContext f39858g;

    /* JADX INFO: renamed from: h */
    private EGLSurface f39859h;

    /* JADX INFO: renamed from: i */
    private SurfaceTexture f39860i;

    /* JADX INFO: loaded from: classes14.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface SecureMode {
    }

    /* JADX INFO: loaded from: classes14.dex */
    public interface TextureImageListener {
        /* JADX INFO: renamed from: a */
        void m32699a();
    }

    public EGLSurfaceTexture(Handler handler) {
        this(handler, null);
    }

    public EGLSurfaceTexture(Handler handler, TextureImageListener textureImageListener) {
        this.f39854b = handler;
        this.f39856d = textureImageListener;
        this.f39855c = new int[1];
    }

    /* JADX INFO: renamed from: a */
    private static EGLConfig m32690a(EGLDisplay eGLDisplay) throws GlUtil.GlException {
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr = new int[1];
        boolean zEglChooseConfig = EGL14.eglChooseConfig(eGLDisplay, f39853j, 0, eGLConfigArr, 0, 1, iArr, 0);
        GlUtil.m32714c(zEglChooseConfig && iArr[0] > 0 && eGLConfigArr[0] != null, Util.m32927C("eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", Boolean.valueOf(zEglChooseConfig), Integer.valueOf(iArr[0]), eGLConfigArr[0]));
        return eGLConfigArr[0];
    }

    /* JADX INFO: renamed from: b */
    private static EGLContext m32691b(EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i3) throws GlUtil.GlException {
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig, EGL14.EGL_NO_CONTEXT, i3 == 0 ? new int[]{12440, 2, 12344} : new int[]{12440, 2, 12992, 1, 12344}, 0);
        GlUtil.m32714c(eGLContextEglCreateContext != null, "eglCreateContext failed");
        return eGLContextEglCreateContext;
    }

    /* JADX INFO: renamed from: c */
    private static EGLSurface m32692c(EGLDisplay eGLDisplay, EGLConfig eGLConfig, EGLContext eGLContext, int i3) throws GlUtil.GlException {
        EGLSurface eGLSurfaceEglCreatePbufferSurface;
        if (i3 == 1) {
            eGLSurfaceEglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
        } else {
            eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, i3 == 2 ? new int[]{12375, 1, 12374, 1, 12992, 1, 12344} : new int[]{12375, 1, 12374, 1, 12344}, 0);
            GlUtil.m32714c(eGLSurfaceEglCreatePbufferSurface != null, "eglCreatePbufferSurface failed");
        }
        GlUtil.m32714c(EGL14.eglMakeCurrent(eGLDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContext), "eglMakeCurrent failed");
        return eGLSurfaceEglCreatePbufferSurface;
    }

    /* JADX INFO: renamed from: d */
    private void m32693d() {
        TextureImageListener textureImageListener = this.f39856d;
        if (textureImageListener != null) {
            textureImageListener.m32699a();
        }
    }

    /* JADX INFO: renamed from: e */
    private static void m32694e(int[] iArr) throws GlUtil.GlException {
        GLES20.glGenTextures(1, iArr, 0);
        GlUtil.m32713b();
    }

    /* JADX INFO: renamed from: f */
    private static EGLDisplay m32695f() throws GlUtil.GlException {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        GlUtil.m32714c(eGLDisplayEglGetDisplay != null, "eglGetDisplay failed");
        int[] iArr = new int[2];
        GlUtil.m32714c(EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1), "eglInitialize failed");
        return eGLDisplayEglGetDisplay;
    }

    /* JADX INFO: renamed from: g */
    public SurfaceTexture m32696g() {
        return (SurfaceTexture) Assertions.m32644e(this.f39860i);
    }

    /* JADX INFO: renamed from: h */
    public void m32697h(int i3) throws GlUtil.GlException {
        EGLDisplay eGLDisplayM32695f = m32695f();
        this.f39857f = eGLDisplayM32695f;
        EGLConfig eGLConfigM32690a = m32690a(eGLDisplayM32695f);
        EGLContext eGLContextM32691b = m32691b(this.f39857f, eGLConfigM32690a, i3);
        this.f39858g = eGLContextM32691b;
        this.f39859h = m32692c(this.f39857f, eGLConfigM32690a, eGLContextM32691b, i3);
        m32694e(this.f39855c);
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f39855c[0]);
        this.f39860i = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    public void m32698i() {
        this.f39854b.removeCallbacks(this);
        try {
            SurfaceTexture surfaceTexture = this.f39860i;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                GLES20.glDeleteTextures(1, this.f39855c, 0);
            }
        } finally {
            EGLDisplay eGLDisplay = this.f39857f;
            if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                EGLDisplay eGLDisplay2 = this.f39857f;
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface2 = this.f39859h;
            if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.f39857f, this.f39859h);
            }
            EGLContext eGLContext = this.f39858g;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(this.f39857f, eGLContext);
            }
            if (Util.f39943a >= 19) {
                EGL14.eglReleaseThread();
            }
            EGLDisplay eGLDisplay3 = this.f39857f;
            if (eGLDisplay3 != null && !eGLDisplay3.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglTerminate(this.f39857f);
            }
            this.f39857f = null;
            this.f39858g = null;
            this.f39859h = null;
            this.f39860i = null;
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f39854b.post(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        m32693d();
        SurfaceTexture surfaceTexture = this.f39860i;
        if (surfaceTexture != null) {
            try {
                surfaceTexture.updateTexImage();
            } catch (RuntimeException unused) {
            }
        }
    }
}
