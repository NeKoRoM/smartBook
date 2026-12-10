package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.applovin.exoplayer2.common.base.Ascii;
import okio.Utf8;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.aj */
/* JADX INFO: loaded from: classes8.dex */
public final class C13006aj {

    /* JADX INFO: renamed from: ﮐ */
    private static short[] f96428 = null;

    /* JADX INFO: renamed from: ﱟ */
    private static int f96429 = 0;

    /* JADX INFO: renamed from: ﱡ */
    private static byte[] f96430 = null;

    /* JADX INFO: renamed from: ﺙ */
    private static int f96431 = 0;

    /* JADX INFO: renamed from: ﻏ */
    private static int f96432 = 1;

    /* JADX INFO: renamed from: ﻛ */
    private static int f96433;

    /* JADX INFO: renamed from: ﾇ */
    private static int f96434;

    /* JADX INFO: renamed from: ﾒ */
    private String f96437 = m90914(((byte) KeyEvent.getModifierMetaStateMask()) - 1381423746, KeyEvent.keyCodeFromString("") - 1666592732, (-61) - (ViewConfiguration.getDoubleTapTimeout() >> 16), (short) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), (byte) (ViewConfiguration.getScrollBarFadeDuration() >> 16)).intern();

    /* JADX INFO: renamed from: ｋ */
    private String f96436 = m90914((-1381423747) - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (-1666592698) - (ViewConfiguration.getScrollBarSize() >> 8), (-61) - (ViewConfiguration.getKeyRepeatDelay() >> 16), (short) (ViewConfiguration.getMinimumFlingVelocity() >> 16), (byte) (ViewConfiguration.getJumpTapTimeout() >> 16)).intern();

    /* JADX INFO: renamed from: ﻐ */
    private String f96435 = m90914((Process.myTid() >> 22) - 1381423747, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1666592665, (-61) - (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)), (short) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (byte) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern();

    static {
        m90915();
        m90914(TextUtils.getTrimmedLength("") - 1381423802, (-1666592617) - ImageFormat.getBitsPerPixel(0), Color.green(0) - 81, (short) (ViewConfiguration.getScrollBarFadeDuration() >> 16), (byte) (ViewConfiguration.getKeyRepeatDelay() >> 16)).intern();
        int i3 = f96432 + 117;
        f96429 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    public C13006aj() {
        m90914(View.MeasureSpec.makeMeasureSpec(0, 0) - 1381423735, (-1666592631) - ExpandableListView.getPackedPositionChild(0L), (-82) - TextUtils.indexOf((CharSequence) "", '0'), (short) (TextUtils.lastIndexOf("", '0') + 1), (byte) Color.alpha(0)).intern();
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m90912(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        if (str != null) {
            f96432 = (f96429 + 7) % 128;
        } else {
            str = "";
        }
        sb.append(str);
        sb.append(m90914((-1381423804) - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (-1666592616) - View.MeasureSpec.getMode(0), (ViewConfiguration.getDoubleTapTimeout() >> 16) - 95, (short) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1), (byte) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))).intern());
        if (str2 != null) {
            f96432 = (f96429 + 17) % 128;
        } else {
            f96429 = (f96432 + 29) % 128;
            str2 = "";
        }
        sb.append(str2);
        return sb.toString();
    }

    /* JADX INFO: renamed from: ﾇ */
    public static String m90913() {
        int i3 = f96429 + 27;
        f96432 = i3 % 128;
        int i4 = i3 % 2;
        long jUptimeMillis = SystemClock.uptimeMillis();
        return (i4 == 0 ? m90914((jUptimeMillis > 1L ? 1 : (jUptimeMillis == 1L ? 0 : -1)) - 1381423736, (-1666592630) / KeyEvent.getDeadChar(1, 1), 64 / (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (short) Gravity.getAbsoluteGravity(1, 0), (byte) Drawable.resolveOpacity(0, 1)) : m90914((jUptimeMillis > 0L ? 1 : (jUptimeMillis == 0L ? 0 : -1)) - 1381423736, (-1666592630) - KeyEvent.getDeadChar(0, 0), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 82, (short) Gravity.getAbsoluteGravity(0, 0), (byte) Drawable.resolveOpacity(0, 0))).intern();
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m90914(int i3, int i4, int i5, short s2, byte b3) {
        String string;
        synchronized (C13271m.f99031) {
            try {
                StringBuilder sb = new StringBuilder();
                int i6 = f96433;
                int i7 = i5 + i6;
                int i8 = i7 == -1 ? 1 : 0;
                if (i8 != 0) {
                    byte[] bArr = f96430;
                    i7 = bArr != null ? (byte) (bArr[f96434 + i4] + i6) : (short) (f96428[f96434 + i4] + i6);
                }
                if (i7 > 0) {
                    C13271m.f99036 = ((i4 + i7) - 2) + f96434 + i8;
                    C13271m.f99032 = b3;
                    char c3 = (char) (i3 + f96431);
                    C13271m.f99033 = c3;
                    sb.append(c3);
                    C13271m.f99035 = C13271m.f99033;
                    C13271m.f99034 = 1;
                    while (C13271m.f99034 < i7) {
                        byte[] bArr2 = f96430;
                        if (bArr2 != null) {
                            int i9 = C13271m.f99036;
                            C13271m.f99036 = i9 - 1;
                            C13271m.f99033 = (char) (C13271m.f99035 + (((byte) (bArr2[i9] + s2)) ^ C13271m.f99032));
                        } else {
                            short[] sArr = f96428;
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

    /* JADX INFO: renamed from: ﾒ */
    static void m90915() {
        f96434 = 1666592732;
        f96433 = 96;
        f96431 = 1381423851;
        f96430 = new byte[]{-2, Ascii.f52482FF, 53, -54, 49, -70, 5, Ascii.f52493VT, -5, -7, 71, -64, -1, 6, -11, 19, -8, 5, -1, -8, Utf8.REPLACEMENT_BYTE, -67, Ascii.f52480CR, 3, 52, -60, 58, 0, -11, -57, 3, -4, 0, Ascii.f52482FF, -2, Ascii.f52482FF, 53, -54, 49, -70, 5, Ascii.f52493VT, -5, -7, 71, -64, -1, 6, -11, 19, -8, 5, -1, -8, Utf8.REPLACEMENT_BYTE, -67, Ascii.f52480CR, 3, 52, -66, 64, 0, -11, -57, 3, -4, 0, Ascii.f52482FF, -2, Ascii.f52482FF, 53, -54, 49, -70, 5, Ascii.f52493VT, -5, -7, 71, -64, -1, 6, -11, 19, -8, 5, -1, -8, Utf8.REPLACEMENT_BYTE, -67, Ascii.f52480CR, 3, 52, -52, 50, 0, -11, -57, 3, -4, 0, Ascii.f52482FF, -2, 54, -72, Ascii.f52493VT, 61, -61, 8, 2, -1, -3, 2, 2, -17, -2, Ascii.f52493VT, -35, Ascii.f52480CR, -27, 3, Ascii.DC2, -58, 8, 44, -33, 3, Ascii.f52483FS, -31, 51, 0, 0, 0, 0, 0, 0};
    }

    /* JADX INFO: renamed from: ﻐ */
    public final String m90916() {
        int i3 = f96429 + 51;
        f96432 = i3 % 128;
        if (i3 % 2 != 0) {
            return this.f96437;
        }
        int i4 = 39 / 0;
        return this.f96437;
    }

    /* JADX INFO: renamed from: ﻛ */
    public final String m90917() {
        int i3 = f96432 + 79;
        int i4 = i3 % 128;
        f96429 = i4;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.f96435;
        f96432 = (i4 + 65) % 128;
        return str;
    }

    /* JADX INFO: renamed from: ﻛ */
    public final String m90918(String str) {
        int i3 = f96429 + 59;
        f96432 = i3 % 128;
        if (i3 % 2 != 0) {
            return m90912(this.f96437, str);
        }
        int i4 = 45 / 0;
        return m90912(this.f96437, str);
    }

    /* JADX INFO: renamed from: ｋ */
    public final String m90919(String str) {
        int i3 = f96429 + 79;
        f96432 = i3 % 128;
        if (i3 % 2 != 0) {
            return m90912(this.f96436, str);
        }
        m90912(this.f96436, str);
        throw null;
    }
}
