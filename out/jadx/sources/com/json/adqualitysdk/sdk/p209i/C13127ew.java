package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.os.Process;
import android.view.View;
import android.view.ViewConfiguration;
import io.appmetrica.analytics.BuildConfig;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ew */
/* JADX INFO: loaded from: classes2.dex */
public final class C13127ew extends AbstractC13103dz {

    /* JADX INFO: renamed from: ﱟ */
    private static short[] f98102 = null;

    /* JADX INFO: renamed from: ﱡ */
    private static int f98103 = 0;

    /* JADX INFO: renamed from: ﺙ */
    private static int f98104 = 1;

    /* JADX INFO: renamed from: ﻐ */
    private static int f98105 = -1374809644;

    /* JADX INFO: renamed from: ﻛ */
    private static int f98106 = -1279879332;

    /* JADX INFO: renamed from: ｋ */
    private static byte[] f98107 = {-104};

    /* JADX INFO: renamed from: ﾒ */
    private static int f98108 = 105;

    /* JADX INFO: renamed from: ﾇ */
    private AbstractC13103dz f98109;

    public C13127ew(AbstractC13103dz abstractC13103dz, C13090dm c13090dm) {
        super(c13090dm);
        this.f98109 = abstractC13103dz;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static String m92586(int i3, int i4, int i5, short s2, byte b3) {
        String string;
        synchronized (C13271m.f99031) {
            try {
                StringBuilder sb = new StringBuilder();
                int i6 = f98108;
                int i7 = i5 + i6;
                int i8 = i7 == -1 ? 1 : 0;
                if (i8 != 0) {
                    byte[] bArr = f98107;
                    i7 = bArr != null ? (byte) (bArr[f98105 + i4] + i6) : (short) (f98102[f98105 + i4] + i6);
                }
                if (i7 > 0) {
                    C13271m.f99036 = ((i4 + i7) - 2) + f98105 + i8;
                    C13271m.f99032 = b3;
                    char c3 = (char) (i3 + f98106);
                    C13271m.f99033 = c3;
                    sb.append(c3);
                    C13271m.f99035 = C13271m.f99033;
                    C13271m.f99034 = 1;
                    while (C13271m.f99034 < i7) {
                        byte[] bArr2 = f98107;
                        if (bArr2 != null) {
                            int i9 = C13271m.f99036;
                            C13271m.f99036 = i9 - 1;
                            C13271m.f99033 = (char) (C13271m.f99035 + (((byte) (bArr2[i9] + s2)) ^ C13271m.f99032));
                        } else {
                            short[] sArr = f98102;
                            int i10 = C13271m.f99036;
                            C13271m.f99036 = i10 - 1;
                            C13271m.f99033 = (char) (C13271m.f99035 + (((short) (sArr[i10] + s2)) ^ C13271m.f99032));
                        }
                        sb.append(C13271m.f99033);
                        C13271m.f99035 = C13271m.f99033;
                        C13271m.f99034++;
                    }
                }
                string = sb.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
        return string;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(m92586(Process.getGidForName("") + 1279879366, 1374809644 - (ViewConfiguration.getTapTimeout() >> 16), View.resolveSize(0, 0) - 106, (short) (ViewConfiguration.getPressedStateDuration() >> 16), (byte) ((-25) - Color.green(0))).intern());
        sb.append(this.f98109);
        String string = sb.toString();
        f98103 = (f98104 + BuildConfig.API_LEVEL) % 128;
        return string;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13103dz
    /* JADX INFO: renamed from: ﻛ */
    public final C13098du mo92511(C13094dq c13094dq, C13059ci c13059ci) {
        return new C13098du(Boolean.valueOf(!this.f98109.m92552(c13094dq, c13059ci).m92537()));
    }
}
