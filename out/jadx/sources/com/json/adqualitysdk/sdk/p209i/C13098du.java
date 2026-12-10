package com.json.adqualitysdk.sdk.p209i;

import android.os.Process;
import android.text.TextUtils;
import android.view.Gravity;
import com.json.InterfaceC13347c3;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.du */
/* JADX INFO: loaded from: classes11.dex */
public final class C13098du {

    /* JADX INFO: renamed from: ﱟ */
    private static int f97984 = 0;

    /* JADX INFO: renamed from: ﺙ */
    private static int f97985 = 1;

    /* JADX INFO: renamed from: ﾇ */
    private static long f97986 = -1737096821712889005L;

    /* JADX INFO: renamed from: ﻐ */
    private boolean f97987;

    /* JADX INFO: renamed from: ﻛ */
    private Object f97988;

    /* JADX INFO: renamed from: ｋ */
    private boolean f97989;

    /* JADX INFO: renamed from: ﾒ */
    private boolean f97990;

    public C13098du(Object obj) {
        this.f97988 = obj;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m92529(String str, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13131f.f98117) {
            try {
                C13131f.f98116 = i3;
                char[] cArr2 = new char[cArr.length];
                C13131f.f98118 = 0;
                while (true) {
                    int i4 = C13131f.f98118;
                    if (i4 < cArr.length) {
                        cArr2[i4] = (char) (((long) (cArr[i4] ^ (C13131f.f98116 * i4))) ^ f97986);
                        C13131f.f98118++;
                    } else {
                        str2 = new String(cArr2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    public final String toString() {
        f97985 = (f97984 + InterfaceC13347c3.d.b.f99518i) % 128;
        if (!(this.f97988 instanceof String)) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.f97988);
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m92529("\udb71", 22690 - Process.getGidForName("")).intern());
        sb2.append(this.f97988);
        sb2.append(m92529("\udb71", Gravity.getAbsoluteGravity(0, 0) + 22691).intern());
        String string = sb2.toString();
        int i3 = f97984 + 71;
        f97985 = i3 % 128;
        if (i3 % 2 != 0) {
            return string;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﮐ */
    public final C13098du m92530() {
        int i3 = f97984 + 13;
        f97985 = i3 % 128;
        int i4 = i3 % 2;
        this.f97987 = true;
        return this;
    }

    /* JADX INFO: renamed from: ﱟ */
    public final C13098du m92531() {
        int i3 = f97985;
        this.f97990 = true;
        int i4 = i3 + 21;
        f97984 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 20 / 0;
        }
        return this;
    }

    /* JADX INFO: renamed from: ﻏ */
    public final boolean m92532() {
        boolean z2;
        int i3 = f97985;
        int i4 = i3 + 93;
        f97984 = i4 % 128;
        if (i4 % 2 != 0) {
            z2 = this.f97987;
            int i5 = 17 / 0;
        } else {
            z2 = this.f97987;
        }
        int i6 = i3 + 65;
        f97984 = i6 % 128;
        if (i6 % 2 == 0) {
            return z2;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    public final Number m92533() {
        Object obj = this.f97988;
        if (!(!(obj instanceof Integer))) {
            int i3 = f97984 + 69;
            f97985 = i3 % 128;
            if (i3 % 2 != 0) {
                return (Integer) obj;
            }
            throw null;
        }
        if (obj instanceof Long) {
            int i4 = f97984 + InterfaceC13347c3.d.b.f99513d;
            f97985 = i4 % 128;
            if (i4 % 2 != 0) {
                return (Long) obj;
            }
            throw null;
        }
        if (!(obj instanceof Double)) {
            return null;
        }
        Double d3 = (Double) obj;
        int i5 = f97984 + 5;
        f97985 = i5 % 128;
        if (i5 % 2 != 0) {
            return d3;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    public final boolean m92534() {
        int i3 = (f97984 + 117) % 128;
        f97985 = i3;
        boolean z2 = this.f97989;
        f97984 = (i3 + 43) % 128;
        return z2;
    }

    /* JADX INFO: renamed from: ｋ */
    public final boolean m92535() {
        int i3 = f97985 + 9;
        f97984 = i3 % 128;
        if (i3 % 2 == 0) {
            return this.f97990;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    public final C13098du m92536(boolean z2) {
        int i3 = f97984;
        int i4 = i3 + InterfaceC13347c3.d.b.f99513d;
        f97985 = i4 % 128;
        if (i4 % 2 == 0) {
            this.f97989 = z2;
            throw null;
        }
        this.f97989 = z2;
        f97985 = (i3 + 101) % 128;
        return this;
    }

    /* JADX INFO: renamed from: ﾇ */
    public final boolean m92537() {
        Object obj = this.f97988;
        if (obj == null) {
            int i3 = f97984 + 57;
            f97985 = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 66 / 0;
            }
            return false;
        }
        if (obj instanceof Boolean) {
            f97984 = (f97985 + 113) % 128;
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof Integer) {
            f97985 = (f97984 + 3) % 128;
            return ((Integer) obj).intValue() != 0;
        }
        if (obj instanceof Long) {
            f97984 = (f97985 + 73) % 128;
            return ((Long) obj).longValue() != 0;
        }
        if (obj instanceof Double) {
            return ((Double) obj).doubleValue() != 0.0d;
        }
        if (!(obj instanceof String)) {
            return true;
        }
        int i5 = f97984 + 19;
        f97985 = i5 % 128;
        if (i5 % 2 != 0) {
            return !TextUtils.isEmpty((String) obj);
        }
        TextUtils.isEmpty((String) obj);
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    public final Object m92538() {
        int i3 = f97985;
        Object obj = this.f97988;
        int i4 = i3 + 27;
        f97984 = i4 % 128;
        if (i4 % 2 == 0) {
            return obj;
        }
        throw null;
    }
}
