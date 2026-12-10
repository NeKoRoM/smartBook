package com.json.adqualitysdk.sdk.p209i;

import com.json.InterfaceC13347c3;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.hl */
/* JADX INFO: loaded from: classes6.dex */
public enum EnumC13197hl {
    f98434(-1),
    f98430(0),
    f98431(1),
    f98433(2),
    f98432(3),
    f98428(4),
    f98427(5),
    f98429(6);


    /* JADX INFO: renamed from: ﭴ */
    private static int f98423 = 0;

    /* JADX INFO: renamed from: ﮉ */
    private static int f98424 = 1;

    /* JADX INFO: renamed from: ﮌ */
    private static int f98425;

    /* JADX INFO: renamed from: ﮐ */
    private final int f98435;

    static {
        m92694();
        f98424 = (f98425 + 81) % 128;
    }

    EnumC13197hl(int i3) {
        this.f98435 = i3;
    }

    public static EnumC13197hl valueOf(String str) {
        int i3 = f98425 + 123;
        f98424 = i3 % 128;
        int i4 = i3 % 2;
        EnumC13197hl enumC13197hl = (EnumC13197hl) Enum.valueOf(EnumC13197hl.class, str);
        if (i4 == 0) {
            int i5 = 69 / 0;
        }
        return enumC13197hl;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static EnumC13197hl[] valuesCustom() throws CloneNotSupportedException {
        int i3 = f98424 + 67;
        f98425 = i3 % 128;
        if (i3 % 2 == 0) {
            return (EnumC13197hl[]) values().clone();
        }
        values().clone();
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    static void m92694() {
        f98423 = 195;
    }

    /* JADX INFO: renamed from: ｋ */
    public static EnumC13197hl m92695(int i3) {
        int i4 = f98425;
        f98424 = (i4 + InterfaceC13347c3.d.b.f99516g) % 128;
        switch (i3) {
            case -1:
                return f98434;
            case 0:
                return f98430;
            case 1:
                return f98431;
            case 2:
                return f98433;
            case 3:
                return f98432;
            case 4:
                EnumC13197hl enumC13197hl = f98428;
                f98424 = (i4 + 53) % 128;
                return enumC13197hl;
            case 5:
                EnumC13197hl enumC13197hl2 = f98427;
                int i5 = i4 + InterfaceC13347c3.d.b.f99518i;
                f98424 = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 8 / 0;
                }
                return enumC13197hl2;
            case 6:
                return f98429;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    private static String m92696(boolean z2, String str, int i3, int i4, int i5) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C12995a.f96254) {
            try {
                char[] cArr2 = new char[i4];
                C12995a.f96253 = 0;
                while (true) {
                    int i6 = C12995a.f96253;
                    if (i6 >= i4) {
                        break;
                    }
                    C12995a.f96251 = cArr[i6];
                    cArr2[C12995a.f96253] = (char) (C12995a.f96251 + i3);
                    int i7 = C12995a.f96253;
                    cArr2[i7] = (char) (cArr2[i7] - f98423);
                    C12995a.f96253 = i7 + 1;
                }
                if (i5 > 0) {
                    C12995a.f96252 = i5;
                    char[] cArr3 = new char[i4];
                    System.arraycopy(cArr2, 0, cArr3, 0, i4);
                    int i8 = C12995a.f96252;
                    System.arraycopy(cArr3, 0, cArr2, i4 - i8, i8);
                    int i9 = C12995a.f96252;
                    System.arraycopy(cArr3, i9, cArr2, 0, i4 - i9);
                }
                if (z2) {
                    char[] cArr4 = new char[i4];
                    C12995a.f96253 = 0;
                    while (true) {
                        int i10 = C12995a.f96253;
                        if (i10 >= i4) {
                            break;
                        }
                        cArr4[i10] = cArr2[(i4 - i10) - 1];
                        C12995a.f96253 = i10 + 1;
                    }
                    cArr2 = cArr4;
                }
                str2 = new String(cArr2);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﻐ */
    public final int m92697() {
        int i3 = f98424;
        int i4 = this.f98435;
        f98425 = (i3 + 51) % 128;
        return i4;
    }
}
