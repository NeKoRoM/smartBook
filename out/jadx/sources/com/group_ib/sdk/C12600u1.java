package com.group_ib.sdk;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import java.util.LinkedList;

/* JADX INFO: renamed from: com.group_ib.sdk.u1 */
/* JADX INFO: loaded from: classes12.dex */
public final class C12600u1 implements SensorEventListener {

    /* JADX INFO: renamed from: b */
    public final SensorManager f94458b;

    /* JADX INFO: renamed from: c */
    public final Sensor f94459c;

    /* JADX INFO: renamed from: d */
    public final b f94460d;

    /* JADX INFO: renamed from: f */
    public final LinkedList f94461f = new LinkedList();

    /* JADX INFO: renamed from: com.group_ib.sdk.u1$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f94462a;

        static {
            int[] iArr = new int[C12512b.m88986b(4).length];
            f94462a = iArr;
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f94462a[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f94462a[3] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: com.group_ib.sdk.u1$b */
    /* JADX INFO: loaded from: classes13.dex */
    public static abstract class b {
        /* JADX INFO: renamed from: a */
        public abstract int mo89112a();

        /* JADX INFO: renamed from: b */
        public void mo89142b(long j3, b bVar) {
        }

        /* JADX INFO: renamed from: c */
        public abstract void mo89043c(long j3, float[] fArr);

        /* JADX INFO: renamed from: d */
        public abstract void mo89113d(SensorEvent sensorEvent);
    }

    public C12600u1(SensorManager sensorManager, Sensor sensor, HandlerC12590s.c cVar) {
        this.f94458b = sensorManager;
        this.f94459c = sensor;
        this.f94460d = cVar;
    }

    /* JADX INFO: renamed from: a */
    public final void m89161a() {
        this.f94458b.unregisterListener(this);
    }

    /* JADX INFO: renamed from: b */
    public final void m89162b(Handler handler) {
        this.f94458b.registerListener(this, this.f94459c, 5000, handler);
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i3) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        for (int size = this.f94461f.size() - 1; size >= 0; size--) {
            b bVar = (b) this.f94461f.get(size);
            int i3 = a.f94462a[C12512b.m88985a(bVar.mo89112a())];
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 == 3) {
                        this.f94461f.remove(bVar);
                    }
                }
            } else {
                this.f94460d.mo89142b(sensorEvent.timestamp, bVar);
            }
            bVar.mo89113d(sensorEvent);
        }
        this.f94460d.mo89113d(sensorEvent);
    }
}
