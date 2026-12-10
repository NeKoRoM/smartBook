package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ViewConfiguration;
import com.json.InterfaceC13347c3;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ht */
/* JADX INFO: loaded from: classes.dex */
public final class C13205ht<T> extends C13078da implements InterfaceC13060cj, InterfaceC13204hs<T> {

    /* JADX INFO: renamed from: ﮐ */
    private static char f98465 = 5;

    /* JADX INFO: renamed from: ﱟ */
    private static int f98466 = 0;

    /* JADX INFO: renamed from: ﺙ */
    private static int f98468 = 1;

    /* JADX INFO: renamed from: ﻐ */
    private Object f98470;

    /* JADX INFO: renamed from: ﻛ */
    private InterfaceC13204hs f98471;

    /* JADX INFO: renamed from: ｋ */
    private Field f98472;

    /* JADX INFO: renamed from: ﾇ */
    private Map f98473;

    /* JADX INFO: renamed from: ﾒ */
    private Collection f98474;

    /* JADX INFO: renamed from: ﻏ */
    private static char[] f98469 = {'g', 'e', 't', 'V', 'a', 'l', 'u', 's', 'i', 'F', 'd', 'M', 'p', 'P', 'r', 'n', 'I', 'c', 'h', 'j', 'k', 'm', 'o', 'q', 'v'};

    /* JADX INFO: renamed from: ﱡ */
    private static char[] f98467 = {'3', 'f', 'l', ']', 'W', 'g', 'h', 'h', 'S', 171, 152, 150, 170, 169, 165, 161, 168, 171, 169, 171, '7', 'n', 'j', 'f', 'l', '[', 'Y', 'm', 'l', 'h', 'd', 'k', 'n', 139, 277, 283, 271, 262, 279};

    C13205ht(Field field, Object obj, InterfaceC13204hs interfaceC13204hs) {
        this.f98472 = field;
        this.f98470 = obj;
        this.f98471 = interfaceC13204hs;
    }

    C13205ht(Collection collection, Object obj, InterfaceC13204hs interfaceC13204hs) {
        this.f98474 = collection;
        this.f98470 = obj;
        this.f98471 = interfaceC13204hs;
    }

    C13205ht(Map map, Object obj, InterfaceC13204hs interfaceC13204hs) {
        this.f98473 = map;
        this.f98470 = obj;
        this.f98471 = interfaceC13204hs;
    }

    /* JADX INFO: renamed from: ﮐ */
    private Map m92761() {
        int i3 = f98466;
        int i4 = i3 + 93;
        f98468 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
        Map map = this.f98473;
        f98468 = (i3 + 17) % 128;
        return map;
    }

    /* JADX INFO: renamed from: ﱡ */
    private InterfaceC13204hs m92762() {
        int i3 = f98468;
        InterfaceC13204hs interfaceC13204hs = this.f98471;
        int i4 = i3 + 67;
        f98466 = i4 % 128;
        if (i4 % 2 == 0) {
            return interfaceC13204hs;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﺙ */
    private Collection m92763() {
        int i3 = f98466 + 49;
        f98468 = i3 % 128;
        if (i3 % 2 != 0) {
            return this.f98474;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻏ */
    private Object m92764() {
        int i3 = f98468;
        Object obj = this.f98470;
        f98466 = (i3 + 13) % 128;
        return obj;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m92765(String str, boolean z2, int[] iArr) throws UnsupportedEncodingException {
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
                System.arraycopy(f98467, i3, cArr, 0, i4);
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

    /* JADX INFO: renamed from: ﻐ */
    private boolean m92766() {
        int i3 = f98466;
        f98468 = (i3 + 3) % 128;
        if (this.f98472 == null) {
            return false;
        }
        int i4 = i3 + 25;
        f98468 = i4 % 128;
        return i4 % 2 != 0;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: ﻛ */
    private void m92767(T t2) {
        int i3 = f98466 + 117;
        f98468 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 62 / 0;
            if (!(!m92766())) {
                try {
                    this.f98472.set(this.f98470, t2);
                    return;
                } catch (Exception unused) {
                }
            }
        } else if (m92766()) {
            this.f98472.set(this.f98470, t2);
            return;
        }
        f98466 = (f98468 + 41) % 128;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        if ((r0 % 2) == 0) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0024, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0026, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0027, code lost:
    
        r0 = r0 + 97;
        com.json.adqualitysdk.sdk.p209i.C13205ht.f98468 = r0 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002f, code lost:
    
        if ((r0 % 2) == 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0031, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0032, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5.f98474 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        if (r5.f98474 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001a, code lost:
    
        r0 = r0 + 29;
        com.json.adqualitysdk.sdk.p209i.C13205ht.f98468 = r0 % 128;
     */
    /* JADX INFO: renamed from: ｋ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m92768() {
        int i3 = f98466;
        int i4 = i3 + 119;
        f98468 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 16 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    private static String m92769(int i3, byte b3, String str) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13185h.f98353) {
            try {
                char[] cArr2 = f98469;
                char c3 = f98465;
                char[] cArr3 = new char[i3];
                if (i3 % 2 != 0) {
                    i3--;
                    cArr3[i3] = (char) (cArr[i3] - b3);
                }
                if (i3 > 1) {
                    C13185h.f98356 = 0;
                    while (true) {
                        int i4 = C13185h.f98356;
                        if (i4 >= i3) {
                            break;
                        }
                        C13185h.f98355 = cArr[i4];
                        C13185h.f98358 = cArr[C13185h.f98356 + 1];
                        if (C13185h.f98355 == C13185h.f98358) {
                            cArr3[C13185h.f98356] = (char) (C13185h.f98355 - b3);
                            cArr3[C13185h.f98356 + 1] = (char) (C13185h.f98358 - b3);
                        } else {
                            C13185h.f98359 = C13185h.f98355 / c3;
                            C13185h.f98354 = C13185h.f98355 % c3;
                            C13185h.f98357 = C13185h.f98358 / c3;
                            C13185h.f98352 = C13185h.f98358 % c3;
                            if (C13185h.f98354 == C13185h.f98352) {
                                C13185h.f98359 = ((C13185h.f98359 + c3) - 1) % c3;
                                C13185h.f98357 = ((C13185h.f98357 + c3) - 1) % c3;
                                int i5 = (C13185h.f98359 * c3) + C13185h.f98354;
                                int i6 = (C13185h.f98357 * c3) + C13185h.f98352;
                                int i7 = C13185h.f98356;
                                cArr3[i7] = cArr2[i5];
                                cArr3[i7 + 1] = cArr2[i6];
                            } else if (C13185h.f98359 == C13185h.f98357) {
                                C13185h.f98354 = ((C13185h.f98354 + c3) - 1) % c3;
                                C13185h.f98352 = ((C13185h.f98352 + c3) - 1) % c3;
                                int i8 = (C13185h.f98359 * c3) + C13185h.f98354;
                                int i9 = (C13185h.f98357 * c3) + C13185h.f98352;
                                int i10 = C13185h.f98356;
                                cArr3[i10] = cArr2[i8];
                                cArr3[i10 + 1] = cArr2[i9];
                            } else {
                                int i11 = (C13185h.f98359 * c3) + C13185h.f98352;
                                int i12 = (C13185h.f98357 * c3) + C13185h.f98354;
                                int i13 = C13185h.f98356;
                                cArr3[i13] = cArr2[i11];
                                cArr3[i13 + 1] = cArr2[i12];
                            }
                        }
                        C13185h.f98356 += 2;
                    }
                }
                str2 = new String(cArr3);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﾒ */
    private boolean m92770() {
        int i3 = f98466;
        int i4 = i3 + 123;
        f98468 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
        if (this.f98473 != null) {
            return true;
        }
        int i5 = i3 + 53;
        f98468 = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 74 / 0;
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:36:0x0173  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13060cj
    /* JADX INFO: renamed from: ﻛ */
    public final Object mo91210(String str, List<Object> list, InterfaceC13058ch interfaceC13058ch) {
        byte b3 = 6;
        switch (str.hashCode()) {
            case -2039060844:
                if (!str.equals(m92765("\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001", false, new int[]{20, 13, 0, 2}).intern())) {
                    b3 = -1;
                } else {
                    f98468 = (f98466 + 75) % 128;
                    b3 = 5;
                }
                break;
            case -1661939189:
                if (!str.equals(m92769(';' - AndroidCharacter.getMirror('0'), (byte) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 61), "\u0001\u0002\u0001\u0011\u0011\u0005\u0003\u0000\u0010\u0012£").intern())) {
                    b3 = -1;
                } else {
                    b3 = 9;
                }
                break;
            case -1249356250:
                if (!str.equals(m92765("\u0000\u0000\u0001\u0001\u0000\u0001", false, new int[]{33, 6, 175, 0}).intern())) {
                    b3 = -1;
                } else {
                    b3 = 7;
                }
                break;
            case 100472786:
                if (!str.equals(m92769(5 - (ViewConfiguration.getScrollDefaultDelay() >> 16), (byte) ((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 62), "\t\b\u000e\u0001®").intern())) {
                    b3 = -1;
                } else {
                    f98466 = (f98468 + 99) % 128;
                }
                break;
            case 429960040:
                if (!str.equals(m92765("\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001", false, new int[]{8, 12, 61, 0}).intern())) {
                    b3 = -1;
                } else {
                    f98466 = (f98468 + 25) % 128;
                    b3 = 4;
                }
                break;
            case 700591008:
                if (!str.equals(m92769((ViewConfiguration.getPressedStateDuration() >> 16) + 9, (byte) (40 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), "\u0001\u0002\u0003\f\t\u0013\u0000\u0010\u009c").intern())) {
                    b3 = -1;
                } else {
                    b3 = 8;
                }
                break;
            case 1406685743:
                if (!str.equals(m92769(TextUtils.indexOf("", "", 0) + 8, (byte) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + InterfaceC13347c3.d.b.f99513d), "\u0006\u0002\u0003\u0004\u0000\t\u000b\u0006").intern())) {
                    b3 = -1;
                } else {
                    b3 = 1;
                }
                break;
            case 1953253188:
                if (!str.equals(m92765("\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000", false, new int[]{0, 8, 0, 0}).intern())) {
                    b3 = -1;
                } else {
                    b3 = 3;
                }
                break;
            case 1967798203:
                if (!str.equals(m92769('8' - AndroidCharacter.getMirror('0'), (byte) (77 - TextUtils.getOffsetAfter("", 0)), "\u0001\u0002\u0003\u0004\u0000\t\u000b\u0006").intern())) {
                    b3 = -1;
                } else {
                    f98468 = (f98466 + 105) % 128;
                    b3 = 0;
                }
                break;
            case 2058833392:
                if (!str.equals(m92769((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 7, (byte) (Color.blue(0) + 92), "\t\b\u0005\t\u0000\u0006À").intern())) {
                    b3 = -1;
                } else {
                    f98468 = (f98466 + 89) % 128;
                    b3 = 2;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
                return mo92760();
            case 1:
                m92767(C13078da.m92277(list, 0, Object.class));
                return null;
            case 2:
                return Boolean.valueOf(m92766());
            case 3:
                return mo92759();
            case 4:
                return Boolean.valueOf(m92768());
            case 5:
                return m92763();
            case 6:
                return Boolean.valueOf(m92770());
            case 7:
                return m92761();
            case 8:
                return m92762();
            case 9:
                return m92764();
            default:
                return null;
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13204hs
    /* JADX INFO: renamed from: ﻛ */
    public final Field mo92759() {
        int i3 = (f98468 + 61) % 128;
        f98466 = i3;
        Field field = this.f98472;
        int i4 = i3 + 21;
        f98468 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 24 / 0;
        }
        return field;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13204hs
    /* JADX INFO: renamed from: ﾇ */
    public final T mo92760() {
        f98468 = (f98466 + 37) % 128;
        if (m92766()) {
            int i3 = f98466 + 9;
            f98468 = i3 % 128;
            try {
                if (i3 % 2 == 0) {
                    this.f98472.get(this.f98470);
                    throw null;
                }
                T t2 = (T) this.f98472.get(this.f98470);
                f98468 = (f98466 + 97) % 128;
                return t2;
            } catch (Exception unused) {
            }
        } else if (m92768() || m92770()) {
            T t3 = (T) this.f98470;
            f98468 = (f98466 + 37) % 128;
            return t3;
        }
        return null;
    }
}
