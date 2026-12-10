package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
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
import com.ogury.sdk.Ogury;
import io.appmetrica.analytics.BuildConfig;
import io.presage.Presage;
import io.presage.common.AdConfig;
import io.presage.common.PresageSdk;
import io.presage.common.network.models.RewardItem;
import io.presage.interstitial.InterstitialActivity;
import io.presage.interstitial.PresageInterstitial;
import io.presage.interstitial.PresageInterstitialCallback;
import io.presage.interstitial.optinvideo.PresageOptinVideo;
import io.presage.interstitial.optinvideo.PresageOptinVideoCallback;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.bw */
/* JADX INFO: loaded from: classes.dex */
public final class C13046bw extends AbstractC13025bb {

    /* JADX INFO: renamed from: ﭖ */
    private static int f97239 = 1;

    /* JADX INFO: renamed from: ﻏ */
    private static int f97244 = 0;

    /* JADX INFO: renamed from: ﻐ */
    private static int f97245 = 2127097245;

    /* JADX INFO: renamed from: ﻛ */
    private static short[] f97246 = null;

    /* JADX INFO: renamed from: ｋ */
    private static int f97247 = 1105679229;

    /* JADX INFO: renamed from: ﾇ */
    private static int f97248 = 92;

    /* JADX INFO: renamed from: ﾒ */
    private static byte[] f97249 = {5, Ascii.f52493VT, -13, Ascii.f52480CR, -11, 17, 34, -43, Ascii.f52493VT, -8, -11, Ascii.f52493VT, -11, 1, 1, Ascii.f52480CR, -15, 6, 37, Ascii.ESC, -62, Ascii.f52493VT, -8, -11, Ascii.f52493VT, -11, 1, 1, Ascii.f52480CR, -15, 6, 5, 59, -55, -2, 6, -18, Ascii.f52490SO, -13, 2, 66, -65, 6, 5, Ascii.f52493VT, -13, Ascii.f52480CR, -11, 17, 34, -43, Ascii.f52493VT, -8, -11, Ascii.f52493VT, -11, 1, 1, Ascii.f52480CR, -15, 6, 37, Ascii.ESC, -59, -12, 71, -62, Ascii.f52493VT, -8, -11, Ascii.f52493VT, -11, 1, 1, Ascii.f52480CR, -15, 6, 5, 59, -55, -2, 6, -18, Ascii.f52490SO, -13, 2, 66, -65, 6, 7, 17, -18, -2, 6, -18, Ascii.f52490SO, -13, 34, 8, 2, -1, -10, 0, Ascii.f52493VT, Ascii.f52488RS, -41, Ascii.f52493VT, -8, -11, Ascii.f52493VT, -11, 1, 1, Ascii.f52480CR, -15, 6, 37, -28, -2, 6, -18, Ascii.f52490SO, -13, 34, 10, 1, -5, 19, -24, 5, -11, 4, 33, -22, -2, 6, -18, Ascii.f52490SO, -13, 34, 8, -15, 43, -27, -14, 17, -22, Ascii.DC2, 19, 8, 2, -1, -10, 0, Ascii.f52493VT, Ascii.f52488RS, -44, 10, 1, -5, 19, -24, 5, -11, 4, 33, -37, Ascii.f52489SI, -14, 35, -21, -16, 6, -1, 34, -38, 17, -19, 6, 43, -48, -1, Ascii.DC4, -7, -13, 17, -10, 5, -9, Ascii.f52480CR, -3, 5, 2, Ascii.f52493VT, 40, -56, -3, 59, -64, -1, 2, 0, -2, Ascii.f52482FF, 53, -55, -2, 6, -18, Ascii.f52490SO, -13, 2, 66, -65, 6, 0, 0, 0, 0, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: ﮐ */
    private static boolean f97240 = true;

    /* JADX INFO: renamed from: ﱡ */
    private static boolean f97242 = true;

    /* JADX INFO: renamed from: ﺙ */
    private static int f97243 = 102;

    /* JADX INFO: renamed from: ﱟ */
    private static char[] f97241 = {175, 212, 218, 203, 216, 217, 207, 199, 210, 167, 201, 220, 223, 187, 181, 205, 219, 182, 214, 188, 202, 213, 169, 200, 209, 204, 147};

    public C13046bw(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﮐ */
    static /* synthetic */ Presage m91712() {
        f97244 = (f97239 + 1) % 128;
        Presage presageM91713 = m91713();
        f97239 = (f97244 + 13) % 128;
        return presageM91713;
    }

    /* JADX INFO: renamed from: ﱡ */
    private static Presage m91713() {
        f97239 = (f97244 + 39) % 128;
        Presage presage = Presage.getInstance();
        f97244 = (f97239 + 93) % 128;
        return presage;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static void m91714(PresageOptinVideo presageOptinVideo, PresageOptinVideoCallback presageOptinVideoCallback) {
        f97244 = (f97239 + 5) % 128;
        presageOptinVideo.setOptinVideoCallback(presageOptinVideoCallback);
        f97244 = (f97239 + 5) % 128;
    }

    /* JADX INFO: renamed from: ｋ */
    private static void m91715(PresageInterstitial presageInterstitial, PresageInterstitialCallback presageInterstitialCallback) {
        int i3 = f97244 + 29;
        f97239 = i3 % 128;
        int i4 = i3 % 2;
        presageInterstitial.setInterstitialCallback(presageInterstitialCallback);
        if (i4 == 0) {
            int i5 = 58 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m91716(int i3, int i4, int i5, short s2, byte b3) {
        String string;
        synchronized (C13271m.f99031) {
            try {
                StringBuilder sb = new StringBuilder();
                int i6 = f97248;
                int i7 = i5 + i6;
                int i8 = i7 == -1 ? 1 : 0;
                if (i8 != 0) {
                    byte[] bArr = f97249;
                    i7 = bArr != null ? (byte) (bArr[f97247 + i4] + i6) : (short) (f97246[f97247 + i4] + i6);
                }
                if (i7 > 0) {
                    C13271m.f99036 = ((i4 + i7) - 2) + f97247 + i8;
                    C13271m.f99032 = b3;
                    char c3 = (char) (i3 + f97245);
                    C13271m.f99033 = c3;
                    sb.append(c3);
                    C13271m.f99035 = C13271m.f99033;
                    C13271m.f99034 = 1;
                    while (C13271m.f99034 < i7) {
                        byte[] bArr2 = f97249;
                        if (bArr2 != null) {
                            int i9 = C13271m.f99036;
                            C13271m.f99036 = i9 - 1;
                            C13271m.f99033 = (char) (C13271m.f99035 + (((byte) (bArr2[i9] + s2)) ^ C13271m.f99032));
                        } else {
                            short[] sArr = f97246;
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
    private static String m91717(String str, int[] iArr, int i3, String str2) throws UnsupportedEncodingException {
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
                char[] cArr2 = f97241;
                int i4 = f97243;
                if (f97242) {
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
                if (f97240) {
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
    static /* synthetic */ void m91718(PresageInterstitial presageInterstitial, PresageInterstitialCallback presageInterstitialCallback) {
        int i3 = f97239 + BuildConfig.API_LEVEL;
        f97244 = i3 % 128;
        int i4 = i3 % 2;
        m91715(presageInterstitial, presageInterstitialCallback);
        if (i4 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ void m91719(PresageOptinVideo presageOptinVideo, PresageOptinVideoCallback presageOptinVideoCallback) {
        f97244 = (f97239 + 25) % 128;
        m91714(presageOptinVideo, presageOptinVideoCallback);
        f97239 = (f97244 + 59) % 128;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﻐ */
    final Map<String, AbstractC13025bb.a> mo91186() {
        HashMap map = new HashMap();
        map.put(m91717(null, null, TextUtils.indexOf((CharSequence) "", '0', 0) + 128, "\u0084\u008b\u0082\u0088\u0083\u0086\u0082\u0081\u0084\u0090\u0088\u0086\u0084\u0085\u0092\u0083\u0084\u0090").intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bw.3
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13046bw.m91712();
            }
        });
        map.put(m91717(null, null, 127 - Color.blue(0), "\u0099\u008b\u0088\u0098\u0089\u0089\u0088\u0097\u0089\u0088\u0087\u0083\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081\u0083\u0084\u0086").intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bw.2
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                C13046bw.m91718((PresageInterstitial) list.get(0), (PresageInterstitialCallback) list.get(1));
                return null;
            }
        });
        map.put(m91716(((Process.getThreadPriority(0) + 20) >> 6) - 2127097130, (ViewConfiguration.getFadingEdgeLength() >> 16) - 1105679080, (-71) - TextUtils.getTrimmedLength(""), (short) View.combineMeasuredStates(0, 0), (byte) (TextUtils.indexOf((CharSequence) "", '0', 0) + 1)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bw.5
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                C13046bw.m91719((PresageOptinVideo) list.get(0), (PresageOptinVideoCallback) list.get(1));
                return null;
            }
        });
        int i3 = f97239 + InterfaceC13347c3.d.b.f99513d;
        f97244 = i3 % 128;
        if (i3 % 2 == 0) {
            return map;
        }
        throw null;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ｋ */
    public final String mo91213() {
        f97244 = (f97239 + InterfaceC13347c3.d.b.f99513d) % 128;
        try {
            try {
                String str = (String) Class.forName(m91716((ViewConfiguration.getKeyRepeatTimeout() >> 16) - 2127097140, TextUtils.getTrimmedLength("") - 1105679060, (ViewConfiguration.getDoubleTapTimeout() >> 16) - 45, (short) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (byte) KeyEvent.getDeadChar(0, 0)).intern()).getMethod(m91716((-2127097149) - TextUtils.lastIndexOf("", '0', 0, 0), AndroidCharacter.getMirror('0') - 21206, (-91) - KeyEvent.normalizeMetaState(0), (short) (TextUtils.lastIndexOf("", '0') + 1), (byte) Drawable.resolveOpacity(0, 0)).intern(), null).invoke(null, null);
                f97239 = (f97244 + 15) % 128;
                return str;
            } catch (Exception unused) {
                return PresageSdk.getAdsSdkVersion();
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:50:0x0233  */
    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    final Class mo91187(String str) {
        byte b3 = 0;
        switch (str.hashCode()) {
            case -2101347995:
                if (!str.equals(m91717(null, null, View.resolveSizeAndState(0, 0, 0) + 127, "\u0090\u0087\u009a\u0082\u0096\u0097\u0095\u008a").intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52482FF;
                }
                break;
            case -1907784110:
                if (str.equals(m91716(View.combineMeasuredStates(0, 0) - 2127097165, (-1105679105) - View.resolveSize(0, 0), (ViewConfiguration.getScrollBarFadeDuration() >> 16) - 75, (short) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (byte) (TextUtils.lastIndexOf("", '0') + 1)).intern())) {
                    b3 = 9;
                } else {
                    b3 = -1;
                }
                break;
            case -1704786309:
                if (!str.equals(m91717(null, null, 127 - (ViewConfiguration.getScrollDefaultDelay() >> 16), "\u008d\u0083\u0087\u008c\u0087\u0083\u008b\u008a\u0089\u0088\u0087\u0083\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081").intern())) {
                    b3 = -1;
                } else {
                    b3 = 1;
                }
                break;
            case -938422005:
                if (!str.equals(m91716((-2127097165) - ((Process.getThreadPriority(0) + 20) >> 6), MotionEvent.axisFromString("") - 1105679139, (-81) - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (short) (ViewConfiguration.getMinimumFlingVelocity() >> 16), (byte) KeyEvent.getDeadChar(0, 0)).intern())) {
                    b3 = -1;
                } else {
                    f97239 = (f97244 + 93) % 128;
                    b3 = 6;
                }
                break;
            case -610604286:
                if (!str.equals(m91716((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 2127097164, TextUtils.lastIndexOf("", '0', 0) - 1105679088, (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 83, (short) (ViewConfiguration.getTapTimeout() >> 16), (byte) ((Process.getThreadPriority(0) + 20) >> 6)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52493VT;
                }
                break;
            case -126768170:
                if (!str.equals(m91716((-2127097139) - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), KeyEvent.getDeadChar(0, 0) - 1105679229, (-48) - TextUtils.getTrimmedLength(""), (short) (ViewConfiguration.getMaximumFlingVelocity() >> 16), (byte) ((-1) - TextUtils.lastIndexOf("", '0'))).intern())) {
                    b3 = -1;
                }
                break;
            case 76142724:
                if (!str.equals(m91717(null, null, 127 - View.resolveSizeAndState(0, 0, 0), "\u008d\u0085\u0091\u0090\u008f").intern())) {
                    b3 = -1;
                } else {
                    b3 = 4;
                }
                break;
            case 698887547:
                if (!str.equals(m91717(null, null, (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + WebSocketProtocol.PAYLOAD_SHORT, "\u0089\u0088\u0087\u0083\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081\u0084\u0090\u0088\u0086\u0084\u0085\u0092").intern())) {
                    b3 = -1;
                } else {
                    int i3 = f97244 + 53;
                    f97239 = i3 % 128;
                    b3 = i3 % 2 != 0 ? (byte) 7 : (byte) 120;
                }
                break;
            case 1067648736:
                if (!str.equals(m91716((-2127097165) - ExpandableListView.getPackedPositionType(0L), TextUtils.getCapsMode("", 0, 0) - 1105679131, (ViewConfiguration.getLongPressTimeout() >> 16) - 65, (short) (ViewConfiguration.getMinimumFlingVelocity() >> 16), (byte) ((-1) - TextUtils.lastIndexOf("", '0', 0, 0))).intern())) {
                    b3 = -1;
                } else {
                    b3 = 8;
                }
                break;
            case 1346371759:
                if (!str.equals(m91717(null, null, 127 - View.resolveSizeAndState(0, 0, 0), "\u0084\u0090\u0088\u0086\u0084\u0085\u0092").intern())) {
                    b3 = -1;
                } else {
                    b3 = 5;
                }
                break;
            case 1871097647:
                if (!str.equals(m91717(null, null, 127 - TextUtils.getOffsetAfter("", 0), "\u008d\u0083\u0087\u008c\u0087\u0083\u008b\u008a\u0089\u0088\u0087\u0083\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081\u0087\u008e").intern())) {
                    b3 = -1;
                } else {
                    b3 = 3;
                }
                break;
            case 2109755994:
                if (!str.equals(m91716((-2127097140) - (ViewConfiguration.getTouchSlop() >> 8), (-1105679186) - (ViewConfiguration.getScrollBarSize() >> 8), View.getDefaultSize(0, 0) - 45, (short) (1 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), (byte) View.getDefaultSize(0, 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 2;
                }
                break;
            case 2128976055:
                if (!str.equals(m91717(null, null, 127 - ExpandableListView.getPackedPositionType(0L), "\u0099\u008b\u0088\u0098\u0089\u0089\u0088\u0097\u0096\u0084\u0095\u0087\u0094\u0082\u0087\u0083\u0093\u008f\u0084\u0090\u0088\u0086\u0084\u0085\u0092").intern())) {
                    b3 = -1;
                } else {
                    b3 = 10;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
            case 1:
                return InterstitialActivity.class;
            case 2:
            case 3:
                return io.presage.interstitial.ui.InterstitialActivity.class;
            case 4:
                return Ogury.class;
            case 5:
                f97239 = (f97244 + 51) % 128;
                return Presage.class;
            case 6:
                return PresageSdk.class;
            case 7:
                f97244 = (f97239 + InterfaceC13347c3.d.b.f99518i) % 128;
                return PresageInterstitial.class;
            case 8:
                return PresageInterstitialCallback.class;
            case 9:
                return PresageOptinVideo.class;
            case 10:
                return PresageOptinVideoCallback.class;
            case 11:
                int i4 = f97239 + 119;
                f97244 = i4 % 128;
                if (i4 % 2 == 0) {
                    return RewardItem.class;
                }
                throw null;
            case 12:
                return AdConfig.class;
            default:
                return null;
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    public final String mo91188() {
        String strMo91213 = mo91213();
        if (strMo91213 == null) {
            f97239 = (f97244 + InterfaceC13347c3.d.b.f99516g) % 128;
            return null;
        }
        f97239 = (f97244 + 67) % 128;
        String str = strMo91213.split(m91717(null, null, (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 128, "\u009b").intern())[0];
        int i3 = f97244 + 45;
        f97239 = i3 % 128;
        if (i3 % 2 != 0) {
            return str;
        }
        throw null;
    }
}
