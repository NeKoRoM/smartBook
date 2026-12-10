package com.group_ib.sdk;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorManager;
import android.os.Message;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.group_ib.sdk.s */
/* JADX INFO: loaded from: classes14.dex */
public final class HandlerC12590s extends HandlerC12549i1 {

    /* JADX INFO: renamed from: c */
    public final HashMap f94414c;

    /* JADX INFO: renamed from: com.group_ib.sdk.s$a */
    /* JADX INFO: loaded from: classes2.dex */
    public static class a {

        /* JADX INFO: renamed from: a */
        public long f94415a = 0;

        /* JADX INFO: renamed from: b */
        public float[] f94416b = null;
    }

    /* JADX INFO: renamed from: com.group_ib.sdk.s$b */
    /* JADX INFO: loaded from: classes10.dex */
    public interface b {
        /* JADX INFO: renamed from: a */
        C12578p mo89020a(C12600u1 c12600u1);

        /* JADX INFO: renamed from: a */
        void mo89021a();
    }

    /* JADX INFO: renamed from: com.group_ib.sdk.s$c */
    /* JADX INFO: loaded from: classes2.dex */
    public static class c extends C12600u1.b {

        /* JADX INFO: renamed from: a */
        public a[] f94417a = new a[(((int) 500) / 9) + 2];

        /* JADX INFO: renamed from: c */
        public final long f94419c = 500000000;

        /* JADX INFO: renamed from: b */
        public int f94418b = 0;

        @Override // com.group_ib.sdk.C12600u1.b
        /* JADX INFO: renamed from: a */
        public final int mo89112a() {
            return 2;
        }

        @Override // com.group_ib.sdk.C12600u1.b
        /* JADX INFO: renamed from: b */
        public final void mo89142b(long j3, C12600u1.b bVar) {
            int i3 = this.f94418b;
            while (true) {
                int i4 = this.f94418b;
                a[] aVarArr = this.f94417a;
                if (i3 >= i4 + aVarArr.length) {
                    return;
                }
                a aVar = aVarArr[i3 % aVarArr.length];
                if (aVar != null) {
                    long j4 = aVar.f94415a;
                    if (j3 - j4 <= this.f94419c) {
                        bVar.mo89043c(j4, aVar.f94416b);
                    }
                }
                i3++;
            }
        }

        @Override // com.group_ib.sdk.C12600u1.b
        /* JADX INFO: renamed from: c */
        public final void mo89043c(long j3, float[] fArr) {
            int i3 = this.f94418b;
            a[] aVarArr = this.f94417a;
            int length = i3 % aVarArr.length;
            a aVar = aVarArr[length];
            if (aVar != null && j3 - aVar.f94415a < this.f94419c) {
                a[] aVarArr2 = new a[aVarArr.length << 1];
                if (i3 != aVarArr.length) {
                    System.arraycopy(aVarArr, i3, aVarArr2, 0, aVarArr.length - i3);
                }
                a[] aVarArr3 = this.f94417a;
                int length2 = aVarArr3.length;
                int i4 = this.f94418b;
                System.arraycopy(aVarArr3, 0, aVarArr2, length2 - i4, i4);
                int length3 = this.f94417a.length;
                this.f94417a = aVarArr2;
                length = length3;
            }
            this.f94418b = length;
            a[] aVarArr4 = this.f94417a;
            if (aVarArr4[length] == null) {
                aVarArr4[length] = new a();
            }
            this.f94418b = length + 1;
            a aVar2 = aVarArr4[length];
            aVar2.f94415a = j3;
            float[] fArr2 = aVar2.f94416b;
            if (fArr2 == null || fArr2.length != fArr.length) {
                aVar2.f94416b = new float[fArr.length];
            }
            System.arraycopy(fArr, 0, aVar2.f94416b, 0, fArr.length);
        }

        @Override // com.group_ib.sdk.C12600u1.b
        /* JADX INFO: renamed from: d */
        public final void mo89113d(SensorEvent sensorEvent) {
            mo89043c(sensorEvent.timestamp, sensorEvent.values);
        }
    }

    public HandlerC12590s(MobileSdkService mobileSdkService) {
        List<Sensor> sensorList;
        super(mobileSdkService.m88968P(), mobileSdkService);
        this.f94414c = new HashMap();
        SensorManager sensorManager = (SensorManager) this.f94289b.getSystemService("sensor");
        if (sensorManager == null || (sensorList = sensorManager.getSensorList(-1)) == null || sensorList.isEmpty()) {
            return;
        }
        for (Sensor sensor : sensorList) {
            int type = sensor.getType();
            if (type == 4 || type == 9 || type == 10) {
                this.f94414c.put(Integer.valueOf(sensor.getType()), new C12600u1(sensorManager, sensor, new c()));
                C12572n1.m89100n("SensorsProvider", "Sensor '" + sensor.getName() + "' added");
            }
        }
    }

    @Override // com.group_ib.sdk.HandlerC12549i1, com.group_ib.sdk.InterfaceC12576o1
    /* JADX INFO: renamed from: a */
    public final void mo88987a() {
        Iterator it = this.f94414c.entrySet().iterator();
        while (it.hasNext()) {
            ((C12600u1) ((Map.Entry) it.next()).getValue()).m89161a();
        }
    }

    @Override // com.group_ib.sdk.HandlerC12549i1, com.group_ib.sdk.InterfaceC12576o1
    /* JADX INFO: renamed from: a */
    public final void mo88988a(int i3) {
        if (i3 == 16) {
            run();
        } else if (i3 == 32) {
            mo88987a();
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m89141b(b bVar) {
        if (bVar == null) {
            return false;
        }
        if (getLooper().getThread() != Thread.currentThread()) {
            sendMessage(obtainMessage(1024, bVar));
            return true;
        }
        Iterator it = this.f94414c.entrySet().iterator();
        while (it.hasNext()) {
            C12600u1 c12600u1 = (C12600u1) ((Map.Entry) it.next()).getValue();
            C12578p c12578pMo89020a = bVar.mo89020a(c12600u1);
            if (c12578pMo89020a != null) {
                c12600u1.f94461f.add(c12578pMo89020a);
            } else {
                c12600u1.getClass();
            }
        }
        return true;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i3 = message.what;
        if (i3 == 1024) {
            Object obj = message.obj;
            if (obj instanceof b) {
                b bVar = (b) obj;
                Iterator it = this.f94414c.entrySet().iterator();
                while (it.hasNext()) {
                    C12600u1 c12600u1 = (C12600u1) ((Map.Entry) it.next()).getValue();
                    C12578p c12578pMo89020a = bVar.mo89020a(c12600u1);
                    if (c12578pMo89020a != null) {
                        c12600u1.f94461f.add(c12578pMo89020a);
                    } else {
                        c12600u1.getClass();
                    }
                }
                return;
            }
        }
        if (i3 == 2048) {
            Object obj2 = message.obj;
            if (obj2 instanceof b) {
                ((b) obj2).mo89021a();
            }
        }
    }

    @Override // com.group_ib.sdk.HandlerC12549i1, com.group_ib.sdk.InterfaceC12576o1
    public final void run() {
        Iterator it = this.f94414c.entrySet().iterator();
        while (it.hasNext()) {
            ((C12600u1) ((Map.Entry) it.next()).getValue()).m89162b(this);
        }
    }
}
