package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.os.Process;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.cq */
/* JADX INFO: loaded from: classes2.dex */
public class C13067cq {

    /* JADX INFO: renamed from: ﻐ */
    private List<String> f97612;

    /* JADX INFO: renamed from: ﻛ */
    private C13206hu.d f97613;

    /* JADX INFO: renamed from: ｋ */
    private int f97614;

    /* JADX INFO: renamed from: ﾒ */
    private C13061ck f97615;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.cq$a */
    /* JADX INFO: loaded from: classes8.dex */
    public static class a extends C13078da implements InterfaceC13060cj {

        /* JADX INFO: renamed from: ﻏ */
        private static int f97616 = 1;

        /* JADX INFO: renamed from: ﻐ */
        private static int[] f97617 = {-567231427, -830091335, 1147160358, 1876417888, -582223256, -241160277, -1897160120, 1105423952, 516964606, 1118438871, -735932972, -1967085755, 1321762676, -589168111, -1019413903, 676686722, -479899924, -272134909};

        /* JADX INFO: renamed from: ﾇ */
        private static int f97618 = 105;

        /* JADX INFO: renamed from: ﾒ */
        private static int f97619;

        /* JADX INFO: renamed from: ﻛ */
        private C13067cq f97620;

        /* JADX INFO: renamed from: ｋ */
        private C13061ck.e f97621;

        public a(List<String> list, int i3) {
            C13067cq c13067cq = new C13067cq();
            this.f97620 = c13067cq;
            c13067cq.f97613 = new C13206hu.d();
            this.f97620.f97612 = list;
            this.f97620.f97614 = i3;
            this.f97621 = new C13061ck.e();
        }

        /* JADX INFO: renamed from: ﻛ */
        private C13067cq m92193() {
            f97616 = (f97619 + 19) % 128;
            this.f97620.f97615 = this.f97621.m92121();
            C13067cq c13067cq = this.f97620;
            f97619 = (f97616 + 93) % 128;
            return c13067cq;
        }

        /* JADX INFO: renamed from: ﻛ */
        private static String m92194(boolean z2, String str, int i3, int i4, int i5) {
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
                        cArr2[i7] = (char) (cArr2[i7] - f97618);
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

        /* JADX INFO: renamed from: ﾒ */
        private static String m92195(int[] iArr, int i3) {
            String str;
            synchronized (C13104e.f98024) {
                try {
                    char[] cArr = new char[4];
                    char[] cArr2 = new char[iArr.length << 1];
                    int[] iArr2 = (int[]) f97617.clone();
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

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:101:0x03b5  */
        /* JADX WARN: Code duplicated, block: B:11:0x0040  */
        /* JADX WARN: Code duplicated, block: B:13:0x0065  */
        /* JADX WARN: Code duplicated, block: B:14:0x0068  */
        /* JADX WARN: Code duplicated, block: B:16:0x008d  */
        /* JADX WARN: Code duplicated, block: B:18:0x0098  */
        /* JADX WARN: Code duplicated, block: B:19:0x009b  */
        /* JADX WARN: Code duplicated, block: B:20:0x009e  */
        /* JADX WARN: Code duplicated, block: B:22:0x00b9  */
        /* JADX WARN: Code duplicated, block: B:23:0x00bc  */
        /* JADX WARN: Code duplicated, block: B:26:0x00e5  */
        /* JADX WARN: Code duplicated, block: B:27:0x00e9  */
        /* JADX WARN: Code duplicated, block: B:29:0x0104  */
        /* JADX WARN: Code duplicated, block: B:30:0x0108  */
        /* JADX WARN: Code duplicated, block: B:32:0x0123  */
        /* JADX WARN: Code duplicated, block: B:33:0x012f  */
        /* JADX WARN: Code duplicated, block: B:36:0x014b  */
        /* JADX WARN: Code duplicated, block: B:38:0x0156  */
        /* JADX WARN: Code duplicated, block: B:39:0x015a  */
        /* JADX WARN: Code duplicated, block: B:40:0x015e  */
        /* JADX WARN: Code duplicated, block: B:42:0x0177  */
        /* JADX WARN: Code duplicated, block: B:43:0x017b  */
        /* JADX WARN: Code duplicated, block: B:45:0x019f  */
        /* JADX WARN: Code duplicated, block: B:46:0x01ab  */
        /* JADX WARN: Code duplicated, block: B:48:0x01c6  */
        /* JADX WARN: Code duplicated, block: B:49:0x01d0  */
        /* JADX WARN: Code duplicated, block: B:51:0x01f6  */
        /* JADX WARN: Code duplicated, block: B:52:0x01fa  */
        /* JADX WARN: Code duplicated, block: B:54:0x021e  */
        /* JADX WARN: Code duplicated, block: B:55:0x0221  */
        /* JADX WARN: Code duplicated, block: B:57:0x0245  */
        /* JADX WARN: Code duplicated, block: B:58:0x0247  */
        /* JADX WARN: Code duplicated, block: B:60:0x0262  */
        /* JADX WARN: Code duplicated, block: B:61:0x0264  */
        /* JADX WARN: Code duplicated, block: B:63:0x027c  */
        /* JADX WARN: Code duplicated, block: B:66:0x0299  */
        /* JADX WARN: Code duplicated, block: B:69:0x02a3 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:71:0x02a5  */
        /* JADX WARN: Code duplicated, block: B:73:0x02aa  */
        /* JADX WARN: Code duplicated, block: B:75:0x02c1  */
        /* JADX WARN: Code duplicated, block: B:77:0x02cd  */
        /* JADX WARN: Code duplicated, block: B:79:0x02d9  */
        /* JADX WARN: Code duplicated, block: B:7:0x0034  */
        /* JADX WARN: Code duplicated, block: B:81:0x02ed  */
        /* JADX WARN: Code duplicated, block: B:83:0x0301  */
        /* JADX WARN: Code duplicated, block: B:85:0x0315  */
        /* JADX WARN: Code duplicated, block: B:87:0x0329  */
        /* JADX WARN: Code duplicated, block: B:89:0x033d  */
        /* JADX WARN: Code duplicated, block: B:91:0x0351  */
        /* JADX WARN: Code duplicated, block: B:93:0x0365  */
        /* JADX WARN: Code duplicated, block: B:95:0x0379  */
        /* JADX WARN: Code duplicated, block: B:97:0x038d  */
        /* JADX WARN: Code duplicated, block: B:99:0x03a1  */
        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13060cj
        /* JADX INFO: renamed from: ﻛ */
        public final Object mo91210(String str, List<Object> list, InterfaceC13058ch interfaceC13058ch) {
            byte b3;
            int i3;
            int i4;
            int i5 = f97619 + 35;
            f97616 = i5 % 128;
            if (i5 % 2 != 0) {
                switch (str.hashCode()) {
                    case -1930334554:
                        if (str.equals(m92195(new int[]{-164538721, -1713367873, 766552214, -1434788539, 84287086, -2071816136, -699177711, 829006031}, 14 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))).intern())) {
                            b3 = 7;
                        }
                        break;
                    case -1826216039:
                        if (str.equals(m92195(new int[]{-1884484462, -899637765, -771397839, -266813327, 598236903, 1391492481}, Color.argb(0, 0, 0, 0) + 10).intern())) {
                            b3 = Ascii.f52482FF;
                        }
                        break;
                    case -994397843:
                        if (str.equals(m92195(new int[]{-1739408602, -1670623514, 1012617473, -1505629962, -857965913, -34884518, -991547923, 514175600, -250106822, 84036436}, 18 - (ViewConfiguration.getScrollDefaultDelay() >> 16)).intern())) {
                            b3 = 6;
                        }
                        break;
                    case -941967812:
                        if (str.equals(m92194(false, "\f￫\r\b�\nￛ\u0004\ufff9\u000b\u000b￤\u0001\u0005\u0001\f\u000b�", 208 - ImageFormat.getBitsPerPixel(0), 17 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), (ViewConfiguration.getDoubleTapTimeout() >> 16) + 16).intern())) {
                            b3 = 3;
                        }
                        break;
                    case -770599694:
                        if (str.equals(m92194(false, "\u0011\u0005￣\f\u000f￠\u0005\u0002\u0000\b\u0010\u0002\u0011￪\u0006\u000b￡\u0002\r", MotionEvent.axisFromString("") + InterfaceC13347c3.c.b.f99507f, 20 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), TextUtils.getOffsetBefore("", 0) + 10).intern())) {
                            b3 = 0;
                        }
                        break;
                    case -235079533:
                        if (str.equals(m92194(false, "\u0010\u0010\u0002\u0011￠\ufffe\u0000\u0005\u0002\uffde\t\t￬\uffff\u0007\u0002\u0000\u0011", Color.green(0) + 204, 18 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), 1 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern())) {
                            b3 = 10;
                        }
                        break;
                    case -213689933:
                        if (str.equals(m92195(new int[]{969581856, 1082418751, -1991225282, -450103110, -853349319, 1626004018, 2103935278, -706899116, -2018078633, -498204162, 1662321423, -432502600}, (Process.myTid() >> 22) + 23).intern())) {
                            f97616 = (f97619 + 41) % 128;
                            b3 = 5;
                        }
                        break;
                    case 94094958:
                        if (str.equals(m92195(new int[]{-1450311043, 1997098884, -848741052, -1111014091}, View.resolveSizeAndState(0, 0, 0) + 5).intern())) {
                            f97616 = (f97619 + 95) % 128;
                            b3 = Ascii.f52489SI;
                        }
                        break;
                    case 841006591:
                        if (str.equals(m92195(new int[]{-1739408602, -1670623514, 1012617473, -1505629962, -857965913, -34884518, 1409932542, 2121707335, 920577820, 1561834358, 1847285905, 768240003, -1864327025, 341153452}, 24 - TextUtils.indexOf((CharSequence) "", '0', 0)).intern())) {
                            b3 = 8;
                        }
                        break;
                    case 902024524:
                        if (!str.equals(m92195(new int[]{1889056188, -2008280551, -1745759850, 1837606201, -1819293268, 1125260090}, 10 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)).intern())) {
                            i3 = f97619 + 93;
                            f97616 = i3 % 128;
                            if (i3 % 2 == 0) {
                                b3 = Ascii.f52480CR;
                            } else {
                                b3 = 83;
                            }
                            break;
                        }
                        break;
                    case 923334616:
                        if (str.equals(m92195(new int[]{-100226388, -778205882, -1359776205, 1848044655, -1569177544, 1030627787, -257235348, 109170783, -848741052, -1111014091}, 17 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)).intern())) {
                            f97616 = (f97619 + 79) % 128;
                            b3 = Ascii.f52490SO;
                        }
                        break;
                    case 1080975014:
                        if (str.equals(m92195(new int[]{-164538721, -1713367873, 766552214, -1434788539, 113783899, 54865716, -1732195290, -1378489026, 1323239066, -1025467750, 152697008, -1691806838}, (ViewConfiguration.getScrollDefaultDelay() >> 16) + 22).intern())) {
                            b3 = 9;
                        }
                        break;
                    case 1083215325:
                        if (!str.equals(m92194(false, "\f\t\u0007\u0003\rￛ\r\r\u0003\u0001\b\ufffb￼\u0006\uffff￠", 207 - (ViewConfiguration.getJumpTapTimeout() >> 16), (ViewConfiguration.getJumpTapTimeout() >> 16) + 16, 3 - (ViewConfiguration.getLongPressTimeout() >> 16)).intern())) {
                            b3 = Ascii.f52493VT;
                            break;
                        }
                        break;
                    case 1202614773:
                        if (str.equals(m92195(new int[]{-164538721, -1713367873, 766552214, -1434788539, 1477783086, 735706890, -764940237, -13642815, 580359729, 154213305, -1864327025, 341153452}, (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 21).intern())) {
                            b3 = 2;
                        }
                        break;
                    case 1689765750:
                        if (str.equals(m92194(false, "\u0000\u000f￨\u0004\t\uffdf\u0000\u000b\u000f\u0003￡\n\r\ufff2\u0000￼\u0006￭\u0000\u0001\u0000\r\u0000\t\ufffe\u0000\u000e\u000e", KeyEvent.getDeadChar(0, 0) + InterfaceC13347c3.c.b.f99508g, ((byte) KeyEvent.getModifierMetaStateMask()) + Ascii.f52484GS, (Process.myTid() >> 22) + 27).intern())) {
                            i4 = f97616 + 29;
                            f97619 = i4 % 128;
                            if (i4 % 2 != 0) {
                                b3 = 4;
                            } else {
                                b3 = 5;
                            }
                        }
                        break;
                    case 1766229249:
                        if (!(!str.equals(m92194(true, "\uffff\n\u000f￭\f\t￠\u0002\u000e\n\uffff\uffde\b\u0003\uffe7\u000e\uffff\r\r\uffff\r\r\ufffb\u0006\uffdd\f", KeyEvent.getDeadChar(0, 0) + 207, 27 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), AndroidCharacter.getMirror('0') - 30).intern()))) {
                            b3 = 1;
                        }
                        break;
                }
                switch (b3) {
                    case 0:
                        this.f97620.f97613.m92816(((Integer) C13078da.m92277(list, 0, Integer.class)).intValue());
                        return this;
                    case 1:
                        this.f97620.f97613.m92809(((Integer) C13078da.m92277(list, 0, Integer.class)).intValue());
                        return this;
                    case 2:
                        this.f97620.f97613.m92820(((Boolean) C13078da.m92277(list, 0, Boolean.class)).booleanValue());
                        return this;
                    case 3:
                        this.f97620.f97613.m92818(((Integer) C13078da.m92277(list, 0, Integer.class)).intValue());
                        return this;
                    case 4:
                        this.f97620.f97613.m92811(((Integer) C13078da.m92277(list, 0, Integer.class)).intValue());
                        return this;
                    case 5:
                        this.f97620.f97613.m92817(((Boolean) C13078da.m92277(list, 0, Boolean.class)).booleanValue());
                        return this;
                    case 6:
                        this.f97620.f97613.m92813(((Integer) C13078da.m92277(list, 0, Integer.class)).intValue());
                        return this;
                    case 7:
                        this.f97620.f97613.m92814(((Boolean) C13078da.m92277(list, 0, Boolean.class)).booleanValue());
                        return this;
                    case 8:
                        this.f97620.f97613.m92808(((Integer) C13078da.m92277(list, 0, Integer.class)).intValue());
                        return this;
                    case 9:
                        this.f97620.f97613.m92810(((Boolean) C13078da.m92277(list, 0, Boolean.class)).booleanValue());
                        return this;
                    case 10:
                        this.f97620.f97613.m92812(((Boolean) C13078da.m92277(list, 0, Boolean.class)).booleanValue());
                        return this;
                    case 11:
                        this.f97621.m92119((Class) C13078da.m92277(list, 0, Class.class));
                        f97616 = (f97619 + 19) % 128;
                        return this;
                    case 12:
                        this.f97621.m92117((Class) C13078da.m92277(list, 0, Class.class));
                        return this;
                    case 13:
                        this.f97621.m92118((Class) C13078da.m92277(list, 0, Class.class));
                        return this;
                    case 14:
                        C13093dp c13093dp = (C13093dp) C13078da.m92277(list, 0, C13093dp.class);
                        this.f97621.m92120(c13093dp);
                        this.f97620.f97613.m92819(c13093dp);
                        return this;
                    case 15:
                        return m92193();
                    default:
                        return null;
                }
            }
            int i6 = 47 / 0;
            switch (str.hashCode()) {
                case -1930334554:
                    if (str.equals(m92195(new int[]{-164538721, -1713367873, 766552214, -1434788539, 84287086, -2071816136, -699177711, 829006031}, 14 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))).intern())) {
                        b3 = 7;
                    }
                    break;
                case -1826216039:
                    if (str.equals(m92195(new int[]{-1884484462, -899637765, -771397839, -266813327, 598236903, 1391492481}, Color.argb(0, 0, 0, 0) + 10).intern())) {
                        b3 = Ascii.f52482FF;
                    }
                    break;
                case -994397843:
                    if (str.equals(m92195(new int[]{-1739408602, -1670623514, 1012617473, -1505629962, -857965913, -34884518, -991547923, 514175600, -250106822, 84036436}, 18 - (ViewConfiguration.getScrollDefaultDelay() >> 16)).intern())) {
                        b3 = 6;
                    }
                    break;
                case -941967812:
                    if (str.equals(m92194(false, "\f￫\r\b�\nￛ\u0004\ufff9\u000b\u000b￤\u0001\u0005\u0001\f\u000b�", 208 - ImageFormat.getBitsPerPixel(0), 17 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), (ViewConfiguration.getDoubleTapTimeout() >> 16) + 16).intern())) {
                        b3 = 3;
                    }
                    break;
                case -770599694:
                    if (str.equals(m92194(false, "\u0011\u0005￣\f\u000f￠\u0005\u0002\u0000\b\u0010\u0002\u0011￪\u0006\u000b￡\u0002\r", MotionEvent.axisFromString("") + InterfaceC13347c3.c.b.f99507f, 20 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), TextUtils.getOffsetBefore("", 0) + 10).intern())) {
                        b3 = 0;
                    }
                    break;
                case -235079533:
                    if (str.equals(m92194(false, "\u0010\u0010\u0002\u0011￠\ufffe\u0000\u0005\u0002\uffde\t\t￬\uffff\u0007\u0002\u0000\u0011", Color.green(0) + 204, 18 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), 1 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern())) {
                        b3 = 10;
                    }
                    break;
                case -213689933:
                    if (str.equals(m92195(new int[]{969581856, 1082418751, -1991225282, -450103110, -853349319, 1626004018, 2103935278, -706899116, -2018078633, -498204162, 1662321423, -432502600}, (Process.myTid() >> 22) + 23).intern())) {
                        f97616 = (f97619 + 41) % 128;
                        b3 = 5;
                    }
                    break;
                case 94094958:
                    if (str.equals(m92195(new int[]{-1450311043, 1997098884, -848741052, -1111014091}, View.resolveSizeAndState(0, 0, 0) + 5).intern())) {
                        f97616 = (f97619 + 95) % 128;
                        b3 = Ascii.f52489SI;
                    }
                    break;
                case 841006591:
                    if (str.equals(m92195(new int[]{-1739408602, -1670623514, 1012617473, -1505629962, -857965913, -34884518, 1409932542, 2121707335, 920577820, 1561834358, 1847285905, 768240003, -1864327025, 341153452}, 24 - TextUtils.indexOf((CharSequence) "", '0', 0)).intern())) {
                        b3 = 8;
                    }
                    break;
                case 902024524:
                    if (!str.equals(m92195(new int[]{1889056188, -2008280551, -1745759850, 1837606201, -1819293268, 1125260090}, 10 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)).intern())) {
                        i3 = f97619 + 93;
                        f97616 = i3 % 128;
                        if (i3 % 2 == 0) {
                            b3 = Ascii.f52480CR;
                        } else {
                            b3 = 83;
                        }
                        break;
                    }
                    break;
                case 923334616:
                    if (str.equals(m92195(new int[]{-100226388, -778205882, -1359776205, 1848044655, -1569177544, 1030627787, -257235348, 109170783, -848741052, -1111014091}, 17 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)).intern())) {
                        f97616 = (f97619 + 79) % 128;
                        b3 = Ascii.f52490SO;
                    }
                    break;
                case 1080975014:
                    if (str.equals(m92195(new int[]{-164538721, -1713367873, 766552214, -1434788539, 113783899, 54865716, -1732195290, -1378489026, 1323239066, -1025467750, 152697008, -1691806838}, (ViewConfiguration.getScrollDefaultDelay() >> 16) + 22).intern())) {
                        b3 = 9;
                    }
                    break;
                case 1083215325:
                    if (!str.equals(m92194(false, "\f\t\u0007\u0003\rￛ\r\r\u0003\u0001\b\ufffb￼\u0006\uffff￠", 207 - (ViewConfiguration.getJumpTapTimeout() >> 16), (ViewConfiguration.getJumpTapTimeout() >> 16) + 16, 3 - (ViewConfiguration.getLongPressTimeout() >> 16)).intern())) {
                        b3 = Ascii.f52493VT;
                        break;
                    }
                    break;
                case 1202614773:
                    if (str.equals(m92195(new int[]{-164538721, -1713367873, 766552214, -1434788539, 1477783086, 735706890, -764940237, -13642815, 580359729, 154213305, -1864327025, 341153452}, (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 21).intern())) {
                        b3 = 2;
                    }
                    break;
                case 1689765750:
                    if (str.equals(m92194(false, "\u0000\u000f￨\u0004\t\uffdf\u0000\u000b\u000f\u0003￡\n\r\ufff2\u0000￼\u0006￭\u0000\u0001\u0000\r\u0000\t\ufffe\u0000\u000e\u000e", KeyEvent.getDeadChar(0, 0) + InterfaceC13347c3.c.b.f99508g, ((byte) KeyEvent.getModifierMetaStateMask()) + Ascii.f52484GS, (Process.myTid() >> 22) + 27).intern())) {
                        i4 = f97616 + 29;
                        f97619 = i4 % 128;
                        if (i4 % 2 != 0) {
                            b3 = 4;
                        } else {
                            b3 = 5;
                        }
                    }
                    break;
                case 1766229249:
                    if (!(!str.equals(m92194(true, "\uffff\n\u000f￭\f\t￠\u0002\u000e\n\uffff\uffde\b\u0003\uffe7\u000e\uffff\r\r\uffff\r\r\ufffb\u0006\uffdd\f", KeyEvent.getDeadChar(0, 0) + 207, 27 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), AndroidCharacter.getMirror('0') - 30).intern()))) {
                        b3 = 1;
                    }
                    break;
            }
            switch (b3) {
                case 0:
                    this.f97620.f97613.m92816(((Integer) C13078da.m92277(list, 0, Integer.class)).intValue());
                    return this;
                case 1:
                    this.f97620.f97613.m92809(((Integer) C13078da.m92277(list, 0, Integer.class)).intValue());
                    return this;
                case 2:
                    this.f97620.f97613.m92820(((Boolean) C13078da.m92277(list, 0, Boolean.class)).booleanValue());
                    return this;
                case 3:
                    this.f97620.f97613.m92818(((Integer) C13078da.m92277(list, 0, Integer.class)).intValue());
                    return this;
                case 4:
                    this.f97620.f97613.m92811(((Integer) C13078da.m92277(list, 0, Integer.class)).intValue());
                    return this;
                case 5:
                    this.f97620.f97613.m92817(((Boolean) C13078da.m92277(list, 0, Boolean.class)).booleanValue());
                    return this;
                case 6:
                    this.f97620.f97613.m92813(((Integer) C13078da.m92277(list, 0, Integer.class)).intValue());
                    return this;
                case 7:
                    this.f97620.f97613.m92814(((Boolean) C13078da.m92277(list, 0, Boolean.class)).booleanValue());
                    return this;
                case 8:
                    this.f97620.f97613.m92808(((Integer) C13078da.m92277(list, 0, Integer.class)).intValue());
                    return this;
                case 9:
                    this.f97620.f97613.m92810(((Boolean) C13078da.m92277(list, 0, Boolean.class)).booleanValue());
                    return this;
                case 10:
                    this.f97620.f97613.m92812(((Boolean) C13078da.m92277(list, 0, Boolean.class)).booleanValue());
                    return this;
                case 11:
                    this.f97621.m92119((Class) C13078da.m92277(list, 0, Class.class));
                    f97616 = (f97619 + 19) % 128;
                    return this;
                case 12:
                    this.f97621.m92117((Class) C13078da.m92277(list, 0, Class.class));
                    return this;
                case 13:
                    this.f97621.m92118((Class) C13078da.m92277(list, 0, Class.class));
                    return this;
                case 14:
                    C13093dp c13093dp2 = (C13093dp) C13078da.m92277(list, 0, C13093dp.class);
                    this.f97621.m92120(c13093dp2);
                    this.f97620.f97613.m92819(c13093dp2);
                    return this;
                case 15:
                    return m92193();
                default:
                    return null;
            }
            b3 = -1;
            switch (b3) {
                case 0:
                    this.f97620.f97613.m92816(((Integer) C13078da.m92277(list, 0, Integer.class)).intValue());
                    return this;
                case 1:
                    this.f97620.f97613.m92809(((Integer) C13078da.m92277(list, 0, Integer.class)).intValue());
                    return this;
                case 2:
                    this.f97620.f97613.m92820(((Boolean) C13078da.m92277(list, 0, Boolean.class)).booleanValue());
                    return this;
                case 3:
                    this.f97620.f97613.m92818(((Integer) C13078da.m92277(list, 0, Integer.class)).intValue());
                    return this;
                case 4:
                    this.f97620.f97613.m92811(((Integer) C13078da.m92277(list, 0, Integer.class)).intValue());
                    return this;
                case 5:
                    this.f97620.f97613.m92817(((Boolean) C13078da.m92277(list, 0, Boolean.class)).booleanValue());
                    return this;
                case 6:
                    this.f97620.f97613.m92813(((Integer) C13078da.m92277(list, 0, Integer.class)).intValue());
                    return this;
                case 7:
                    this.f97620.f97613.m92814(((Boolean) C13078da.m92277(list, 0, Boolean.class)).booleanValue());
                    return this;
                case 8:
                    this.f97620.f97613.m92808(((Integer) C13078da.m92277(list, 0, Integer.class)).intValue());
                    return this;
                case 9:
                    this.f97620.f97613.m92810(((Boolean) C13078da.m92277(list, 0, Boolean.class)).booleanValue());
                    return this;
                case 10:
                    this.f97620.f97613.m92812(((Boolean) C13078da.m92277(list, 0, Boolean.class)).booleanValue());
                    return this;
                case 11:
                    this.f97621.m92119((Class) C13078da.m92277(list, 0, Class.class));
                    f97616 = (f97619 + 19) % 128;
                    return this;
                case 12:
                    this.f97621.m92117((Class) C13078da.m92277(list, 0, Class.class));
                    return this;
                case 13:
                    this.f97621.m92118((Class) C13078da.m92277(list, 0, Class.class));
                    return this;
                case 14:
                    C13093dp c13093dp3 = (C13093dp) C13078da.m92277(list, 0, C13093dp.class);
                    this.f97621.m92120(c13093dp3);
                    this.f97620.f97613.m92819(c13093dp3);
                    return this;
                case 15:
                    return m92193();
                default:
                    return null;
            }
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    public final C13206hu m92191(InterfaceC13207hv interfaceC13207hv) {
        return this.f97613.m92821(interfaceC13207hv, this.f97612, this.f97614);
    }

    /* JADX INFO: renamed from: ﾇ */
    public final C13061ck m92192() {
        return this.f97615;
    }
}
