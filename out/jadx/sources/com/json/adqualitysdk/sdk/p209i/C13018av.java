package com.json.adqualitysdk.sdk.p209i;

import android.text.TextUtils;
import io.appmetrica.analytics.BuildConfig;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.av */
/* JADX INFO: loaded from: classes3.dex */
public final class C13018av {

    /* JADX INFO: renamed from: ﻐ */
    private static int f96714 = 0;

    /* JADX INFO: renamed from: ｋ */
    private static char[] f96715 = {'\\', 176, 174, 184, '7', 'r', '1', 'k', 'l', 'n', 'l', '0', 'a', 'h', 'r', 'm', 'n', 222, 227, 232, 238, 22, '3', 'h', 'g', 'j', 'n', 'Y', 'T', 'h', 'g', 'a', 'j', 'n', 'V', '[', 'p', 'q', 'k', 'd', 'i', 'n', 'n', 'Y', 'C', 138, 137, 131, 140, 144, 'x', 'v', 138, 146, 148, 141, 143, 'k', 'i', 141, 'f', 'k', 146, 146, 148, '}'};

    /* JADX INFO: renamed from: ﾇ */
    private static int f96716 = 1;

    /* JADX INFO: renamed from: ﻛ */
    private List<String> f96717;

    /* JADX INFO: renamed from: ﾒ */
    private c f96718;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.av$3, reason: invalid class name */
    /* JADX INFO: loaded from: classes7.dex */
    static /* synthetic */ class AnonymousClass3 {

        /* JADX INFO: renamed from: ｋ */
        static final /* synthetic */ int[] f96719;

        static {
            int[] iArr = new int[c.valuesCustom().length];
            f96719 = iArr;
            try {
                iArr[c.f96726.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f96719[c.f96728.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f96719[c.f96727.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f96719[c.f96730.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.av$c */
    /* JADX INFO: loaded from: classes7.dex */
    enum c {
        f96726,
        f96730,
        f96727,
        f96728;


        /* JADX INFO: renamed from: ﮌ */
        private static int f96720 = 1;

        /* JADX INFO: renamed from: ﮐ */
        private static int f96721;

        /* JADX INFO: renamed from: ﱟ */
        private static boolean f96722;

        /* JADX INFO: renamed from: ﱡ */
        private static char[] f96723;

        /* JADX INFO: renamed from: ﺙ */
        private static int f96724;

        /* JADX INFO: renamed from: ﻏ */
        private static boolean f96725;

        static {
            m91139();
            f96721 = (f96720 + 87) % 128;
        }

        public static c valueOf(String str) {
            f96721 = (f96720 + 107) % 128;
            c cVar = (c) Enum.valueOf(c.class, str);
            f96720 = (f96721 + 19) % 128;
            return cVar;
        }

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static c[] valuesCustom() {
            c[] cVarArr;
            int i3 = f96720 + 37;
            f96721 = i3 % 128;
            if (i3 % 2 != 0) {
                cVarArr = (c[]) values().clone();
                int i4 = 30 / 0;
            } else {
                cVarArr = (c[]) values().clone();
            }
            int i5 = f96720 + 57;
            f96721 = i5 % 128;
            if (i5 % 2 == 0) {
                return cVarArr;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﻛ */
        private static String m91138(String str, int[] iArr, int i3, String str2) throws UnsupportedEncodingException {
            Object bytes = str2;
            if (str2 != null) {
                bytes = str2.getBytes("ISO-8859-1");
            }
            byte[] bArr = (byte[]) bytes;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (C13273o.f99039) {
                try {
                    char[] cArr2 = f96723;
                    int i4 = f96724;
                    if (f96725) {
                        int length = bArr.length;
                        C13273o.f99038 = length;
                        char[] cArr3 = new char[length];
                        C13273o.f99037 = 0;
                        while (C13273o.f99037 < C13273o.f99038) {
                            int i5 = C13273o.f99037;
                            int i6 = C13273o.f99038 - 1;
                            int i7 = C13273o.f99037;
                            cArr3[i5] = (char) (cArr2[bArr[i6 - i7] + i3] - i4);
                            C13273o.f99037 = i7 + 1;
                        }
                        return new String(cArr3);
                    }
                    if (f96722) {
                        int length2 = cArr.length;
                        C13273o.f99038 = length2;
                        char[] cArr4 = new char[length2];
                        C13273o.f99037 = 0;
                        while (C13273o.f99037 < C13273o.f99038) {
                            int i8 = C13273o.f99037;
                            int i9 = C13273o.f99038 - 1;
                            int i10 = C13273o.f99037;
                            cArr4[i8] = (char) (cArr2[cArr[i9 - i10] - i3] - i4);
                            C13273o.f99037 = i10 + 1;
                        }
                        return new String(cArr4);
                    }
                    int length3 = iArr.length;
                    C13273o.f99038 = length3;
                    char[] cArr5 = new char[length3];
                    C13273o.f99037 = 0;
                    while (C13273o.f99037 < C13273o.f99038) {
                        int i11 = C13273o.f99037;
                        int i12 = C13273o.f99038 - 1;
                        int i13 = C13273o.f99037;
                        cArr5[i11] = (char) (cArr2[iArr[i12 - i13] - i3] - i4);
                        C13273o.f99037 = i13 + 1;
                    }
                    return new String(cArr5);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: ﾒ */
        static void m91139() {
            f96722 = true;
            f96725 = true;
            f96724 = 233;
            f96723 = new char[]{298, 309, 299, 312, 319, 302, 320, 321, 300, 317};
        }
    }

    public C13018av(JSONObject jSONObject) {
        this.f96718 = m91136(jSONObject.optString(m91135("\u0000\u0001\u0001\u0001", true, new int[]{0, 4, 68, 1}).intern()));
        this.f96717 = m91134(jSONObject.optString(m91135("\u0000\u0000", true, new int[]{4, 2, 0, 0}).intern()));
    }

    /* JADX INFO: renamed from: ﻐ */
    private static List<String> m91134(String str) {
        ArrayList arrayList = new ArrayList();
        if (!(!TextUtils.isEmpty(str))) {
            return arrayList;
        }
        f96714 = (f96716 + 61) % 128;
        List<String> listAsList = Arrays.asList(str.split(m91135("\u0000", true, new int[]{21, 1, 0, 1}).intern()));
        f96714 = (f96716 + 33) % 128;
        return listAsList;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m91135(String str, boolean z2, int[] iArr) throws UnsupportedEncodingException {
        String str2;
        Object bytes = str;
        if (str != null) {
            bytes = str.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        synchronized (C13158g.f98230) {
            try {
                int i3 = iArr[0];
                int i4 = iArr[1];
                int i5 = iArr[2];
                int i6 = iArr[3];
                char[] cArr = new char[i4];
                System.arraycopy(f96715, i3, cArr, 0, i4);
                if (bArr != null) {
                    char[] cArr2 = new char[i4];
                    C13158g.f98229 = 0;
                    char c3 = 0;
                    while (true) {
                        int i7 = C13158g.f98229;
                        if (i7 >= i4) {
                            break;
                        }
                        if (bArr[i7] == 1) {
                            cArr2[i7] = (char) (((cArr[i7] << 1) + 1) - c3);
                        } else {
                            cArr2[i7] = (char) ((cArr[i7] << 1) - c3);
                        }
                        c3 = cArr2[i7];
                        C13158g.f98229 = i7 + 1;
                    }
                    cArr = cArr2;
                }
                if (i6 > 0) {
                    char[] cArr3 = new char[i4];
                    System.arraycopy(cArr, 0, cArr3, 0, i4);
                    int i8 = i4 - i6;
                    System.arraycopy(cArr3, 0, cArr, i8, i6);
                    System.arraycopy(cArr3, i6, cArr, 0, i8);
                }
                if (z2) {
                    char[] cArr4 = new char[i4];
                    C13158g.f98229 = 0;
                    while (true) {
                        int i9 = C13158g.f98229;
                        if (i9 >= i4) {
                            break;
                        }
                        cArr4[i9] = cArr[(i4 - i9) - 1];
                        C13158g.f98229 = i9 + 1;
                    }
                    cArr = cArr4;
                }
                if (i5 > 0) {
                    C13158g.f98229 = 0;
                    while (true) {
                        int i10 = C13158g.f98229;
                        if (i10 >= i4) {
                            break;
                        }
                        cArr[i10] = (char) (cArr[i10] - iArr[2]);
                        C13158g.f98229 = i10 + 1;
                    }
                }
                str2 = new String(cArr);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x006f  */
    /* JADX INFO: renamed from: ﾇ */
    private static c m91136(String str) {
        byte b3;
        f96714 = (f96716 + 3) % 128;
        int iHashCode = str.hashCode();
        if (iHashCode != 92611485) {
            if (iHashCode != 93621297) {
                if (iHashCode == 96946943 && str.equals(m91135("\u0001\u0001\u0001\u0001\u0001", false, new int[]{6, 5, 0, 2}).intern())) {
                    b3 = 0;
                } else {
                    b3 = -1;
                }
            } else if (str.equals(m91135("\u0001\u0001\u0001\u0001\u0000", false, new int[]{16, 5, 123, 5}).intern())) {
                b3 = 2;
            } else {
                b3 = -1;
            }
        } else if (str.equals(m91135("\u0001\u0001\u0001\u0001\u0001", false, new int[]{11, 5, 0, 0}).intern())) {
            f96716 = (f96714 + 73) % 128;
            b3 = 1;
        } else {
            b3 = -1;
        }
        if (b3 == 0) {
            return c.f96728;
        }
        if (b3 == 1) {
            return c.f96730;
        }
        if (b3 != 2) {
            c cVar = c.f96726;
            f96714 = (f96716 + BuildConfig.API_LEVEL) % 128;
            return cVar;
        }
        c cVar2 = c.f96727;
        int i3 = f96716 + 7;
        f96714 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 53 / 0;
        }
        return cVar2;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0040 A[Catch: Exception -> 0x0029, TRY_LEAVE, TryCatch #1 {Exception -> 0x0029, blocks: (B:4:0x0010, B:6:0x001c, B:34:0x007a, B:36:0x0082, B:22:0x0040, B:26:0x0053, B:29:0x0062, B:41:0x009a, B:16:0x002c), top: B:52:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0048  */
    /* JADX WARN: Code duplicated, block: B:26:0x0053 A[Catch: Exception -> 0x0029, TRY_ENTER, TryCatch #1 {Exception -> 0x0029, blocks: (B:4:0x0010, B:6:0x001c, B:34:0x007a, B:36:0x0082, B:22:0x0040, B:26:0x0053, B:29:0x0062, B:41:0x009a, B:16:0x002c), top: B:52:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0061  */
    /* JADX WARN: Code duplicated, block: B:29:0x0062 A[Catch: Exception -> 0x0029, TRY_LEAVE, TryCatch #1 {Exception -> 0x0029, blocks: (B:4:0x0010, B:6:0x001c, B:34:0x007a, B:36:0x0082, B:22:0x0040, B:26:0x0053, B:29:0x0062, B:41:0x009a, B:16:0x002c), top: B:52:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ab A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x00ac  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006e, code lost:
    
        if (com.json.adqualitysdk.sdk.p209i.C13267kb.m93248(r8, r7.f96717.get(0)) < 0) goto L31;
     */
    /* JADX INFO: renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m91137(String str) {
        boolean zContains;
        int i3;
        int i4;
        int i5 = f96714 + 69;
        f96716 = i5 % 128;
        try {
            if (i5 % 2 != 0) {
                int i6 = AnonymousClass3.f96719[this.f96718.ordinal()];
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            if (i6 != 4) {
                            }
                        } else if (this.f96717.size() > 0) {
                            i4 = f96714 + 119;
                            f96716 = i4 % 128;
                            if (i4 % 2 == 0) {
                                if (C13267kb.m93248(str, this.f96717.get(1)) < 0) {
                                    return true;
                                }
                                f96714 = (f96716 + 21) % 128;
                                return false;
                            }
                        }
                        if (this.f96717.size() > 0) {
                            return false;
                        }
                    }
                    zContains = this.f96717.contains(str);
                    i3 = f96714 + 29;
                    f96716 = i3 % 128;
                    if (i3 % 2 != 0) {
                        return zContains;
                    }
                    throw null;
                }
                return true;
            }
            int i7 = AnonymousClass3.f96719[this.f96718.ordinal()];
            int i8 = 55 / 0;
            if (i7 != 1) {
                if (i7 != 2) {
                    if (i7 != 3) {
                        if (i7 == 4) {
                        }
                    } else if (this.f96717.size() > 0) {
                        i4 = f96714 + 119;
                        f96716 = i4 % 128;
                        if (i4 % 2 == 0) {
                            if (C13267kb.m93248(str, this.f96717.get(1)) < 0) {
                                return true;
                            }
                            f96714 = (f96716 + 21) % 128;
                            return false;
                        }
                    }
                    if (this.f96717.size() > 0 || C13267kb.m93248(str, this.f96717.get(0)) < 0) {
                        return false;
                    }
                    f96714 = (f96716 + 17) % 128;
                    return true;
                }
                zContains = this.f96717.contains(str);
                i3 = f96714 + 29;
                f96716 = i3 % 128;
                if (i3 % 2 != 0) {
                    return zContains;
                }
                throw null;
            }
            return true;
        } catch (Exception e3) {
            C13262jw.m93190(m91135("\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000", true, new int[]{22, 22, 0, 0}).intern(), m91135("\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001", true, new int[]{44, 22, 34, 0}).intern(), (Throwable) e3, false);
        }
        return false;
    }
}
