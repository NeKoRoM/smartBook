package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ag */
/* JADX INFO: loaded from: classes6.dex */
final class C13003ag {

    /* JADX INFO: renamed from: ﮌ */
    private static int f96405 = 1;

    /* JADX INFO: renamed from: ﻏ */
    private static int f96409;

    /* JADX INFO: renamed from: ﱡ */
    private int f96410;

    /* JADX INFO: renamed from: ﻐ */
    private long f96411;

    /* JADX INFO: renamed from: ﻛ */
    private long f96412;

    /* JADX INFO: renamed from: ｋ */
    private long f96413;

    /* JADX INFO: renamed from: ﾇ */
    private long f96414;

    /* JADX INFO: renamed from: ﾒ */
    private Boolean f96415 = null;

    /* JADX INFO: renamed from: ﺙ */
    private static char[] f96408 = {286, 287, 290, 280, 275, 286, 297, 259, 288, 285, 273, 292, 291, 277, 285, 281, 260, 290, 277, 298, 281, 140, 283, 280, 269, 266, 274, 277, 275, 272, 278, 278, 272, 271, 232, 231, 274, 274, 270, 278, 257, 256, 279, 277, 277, 238, 'l', 218, 226, ':', 't', 's', '4', 'e', 'l', 'r', 'a', 'd', 's', 'j', 'f', 'v'};

    /* JADX INFO: renamed from: ﮐ */
    private static char[] f96406 = {3547, 3624, 36237, 36478, 35443, 'd', 902, 1943, 44454, 44627, 43609, 22661, 23408, 24422, 16210, 15527, 14518, 't'};

    /* JADX INFO: renamed from: ﱟ */
    private static long f96407 = -8285213197408533518L;

    C13003ag(int i3) {
        this.f96410 = i3;
        AbstractC13011ao.m90959().mo90980(new InterfaceC13014ar() { // from class: com.ironsource.adqualitysdk.sdk.i.ag.5

            /* JADX INFO: renamed from: ﮐ */
            private static int f96416 = 1;

            /* JADX INFO: renamed from: ﱡ */
            private static short[] f96417 = null;

            /* JADX INFO: renamed from: ﻏ */
            private static int f96418 = 0;

            /* JADX INFO: renamed from: ﻐ */
            private static int f96419 = 2132239404;

            /* JADX INFO: renamed from: ﻛ */
            private static byte[] f96420 = {102, -120, 98, 120, 116, 118, 103, 110, 126, 126, 75, -112, 112, 101, -122, 114, 99, 121, 109, 94, Ascii.DEL, 124, -35, -127, 122, -24, -124, -11, 84, Ascii.SUB, 125, -37, -124, 125, -18, 79, 41, -23, -123, -11, -128, 123, -22, 67, 46, -123, 57, Ascii.SUB, Ascii.DEL, -19, -128, -99, 0, 0};

            /* JADX INFO: renamed from: ｋ */
            private static int f96421 = -258877810;

            /* JADX INFO: renamed from: ﾒ */
            private static int f96422 = 89;

            /* JADX INFO: renamed from: ﻛ */
            private static String m90898(int i4, int i5, int i6, short s2, byte b3) {
                String string;
                synchronized (C13271m.f99031) {
                    try {
                        StringBuilder sb = new StringBuilder();
                        int i7 = f96422;
                        int i8 = i6 + i7;
                        int i9 = i8 == -1 ? 1 : 0;
                        if (i9 != 0) {
                            byte[] bArr = f96420;
                            i8 = bArr != null ? (byte) (bArr[f96419 + i5] + i7) : (short) (f96417[f96419 + i5] + i7);
                        }
                        if (i8 > 0) {
                            C13271m.f99036 = ((i5 + i8) - 2) + f96419 + i9;
                            C13271m.f99032 = b3;
                            char c3 = (char) (i4 + f96421);
                            C13271m.f99033 = c3;
                            sb.append(c3);
                            C13271m.f99035 = C13271m.f99033;
                            C13271m.f99034 = 1;
                            while (C13271m.f99034 < i8) {
                                byte[] bArr2 = f96420;
                                if (bArr2 != null) {
                                    int i10 = C13271m.f99036;
                                    C13271m.f99036 = i10 - 1;
                                    C13271m.f99033 = (char) (C13271m.f99035 + (((byte) (bArr2[i10] + s2)) ^ C13271m.f99032));
                                } else {
                                    short[] sArr = f96417;
                                    int i11 = C13271m.f99036;
                                    C13271m.f99036 = i11 - 1;
                                    C13271m.f99033 = (char) (C13271m.f99035 + (((short) (sArr[i11] + s2)) ^ C13271m.f99032));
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

            /* JADX WARN: Code duplicated, block: B:10:0x00ac A[PHI: r0 r3
              0x00ac: PHI (r0v9 com.ironsource.adqualitysdk.sdk.i.aq) = (r0v4 com.ironsource.adqualitysdk.sdk.i.aq), (r0v11 com.ironsource.adqualitysdk.sdk.i.aq) binds: [B:8:0x002d, B:5:0x001c] A[DONT_GENERATE, DONT_INLINE]
              0x00ac: PHI (r3v5 long) = (r3v0 long), (r3v6 long) binds: [B:8:0x002d, B:5:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:9:0x002f A[PHI: r0
              0x002f: PHI (r0v5 com.ironsource.adqualitysdk.sdk.i.aq) = (r0v4 com.ironsource.adqualitysdk.sdk.i.aq), (r0v11 com.ironsource.adqualitysdk.sdk.i.aq) binds: [B:8:0x002d, B:5:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13014ar
            /* JADX INFO: renamed from: ﻛ */
            public final void mo90864() {
                C13013aq c13013aqMo90971;
                long jM91037;
                int i4 = f96416 + 13;
                f96418 = i4 % 128;
                if (i4 % 2 != 0) {
                    c13013aqMo90971 = AbstractC13011ao.m90959().mo90971();
                    jM91037 = c13013aqMo90971.m91037();
                    if (jM91037 == 0) {
                        C13003ag.m90892(C13003ag.this, Boolean.FALSE);
                        jM91037 = c13013aqMo90971.m91040();
                        C13262jw.m93190(m90898((ViewConfiguration.getScrollBarSize() >> 8) + 258877894, (-2132239405) - ExpandableListView.getPackedPositionChild(0L), (-68) - (Process.myTid() >> 22), (short) ((-115) - View.resolveSize(0, 0)), (byte) ((-3) - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)))).intern(), m90898(258877879 - ((Process.getThreadPriority(0) + 20) >> 6), 2145950696 - Color.rgb(0, 0, 0), Color.blue(0) - 56, (short) (TextUtils.getOffsetAfter("", 0) - 54), (byte) (ImageFormat.getBitsPerPixel(0) + 75)).intern(), (Throwable) null, false);
                        f96418 = (f96416 + 97) % 128;
                    } else {
                        C13003ag.m90892(C13003ag.this, Boolean.TRUE);
                    }
                } else {
                    c13013aqMo90971 = AbstractC13011ao.m90959().mo90971();
                    jM91037 = c13013aqMo90971.m91037();
                    if (jM91037 == 0) {
                        C13003ag.m90892(C13003ag.this, Boolean.FALSE);
                        jM91037 = c13013aqMo90971.m91040();
                        C13262jw.m93190(m90898((ViewConfiguration.getScrollBarSize() >> 8) + 258877894, (-2132239405) - ExpandableListView.getPackedPositionChild(0L), (-68) - (Process.myTid() >> 22), (short) ((-115) - View.resolveSize(0, 0)), (byte) ((-3) - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)))).intern(), m90898(258877879 - ((Process.getThreadPriority(0) + 20) >> 6), 2145950696 - Color.rgb(0, 0, 0), Color.blue(0) - 56, (short) (TextUtils.getOffsetAfter("", 0) - 54), (byte) (ImageFormat.getBitsPerPixel(0) + 75)).intern(), (Throwable) null, false);
                        f96418 = (f96416 + 97) % 128;
                    } else {
                        C13003ag.m90892(C13003ag.this, Boolean.TRUE);
                    }
                }
                C13003ag.m90890(C13003ag.this, c13013aqMo90971.m91038());
                C13003ag.m90886(C13003ag.this, c13013aqMo90971.m91040());
                C13003ag c13003ag = C13003ag.this;
                C13003ag.m90883(c13003ag, jM91037 - C13003ag.m90889(c13003ag));
                C13003ag c13003ag2 = C13003ag.this;
                C13003ag.m90895(c13003ag2, jM91037 - C13003ag.m90891(c13003ag2));
            }
        });
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ long m90883(C13003ag c13003ag, long j3) {
        int i3 = f96405 + 75;
        f96409 = i3 % 128;
        int i4 = i3 % 2;
        c13003ag.f96414 = j3;
        if (i4 == 0) {
            return j3;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    private void m90884(JSONObject jSONObject) {
        long jOptLong;
        boolean z2;
        try {
            if (jSONObject.optInt(m90887("\u0000\u0001\u0000", true, new int[]{46, 3, 116, 0}).intern(), 1) == this.f96410 || m90894(jSONObject)) {
                long jOptLong2 = jSONObject.optLong(m90893((char) (3503 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), 2 - (Process.myPid() >> 22), TextUtils.getOffsetAfter("", 0)).intern()) + this.f96414;
                jSONObject.put(m90893((char) (36344 - View.MeasureSpec.getMode(0)), MotionEvent.axisFromString("") + 4, 2 - Color.argb(0, 0, 0, 0)).intern(), this.f96414);
                jOptLong = jOptLong2;
                z2 = true;
            } else {
                jOptLong = jSONObject.optLong(m90893((char) (ViewConfiguration.getTouchSlop() >> 8), (ViewConfiguration.getJumpTapTimeout() >> 16) + 3, (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 4).intern()) + this.f96413;
                jSONObject.put(m90893((char) (Color.argb(0, 0, 0, 0) + 44498), AndroidCharacter.getMirror('0') - '-', 8 - View.MeasureSpec.makeMeasureSpec(0, 0)).intern(), this.f96413);
                z2 = false;
            }
            jSONObject.put(C13223ik.f98631, jOptLong);
            if (!this.f96415.booleanValue()) {
                f96405 = (f96409 + 67) % 128;
                jSONObject.put(m90893((char) (TextUtils.getCapsMode("", 0, 0) + 22769), (ViewConfiguration.getJumpTapTimeout() >> 16) + 3, View.getDefaultSize(0, 0) + 11).intern(), false);
                f96405 = (f96409 + 107) % 128;
            }
            m90888(jSONObject, z2);
            m90885(jSONObject, z2);
        } catch (JSONException unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0040 A[Catch: JSONException -> 0x00bd, TryCatch #0 {JSONException -> 0x00bd, blocks: (B:4:0x0016, B:11:0x0040, B:13:0x005a, B:19:0x0097, B:15:0x006a, B:17:0x008e, B:7:0x0029), top: B:23:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:13:0x005a A[Catch: JSONException -> 0x00bd, TRY_LEAVE, TryCatch #0 {JSONException -> 0x00bd, blocks: (B:4:0x0016, B:11:0x0040, B:13:0x005a, B:19:0x0097, B:15:0x006a, B:17:0x008e, B:7:0x0029), top: B:23:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x006a A[Catch: JSONException -> 0x00bd, TRY_ENTER, TryCatch #0 {JSONException -> 0x00bd, blocks: (B:4:0x0016, B:11:0x0040, B:13:0x005a, B:19:0x0097, B:15:0x006a, B:17:0x008e, B:7:0x0029), top: B:23:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x008e A[Catch: JSONException -> 0x00bd, TryCatch #0 {JSONException -> 0x00bd, blocks: (B:4:0x0016, B:11:0x0040, B:13:0x005a, B:19:0x0097, B:15:0x006a, B:17:0x008e, B:7:0x0029), top: B:23:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0097 A[Catch: JSONException -> 0x00bd, TRY_LEAVE, TryCatch #0 {JSONException -> 0x00bd, blocks: (B:4:0x0016, B:11:0x0040, B:13:0x005a, B:19:0x0097, B:15:0x006a, B:17:0x008e, B:7:0x0029), top: B:23:0x0014 }] */
    /* JADX INFO: renamed from: ﻐ */
    private void m90885(JSONObject jSONObject, boolean z2) {
        JSONObject jSONObjectOptJSONObject;
        Long lValueOf;
        long jOptLong;
        int i3 = f96405 + 5;
        f96409 = i3 % 128;
        try {
            if (i3 % 2 != 0) {
                jSONObjectOptJSONObject = jSONObject.optJSONObject(m90887("\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001", true, new int[]{52, 9, 0, 0}).intern());
                if (jSONObjectOptJSONObject != null) {
                    lValueOf = null;
                    if (z2) {
                        long jOptLong2 = jSONObjectOptJSONObject.optLong(m90887("\u0000", false, new int[]{61, 1, 119, 1}).intern());
                        lValueOf = jOptLong2 > 0 ? Long.valueOf(jOptLong2 + this.f96414) : null;
                        f96405 = (f96409 + 63) % 128;
                    } else {
                        jOptLong = jSONObjectOptJSONObject.optLong(m90893((char) (ViewConfiguration.getKeyRepeatDelay() >> 16), 1 - Color.red(0), (ViewConfiguration.getWindowTouchSlop() >> 8) + 17).intern());
                        if (jOptLong > 0) {
                            lValueOf = Long.valueOf(jOptLong + this.f96413);
                        }
                    }
                    if (lValueOf != null) {
                        jSONObjectOptJSONObject.put(m90893((char) TextUtils.indexOf("", "", 0, 0), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), 17 - (Process.myTid() >> 22)).intern(), lValueOf);
                    }
                }
            } else {
                jSONObjectOptJSONObject = jSONObject.optJSONObject(m90887("\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001", true, new int[]{52, 9, 0, 0}).intern());
                if (jSONObjectOptJSONObject != null) {
                    lValueOf = null;
                    if (z2) {
                        long jOptLong3 = jSONObjectOptJSONObject.optLong(m90887("\u0000", false, new int[]{61, 1, 119, 1}).intern());
                        if (jOptLong3 > 0) {
                        }
                        f96405 = (f96409 + 63) % 128;
                    } else {
                        jOptLong = jSONObjectOptJSONObject.optLong(m90893((char) (ViewConfiguration.getKeyRepeatDelay() >> 16), 1 - Color.red(0), (ViewConfiguration.getWindowTouchSlop() >> 8) + 17).intern());
                        if (jOptLong > 0) {
                            lValueOf = Long.valueOf(jOptLong + this.f96413);
                        }
                    }
                    if (lValueOf != null) {
                        jSONObjectOptJSONObject.put(m90893((char) TextUtils.indexOf("", "", 0, 0), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), 17 - (Process.myTid() >> 22)).intern(), lValueOf);
                    }
                }
            }
            f96409 = (f96405 + 95) % 128;
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ long m90886(C13003ag c13003ag, long j3) {
        int i3 = (f96405 + 81) % 128;
        f96409 = i3;
        c13003ag.f96412 = j3;
        int i4 = i3 + 41;
        f96405 = i4 % 128;
        if (i4 % 2 != 0) {
            return j3;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m90887(String str, boolean z2, int[] iArr) throws UnsupportedEncodingException {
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
                System.arraycopy(f96408, i3, cArr, 0, i4);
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

    /* JADX INFO: renamed from: ﻛ */
    private void m90888(JSONObject jSONObject, boolean z2) {
        long jOptLong;
        if (jSONObject.has(m90893((char) (16161 - (ViewConfiguration.getKeyRepeatDelay() >> 16)), 4 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (ViewConfiguration.getTapTimeout() >> 16) + 14).intern())) {
            f96409 = (f96405 + 105) % 128;
            if (z2) {
                jOptLong = jSONObject.optLong(m90887("\u0001\u0000\u0001", true, new int[]{49, 3, 0, 2}).intern()) + this.f96414;
                f96409 = (f96405 + 13) % 128;
            } else {
                jOptLong = jSONObject.optLong(m90893((char) (16161 - (ViewConfiguration.getKeyRepeatDelay() >> 16)), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 3, 14 - (ViewConfiguration.getWindowTouchSlop() >> 8)).intern()) + this.f96413;
            }
            try {
                jSONObject.put(m90893((char) (16161 - ((Process.getThreadPriority(0) + 20) >> 6)), Color.green(0) + 3, 13 - TextUtils.indexOf((CharSequence) "", '0', 0, 0)).intern(), jOptLong);
            } catch (JSONException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ long m90889(C13003ag c13003ag) {
        int i3 = f96409 + 41;
        int i4 = i3 % 128;
        f96405 = i4;
        if (i3 % 2 == 0) {
            long j3 = c13003ag.f96411;
            throw null;
        }
        long j4 = c13003ag.f96411;
        f96409 = (i4 + 37) % 128;
        return j4;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ long m90890(C13003ag c13003ag, long j3) {
        int i3 = (f96405 + 123) % 128;
        f96409 = i3;
        c13003ag.f96411 = j3;
        int i4 = i3 + 119;
        f96405 = i4 % 128;
        if (i4 % 2 != 0) {
            return j3;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ long m90891(C13003ag c13003ag) {
        int i3 = f96405;
        int i4 = i3 + 49;
        f96409 = i4 % 128;
        if (i4 % 2 != 0) {
            long j3 = c13003ag.f96412;
            throw null;
        }
        long j4 = c13003ag.f96412;
        int i5 = i3 + 19;
        f96409 = i5 % 128;
        if (i5 % 2 == 0) {
            return j4;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ Boolean m90892(C13003ag c13003ag, Boolean bool) {
        int i3 = f96405 + 55;
        f96409 = i3 % 128;
        int i4 = i3 % 2;
        c13003ag.f96415 = bool;
        if (i4 == 0) {
            return bool;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static String m90893(char c3, int i3, int i4) {
        String str;
        synchronized (C13077d.f97765) {
            try {
                char[] cArr = new char[i3];
                C13077d.f97764 = 0;
                while (true) {
                    int i5 = C13077d.f97764;
                    if (i5 < i3) {
                        cArr[i5] = (char) ((((long) f96406[i4 + i5]) ^ (((long) i5) * f96407)) ^ ((long) c3));
                        C13077d.f97764 = i5 + 1;
                    } else {
                        str = new String(cArr);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: ﾇ */
    private boolean m90894(JSONObject jSONObject) {
        if (Math.abs((this.f96412 - this.f96411) - (jSONObject.optLong(m90893((char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0)), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 2, 5 - KeyEvent.getDeadChar(0, 0)).intern()) - jSONObject.optLong(m90893((char) (TextUtils.lastIndexOf("", '0', 0, 0) + 3503), KeyEvent.keyCodeFromString("") + 2, View.MeasureSpec.makeMeasureSpec(0, 0)).intern()))) <= 10) {
            f96409 = (f96405 + 65) % 128;
            return true;
        }
        int i3 = f96405 + 51;
        f96409 = i3 % 128;
        if (i3 % 2 == 0) {
            return false;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ long m90895(C13003ag c13003ag, long j3) {
        int i3 = f96405 + 39;
        int i4 = i3 % 128;
        f96409 = i4;
        int i5 = i3 % 2;
        c13003ag.f96413 = j3;
        if (i5 != 0) {
            throw null;
        }
        int i6 = i4 + 3;
        f96405 = i6 % 128;
        if (i6 % 2 != 0) {
            return j3;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static boolean m90896(JSONObject jSONObject) {
        f96405 = (f96409 + InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR) % 128;
        if (jSONObject.has(m90893((char) (36344 - TextUtils.indexOf("", "")), View.combineMeasuredStates(0, 0) + 3, View.MeasureSpec.getSize(0) + 2).intern()) || !(!jSONObject.has(m90893((char) (44498 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 2, (Process.myTid() >> 22) + 8).intern()))) {
            return true;
        }
        f96409 = (f96405 + 107) % 128;
        return false;
    }

    /* JADX INFO: renamed from: ｋ */
    final boolean m90897(JSONObject jSONObject) {
        f96405 = (f96409 + 85) % 128;
        if (!m90896(jSONObject)) {
            int i3 = f96409;
            f96405 = (i3 + 53) % 128;
            if (this.f96415 != null) {
                f96405 = (i3 + 41) % 128;
                try {
                    m90884(jSONObject);
                    int i4 = f96409 + 79;
                    f96405 = i4 % 128;
                    if (i4 % 2 != 0) {
                        return true;
                    }
                    throw null;
                } catch (Exception e3) {
                    C13262jw.m93190(m90887(null, true, new int[]{0, 21, 176, 17}).intern(), m90887("\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000", false, new int[]{21, 25, 165, 19}).intern(), (Throwable) e3, false);
                }
            }
        }
        return false;
    }
}
