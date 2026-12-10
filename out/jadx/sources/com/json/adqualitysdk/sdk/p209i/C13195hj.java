package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.hj */
/* JADX INFO: loaded from: classes.dex */
public class C13195hj extends AbstractC13193hh {

    /* JADX INFO: renamed from: ﮐ */
    private int f98406;

    /* JADX INFO: renamed from: ﱟ */
    private List<Class> f98407 = new ArrayList();

    /* JADX INFO: renamed from: ﻏ */
    private boolean f98408;

    /* JADX INFO: renamed from: ﾇ */
    private Class f98409;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.hj$b */
    /* JADX INFO: loaded from: classes14.dex */
    public static class b extends AbstractC13193hh.a implements InterfaceC13060cj {

        /* JADX INFO: renamed from: ｋ */
        private static int f98410 = 1;

        /* JADX INFO: renamed from: ﾇ */
        private static int[] f98411 = {-1031882895, 1751003219, 909057471, 1273083932, 1615205579, -1868697667, -1203868494, -1659873946, 338606846, -1078044117, -106161076, -1455739495, -1832960677, 1060172583, 1101528750, -1599142900, 116169107, -1618213895};

        /* JADX INFO: renamed from: ﾒ */
        private static int f98412;

        /* JADX INFO: renamed from: ﻐ */
        private C13195hj f98413 = new C13195hj();

        /* JADX INFO: renamed from: ﻐ */
        private b m92677(int i3) {
            int i4 = f98410 + 13;
            f98412 = i4 % 128;
            if (i4 % 2 != 0) {
                this.f98413.f98406 = i3;
                throw null;
            }
            this.f98413.f98406 = i3;
            f98410 = (f98412 + 33) % 128;
            return this;
        }

        /* JADX INFO: renamed from: ｋ */
        private b m92678(boolean z2, int i3) {
            int i4 = (f98410 + 1) % 128;
            f98412 = i4;
            C13195hj c13195hj = this.f98413;
            c13195hj.f98390 = z2;
            c13195hj.f98391 = i3;
            f98410 = (i4 + 21) % 128;
            return this;
        }

        /* JADX INFO: renamed from: ｋ */
        private static String m92679(int[] iArr, int i3) {
            String str;
            synchronized (C13104e.f98024) {
                try {
                    char[] cArr = new char[4];
                    char[] cArr2 = new char[iArr.length << 1];
                    int[] iArr2 = (int[]) f98411.clone();
                    C13104e.f98023 = 0;
                    while (true) {
                        int i4 = C13104e.f98023;
                        if (i4 < iArr.length) {
                            int i5 = iArr[i4];
                            char c3 = (char) (i5 >> 16);
                            cArr[0] = c3;
                            char c4 = (char) i5;
                            cArr[1] = c4;
                            char c5 = (char) (iArr[i4 + 1] >> 16);
                            cArr[2] = c5;
                            char c6 = (char) iArr[i4 + 1];
                            cArr[3] = c6;
                            C13104e.f98022 = (c3 << 16) + c4;
                            C13104e.f98025 = (c5 << 16) + c6;
                            C13104e.m92554(iArr2);
                            for (int i6 = 0; i6 < 16; i6++) {
                                int i7 = C13104e.f98022 ^ iArr2[i6];
                                C13104e.f98022 = i7;
                                C13104e.f98025 = C13104e.m92553(i7) ^ C13104e.f98025;
                                int i8 = C13104e.f98022;
                                C13104e.f98022 = C13104e.f98025;
                                C13104e.f98025 = i8;
                            }
                            int i9 = C13104e.f98022;
                            C13104e.f98022 = C13104e.f98025;
                            C13104e.f98025 = i9;
                            C13104e.f98025 = i9 ^ iArr2[16];
                            C13104e.f98022 ^= iArr2[17];
                            int i10 = C13104e.f98023;
                            int i11 = C13104e.f98022;
                            cArr[0] = (char) (i11 >>> 16);
                            cArr[1] = (char) i11;
                            int i12 = C13104e.f98025;
                            cArr[2] = (char) (i12 >>> 16);
                            cArr[3] = (char) i12;
                            C13104e.m92554(iArr2);
                            int i13 = C13104e.f98023;
                            cArr2[i13 << 1] = cArr[0];
                            cArr2[(i13 << 1) + 1] = cArr[1];
                            cArr2[(i13 << 1) + 2] = cArr[2];
                            cArr2[(i13 << 1) + 3] = cArr[3];
                            C13104e.f98023 = i13 + 2;
                        } else {
                            str = new String(cArr2, 0, i3);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return str;
        }

        /* JADX INFO: renamed from: ﾇ */
        private b m92680() {
            int i3 = f98410 + 3;
            f98412 = i3 % 128;
            if (i3 % 2 == 0) {
                this.f98413.mo92661();
                return this;
            }
            this.f98413.mo92661();
            throw null;
        }

        /* JADX INFO: renamed from: ﾒ */
        private b m92681(Class cls) {
            int i3 = f98412 + 31;
            f98410 = i3 % 128;
            if (i3 % 2 == 0) {
                this.f98413.f98407.add(cls);
                throw null;
            }
            this.f98413.f98407.add(cls);
            int i4 = f98410 + 13;
            f98412 = i4 % 128;
            if (i4 % 2 == 0) {
                return this;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﾒ */
        private b m92682(boolean z2) {
            int i3 = f98410 + 67;
            f98412 = i3 % 128;
            if (i3 % 2 != 0) {
                this.f98413.f98408 = z2;
                int i4 = 0 / 0;
            } else {
                this.f98413.f98408 = z2;
            }
            return this;
        }

        /* JADX INFO: renamed from: ﻐ */
        public final b m92683(Class cls) {
            f98410 = (f98412 + 15) % 128;
            this.f98413.f98409 = cls;
            int i3 = f98410 + 73;
            f98412 = i3 % 128;
            if (i3 % 2 == 0) {
                return this;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﻐ */
        public final C13195hj m92684() {
            int i3 = f98412;
            C13195hj c13195hj = this.f98413;
            f98410 = (i3 + 101) % 128;
            return c13195hj;
        }

        /* JADX INFO: renamed from: ﻛ */
        public final b m92685(int i3) {
            int i4 = (f98410 + 35) % 128;
            f98412 = i4;
            C13195hj c13195hj = this.f98413;
            c13195hj.f98388 = i3 | c13195hj.f98388;
            f98410 = (i4 + 73) % 128;
            return this;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:32:0x015c  */
        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13060cj
        /* JADX INFO: renamed from: ﻛ */
        public final Object mo91210(String str, List<Object> list, InterfaceC13058ch interfaceC13058ch) {
            int iIntValue;
            byte b3 = 6;
            f98412 = (f98410 + 37) % 128;
            switch (str.hashCode()) {
                case -1347544616:
                    if (!str.equals(m92679(new int[]{835371845, -195733432, -882136588, 1361808943, -160898953, -2134410094, -2027989572, -642818848, 1578377108, 233776157}, 17 - MotionEvent.axisFromString("")).intern())) {
                        b3 = -1;
                    } else {
                        f98412 = (f98410 + 7) % 128;
                        b3 = 2;
                    }
                    break;
                case -923635536:
                    if (!str.equals(m92679(new int[]{-679360479, -1994056298, 2047084215, 421466477, 30724311, -1824407523, -1726722832, -1269194165}, ImageFormat.getBitsPerPixel(0) + 14).intern())) {
                        b3 = -1;
                    } else {
                        b3 = 0;
                    }
                    break;
                case -216533736:
                    if (!str.equals(m92679(new int[]{760896839, -142671400, -1430589641, -349068372, 205912489, 1770428163}, 10 - (ViewConfiguration.getWindowTouchSlop() >> 8)).intern())) {
                        b3 = -1;
                    } else {
                        f98410 = (f98412 + 79) % 128;
                        b3 = 1;
                    }
                    break;
                case 94094958:
                    if (!str.equals(m92679(new int[]{-589042589, 1856826852, -1726722832, -1269194165}, TextUtils.indexOf((CharSequence) "", '0') + 6).intern())) {
                        b3 = -1;
                    } else {
                        b3 = 8;
                    }
                    break;
                case 108404047:
                    if (!str.equals(m92679(new int[]{1627686227, -2128475395, -1195938498, 1084456380}, TextUtils.getOffsetAfter("", 0) + 5).intern())) {
                        b3 = -1;
                    } else {
                        f98410 = (f98412 + 97) % 128;
                        b3 = 7;
                    }
                    break;
                case 387034026:
                    if (!str.equals(m92679(new int[]{835371845, -195733432, 614490495, -942764141, 1852470023, 1348622267, 1623775886, 460271808, 736180933, 1344363358}, 18 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern())) {
                        b3 = -1;
                    } else {
                        b3 = 5;
                    }
                    break;
                case 391966482:
                    if (!str.equals(m92679(new int[]{-1910973374, 1428985535, 56219469, -1066975155, -1899775885, -1450925850, 121776158, -1982319859, -2062018732, 47129694, -869195434, -874714432}, 'E' - AndroidCharacter.getMirror('0')).intern())) {
                        b3 = -1;
                    } else {
                        f98412 = (f98410 + 29) % 128;
                        b3 = 3;
                    }
                    break;
                case 1067445448:
                    if (!str.equals(m92679(new int[]{1683398490, 717707836, 2047084215, 421466477, 701431456, -1392519352, -1037357853, -1467751165}, Color.red(0) + 15).intern())) {
                        b3 = -1;
                    } else {
                        f98412 = (f98410 + 5) % 128;
                    }
                    break;
                case 1423210564:
                    if (!str.equals(m92679(new int[]{-1910973374, 1428985535, 56219469, -1066975155, -1899775885, -1450925850, 1563775619, -619405436, -2062018732, 47129694, -869195434, -874714432}, 21 - (ViewConfiguration.getWindowTouchSlop() >> 8)).intern())) {
                        b3 = -1;
                    } else {
                        b3 = 4;
                    }
                    break;
                default:
                    b3 = -1;
                    break;
            }
            switch (b3) {
                case 0:
                    return m92683((Class) C13078da.m92277(list, 0, Class.class));
                case 1:
                    return m92677(((Integer) C13078da.m92277(list, 0, Integer.class)).intValue());
                case 2:
                    return m92682(((Boolean) C13078da.m92277(list, 0, Boolean.class)).booleanValue());
                case 3:
                    return m92685(((Integer) C13078da.m92277(list, 0, Integer.class)).intValue());
                case 4:
                    return m92686(((Integer) C13078da.m92277(list, 0, Integer.class)).intValue());
                case 5:
                    boolean zBooleanValue = ((Boolean) C13078da.m92277(list, 0, Boolean.class)).booleanValue();
                    if (list.size() > 1) {
                        int i3 = f98410 + 47;
                        f98412 = i3 % 128;
                        int i4 = i3 % 2;
                        iIntValue = ((Integer) C13078da.m92277(list, 1, Integer.class)).intValue();
                    } else {
                        iIntValue = -1;
                    }
                    return m92678(zBooleanValue, iIntValue);
                case 6:
                    return m92681((Class) C13078da.m92277(list, 0, Class.class));
                case 7:
                    return m92680();
                case 8:
                    return m92684();
                default:
                    return null;
            }
        }

        /* JADX INFO: renamed from: ﾒ */
        public final b m92686(int i3) {
            int i4 = f98412;
            f98410 = (i4 + 31) % 128;
            C13195hj c13195hj = this.f98413;
            c13195hj.f98389 = i3 | c13195hj.f98389;
            int i5 = i4 + 29;
            f98410 = i5 % 128;
            if (i5 % 2 != 0) {
                return this;
            }
            throw null;
        }
    }

    public C13195hj() {
        super.mo92661();
        this.f98409 = null;
        this.f98406 = 0;
        this.f98408 = true;
        this.f98407.clear();
    }

    /* JADX INFO: renamed from: ﮐ */
    public final int m92672() {
        return this.f98406;
    }

    /* JADX INFO: renamed from: ﱡ */
    public final boolean m92673() {
        return this.f98408;
    }

    /* JADX INFO: renamed from: ﺙ */
    public final List<Class> m92674() {
        return this.f98407;
    }

    /* JADX INFO: renamed from: ﻏ */
    public final Class m92675() {
        return this.f98409;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13193hh
    /* JADX INFO: renamed from: ｋ */
    protected final void mo92661() {
        super.mo92661();
        this.f98409 = null;
        this.f98406 = 0;
        this.f98408 = true;
        this.f98407.clear();
    }

    /* JADX INFO: renamed from: ﾒ */
    public final void m92676(Class cls) {
        this.f98409 = cls;
    }
}
