package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import io.appmetrica.analytics.BuildConfig;
import java.io.UnsupportedEncodingException;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.de */
/* JADX INFO: loaded from: classes4.dex */
public class C13082de extends C13078da implements InterfaceC13060cj {

    /* JADX INFO: renamed from: 爫 */
    private static boolean f97792 = true;

    /* JADX INFO: renamed from: ﬤ */
    private static int f97793 = 1;

    /* JADX INFO: renamed from: סּ */
    private static int f97794 = 0;

    /* JADX INFO: renamed from: ﭖ */
    private static boolean f97796 = true;

    /* JADX INFO: renamed from: ﮉ */
    private static int f97798 = 280;

    /* JADX INFO: renamed from: ﭴ */
    private String f97799;

    /* JADX INFO: renamed from: ﮌ */
    private String f97800;

    /* JADX INFO: renamed from: ﮐ */
    private String f97801;

    /* JADX INFO: renamed from: ﱟ */
    private String f97802;

    /* JADX INFO: renamed from: ﱡ */
    private String f97803;

    /* JADX INFO: renamed from: ﺙ */
    private String f97804;

    /* JADX INFO: renamed from: ﻏ */
    private String f97805;

    /* JADX INFO: renamed from: ﻐ */
    private String f97806;

    /* JADX INFO: renamed from: ﻛ */
    private String f97807;

    /* JADX INFO: renamed from: ｋ */
    private String f97808;

    /* JADX INFO: renamed from: ﾇ */
    private String f97809;

    /* JADX INFO: renamed from: ﾒ */
    private String f97810;

    /* JADX INFO: renamed from: ﭸ */
    private static char[] f97797 = {395, 381, 396, 345, 380, 353, 347, 377, 389, 392, 385, 383, 390, 364, 401, 398, 394, 351, 391, 397, 362, 393, 348, 346, 360, 379, 354};

    /* JADX INFO: renamed from: ףּ */
    private static long f97795 = 6757866249858676587L;

    /* JADX INFO: renamed from: ﭖ */
    private JSONObject m92348() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt(C13223ik.f98605, this.f97810);
            jSONObject.putOpt(C13223ik.f98606, this.f97806);
            jSONObject.putOpt(C13223ik.f98610, this.f97809);
            jSONObject.putOpt(C13223ik.f98612, this.f97807);
            jSONObject.putOpt(C13223ik.f98611, this.f97805);
            jSONObject.putOpt(C13223ik.f98608, this.f97804);
            jSONObject.putOpt(C13223ik.f98607, this.f97803);
            jSONObject.putOpt(C13223ik.f98604, this.f97802);
            jSONObject.putOpt(C13223ik.f98603, this.f97801);
            f97794 = (f97793 + 49) % 128;
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ﭖ */
    private void m92349(String str) {
        int i3 = f97793 + 55;
        int i4 = i3 % 128;
        f97794 = i4;
        int i5 = i3 % 2;
        this.f97799 = str;
        if (i5 != 0) {
            throw null;
        }
        int i6 = i4 + 73;
        f97793 = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﭴ */
    private Object m92350() {
        int i3 = f97793;
        int i4 = i3 + 15;
        f97794 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
        String str = this.f97799;
        f97794 = (i3 + 97) % 128;
        return str;
    }

    /* JADX INFO: renamed from: ﮉ */
    private void m92351(String str) {
        int i3 = f97793;
        this.f97800 = str;
        f97794 = (i3 + 3) % 128;
    }

    /* JADX INFO: renamed from: ﮌ */
    private Object m92352() {
        int i3 = f97793 + 121;
        f97794 = i3 % 128;
        if (i3 % 2 == 0) {
            return this.f97800;
        }
        int i4 = 50 / 0;
        return this.f97800;
    }

    /* JADX INFO: renamed from: ﮐ */
    private String m92353() {
        int i3 = f97794 + 47;
        f97793 = i3 % 128;
        if (i3 % 2 != 0) {
            return this.f97805;
        }
        int i4 = 4 / 0;
        return this.f97805;
    }

    /* JADX INFO: renamed from: ﮐ */
    private void m92354(String str) {
        int i3 = f97793 + 31;
        f97794 = i3 % 128;
        int i4 = i3 % 2;
        this.f97801 = str;
        if (i4 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﱟ */
    private String m92355() {
        int i3 = f97793 + 31;
        f97794 = i3 % 128;
        if (i3 % 2 == 0) {
            return this.f97801;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﱟ */
    private void m92356(String str) {
        int i3 = f97794 + 27;
        f97793 = i3 % 128;
        int i4 = i3 % 2;
        this.f97805 = str;
        if (i4 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﱡ */
    private String m92357() {
        int i3 = (f97794 + 77) % 128;
        f97793 = i3;
        String str = this.f97802;
        f97794 = (i3 + 13) % 128;
        return str;
    }

    /* JADX INFO: renamed from: ﱡ */
    private void m92358(String str) {
        int i3 = f97793 + 25;
        f97794 = i3 % 128;
        int i4 = i3 % 2;
        this.f97803 = str;
        if (i4 != 0) {
            int i5 = 31 / 0;
        }
    }

    /* JADX INFO: renamed from: ﺙ */
    private String m92359() {
        int i3 = (f97794 + 45) % 128;
        f97793 = i3;
        String str = this.f97804;
        f97794 = (i3 + 81) % 128;
        return str;
    }

    /* JADX INFO: renamed from: ﺙ */
    private void m92360(String str) {
        int i3 = (f97794 + 73) % 128;
        f97793 = i3;
        this.f97804 = str;
        int i4 = i3 + 23;
        f97794 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻏ */
    private String m92361() {
        int i3 = f97794;
        String str = this.f97803;
        int i4 = i3 + 5;
        f97793 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 57 / 0;
        }
        return str;
    }

    /* JADX INFO: renamed from: ﻏ */
    private void m92362(String str) {
        int i3 = (f97794 + 93) % 128;
        f97793 = i3;
        this.f97802 = str;
        f97794 = (i3 + 15) % 128;
    }

    /* JADX INFO: renamed from: ﻐ */
    private String m92363() {
        int i3 = f97794 + 83;
        f97793 = i3 % 128;
        if (i3 % 2 != 0) {
            return this.f97807;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m92364(String str, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13212i.f98522) {
            try {
                char[] cArrM92874 = C13212i.m92874(f97795, cArr, i3);
                C13212i.f98521 = 4;
                while (true) {
                    int i4 = C13212i.f98521;
                    if (i4 < cArrM92874.length) {
                        C13212i.f98520 = i4 - 4;
                        int i5 = C13212i.f98521;
                        cArrM92874[i5] = (char) (((long) (cArrM92874[i5] ^ cArrM92874[i5 % 4])) ^ (((long) C13212i.f98520) * f97795));
                        C13212i.f98521++;
                    } else {
                        str2 = new String(cArrM92874, 4, cArrM92874.length - 4);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﻐ */
    private void m92365(String str) {
        int i3 = (f97793 + 71) % 128;
        f97794 = i3;
        this.f97808 = str;
        int i4 = i3 + 55;
        f97793 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 60 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    private String m92366() {
        int i3 = f97793;
        int i4 = i3 + 89;
        f97794 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
        String str = this.f97809;
        f97794 = (i3 + 61) % 128;
        return str;
    }

    /* JADX INFO: renamed from: ﻛ */
    private void m92367(String str) {
        int i3 = f97794;
        this.f97809 = str;
        f97793 = (i3 + 79) % 128;
    }

    /* JADX INFO: renamed from: ｋ */
    private Object m92368() {
        int i3 = (f97793 + 61) % 128;
        f97794 = i3;
        String str = this.f97808;
        f97793 = (i3 + 101) % 128;
        return str;
    }

    /* JADX INFO: renamed from: ｋ */
    private void m92369(String str) {
        int i3 = f97793 + 87;
        int i4 = i3 % 128;
        f97794 = i4;
        int i5 = i3 % 2;
        this.f97807 = str;
        if (i5 != 0) {
            int i6 = 94 / 0;
        }
        f97793 = (i4 + 71) % 128;
    }

    /* JADX INFO: renamed from: ﾇ */
    private String m92370() {
        int i3 = f97793 + 117;
        int i4 = i3 % 128;
        f97794 = i4;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.f97810;
        f97793 = (i4 + 67) % 128;
        return str;
    }

    /* JADX INFO: renamed from: ﾇ */
    private void m92371(String str) {
        int i3 = f97793 + InterfaceC13347c3.d.b.f99518i;
        f97794 = i3 % 128;
        int i4 = i3 % 2;
        this.f97806 = str;
        if (i4 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    private String m92372() {
        int i3 = f97794;
        String str = this.f97806;
        int i4 = i3 + BuildConfig.API_LEVEL;
        f97793 = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m92373(String str, int[] iArr, int i3, String str2) throws UnsupportedEncodingException {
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
                char[] cArr2 = f97797;
                int i4 = f97798;
                if (f97792) {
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
                if (f97796) {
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
    private void m92374(String str) {
        int i3 = (f97794 + 47) % 128;
        f97793 = i3;
        this.f97810 = str;
        f97794 = (i3 + 5) % 128;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x002d  */
    /* JADX WARN: Code duplicated, block: B:88:0x02dc  */
    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13060cj
    /* JADX INFO: renamed from: ﻛ */
    public final Object mo91210(String str, List<Object> list, InterfaceC13058ch interfaceC13058ch) {
        byte b3 = 3;
        switch (str.hashCode()) {
            case -2118395364:
                if (!str.equals(m92373(null, null, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 127, "\u0085\u0086\u0091\u0082\u0081\u008b\u0083\u0091\u0082\u0090\u0085\u0084\u0083\u0082\u008c").intern())) {
                    b3 = -1;
                } else {
                    f97793 = (f97794 + 93) % 128;
                    b3 = 7;
                }
                break;
            case -2061646392:
                if (!str.equals(m92373(null, null, KeyEvent.normalizeMetaState(0) + 127, "\u0085\u0086\u0083\u0081\u0082\u0094\u0096\u0082\u0095\u0083\u0082\u0081").intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52482FF;
                }
                break;
            case -1670022962:
                if (!str.equals(m92373(null, null, (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 127, "\u0082\u009a\u008b\u0091\u0099\u0085\u008b\u0098\u0083\u0082\u0081").intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DC4;
                }
                break;
            case -1616003519:
                if (!str.equals(m92364("\uf056圮\uf031缓†梑醱ຓ\u2d9bɔ돡⬝䭧斊핓䥁椶", Gravity.getAbsoluteGravity(0, 0) + 1).intern())) {
                    b3 = -1;
                }
                break;
            case -1585083924:
                if (!str.equals(m92373(null, null, (ViewConfiguration.getLongPressTimeout() >> 16) + 127, "\u0082\u008a\u008f\u008e\u008d\u008c\u008b\u0088\u008a\u0089\u0088\u0087\u0083\u0082\u0081").intern())) {
                    b3 = -1;
                } else {
                    int i3 = f97794 + 71;
                    f97793 = i3 % 128;
                    if (i3 % 2 != 0) {
                        b3 = 4;
                    }
                }
                break;
            case -1581443134:
                if (!str.equals(m92373(null, null, 128 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), "\u0082\u009a\u008b\u0091\u0099\u0085\u008b\u0098\u0083\u0082\u008c").intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.NAK;
                }
                break;
            case -1448564938:
                if (!str.equals(m92373(null, null, 127 - View.resolveSizeAndState(0, 0, 0), "\u0085\u0086\u008d\u008c\u008b\u0088\u008a\u0089\u0088\u0087\u008a\u0081\u0097\u0083\u0082\u008c").intern())) {
                    b3 = -1;
                } else {
                    b3 = 19;
                }
                break;
            case -1295434132:
                if (!str.equals(m92373(null, null, (ViewConfiguration.getScrollDefaultDelay() >> 16) + 127, "\u008f\u009a\u008d\u0082\u0091\u0091\u0094\u0087\u0085\u008b\u0098\u0083\u0082\u0081").intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.SYN;
                }
                break;
            case -1207642840:
                if (!str.equals(m92364("ퟥ勪힖\udc08◤빩㊪\ud869ਭދჯﷶ泉恀癕龕亓䋌家", 1 - TextUtils.indexOf("", "", 0)).intern())) {
                    b3 = -1;
                } else {
                    f97793 = (f97794 + 123) % 128;
                    b3 = 6;
                }
                break;
            case -1027873480:
                if (!str.equals(m92364("豞떍谭௷슃缬\ue555ᤪ冀\ue0f5윀㲱㝏蜪", View.MeasureSpec.getMode(0) + 1).intern())) {
                    b3 = -1;
                } else {
                    f97794 = (f97793 + 69) % 128;
                    b3 = 10;
                }
                break;
            case -869156349:
                if (!str.equals(m92373(null, null, 126 - TextUtils.lastIndexOf("", '0', 0, 0), "\u008d\u0093\u0081\u009b\u0093\u0083").intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.CAN;
                }
                break;
            case -841872307:
                if (!str.equals(m92364("쩎㕚쨽̂䉔⁌\ueda0䙎ឃ怠쿰揀煿߾ꥂƜ匮", 1 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 2;
                }
                break;
            case -587837303:
                if (!str.equals(m92373(null, null, ExpandableListView.getPackedPositionGroup(0L) + 127, "\u0085\u0086\u0082\u0090\u008b\u0083\u0088\u0082\u0091\u0087\u008a\u0081\u0097\u0083\u0082\u0081").intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DLE;
                }
                break;
            case -75693804:
                if (!str.equals(m92364("苞집芹ᖰ뻟捃\ufb12Ճ弖鲏\ud956", (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 1).intern())) {
                    b3 = -1;
                } else {
                    int i4 = f97794 + 97;
                    f97793 = i4 % 128;
                    if (i4 % 2 != 0) {
                        b3 = 1;
                    } else {
                        b3 = 0;
                    }
                }
                break;
            case 476302072:
                if (!str.equals(m92364("⡎ꇱ⠩⟲훿밋쥐\uda08\uf58b\uf482\ueb33ﾓ鍤鍀趹鷼넩뇧", View.MeasureSpec.makeMeasureSpec(0, 0) + 1).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.ETB;
                }
                break;
            case 684328276:
                if (!str.equals(m92364("磓ɇ碴쀻畉흮⺙녽ꔚ圡ೌ铦쏸ヰ橜\uf693", KeyEvent.normalizeMetaState(0) + 1).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52480CR;
                }
                break;
            case 1014959530:
                if (!str.equals(m92373(null, null, 127 - TextUtils.indexOf("", "", 0, 0), "\u0085\u0086\u008d\u008c\u008b\u0088\u008a\u0089\u0088\u0087\u008a\u0081\u0097\u0083\u0082\u0081").intern())) {
                    b3 = -1;
                } else {
                    f97793 = (f97794 + 43) % 128;
                    b3 = Ascii.DC2;
                }
                break;
            case 1076166944:
                if (!str.equals(m92364("狕\udb3f犲\ue25f갱ｇ\u0cfd饅꼋蹍⺼볞짤\ue98a䠔\ude97\uebb5", (ViewConfiguration.getLongPressTimeout() >> 16) + 1).intern())) {
                    b3 = -1;
                } else {
                    b3 = 9;
                }
                break;
            case 1243605525:
                if (!str.equals(m92364("Ἑە\u1f7eพ燛꺸\ue0bc좽싆厲싟\ued27ꐤ㑷ꑄ轈虫ᛟ覍写", (ViewConfiguration.getScrollBarSize() >> 8) + 1).intern())) {
                    b3 = -1;
                } else {
                    b3 = 17;
                }
                break;
            case 1330288580:
                if (!str.equals(m92373(null, null, 127 - TextUtils.getTrimmedLength(""), "\u0085\u0086\u008a\u0094\u0093\u0091\u0092\u0083\u0082\u008c").intern())) {
                    b3 = -1;
                } else {
                    f97794 = (f97793 + 123) % 128;
                    b3 = Ascii.f52493VT;
                }
                break;
            case 1390601082:
                if (!str.equals(m92364("\udc1c阝\udc6fڨ\ue113垆\ue80aㆃǃ썺쩣ᐏ", (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52490SO;
                }
                break;
            case 1799130848:
                if (!str.equals(m92373(null, null, 127 - View.resolveSize(0, 0), "\u0082\u008a\u008f\u008e\u008d\u008c\u008b\u0088\u008a\u0089\u0088\u0087\u0083\u0082\u008c").intern())) {
                    b3 = -1;
                } else {
                    b3 = 5;
                }
                break;
            case 1850298156:
                if (!str.equals(m92373(null, null, Color.argb(0, 0, 0, 0) + 127, "\u0085\u0086\u0082\u0090\u008b\u0083\u0088\u0082\u0091\u0087\u0083\u0082\u0081").intern())) {
                    b3 = -1;
                } else {
                    b3 = 8;
                }
                break;
            case 1951713542:
                if (!str.equals(m92364("㠈納㡯岕ਃ㳤눷嫡\ue5d7⡪遞罭", TextUtils.getTrimmedLength("") + 1).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52489SI;
                }
                break;
            case 1984415776:
                if (!str.equals(m92373(null, null, ((byte) KeyEvent.getModifierMetaStateMask()) + 128, "\u0085\u0086\u0085\u0084\u0083\u0082\u0081").intern())) {
                    b3 = -1;
                } else {
                    b3 = 0;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
                m92374((String) C13078da.m92277(list, 0, String.class));
                return null;
            case 1:
                return m92370();
            case 2:
                m92367((String) C13078da.m92277(list, 0, String.class));
                return null;
            case 3:
                return m92366();
            case 4:
                m92365((String) C13078da.m92277(list, 0, String.class));
                return null;
            case 5:
                return m92368();
            case 6:
                m92371((String) C13078da.m92277(list, 0, String.class));
                return null;
            case 7:
                return m92372();
            case 8:
                m92369((String) C13078da.m92277(list, 0, String.class));
                return null;
            case 9:
                return m92363();
            case 10:
                m92356((String) C13078da.m92277(list, 0, String.class));
                return null;
            case 11:
                String strM92353 = m92353();
                f97793 = (f97794 + 37) % 128;
                return strM92353;
            case 12:
                m92360((String) C13078da.m92277(list, 0, String.class));
                return null;
            case 13:
                return m92359();
            case 14:
                m92358((String) C13078da.m92277(list, 0, String.class));
                return null;
            case 15:
                return m92361();
            case 16:
                m92362((String) C13078da.m92277(list, 0, String.class));
                return null;
            case 17:
                return m92357();
            case 18:
                m92354((String) C13078da.m92277(list, 0, String.class));
                return null;
            case 19:
                return m92355();
            case 20:
                m92351((String) C13078da.m92277(list, 0, String.class));
                return null;
            case 21:
                return m92352();
            case 22:
                m92349((String) C13078da.m92277(list, 0, String.class));
                return null;
            case 23:
                return m92350();
            case 24:
                return m92348();
            default:
                return null;
        }
    }
}
