package com.applovin.impl;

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
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: renamed from: com.applovin.impl.rk */
/* JADX INFO: loaded from: classes14.dex */
public final class C4916rk extends GLSurfaceView {

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ int f57822n = 0;

    /* JADX INFO: renamed from: a */
    private final CopyOnWriteArrayList f57823a;

    /* JADX INFO: renamed from: b */
    private final SensorManager f57824b;

    /* JADX INFO: renamed from: c */
    private final Sensor f57825c;

    /* JADX INFO: renamed from: d */
    private final C5242wg f57826d;

    /* JADX INFO: renamed from: f */
    private final Handler f57827f;

    /* JADX INFO: renamed from: g */
    private final ViewOnTouchListenerC4517jo f57828g;

    /* JADX INFO: renamed from: h */
    private final C4291dj f57829h;

    /* JADX INFO: renamed from: i */
    private SurfaceTexture f57830i;

    /* JADX INFO: renamed from: j */
    private Surface f57831j;

    /* JADX INFO: renamed from: k */
    private boolean f57832k;

    /* JADX INFO: renamed from: l */
    private boolean f57833l;

    /* JADX INFO: renamed from: m */
    private boolean f57834m;

    /* JADX INFO: renamed from: com.applovin.impl.rk$a */
    /* JADX INFO: loaded from: classes5.dex */
    final class a implements GLSurfaceView.Renderer, ViewOnTouchListenerC4517jo.a, C5242wg.a {

        /* JADX INFO: renamed from: a */
        private final C4291dj f57835a;

        /* JADX INFO: renamed from: d */
        private final float[] f57838d;

        /* JADX INFO: renamed from: e */
        private final float[] f57839e;

        /* JADX INFO: renamed from: f */
        private final float[] f57840f;

        /* JADX INFO: renamed from: g */
        private float f57841g;

        /* JADX INFO: renamed from: h */
        private float f57842h;

        /* JADX INFO: renamed from: b */
        private final float[] f57836b = new float[16];

        /* JADX INFO: renamed from: c */
        private final float[] f57837c = new float[16];

        /* JADX INFO: renamed from: i */
        private final float[] f57843i = new float[16];

        /* JADX INFO: renamed from: j */
        private final float[] f57844j = new float[16];

        public a(C4291dj c4291dj) {
            float[] fArr = new float[16];
            this.f57838d = fArr;
            float[] fArr2 = new float[16];
            this.f57839e = fArr2;
            float[] fArr3 = new float[16];
            this.f57840f = fArr3;
            this.f57835a = c4291dj;
            Matrix.setIdentityM(fArr, 0);
            Matrix.setIdentityM(fArr2, 0);
            Matrix.setIdentityM(fArr3, 0);
            this.f57842h = 3.1415927f;
        }

        /* JADX INFO: renamed from: a */
        private float m51295a(float f3) {
            if (f3 > 1.0f) {
                return (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / ((double) f3))) * 2.0d);
            }
            return 90.0f;
        }

        /* JADX INFO: renamed from: a */
        private void m51296a() {
            Matrix.setRotateM(this.f57839e, 0, -this.f57841g, (float) Math.cos(this.f57842h), (float) Math.sin(this.f57842h), 0.0f);
        }

        @Override // com.applovin.impl.ViewOnTouchListenerC4517jo.a
        /* JADX INFO: renamed from: a */
        public synchronized void mo49103a(PointF pointF) {
            this.f57841g = pointF.y;
            m51296a();
            Matrix.setRotateM(this.f57840f, 0, -pointF.x, 0.0f, 1.0f, 0.0f);
        }

        @Override // com.applovin.impl.C5242wg.a
        /* JADX INFO: renamed from: a */
        public synchronized void mo49102a(float[] fArr, float f3) {
            float[] fArr2 = this.f57838d;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            this.f57842h = -f3;
            m51296a();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            synchronized (this) {
                Matrix.multiplyMM(this.f57844j, 0, this.f57838d, 0, this.f57840f, 0);
                Matrix.multiplyMM(this.f57843i, 0, this.f57839e, 0, this.f57844j, 0);
            }
            Matrix.multiplyMM(this.f57837c, 0, this.f57836b, 0, this.f57843i, 0);
            this.f57835a.m47354a(this.f57837c, false);
        }

        @Override // com.applovin.impl.ViewOnTouchListenerC4517jo.a
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return C4916rk.this.performClick();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i3, int i4) {
            GLES20.glViewport(0, 0, i3, i4);
            float f3 = i3 / i4;
            Matrix.perspectiveM(this.f57836b, 0, m51295a(f3), f3, 0.1f, 100.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            C4916rk.this.m51291b(this.f57835a.m47355b());
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.rk$b */
    /* JADX INFO: loaded from: classes10.dex */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo46937a(Surface surface);

        /* JADX INFO: renamed from: b */
        void mo46950b(Surface surface);
    }

    public C4916rk(Context context) {
        this(context, null);
    }

    public C4916rk(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f57823a = new CopyOnWriteArrayList();
        this.f57827f = new Handler(Looper.getMainLooper());
        SensorManager sensorManager = (SensorManager) AbstractC4198b1.m46363a(context.getSystemService("sensor"));
        this.f57824b = sensorManager;
        Sensor defaultSensor = AbstractC5288xp.f60487a >= 18 ? sensorManager.getDefaultSensor(15) : null;
        this.f57825c = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        C4291dj c4291dj = new C4291dj();
        this.f57829h = c4291dj;
        a aVar = new a(c4291dj);
        ViewOnTouchListenerC4517jo viewOnTouchListenerC4517jo = new ViewOnTouchListenerC4517jo(context, aVar, 25.0f);
        this.f57828g = viewOnTouchListenerC4517jo;
        this.f57826d = new C5242wg(((WindowManager) AbstractC4198b1.m46363a((WindowManager) context.getSystemService("window"))).getDefaultDisplay(), viewOnTouchListenerC4517jo, aVar);
        this.f57832k = true;
        setEGLContextClientVersion(2);
        setRenderer(aVar);
        setOnTouchListener(viewOnTouchListenerC4517jo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m51285a() {
        Surface surface = this.f57831j;
        if (surface != null) {
            Iterator it = this.f57823a.iterator();
            while (it.hasNext()) {
                ((b) it.next()).mo46937a(surface);
            }
        }
        m51287a(this.f57830i, surface);
        this.f57830i = null;
        this.f57831j = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m51286a(SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2 = this.f57830i;
        Surface surface = this.f57831j;
        Surface surface2 = new Surface(surfaceTexture);
        this.f57830i = surfaceTexture;
        this.f57831j = surface2;
        Iterator it = this.f57823a.iterator();
        while (it.hasNext()) {
            ((b) it.next()).mo46950b(surface2);
        }
        m51287a(surfaceTexture2, surface);
    }

    /* JADX INFO: renamed from: a */
    private static void m51287a(SurfaceTexture surfaceTexture, Surface surface) {
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        if (surface != null) {
            surface.release();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m51290b() {
        boolean z2 = this.f57832k && this.f57833l;
        Sensor sensor = this.f57825c;
        if (sensor == null || z2 == this.f57834m) {
            return;
        }
        if (z2) {
            this.f57824b.registerListener(this.f57826d, sensor, 0);
        } else {
            this.f57824b.unregisterListener(this.f57826d);
        }
        this.f57834m = z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m51291b(final SurfaceTexture surfaceTexture) {
        this.f57827f.post(new Runnable() { // from class: com.applovin.impl.e50
            @Override // java.lang.Runnable
            public final void run() {
                this.f54104b.m51286a(surfaceTexture);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m51293a(b bVar) {
        this.f57823a.add(bVar);
    }

    /* JADX INFO: renamed from: b */
    public void m51294b(b bVar) {
        this.f57823a.remove(bVar);
    }

    public InterfaceC5191v2 getCameraMotionListener() {
        return this.f57829h;
    }

    public InterfaceC5178uq getVideoFrameMetadataListener() {
        return this.f57829h;
    }

    @Nullable
    public Surface getVideoSurface() {
        return this.f57831j;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f57827f.post(new Runnable() { // from class: com.applovin.impl.f50
            @Override // java.lang.Runnable
            public final void run() {
                this.f54382b.m51285a();
            }
        });
    }

    @Override // android.opengl.GLSurfaceView
    public void onPause() {
        this.f57833l = false;
        m51290b();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        this.f57833l = true;
        m51290b();
    }

    public void setDefaultStereoMode(int i3) {
        this.f57829h.m47353a(i3);
    }

    public void setUseSensorRotation(boolean z2) {
        this.f57832k = z2;
        m51290b();
    }
}
