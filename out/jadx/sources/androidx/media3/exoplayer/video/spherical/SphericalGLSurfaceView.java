package androidx.media3.exoplayer.video.spherical;

import android.graphics.PointF;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.video.VideoFrameMetadataListener;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class SphericalGLSurfaceView extends GLSurfaceView {

    /* JADX INFO: renamed from: b */
    private final CopyOnWriteArrayList f43880b;

    /* JADX INFO: renamed from: c */
    private final SensorManager f43881c;

    /* JADX INFO: renamed from: d */
    private final Sensor f43882d;

    /* JADX INFO: renamed from: f */
    private final OrientationListener f43883f;

    /* JADX INFO: renamed from: g */
    private final Handler f43884g;

    /* JADX INFO: renamed from: h */
    private final SceneRenderer f43885h;

    /* JADX INFO: renamed from: i */
    private SurfaceTexture f43886i;

    /* JADX INFO: renamed from: j */
    private Surface f43887j;

    /* JADX INFO: renamed from: k */
    private boolean f43888k;

    /* JADX INFO: renamed from: l */
    private boolean f43889l;

    /* JADX INFO: renamed from: m */
    private boolean f43890m;

    /* JADX INFO: loaded from: classes5.dex */
    @VisibleForTesting
    final class Renderer implements GLSurfaceView.Renderer, TouchTracker.Listener, OrientationListener.Listener {

        /* JADX INFO: renamed from: b */
        private final SceneRenderer f43891b;

        /* JADX INFO: renamed from: c */
        private final float[] f43892c;

        /* JADX INFO: renamed from: d */
        private final float[] f43893d;

        /* JADX INFO: renamed from: f */
        private final float[] f43894f;

        /* JADX INFO: renamed from: g */
        private final float[] f43895g;

        /* JADX INFO: renamed from: h */
        private final float[] f43896h;

        /* JADX INFO: renamed from: i */
        private float f43897i;

        /* JADX INFO: renamed from: j */
        private float f43898j;

        /* JADX INFO: renamed from: k */
        private final float[] f43899k;

        /* JADX INFO: renamed from: l */
        private final float[] f43900l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ SphericalGLSurfaceView f43901m;

        /* JADX INFO: renamed from: c */
        private float m37156c(float f3) {
            if (f3 > 1.0f) {
                return (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / ((double) f3))) * 2.0d);
            }
            return 90.0f;
        }

        /* JADX INFO: renamed from: d */
        private void m37157d() {
            Matrix.setRotateM(this.f43895g, 0, -this.f43897i, (float) Math.cos(this.f43898j), (float) Math.sin(this.f43898j), 0.0f);
        }

        @Override // androidx.media3.exoplayer.video.spherical.OrientationListener.Listener
        /* JADX INFO: renamed from: a */
        public synchronized void mo37119a(float[] fArr, float f3) {
            float[] fArr2 = this.f43894f;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            this.f43898j = -f3;
            m37157d();
        }

        @Override // androidx.media3.exoplayer.video.spherical.TouchTracker.Listener
        /* JADX INFO: renamed from: b */
        public synchronized void mo37158b(PointF pointF) {
            this.f43897i = pointF.y;
            m37157d();
            Matrix.setRotateM(this.f43896h, 0, -pointF.x, 0.0f, 1.0f, 0.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            synchronized (this) {
                Matrix.multiplyMM(this.f43900l, 0, this.f43894f, 0, this.f43896h, 0);
                Matrix.multiplyMM(this.f43899k, 0, this.f43895g, 0, this.f43900l, 0);
            }
            Matrix.multiplyMM(this.f43893d, 0, this.f43892c, 0, this.f43899k, 0);
            this.f43891b.m37143e(this.f43893d, false);
        }

        @Override // androidx.media3.exoplayer.video.spherical.TouchTracker.Listener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return this.f43901m.performClick();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i3, int i4) {
            GLES20.glViewport(0, 0, i3, i4);
            float f3 = i3 / i4;
            Matrix.perspectiveM(this.f43892c, 0, m37156c(f3), f3, 0.1f, 100.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            this.f43901m.m37151g(this.f43891b.m37144f());
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface VideoSurfaceListener {
        /* JADX INFO: renamed from: q */
        void mo33682q(Surface surface);

        /* JADX INFO: renamed from: r */
        void mo33683r(Surface surface);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public /* synthetic */ void m37149e() {
        Surface surface = this.f43887j;
        if (surface != null) {
            Iterator it = this.f43880b.iterator();
            while (it.hasNext()) {
                ((VideoSurfaceListener) it.next()).mo33682q(surface);
            }
        }
        m37152h(this.f43886i, surface);
        this.f43886i = null;
        this.f43887j = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public /* synthetic */ void m37150f(SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2 = this.f43886i;
        Surface surface = this.f43887j;
        Surface surface2 = new Surface(surfaceTexture);
        this.f43886i = surfaceTexture;
        this.f43887j = surface2;
        Iterator it = this.f43880b.iterator();
        while (it.hasNext()) {
            ((VideoSurfaceListener) it.next()).mo33683r(surface2);
        }
        m37152h(surfaceTexture2, surface);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m37151g(final SurfaceTexture surfaceTexture) {
        this.f43884g.post(new Runnable() { // from class: androidx.media3.exoplayer.video.spherical.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f43910b.m37150f(surfaceTexture);
            }
        });
    }

    /* JADX INFO: renamed from: h */
    private static void m37152h(SurfaceTexture surfaceTexture, Surface surface) {
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        if (surface != null) {
            surface.release();
        }
    }

    /* JADX INFO: renamed from: j */
    private void m37153j() {
        boolean z2 = this.f43888k && this.f43889l;
        Sensor sensor = this.f43882d;
        if (sensor == null || z2 == this.f43890m) {
            return;
        }
        if (z2) {
            this.f43881c.registerListener(this.f43883f, sensor, 0);
        } else {
            this.f43881c.unregisterListener(this.f43883f);
        }
        this.f43890m = z2;
    }

    /* JADX INFO: renamed from: d */
    public void m37154d(VideoSurfaceListener videoSurfaceListener) {
        this.f43880b.add(videoSurfaceListener);
    }

    public CameraMotionListener getCameraMotionListener() {
        return this.f43885h;
    }

    public VideoFrameMetadataListener getVideoFrameMetadataListener() {
        return this.f43885h;
    }

    @Nullable
    public Surface getVideoSurface() {
        return this.f43887j;
    }

    /* JADX INFO: renamed from: i */
    public void m37155i(VideoSurfaceListener videoSurfaceListener) {
        this.f43880b.remove(videoSurfaceListener);
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f43884g.post(new Runnable() { // from class: androidx.media3.exoplayer.video.spherical.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f43909b.m37149e();
            }
        });
    }

    @Override // android.opengl.GLSurfaceView
    public void onPause() {
        this.f43889l = false;
        m37153j();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        this.f43889l = true;
        m37153j();
    }

    public void setDefaultStereoMode(int i3) {
        this.f43885h.m37145h(i3);
    }

    public void setUseSensorRotation(boolean z2) {
        this.f43888k = z2;
        m37153j();
    }
}
