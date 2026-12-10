package com.yandex.mobile.ads.impl;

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
import android.view.View;
import android.view.WindowManager;
import androidx.annotation.BinderThread;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import androidx.annotation.VisibleForTesting;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes7.dex */
public final class uu1 extends GLSurfaceView {

    /* JADX INFO: renamed from: a */
    private final CopyOnWriteArrayList<InterfaceC22584b> f159589a;

    /* JADX INFO: renamed from: b */
    private final SensorManager f159590b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final Sensor f159591c;

    /* JADX INFO: renamed from: d */
    private final q91 f159592d;

    /* JADX INFO: renamed from: e */
    private final Handler f159593e;

    /* JADX INFO: renamed from: f */
    private final ym1 f159594f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private SurfaceTexture f159595g;

    /* JADX INFO: renamed from: h */
    @Nullable
    private Surface f159596h;

    /* JADX INFO: renamed from: i */
    private boolean f159597i;

    /* JADX INFO: renamed from: j */
    private boolean f159598j;

    /* JADX INFO: renamed from: k */
    private boolean f159599k;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.uu1$a */
    /* JADX INFO: loaded from: classes3.dex */
    @VisibleForTesting
    final class C22583a implements GLSurfaceView.Renderer, my1.InterfaceC22099a, q91.InterfaceC22305a {

        /* JADX INFO: renamed from: a */
        private final ym1 f159600a;

        /* JADX INFO: renamed from: d */
        private final float[] f159603d;

        /* JADX INFO: renamed from: e */
        private final float[] f159604e;

        /* JADX INFO: renamed from: f */
        private final float[] f159605f;

        /* JADX INFO: renamed from: g */
        private float f159606g;

        /* JADX INFO: renamed from: h */
        private float f159607h;

        /* JADX INFO: renamed from: b */
        private final float[] f159601b = new float[16];

        /* JADX INFO: renamed from: c */
        private final float[] f159602c = new float[16];

        /* JADX INFO: renamed from: i */
        private final float[] f159608i = new float[16];

        /* JADX INFO: renamed from: j */
        private final float[] f159609j = new float[16];

        public C22583a(ym1 ym1Var) {
            float[] fArr = new float[16];
            this.f159603d = fArr;
            float[] fArr2 = new float[16];
            this.f159604e = fArr2;
            float[] fArr3 = new float[16];
            this.f159605f = fArr3;
            this.f159600a = ym1Var;
            Matrix.setIdentityM(fArr, 0);
            Matrix.setIdentityM(fArr2, 0);
            Matrix.setIdentityM(fArr3, 0);
            this.f159607h = 3.1415927f;
        }

        @UiThread
        /* JADX INFO: renamed from: a */
        public final synchronized void m141785a(PointF pointF) {
            float f3 = pointF.y;
            this.f159606g = f3;
            Matrix.setRotateM(this.f159604e, 0, -f3, (float) Math.cos(this.f159607h), (float) Math.sin(this.f159607h), 0.0f);
            Matrix.setRotateM(this.f159605f, 0, -pointF.x, 0.0f, 1.0f, 0.0f);
        }

        @Override // com.yandex.mobile.ads.impl.q91.InterfaceC22305a
        @BinderThread
        /* JADX INFO: renamed from: a */
        public final synchronized void mo139003a(float[] fArr, float f3) {
            float[] fArr2 = this.f159603d;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            float f4 = -f3;
            this.f159607h = f4;
            Matrix.setRotateM(this.f159604e, 0, -this.f159606g, (float) Math.cos(f4), (float) Math.sin(this.f159607h), 0.0f);
        }

        @UiThread
        /* JADX INFO: renamed from: a */
        public final boolean m141786a(MotionEvent motionEvent) {
            return uu1.this.performClick();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final void onDrawFrame(GL10 gl10) {
            synchronized (this) {
                Matrix.multiplyMM(this.f159609j, 0, this.f159603d, 0, this.f159605f, 0);
                Matrix.multiplyMM(this.f159608i, 0, this.f159604e, 0, this.f159609j, 0);
            }
            Matrix.multiplyMM(this.f159602c, 0, this.f159601b, 0, this.f159608i, 0);
            this.f159600a.m143274a(this.f159602c);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final void onSurfaceChanged(GL10 gl10, int i3, int i4) {
            GLES20.glViewport(0, 0, i3, i4);
            float f3 = i3 / i4;
            Matrix.perspectiveM(this.f159601b, 0, f3 > 1.0f ? (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / ((double) f3))) * 2.0d) : 90.0f, f3, 0.1f, 100.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            uu1.this.m141778b(this.f159600a.m143272a());
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.uu1$b */
    /* JADX INFO: loaded from: classes4.dex */
    public interface InterfaceC22584b {
        /* JADX INFO: renamed from: a */
        void mo141787a(Surface surface);

        /* JADX INFO: renamed from: b */
        void mo141788b();
    }

    public uu1(Context context) {
        this(context, null);
    }

    public uu1(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f159589a = new CopyOnWriteArrayList<>();
        this.f159593e = new Handler(Looper.getMainLooper());
        SensorManager sensorManager = (SensorManager) C21988le.m138527a(context.getSystemService("sensor"));
        this.f159590b = sensorManager;
        Sensor defaultSensor = u12.f159069a >= 18 ? sensorManager.getDefaultSensor(15) : null;
        this.f159591c = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        ym1 ym1Var = new ym1();
        this.f159594f = ym1Var;
        C22583a c22583a = new C22583a(ym1Var);
        View.OnTouchListener my1Var = new my1(context, c22583a);
        this.f159592d = new q91(((WindowManager) C21988le.m138527a((WindowManager) context.getSystemService("window"))).getDefaultDisplay(), my1Var, c22583a);
        this.f159597i = true;
        setEGLContextClientVersion(2);
        setRenderer(c22583a);
        setOnTouchListener(my1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m141776a(SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2 = this.f159595g;
        Surface surface = this.f159596h;
        Surface surface2 = new Surface(surfaceTexture);
        this.f159595g = surfaceTexture;
        this.f159596h = surface2;
        Iterator<InterfaceC22584b> it = this.f159589a.iterator();
        while (it.hasNext()) {
            it.next().mo141787a(surface2);
        }
        if (surfaceTexture2 != null) {
            surfaceTexture2.release();
        }
        if (surface != null) {
            surface.release();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m141778b(final SurfaceTexture surfaceTexture) {
        this.f159593e.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.vu2
            @Override // java.lang.Runnable
            public final void run() {
                this.f160301b.m141776a(surfaceTexture);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m141780c() {
        Surface surface = this.f159596h;
        if (surface != null) {
            Iterator<InterfaceC22584b> it = this.f159589a.iterator();
            while (it.hasNext()) {
                it.next().mo141788b();
            }
        }
        SurfaceTexture surfaceTexture = this.f159595g;
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        if (surface != null) {
            surface.release();
        }
        this.f159595g = null;
        this.f159596h = null;
    }

    /* JADX INFO: renamed from: d */
    private void m141782d() {
        boolean z2 = this.f159597i && this.f159598j;
        Sensor sensor = this.f159591c;
        if (sensor == null || z2 == this.f159599k) {
            return;
        }
        if (z2) {
            this.f159590b.registerListener(this.f159592d, sensor, 0);
        } else {
            this.f159590b.unregisterListener(this.f159592d);
        }
        this.f159599k = z2;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC22380rl m141783a() {
        return this.f159594f;
    }

    /* JADX INFO: renamed from: b */
    public final u62 m141784b() {
        return this.f159594f;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    protected final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f159593e.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.uu2
            @Override // java.lang.Runnable
            public final void run() {
                this.f159611b.m141780c();
            }
        });
    }

    @Override // android.opengl.GLSurfaceView
    public final void onPause() {
        this.f159598j = false;
        m141782d();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public final void onResume() {
        super.onResume();
        this.f159598j = true;
        m141782d();
    }

    public void setDefaultStereoMode(int i3) {
        this.f159594f.m143273a(i3);
    }

    public void setUseSensorRotation(boolean z2) {
        this.f159597i = z2;
        m141782d();
    }
}
