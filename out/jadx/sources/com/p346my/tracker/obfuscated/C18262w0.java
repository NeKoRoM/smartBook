package com.p346my.tracker.obfuscated;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.p346my.tracker.config.AntiFraudConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.w0 */
/* JADX INFO: loaded from: classes10.dex */
public final class C18262w0 {

    /* JADX INFO: renamed from: b */
    final C18226p f130316b;

    /* JADX INFO: renamed from: c */
    final AntiFraudConfig f130317c;

    /* JADX INFO: renamed from: d */
    final Context f130318d;

    /* JADX INFO: renamed from: e */
    a f130319e;

    /* JADX INFO: renamed from: f */
    Runnable f130320f;

    /* JADX INFO: renamed from: g */
    Runnable f130321g;

    /* JADX INFO: renamed from: a */
    final AtomicInteger f130315a = new AtomicInteger();

    /* JADX INFO: renamed from: h */
    long f130322h = -1;

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.w0$a */
    /* JADX INFO: loaded from: classes11.dex */
    static final class a implements SensorEventListener {

        /* JADX INFO: renamed from: a */
        private final C18226p f130323a;

        /* JADX INFO: renamed from: b */
        private final SensorManager f130324b;

        /* JADX INFO: renamed from: c */
        private final AntiFraudConfig f130325c;

        /* JADX INFO: renamed from: d */
        private final ArrayList<Sensor> f130326d = new ArrayList<>();

        a(C18226p c18226p, SensorManager sensorManager, AntiFraudConfig antiFraudConfig) {
            this.f130323a = c18226p;
            this.f130324b = sensorManager;
            this.f130325c = antiFraudConfig;
        }

        /* JADX INFO: renamed from: a */
        public static a m119099a(C18226p c18226p, Context context, AntiFraudConfig antiFraudConfig) {
            SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
            if (sensorManager == null) {
                return null;
            }
            return new a(c18226p, sensorManager, antiFraudConfig);
        }

        /* JADX INFO: renamed from: a */
        public void m119100a() {
            C18276z0.m119114a("SensorEventListenerImpl: start()");
            int[] iArr = {5, 2, 4, 6, 8};
            for (int i3 = 0; i3 < 5; i3++) {
                int i4 = iArr[i3];
                if ((i4 != 5 || this.f130325c.useLightSensor) && ((i4 != 2 || this.f130325c.useMagneticFieldSensor) && ((i4 != 4 || this.f130325c.useGyroscope) && ((i4 != 6 || this.f130325c.usePressureSensor) && (i4 != 8 || this.f130325c.useProximitySensor))))) {
                    try {
                        Sensor defaultSensor = this.f130324b.getDefaultSensor(i4);
                        if (defaultSensor != null) {
                            this.f130324b.registerListener(this, defaultSensor, 1000000);
                            this.f130326d.add(defaultSensor);
                        }
                    } catch (Throwable th) {
                        C18276z0.m119114a("SensorEventListenerImpl: exception at register listener: " + th);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public void m119101b() {
            C18276z0.m119114a("SensorEventListenerImpl: stop()");
            Iterator<Sensor> it = this.f130326d.iterator();
            while (it.hasNext()) {
                try {
                    this.f130324b.unregisterListener(this, it.next());
                } catch (Throwable th) {
                    C18276z0.m119114a("SensorEventListenerImpl: exception at unregister listener: " + th);
                }
            }
            this.f130326d.clear();
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i3) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            StringBuilder sb;
            float f3;
            int type = sensorEvent.sensor.getType();
            if (type == 2) {
                C18226p c18226p = this.f130323a;
                float[] fArr = sensorEvent.values;
                c18226p.m118839b(fArr[0], fArr[1], fArr[2]);
                sb = new StringBuilder();
                sb.append("SensorHandler: magnetometer - ");
                sb.append(sensorEvent.values[0]);
                sb.append(", ");
                sb.append(sensorEvent.values[1]);
                sb.append(", ");
                f3 = sensorEvent.values[2];
            } else if (type == 8) {
                this.f130323a.m118845c(sensorEvent.values[0]);
                sb = new StringBuilder();
                sb.append("SensorHandler: proximity - ");
                f3 = sensorEvent.values[0];
            } else if (type == 4) {
                C18226p c18226p2 = this.f130323a;
                float[] fArr2 = sensorEvent.values;
                c18226p2.m118818a(fArr2[0], fArr2[1], fArr2[2]);
                sb = new StringBuilder();
                sb.append("SensorHandler: gyroscope - ");
                sb.append(sensorEvent.values[0]);
                sb.append(", ");
                sb.append(sensorEvent.values[1]);
                sb.append(", ");
                f3 = sensorEvent.values[2];
            } else if (type == 5) {
                this.f130323a.m118817a(sensorEvent.values[0]);
                sb = new StringBuilder();
                sb.append("SensorHandler: light - ");
                f3 = sensorEvent.values[0];
            } else {
                if (type != 6) {
                    return;
                }
                this.f130323a.m118838b(sensorEvent.values[0]);
                sb = new StringBuilder();
                sb.append("SensorHandler: pressure - ");
                f3 = sensorEvent.values[0];
            }
            sb.append(f3);
            C18276z0.m119114a(sb.toString());
        }
    }

    C18262w0(C18226p c18226p, AntiFraudConfig antiFraudConfig, Context context) {
        this.f130316b = c18226p;
        this.f130317c = antiFraudConfig;
        this.f130318d = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public static C18262w0 m119090a(C18226p c18226p, AntiFraudConfig antiFraudConfig, Context context) {
        return new C18262w0(c18226p, antiFraudConfig, context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m119091a() {
        if (!this.f130315a.compareAndSet(2, 1)) {
            C18276z0.m119114a("SensorHandler: handle isn't running");
        } else {
            this.f130319e.m119101b();
            this.f130316b.m118816a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m119093b() {
        C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.v3
            @Override // java.lang.Runnable
            public final void run() {
                this.f130306b.m119091a();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m119094b(long j3) {
        if (!this.f130315a.compareAndSet(1, 2)) {
            C18276z0.m119114a("SensorHandler: handler can't start, current state: " + this.f130315a.get());
            return;
        }
        if (this.f130319e == null) {
            C18276z0.m119114a("SensorHandler: handler can't start, sensor event listener is null");
        } else if (C18272y0.m119104a() - j3 > 259200) {
            C18276z0.m119114a(String.format(Locale.ENGLISH, "SensorHandler: more than %d seconds passed since the app was installed", 259200));
        } else {
            this.f130319e.m119100a();
            C18181g.f129834a.postDelayed(this.f130320f, 20000L);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m119097a(final long j3) {
        if (j3 <= 0) {
            C18276z0.m119114a("SensorHandler: install timestamp is empty, do nothing");
            return;
        }
        if (!this.f130315a.compareAndSet(0, 1)) {
            C18276z0.m119114a("SensorHandler: handler has already been initialized");
            return;
        }
        a aVarM119099a = a.m119099a(this.f130316b, this.f130318d.getApplicationContext(), this.f130317c);
        this.f130319e = aVarM119099a;
        if (aVarM119099a == null) {
            C18276z0.m119114a("SensorHandler: sensor event listener is null");
            return;
        }
        this.f130320f = new Runnable() { // from class: com.my.tracker.obfuscated.w3
            @Override // java.lang.Runnable
            public final void run() {
                this.f130335b.m119093b();
            }
        };
        this.f130321g = new Runnable() { // from class: com.my.tracker.obfuscated.x3
            @Override // java.lang.Runnable
            public final void run() {
                this.f130342b.m119094b(j3);
            }
        };
        this.f130322h = j3;
        C18276z0.m119114a("SensorHandler: initialized");
        this.f130321g.run();
    }

    /* JADX INFO: renamed from: c */
    public void m119098c() {
        Runnable runnable = this.f130321g;
        if (runnable == null) {
            C18276z0.m119114a("SensorHandler: can't start, startRunnable is null");
        } else {
            C18181g.m118569a(runnable);
        }
    }
}
