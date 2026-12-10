package com.pgl.ssdk;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.pgl.ssdk.D */
/* JADX INFO: loaded from: classes2.dex */
public final class C18293D implements SensorEventListener {

    /* JADX INFO: renamed from: f */
    private static C18293D f130431f;

    /* JADX INFO: renamed from: a */
    private SensorManager f130432a;

    /* JADX INFO: renamed from: b */
    private int f130433b;

    /* JADX INFO: renamed from: c */
    private int f130434c = 0;

    /* JADX INFO: renamed from: d */
    private float[] f130435d = new float[3];

    /* JADX INFO: renamed from: e */
    private List<String> f130436e = new ArrayList();

    private C18293D(Context context) {
        this.f130432a = null;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            try {
                this.f130432a = (SensorManager) applicationContext.getSystemService("sensor");
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C18293D m119203a(Context context) {
        if (f130431f == null) {
            synchronized (C18293D.class) {
                try {
                    if (f130431f == null) {
                        f130431f = new C18293D(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f130431f;
    }

    /* JADX INFO: renamed from: c */
    private synchronized void m119204c() {
        try {
            SensorManager sensorManager = this.f130432a;
            if (sensorManager != null) {
                int i3 = this.f130433b - 1;
                this.f130433b = i3;
                if (i3 == 0) {
                    sensorManager.unregisterListener(this);
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00be A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ce A[Catch: all -> 0x00e2, TRY_LEAVE, TryCatch #0 {all -> 0x00e2, blocks: (B:40:0x00c4, B:42:0x00ce), top: B:46:0x00c4 }] */
    /* JADX WARN: Code duplicated, block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public void m119205a() {
        StringBuilder sb;
        String string;
        int size;
        try {
            try {
                synchronized (this) {
                    try {
                        SensorManager sensorManager = this.f130432a;
                        if (sensorManager != null) {
                            if (this.f130433b == 0) {
                                if (this.f130432a.registerListener(this, sensorManager.getDefaultSensor(1), 3)) {
                                    this.f130433b++;
                                }
                            } else {
                                this.f130433b++;
                            }
                            m119204c();
                            this.f130434c = 0;
                            if (string == null) {
                                return;
                            }
                            this.f130436e.add(string);
                            try {
                                size = this.f130436e.size();
                                if (size > 20) {
                                    ArrayList arrayList = new ArrayList(this.f130436e.subList(size - 10, size));
                                    this.f130436e.clear();
                                    this.f130436e = arrayList;
                                }
                            } catch (Throwable unused) {
                                return;
                            }
                        }
                    } catch (Exception unused2) {
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                synchronized (this) {
                    int i3 = 0;
                    while (this.f130434c == 0 && i3 < 10) {
                        try {
                            i3++;
                            wait(100L);
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                DecimalFormat decimalFormat = new DecimalFormat("0.0");
                sb = new StringBuilder();
                sb.append(decimalFormat.format(this.f130435d[0]));
                sb.append(StringUtils.COMMA);
                sb.append(decimalFormat.format(this.f130435d[1]));
                sb.append(StringUtils.COMMA);
                sb.append(decimalFormat.format(this.f130435d[2]));
            } catch (Throwable unused3) {
                string = null;
            }
        } catch (Throwable unused4) {
            DecimalFormat decimalFormat2 = new DecimalFormat("0.0");
            sb = new StringBuilder();
            sb.append(decimalFormat2.format(this.f130435d[0]));
            sb.append(StringUtils.COMMA);
            sb.append(decimalFormat2.format(this.f130435d[1]));
            sb.append(StringUtils.COMMA);
            sb.append(decimalFormat2.format(this.f130435d[2]));
        }
        string = sb.toString();
        m119204c();
        this.f130434c = 0;
        if (string == null) {
            return;
        }
        this.f130436e.add(string);
        size = this.f130436e.size();
        if (size > 20) {
            ArrayList arrayList2 = new ArrayList(this.f130436e.subList(size - 10, size));
            this.f130436e.clear();
            this.f130436e = arrayList2;
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized String m119206b() {
        String strSubstring = "";
        int size = this.f130436e.size();
        if (size <= 0) {
            return "";
        }
        if (size == 1) {
            return this.f130436e.get(0);
        }
        try {
            List<String> list = this.f130436e;
            int i3 = size - 10;
            if (i3 <= 0) {
                i3 = 0;
            }
            List<String> listSubList = list.subList(i3, size);
            for (int i4 = 0; i4 < listSubList.size(); i4++) {
                strSubstring = strSubstring + listSubList.get(i4) + "|";
            }
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
        } catch (Throwable unused) {
        }
        return strSubstring;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i3) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        this.f130435d = sensorEvent.values;
        this.f130434c = 1;
    }
}
