package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.json.InterfaceC13347c3;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import okhttp3.internal.http2.Settings;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.aq */
/* JADX INFO: loaded from: classes6.dex */
public final class C13013aq extends AbstractC13011ao.AnonymousClass1 {

    /* JADX INFO: renamed from: ﮐ */
    private static int f96552 = 0;

    /* JADX INFO: renamed from: ﱡ */
    private static int f96553 = 1;

    /* JADX INFO: renamed from: ﻐ */
    private static char f96555 = 4;

    /* JADX INFO: renamed from: ｋ */
    private final int f96559 = (int) TimeUnit.SECONDS.toMillis(120);

    /* JADX INFO: renamed from: ﾒ */
    private static char[] f96558 = {'p', 'r', 'o', 't', 'n', 's', 'e', 'l', 'c', 'm', 'v', 'u', 'q', 'w', 'x', 'y'};

    /* JADX INFO: renamed from: ﾇ */
    private static long f96557 = 0;

    /* JADX INFO: renamed from: ﻛ */
    private static int f96556 = 0;

    /* JADX INFO: renamed from: ﻏ */
    private static char f96554 = 56312;

    public C13013aq(C13012ap c13012ap) {
        m91035(View.resolveSize(0, 0) + 7, (byte) (29 - ((byte) KeyEvent.getModifierMetaStateMask())), "\u0001\u0002\u0003\u0000\u0000\u0006\u0091").intern();
        m91035(9 - (ViewConfiguration.getFadingEdgeLength() >> 16), (byte) (TextUtils.getTrimmedLength("") + 39), "\u0007\u0004\u0004\n\u0000\u0002\u0000\u0006\u009a").intern();
        m90992(c13012ap);
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m91034(String str, String str2, String str3, char c3, int i3) {
        String str4;
        Object charArray = str3;
        if (str3 != null) {
            charArray = str3.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        Object charArray2 = str2;
        if (str2 != null) {
            charArray2 = str2.toCharArray();
        }
        char[] cArr2 = (char[]) charArray2;
        Object charArray3 = str;
        if (str != null) {
            charArray3 = str.toCharArray();
        }
        char[] cArr3 = (char[]) charArray3;
        synchronized (C13239j.f98781) {
            try {
                char[] cArr4 = (char[]) cArr.clone();
                char[] cArr5 = (char[]) cArr3.clone();
                cArr4[0] = (char) (c3 ^ cArr4[0]);
                cArr5[2] = (char) (cArr5[2] + ((char) i3));
                int length = cArr2.length;
                char[] cArr6 = new char[length];
                C13239j.f98779 = 0;
                while (true) {
                    int i4 = C13239j.f98779;
                    if (i4 < length) {
                        int i5 = (i4 + 2) % 4;
                        int i6 = (i4 + 3) % 4;
                        int i7 = cArr4[i4 % 4] * 32718;
                        char c4 = cArr5[i5];
                        char c5 = (char) ((i7 + c4) % Settings.DEFAULT_INITIAL_WINDOW_SIZE);
                        C13239j.f98780 = c5;
                        cArr5[i6] = (char) (((cArr4[i6] * 32718) + c4) / Settings.DEFAULT_INITIAL_WINDOW_SIZE);
                        cArr4[i6] = c5;
                        int i8 = C13239j.f98779;
                        cArr6[i8] = (char) (((((long) (c5 ^ cArr2[i8])) ^ f96557) ^ ((long) f96556)) ^ ((long) f96554));
                        C13239j.f98779 = i8 + 1;
                    } else {
                        str4 = new String(cArr6);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str4;
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m91035(int i3, byte b3, String str) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13185h.f98353) {
            try {
                char[] cArr2 = f96558;
                char c3 = f96555;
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

    /* JADX INFO: renamed from: ﮐ */
    public final String m91036() {
        JSONObject jSONObjectOptJSONObject;
        int i3 = f96553 + 95;
        f96552 = i3 % 128;
        if (i3 % 2 == 0 ? (jSONObjectOptJSONObject = m90990().optJSONObject(m91034("\u0000\u0000\u0000\u0000", "ḓफ崅", "㆖苀Ⅽ㗋", (char) ((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 52001), 1837285425 - (ViewConfiguration.getKeyRepeatDelay() >> 16)).intern())) == null : (jSONObjectOptJSONObject = m90990().optJSONObject(m91034("\u0000\u0000\u0000\u0000", "ḓफ崅", "㆖苀Ⅽ㗋", (char) (52001 >>> (TypedValue.complexToFraction(1, 1.0f, 1.0f) > 1.0f ? 1 : (TypedValue.complexToFraction(1, 1.0f, 1.0f) == 1.0f ? 0 : -1))), (ViewConfiguration.getKeyRepeatDelay() - 118) * 1837285425).intern())) == null) {
            return m91035(7 - View.MeasureSpec.getMode(0), (byte) (30 - (KeyEvent.getMaxKeyCode() >> 16)), "\u0001\u0002\u0003\u0000\u0000\u0006\u0091").intern();
        }
        f96552 = (f96553 + 91) % 128;
        return jSONObjectOptJSONObject.optString(m91035((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (byte) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 102), "×").intern(), m91035(TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 8, (byte) ((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 30), "\u0001\u0002\u0003\u0000\u0000\u0006\u0091").intern());
    }

    /* JADX INFO: renamed from: ﱟ */
    public final long m91037() {
        JSONObject jSONObjectM90990;
        String strIntern;
        long j3;
        int i3 = f96553 + 79;
        f96552 = i3 % 128;
        if (i3 % 2 != 0) {
            jSONObjectM90990 = m90990();
            strIntern = m91034("\u0000\u0000\u0000\u0000", "쿃\udc55㴛", "흳Л\ue0b2ꙥ", (char) (KeyEvent.keyCodeFromString("") * 26740), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) * (-1308353578)).intern();
            j3 = 1;
        } else {
            jSONObjectM90990 = m90990();
            strIntern = m91034("\u0000\u0000\u0000\u0000", "쿃\udc55㴛", "흳Л\ue0b2ꙥ", (char) (KeyEvent.keyCodeFromString("") + 26080), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1308353578).intern();
            j3 = 0;
        }
        return jSONObjectM90990.optLong(strIntern, j3);
    }

    /* JADX INFO: renamed from: ﱡ */
    public final long m91038() {
        JSONObject jSONObjectM90990;
        int i3;
        int iResolveOpacity;
        int i4 = f96553 + 25;
        f96552 = i4 % 128;
        if (i4 % 2 != 0) {
            jSONObjectM90990 = m90990();
            i3 = 0 % (AudioTrack.getMaxVolume() > 1.0f ? 1 : (AudioTrack.getMaxVolume() == 1.0f ? 0 : -1));
            iResolveOpacity = 73 - Drawable.resolveOpacity(0, 1);
        } else {
            jSONObjectM90990 = m90990();
            i3 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 1;
            iResolveOpacity = Drawable.resolveOpacity(0, 0) + 61;
        }
        long jOptLong = jSONObjectM90990.optLong(m91035(i3, (byte) iResolveOpacity, "\u000f\u0007").intern(), 0L);
        int i5 = f96553 + 121;
        f96552 = i5 % 128;
        if (i5 % 2 == 0) {
            return jOptLong;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﺙ */
    public final String m91039() {
        JSONObject jSONObjectOptJSONObject = m90990().optJSONObject(m91034("\u0000\u0000\u0000\u0000", "ḓफ崅", "㆖苀Ⅽ㗋", (char) (KeyEvent.keyCodeFromString("") + 52001), 1837285425 - TextUtils.indexOf("", "", 0, 0)).intern());
        if (jSONObjectOptJSONObject == null) {
            return m91035((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 9, (byte) (38 - TextUtils.lastIndexOf("", '0')), "\u0007\u0004\u0004\n\u0000\u0002\u0000\u0006\u009a").intern();
        }
        f96552 = (f96553 + 55) % 128;
        String strOptString = jSONObjectOptJSONObject.optString(m91035('1' - AndroidCharacter.getMirror('0'), (byte) (View.getDefaultSize(0, 0) + 58), "\u009f").intern(), m91035(9 - (ViewConfiguration.getPressedStateDuration() >> 16), (byte) (39 - (Process.myPid() >> 22)), "\u0007\u0004\u0004\n\u0000\u0002\u0000\u0006\u009a").intern());
        f96552 = (f96553 + 37) % 128;
        return strOptString;
    }

    /* JADX INFO: renamed from: ﻏ */
    public final long m91040() {
        f96553 = (f96552 + 121) % 128;
        long jOptLong = m90990().optLong(m91034("\u0000\u0000\u0000\u0000", "滱㩖", "舆\uef8a\uf57c暟", (char) (Color.alpha(0) + 40949), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1).intern(), 0L);
        f96552 = (f96553 + 95) % 128;
        return jOptLong;
    }

    /* JADX INFO: renamed from: ﻐ */
    public final int m91041() {
        f96553 = (f96552 + 75) % 128;
        int iOptInt = m90990().optInt(m91035(3 - View.MeasureSpec.getSize(0), (byte) (23 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), "\u0007\u0006\u008c").intern(), this.f96559);
        int i3 = f96552 + 41;
        f96553 = i3 % 128;
        if (i3 % 2 != 0) {
            return iOptInt;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    public final int m91042() {
        f96553 = (f96552 + 107) % 128;
        int iOptInt = m90990().optInt(m91035(((Process.getThreadPriority(0) + 20) >> 6) + 3, (byte) (TextUtils.lastIndexOf("", '0', 0, 0) + 76), "\n\u000b¾").intern(), 9850);
        f96552 = (f96553 + 29) % 128;
        return iOptInt;
    }

    /* JADX INFO: renamed from: ｋ */
    public final int m91043() {
        f96552 = (f96553 + 47) % 128;
        int iOptInt = m90990().optInt(m91035(2 - TextUtils.lastIndexOf("", '0', 0, 0), (byte) (21 - View.MeasureSpec.makeMeasureSpec(0, 0)), "\n\u0005\u0085").intern(), 40);
        f96552 = (f96553 + InterfaceC13347c3.d.b.f99518i) % 128;
        return iOptInt;
    }

    /* JADX INFO: renamed from: ﾇ */
    public final List<String> m91044() {
        List<String> listM91032 = m90989().m91032();
        listM91032.addAll(C13263jx.m93206(m90990(), m91034("\u0000\u0000\u0000\u0000", "ㅭ뜆䎱", "ꆣ끡ꡄ\u0ee2", (char) ((ViewConfiguration.getTouchSlop() >> 8) + 58024), Drawable.resolveOpacity(0, 0) + 1152410017).intern(), new ArrayList()));
        int i3 = f96553 + 25;
        f96552 = i3 % 128;
        if (i3 % 2 == 0) {
            return listM91032;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    public final List<String> m91045() {
        List<String> listM91023 = m90989().m91023();
        listM91023.addAll(C13263jx.m93206(m90990(), m91034("\u0000\u0000\u0000\u0000", "묩㇚깂", "ሪ얖㹇㸓", (char) ((ViewConfiguration.getTouchSlop() >> 8) + 4926), (ViewConfiguration.getPressedStateDuration() >> 16) + 1204131346).intern(), new ArrayList()));
        f96553 = (f96552 + 125) % 128;
        return listM91023;
    }
}
