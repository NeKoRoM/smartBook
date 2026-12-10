package com.json.adqualitysdk.sdk.p209i;

import android.widget.ExpandableListView;
import com.json.InterfaceC13347c3;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.dt */
/* JADX INFO: loaded from: classes4.dex */
public final class C13097dt {

    /* JADX INFO: renamed from: ﱟ */
    private static char f97963 = 9703;

    /* JADX INFO: renamed from: ﱡ */
    private static char f97964 = 58582;

    /* JADX INFO: renamed from: ﺙ */
    private static int f97965 = 1;

    /* JADX INFO: renamed from: ﻏ */
    private static int f97966 = 0;

    /* JADX INFO: renamed from: ﻐ */
    private static char f97967 = 23899;

    /* JADX INFO: renamed from: ｋ */
    private static char f97968 = 11096;

    /* JADX INFO: renamed from: ﻛ */
    private b f97969;

    /* JADX INFO: renamed from: ﾇ */
    private int f97970;

    /* JADX INFO: renamed from: ﾒ */
    private String f97971;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.dt$b */
    /* JADX INFO: loaded from: classes12.dex */
    public enum b {
        f97982,
        f97979,
        f97980,
        f97983,
        f97981,
        f97978,
        f97976,
        f97977;


        /* JADX INFO: renamed from: ﭖ */
        private static int f97972 = 0;

        /* JADX INFO: renamed from: ﮉ */
        private static int f97973 = 1;

        /* JADX INFO: renamed from: ﮐ */
        private static long f97974;

        static {
            m92527();
            f97972 = (f97973 + 11) % 128;
        }

        public static b valueOf(String str) {
            f97972 = (f97973 + 95) % 128;
            b bVar = (b) Enum.valueOf(b.class, str);
            int i3 = f97973 + 25;
            f97972 = i3 % 128;
            if (i3 % 2 == 0) {
                return bVar;
            }
            throw null;
        }

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static b[] valuesCustom() {
            f97972 = (f97973 + 23) % 128;
            b[] bVarArr = (b[]) values().clone();
            int i3 = f97973 + 67;
            f97972 = i3 % 128;
            if (i3 % 2 == 0) {
                return bVarArr;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﻛ */
        static void m92527() {
            f97974 = -7960954492363811186L;
        }

        /* JADX INFO: renamed from: ﾇ */
        private static String m92528(String str, int i3) {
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
                            cArr2[i4] = (char) (((long) (cArr[i4] ^ (C13131f.f98116 * i4))) ^ f97974);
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
    }

    public C13097dt(b bVar, String str, int i3) {
        this.f97969 = bVar;
        this.f97971 = str;
        this.f97970 = i3;
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m92513(String str, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13265k.f98996) {
            try {
                char[] cArr2 = new char[cArr.length];
                C13265k.f98995 = 0;
                char[] cArr3 = new char[2];
                while (true) {
                    int i4 = C13265k.f98995;
                    if (i4 < cArr.length) {
                        cArr3[0] = cArr[i4];
                        cArr3[1] = cArr[i4 + 1];
                        int i5 = 58224;
                        for (int i6 = 0; i6 < 16; i6++) {
                            char c3 = cArr3[1];
                            char c4 = cArr3[0];
                            char c5 = (char) (c3 - (((c4 + i5) ^ ((c4 << 4) + f97964)) ^ ((c4 >>> 5) + f97963)));
                            cArr3[1] = c5;
                            cArr3[0] = (char) (c4 - (((c5 >>> 5) + f97967) ^ ((c5 + i5) ^ ((c5 << 4) + f97968))));
                            i5 -= 40503;
                        }
                        int i7 = C13265k.f98995;
                        cArr2[i7] = cArr3[0];
                        cArr2[i7 + 1] = cArr3[1];
                        C13265k.f98995 = i7 + 2;
                    } else {
                        str2 = new String(cArr2, 0, i3);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f97969);
        sb.append(m92513("엚ꍂ", 1 - ExpandableListView.getPackedPositionGroup(0L)).intern());
        sb.append(this.f97971);
        String string = sb.toString();
        f97966 = (f97965 + 45) % 128;
        return string;
    }

    /* JADX INFO: renamed from: ﭖ */
    public final boolean m92514() {
        f97965 = (f97966 + 51) % 128;
        if (m92522() != b.f97982) {
            return false;
        }
        int i3 = f97966 + 45;
        f97965 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 39 / 0;
        }
        return true;
    }

    /* JADX INFO: renamed from: ﮌ */
    public final boolean m92515() {
        int i3 = f97966 + 107;
        f97965 = i3 % 128;
        if (i3 % 2 == 0) {
            m92522();
            b bVar = b.f97982;
            throw null;
        }
        if (m92522() == b.f97979) {
            f97965 = (f97966 + 57) % 128;
            return true;
        }
        int i4 = f97966 + 45;
        f97965 = i4 % 128;
        if (i4 % 2 != 0) {
            return false;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﮐ */
    public final boolean m92516() {
        if (m92522() != b.f97978) {
            return false;
        }
        int i3 = (f97966 + 63) % 128;
        f97965 = i3;
        f97966 = (i3 + 15) % 128;
        return true;
    }

    /* JADX INFO: renamed from: ﱟ */
    public final boolean m92517() {
        f97965 = (f97966 + 11) % 128;
        if (m92522() != b.f97976) {
            return false;
        }
        int i3 = (f97966 + 19) % 128;
        f97965 = i3;
        f97966 = (i3 + 105) % 128;
        return true;
    }

    /* JADX INFO: renamed from: ﱡ */
    public final boolean m92518() {
        if (m92522() == b.f97977) {
            f97966 = (f97965 + 35) % 128;
            return true;
        }
        f97966 = (f97965 + 89) % 128;
        return false;
    }

    /* JADX INFO: renamed from: ﺙ */
    public final boolean m92519() {
        if (m92522() != b.f97981) {
            f97965 = (f97966 + 59) % 128;
            return false;
        }
        int i3 = f97965 + 19;
        f97966 = i3 % 128;
        if (i3 % 2 == 0) {
            return true;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻏ */
    public final boolean m92520() {
        f97965 = (f97966 + 35) % 128;
        if (m92522() != b.f97980) {
            return false;
        }
        f97965 = (f97966 + 33) % 128;
        return true;
    }

    /* JADX INFO: renamed from: ﻐ */
    public final int m92521() {
        int i3 = f97965 + 79;
        f97966 = i3 % 128;
        if (i3 % 2 == 0) {
            return this.f97970;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    public final b m92522() {
        int i3 = (f97965 + 15) % 128;
        f97966 = i3;
        b bVar = this.f97969;
        int i4 = i3 + 89;
        f97965 = i4 % 128;
        if (i4 % 2 != 0) {
            return bVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    public final boolean m92523(String str) {
        int i3 = f97965 + 11;
        f97966 = i3 % 128;
        if (i3 % 2 == 0) {
            return this.f97971.equals(str);
        }
        int i4 = 18 / 0;
        return this.f97971.equals(str);
    }

    /* JADX INFO: renamed from: ｋ */
    public final boolean m92524() {
        int i3 = f97966 + 39;
        f97965 = i3 % 128;
        if (i3 % 2 == 0) {
            m92522();
            b bVar = b.f97982;
            throw null;
        }
        if (m92522() != b.f97983) {
            return false;
        }
        f97965 = (f97966 + InterfaceC13347c3.d.b.f99516g) % 128;
        return true;
    }

    /* JADX INFO: renamed from: ﾇ */
    public final String m92525() {
        int i3 = (f97965 + 73) % 128;
        f97966 = i3;
        String str = this.f97971;
        f97965 = (i3 + 63) % 128;
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0035  */
    /* JADX WARN: Code duplicated, block: B:18:0x003c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x003d  */
    /* JADX WARN: Code duplicated, block: B:9:0x001d  */
    /* JADX INFO: renamed from: ﾒ */
    public final boolean m92526() {
        int i3;
        int i4 = f97966 + InterfaceC13347c3.d.b.f99516g;
        f97965 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 2 / 0;
            if (!m92524()) {
                if (!m92519() && !m92516()) {
                    i3 = f97966 + 17;
                    f97965 = i3 % 128;
                    if (i3 % 2 != 0) {
                        m92517();
                        throw null;
                    }
                    if (m92517()) {
                        return false;
                    }
                }
            }
        } else if (!m92524()) {
            if (!m92519()) {
                i3 = f97966 + 17;
                f97965 = i3 % 128;
                if (i3 % 2 != 0) {
                    m92517();
                    throw null;
                }
                if (m92517()) {
                    return false;
                }
            }
        }
        return true;
    }
}
