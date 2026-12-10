package com.bytedance.adsdk.p085Sg;

import android.content.Context;
import android.os.Trace;
import com.bytedance.adsdk.p085Sg.AlY.C5669Sg;
import com.bytedance.adsdk.p085Sg.AlY.DSW;
import com.bytedance.adsdk.p085Sg.AlY.InterfaceC5671vc;
import com.bytedance.adsdk.p085Sg.AlY.InterfaceC5672wN;
import com.bytedance.adsdk.p085Sg.AlY.qsH;
import com.bytedance.component.sdk.annotation.RestrictTo;
import java.io.File;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.wN */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class C5772wN {
    private static boolean AlY = true;
    private static int DSW = 0;
    private static InterfaceC5671vc NjR = null;

    /* JADX INFO: renamed from: Sg */
    private static boolean f63365Sg = false;
    public static boolean YFl = false;
    private static volatile DSW YoT = null;

    /* JADX INFO: renamed from: eT */
    private static volatile qsH f63366eT = null;

    /* JADX INFO: renamed from: nc */
    private static InterfaceC5672wN f63367nc = null;
    private static int qsH = 0;

    /* JADX INFO: renamed from: tN */
    private static boolean f63368tN = true;

    /* JADX INFO: renamed from: vc */
    private static long[] f63369vc;

    /* JADX INFO: renamed from: wN */
    private static String[] f63370wN;

    /* JADX INFO: renamed from: Sg */
    public static float m56424Sg(String str) {
        int i3 = qsH;
        if (i3 > 0) {
            qsH = i3 - 1;
            return 0.0f;
        }
        if (!f63365Sg) {
            return 0.0f;
        }
        int i4 = DSW - 1;
        DSW = i4;
        if (i4 == -1) {
            throw new IllegalStateException("Can't end trace section. There are none.");
        }
        if (str.equals(f63370wN[i4])) {
            Trace.endSection();
            return (System.nanoTime() - f63369vc[DSW]) / 1000000.0f;
        }
        throw new IllegalStateException("Unbalanced trace call " + str + ". Expected " + f63370wN[DSW] + ".");
    }

    /* JADX INFO: renamed from: Sg */
    public static DSW m56425Sg(Context context) {
        DSW dsw;
        if (!f63368tN) {
            return null;
        }
        final Context applicationContext = context.getApplicationContext();
        DSW dsw2 = YoT;
        if (dsw2 != null) {
            return dsw2;
        }
        synchronized (DSW.class) {
            try {
                dsw = YoT;
                if (dsw == null) {
                    InterfaceC5672wN interfaceC5672wN = f63367nc;
                    if (interfaceC5672wN == null) {
                        interfaceC5672wN = new InterfaceC5672wN() { // from class: com.bytedance.adsdk.Sg.wN.1
                            @Override // com.bytedance.adsdk.p085Sg.AlY.InterfaceC5672wN
                            public File YFl() {
                                return new File(applicationContext.getCacheDir(), "lottie_network_cache");
                            }
                        };
                    }
                    dsw = new DSW(interfaceC5672wN);
                    YoT = dsw;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return dsw;
    }

    public static qsH YFl(Context context) {
        qsH qsh;
        qsH qsh2 = f63366eT;
        if (qsh2 != null) {
            return qsh2;
        }
        synchronized (qsH.class) {
            try {
                qsh = f63366eT;
                if (qsh == null) {
                    DSW dswM56425Sg = m56425Sg(context);
                    InterfaceC5671vc c5669Sg = NjR;
                    if (c5669Sg == null) {
                        c5669Sg = new C5669Sg();
                    }
                    qsh = new qsH(dswM56425Sg, c5669Sg);
                    f63366eT = qsh;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return qsh;
    }

    public static void YFl(String str) {
        if (f63365Sg) {
            int i3 = DSW;
            if (i3 == 20) {
                qsH++;
                return;
            }
            f63370wN[i3] = str;
            f63369vc[i3] = System.nanoTime();
            Trace.beginSection(str);
            DSW++;
        }
    }

    public static boolean YFl() {
        return AlY;
    }
}
