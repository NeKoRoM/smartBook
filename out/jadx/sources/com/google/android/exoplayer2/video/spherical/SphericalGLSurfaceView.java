package com.google.android.exoplayer2.video.spherical;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.GlUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.VideoFrameMetadataListener;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes14.dex */
@Deprecated
public final class SphericalGLSurfaceView extends GLSurfaceView {

    /* JADX INFO: renamed from: b */
    private final CopyOnWriteArrayList f80949b;

    /* JADX INFO: renamed from: c */
    private final SensorManager f80950c;

    /* JADX INFO: renamed from: d */
    private final Sensor f80951d;

    /* JADX INFO: renamed from: f */
    private final OrientationListener f80952f;

    /* JADX INFO: renamed from: g */
    private final Handler f80953g;

    /* JADX INFO: renamed from: h */
    private final TouchTracker f80954h;

    /* JADX INFO: renamed from: i */
    private final SceneRenderer f80955i;

    /* JADX INFO: renamed from: j */
    private SurfaceTexture f80956j;

    /* JADX INFO: renamed from: k */
    private Surface f80957k;

    /* JADX INFO: renamed from: l */
    private boolean f80958l;

    /* JADX INFO: renamed from: m */
    private boolean f80959m;

    /* JADX INFO: renamed from: n */
    private boolean f80960n;

    /* JADX INFO: loaded from: classes3.dex */
    @VisibleForTesting
    final class Renderer implements GLSurfaceView.Renderer, TouchTracker.Listener, OrientationListener.Listener {

        /* JADX INFO: renamed from: b */
        private final SceneRenderer f80961b;

        /* JADX INFO: renamed from: f */
        private final float[] f80964f;

        /* JADX INFO: renamed from: g */
        private final float[] f80965g;

        /* JADX INFO: renamed from: h */
        private final float[] f80966h;

        /* JADX INFO: renamed from: i */
        private float f80967i;

        /* JADX INFO: renamed from: j */
        private float f80968j;

        /* JADX INFO: renamed from: c */
        private final float[] f80962c = new float[16];

        /* JADX INFO: renamed from: d */
        private final float[] f80963d = new float[16];

        /* JADX INFO: renamed from: k */
        private final float[] f80969k = new float[16];

        /* JADX INFO: renamed from: l */
        private final float[] f80970l = new float[16];

        public Renderer(SceneRenderer sceneRenderer) {
            float[] fArr = new float[16];
            this.f80964f = fArr;
            float[] fArr2 = new float[16];
            this.f80965g = fArr2;
            float[] fArr3 = new float[16];
            this.f80966h = fArr3;
            this.f80961b = sceneRenderer;
            GlUtil.m73709l(fArr);
            GlUtil.m73709l(fArr2);
            GlUtil.m73709l(fArr3);
            this.f80968j = 3.1415927f;
        }

        /* JADX INFO: renamed from: c */
        private float m74367c(float f3) {
            if (f3 > 1.0f) {
                return (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / ((double) f3))) * 2.0d);
            }
            return 90.0f;
        }

        /* JADX INFO: renamed from: d */
        private void m74368d() {
            Matrix.setRotateM(this.f80965g, 0, -this.f80967i, (float) Math.cos(this.f80968j), (float) Math.sin(this.f80968j), 0.0f);
        }

        @Override // com.google.android.exoplayer2.video.spherical.OrientationListener.Listener
        /* JADX INFO: renamed from: a */
        public synchronized void mo74330a(float[] fArr, float f3) {
            float[] fArr2 = this.f80964f;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            this.f80968j = -f3;
            m74368d();
        }

        @Override // com.google.android.exoplayer2.video.spherical.TouchTracker.Listener
        /* JADX INFO: renamed from: b */
        public synchronized void mo74369b(PointF pointF) {
            this.f80967i = pointF.y;
            m74368d();
            Matrix.setRotateM(this.f80966h, 0, -pointF.x, 0.0f, 1.0f, 0.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            synchronized (this) {
                Matrix.multiplyMM(this.f80970l, 0, this.f80964f, 0, this.f80966h, 0);
                Matrix.multiplyMM(this.f80969k, 0, this.f80965g, 0, this.f80970l, 0);
            }
            Matrix.multiplyMM(this.f80963d, 0, this.f80962c, 0, this.f80969k, 0);
            this.f80961b.m74354e(this.f80963d, false);
        }

        @Override // com.google.android.exoplayer2.video.spherical.TouchTracker.Listener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return SphericalGLSurfaceView.this.performClick();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i3, int i4) {
            GLES20.glViewport(0, 0, i3, i4);
            float f3 = i3 / i4;
            Matrix.perspectiveM(this.f80962c, 0, m74367c(f3), f3, 0.1f, 100.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            SphericalGLSurfaceView.this.m74362g(this.f80961b.m74355f());
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface VideoSurfaceListener {
        /* JADX INFO: renamed from: q */
        void mo67424q(Surface surface);

        /* JADX INFO: renamed from: r */
        void mo67425r(Surface surface);
    }

    public SphericalGLSurfaceView(Context context) {
        this(context, null);
    }

    public SphericalGLSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f80949b = new CopyOnWriteArrayList();
        this.f80953g = new Handler(Looper.getMainLooper());
        SensorManager sensorManager = (SensorManager) Assertions.m73586e(context.getSystemService("sensor"));
        this.f80950c = sensorManager;
        Sensor defaultSensor = Util.f80617a >= 18 ? sensorManager.getDefaultSensor(15) : null;
        this.f80951d = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        SceneRenderer sceneRenderer = new SceneRenderer();
        this.f80955i = sceneRenderer;
        Renderer renderer = new Renderer(sceneRenderer);
        TouchTracker touchTracker = new TouchTracker(context, renderer, 25.0f);
        this.f80954h = touchTracker;
        this.f80952f = new OrientationListener(((WindowManager) Assertions.m73586e((WindowManager) context.getSystemService("window"))).getDefaultDisplay(), touchTracker, renderer);
        this.f80958l = true;
        setEGLContextClientVersion(2);
        setRenderer(renderer);
        setOnTouchListener(touchTracker);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public /* synthetic */ void m74360e() {
        Surface surface = this.f80957k;
        if (surface != null) {
            Iterator it = this.f80949b.iterator();
            while (it.hasNext()) {
                ((VideoSurfaceListener) it.next()).mo67424q(surface);
            }
        }
        m74363h(this.f80956j, surface);
        this.f80956j = null;
        this.f80957k = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public /* synthetic */ void m74361f(SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2 = this.f80956j;
        Surface surface = this.f80957k;
        Surface surface2 = new Surface(surfaceTexture);
        this.f80956j = surfaceTexture;
        this.f80957k = surface2;
        Iterator it = this.f80949b.iterator();
        while (it.hasNext()) {
            ((VideoSurfaceListener) it.next()).mo67425r(surface2);
        }
        m74363h(surfaceTexture2, surface);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m74362g(final SurfaceTexture surfaceTexture) {
        this.f80953g.post(new Runnable() { // from class: com.google.android.exoplayer2.video.spherical.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f80979b.m74361f(surfaceTexture);
            }
        });
    }

    /* JADX INFO: renamed from: h */
    private static void m74363h(SurfaceTexture surfaceTexture, Surface surface) {
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        if (surface != null) {
            surface.release();
        }
    }

    /* JADX INFO: renamed from: j */
    private void m74364j() {
        boolean z2 = this.f80958l && this.f80959m;
        Sensor sensor = this.f80951d;
        if (sensor == null || z2 == this.f80960n) {
            return;
        }
        if (z2) {
            this.f80950c.registerListener(this.f80952f, sensor, 0);
        } else {
            this.f80950c.unregisterListener(this.f80952f);
        }
        this.f80960n = z2;
    }

    /* JADX INFO: renamed from: d */
    public void m74365d(VideoSurfaceListener videoSurfaceListener) {
        this.f80949b.add(videoSurfaceListener);
    }

    public CameraMotionListener getCameraMotionListener() {
        return this.f80955i;
    }

    public VideoFrameMetadataListener getVideoFrameMetadataListener() {
        return this.f80955i;
    }

    @Nullable
    public Surface getVideoSurface() {
        return this.f80957k;
    }

    /* JADX INFO: renamed from: i */
    public void m74366i(VideoSurfaceListener videoSurfaceListener) {
        this.f80949b.remove(videoSurfaceListener);
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f80953g.post(new Runnable() { // from class: com.google.android.exoplayer2.video.spherical.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f80981b.m74360e();
            }
        });
    }

    @Override // android.opengl.GLSurfaceView
    public void onPause() {
        this.f80959m = false;
        m74364j();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        this.f80959m = true;
        m74364j();
    }

    public void setDefaultStereoMode(int i3) {
        this.f80955i.m74356h(i3);
    }

    public void setUseSensorRotation(boolean z2) {
        this.f80958l = z2;
        m74364j();
    }
}
