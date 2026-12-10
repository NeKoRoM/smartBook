package com.json.adqualitysdk.sdk.p209i;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebView;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import io.appmetrica.analytics.BuildConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.z */
/* JADX INFO: loaded from: classes7.dex */
public final class C13284z extends AbstractC13279u<View, Activity> {

    /* JADX INFO: renamed from: ﭖ */
    private static int f99233 = 0;

    /* JADX INFO: renamed from: ﭴ */
    private static char f99234 = 24735;

    /* JADX INFO: renamed from: ﭸ */
    private static char f99235 = 64332;

    /* JADX INFO: renamed from: ﮉ */
    private static char f99236 = 65213;

    /* JADX INFO: renamed from: ﮌ */
    private static int f99237 = 1;

    /* JADX INFO: renamed from: ﱡ */
    private static char f99238 = 56942;

    /* JADX INFO: renamed from: ﮐ */
    private Class f99239;

    /* JADX INFO: renamed from: ﻐ */
    private InterfaceC13246jg f99243;

    /* JADX INFO: renamed from: ﻛ */
    private InterfaceC13224il f99244;

    /* JADX INFO: renamed from: ﾇ */
    private View.OnLayoutChangeListener f99246;

    /* JADX INFO: renamed from: ﾒ */
    private final Map<WebView, AbstractViewOnLayoutChangeListenerC12999ac> f99247 = new WeakHashMap();

    /* JADX INFO: renamed from: ｋ */
    private final Map<View, C13284z> f99245 = new WeakHashMap();

    /* JADX INFO: renamed from: ﻏ */
    private final Map<View, View.OnLayoutChangeListener> f99242 = new WeakHashMap();

    /* JADX INFO: renamed from: ﺙ */
    private b f99241 = new b();

    /* JADX INFO: renamed from: ﱟ */
    private final List<View> f99240 = new ArrayList();

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.z$b */
    /* JADX INFO: loaded from: classes14.dex */
    public class b {

        /* JADX INFO: renamed from: 爫 */
        private static int f99259 = 0;

        /* JADX INFO: renamed from: ﬤ */
        private static int f99260 = 151;

        /* JADX INFO: renamed from: טּ */
        private static char f99261 = 6;

        /* JADX INFO: renamed from: סּ */
        private static int f99262 = 1;

        /* JADX INFO: renamed from: ףּ */
        private static char[] f99263 = {'a', 'd', 'V', 'i', 'e', 'w', 'P', 'c', 'k', 'g', 'j', 's', 'T', 'o', 'I', 'n', 't', 'u', 'W', 'b', 'C', 'h', 'r', 'm', 'l', 'f', 'x', 'v', 'J', 'p', 'O', 'M', 'K', 'q', 'y', 'z'};

        /* JADX INFO: renamed from: ﭸ */
        private boolean f99266;

        /* JADX INFO: renamed from: ﮐ */
        private boolean f99269;

        /* JADX INFO: renamed from: ﱟ */
        private boolean f99270;

        /* JADX INFO: renamed from: ﱡ */
        private boolean f99271;

        /* JADX INFO: renamed from: ﺙ */
        private boolean f99272;

        /* JADX INFO: renamed from: ﻏ */
        private boolean f99273;

        /* JADX INFO: renamed from: ﻐ */
        private boolean f99274;

        /* JADX INFO: renamed from: ﻛ */
        private String f99275;

        /* JADX INFO: renamed from: ｋ */
        private String f99276;

        /* JADX INFO: renamed from: ﾇ */
        private String f99277;

        /* JADX INFO: renamed from: ﾒ */
        private String f99278;

        /* JADX INFO: renamed from: ﭴ */
        private List<Integer> f99265 = new ArrayList();

        /* JADX INFO: renamed from: ﭖ */
        private List<String> f99264 = new ArrayList();

        /* JADX INFO: renamed from: ﮉ */
        private List<String> f99267 = new ArrayList();

        /* JADX INFO: renamed from: ﮌ */
        private List<String> f99268 = new ArrayList();

        public b() {
        }

        public b(JSONObject jSONObject) {
            m93530(jSONObject.optString(m93528(false, (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 3, 15 - View.resolveSizeAndState(0, 0, 0), (ViewConfiguration.getTouchSlop() >> 8) + IronSourceConstants.INTERSTITIAL_DAILY_CAPPED, "￫\ufffe\n\u0002\ufffe\u0001\ufff3\u0006\u0002\u0014￠\t\ufffe\u0010\u0010").intern()));
            m93522(jSONObject.optString(m93517(12 - MotionEvent.axisFromString(""), "\u0001\u0002\u0003\u0004\u0005\u0000\f\u0006\b\t\u0003\u0006y", (byte) ((ViewConfiguration.getDoubleTapTimeout() >> 16) + 20)).intern()));
            m93519(jSONObject.optString(m93517((ViewConfiguration.getTapTimeout() >> 16) + 10, "\u000b\u0006\r\u000e\u000f\u0010\u0010\n\n\r", (byte) (36 - KeyEvent.normalizeMetaState(0))).intern()));
            m93516(jSONObject.optBoolean(m93528(false, (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 11, (ViewConfiguration.getTapTimeout() >> 16) + 16, 253 - (ViewConfiguration.getScrollBarSize() >> 8), "￼\ufff0\u0003\uffff\u0011\uffdd\u0006\u0003\uffff\b\u000e\u000f\r\uffff\ufff1\uffff").intern()));
            jSONObject.optBoolean(m93517((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 18, "\u0017\u0011\u0000\u0016\u0001\u0016\u0015\u0016\u0013\u0010\u0016\u0005\u0012\u001a\u0004\u0005\u0010\u0011", (byte) (92 - TextUtils.getOffsetBefore("", 0))).intern());
            m93514(jSONObject.optString(m93517(TextUtils.indexOf("", "", 0, 0) + 9, "\u0010\u0017\u001e\f\u001c\n\u001b\u0001¶", (byte) (62 - TextUtils.indexOf("", "", 0))).intern()));
            m93524(jSONObject.optBoolean(m93528(false, (ViewConfiguration.getEdgeSlop() >> 16) + 9, 9 - TextUtils.lastIndexOf("", '0', 0), 299 - AndroidCharacter.getMirror('0'), "\u000f￪�\u0010\u0005\u0012\u0001\uffdd\u0000\u0005").intern()));
            m93532(jSONObject.optBoolean(m93528(false, TextUtils.lastIndexOf("", '0', 0) + 3, KeyEvent.getDeadChar(0, 0) + 18, (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 251, "\u000f\u000e\u0001\n\r\ufffe\u0000￮\u0000\t\uffffￜ\u0007\u0007￠\u0011\u0000\t").intern()));
            m93527(jSONObject.optBoolean(m93517(9 - (KeyEvent.getMaxKeyCode() >> 16), "\u001c\n\u000b\r\u0017\n\t!x", (byte) (Color.blue(0) + 19)).intern()));
            m93520(jSONObject.optBoolean(m93517(TextUtils.getOffsetAfter("", 0) + 13, "\u0017\u0011\n\"\u0003\u0018\u0005\u0006\n\u0013\u0005\u001bw", (byte) (TextUtils.lastIndexOf("", '0') + 4)).intern(), true));
            m93510(jSONObject.optBoolean(m93528(true, 3 - (ViewConfiguration.getTouchSlop() >> 8), 10 - Color.green(0), 254 - View.resolveSizeAndState(0, 0, 0), "\ufffe\f\u000e\f￣\ufffa\u000b\r\u0011\uffde").intern()));
            m93512(jSONObject.optBoolean(m93517((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 23, "\u001c\u0017\u0013\r\u0005\n\b\u0005\u0004\u0005\u000b\u0011!\f\u001e\u0001\t\u0015\u000f\u0012\u001c\n\u0001\u0002", (byte) (((Process.getThreadPriority(0) + 20) >> 6) + 74)).intern(), true));
            m93526(C13263jx.m93205(jSONObject.optJSONArray(m93528(false, (ViewConfiguration.getFadingEdgeLength() >> 16) + 6, 8 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), 255 - (Process.myTid() >> 22), "\u0001�\u000f￡￼\u000b\u000e").intern())));
            m93523(C13263jx.m93205(jSONObject.optJSONArray(m93517('B' - AndroidCharacter.getMirror('0'), "\u0001\u0006\u000f\u0004!\t\u000f\u0004\u0005\n\r\u000e\u000f\b\u0010\u000e\u001c\n", (byte) (25 - Color.argb(0, 0, 0, 0))).intern())));
            m93515(C13263jx.m93205(jSONObject.optJSONArray(m93528(true, (-16777204) - Color.rgb(0, 0, 0), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 13, View.MeasureSpec.makeMeasureSpec(0, 0) + 256, "\t\u0006\u0005\ufffe￠\u0006￫\n\u000e￼\u0000\r￼").intern())));
            m93531(C13263jx.m93205(jSONObject.optJSONArray(m93517((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 12, "\u0006\u0019\u0005\u0006\n\u0005\u0006\u0011\u000e\u001fªªµ", (byte) ((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 69)).intern())));
        }

        /* JADX INFO: renamed from: ﭖ */
        static /* synthetic */ boolean m93502(b bVar) {
            int i3 = (f99262 + 93) % 128;
            f99259 = i3;
            boolean z2 = bVar.f99271;
            f99262 = (i3 + 87) % 128;
            return z2;
        }

        /* JADX INFO: renamed from: ﭴ */
        static /* synthetic */ boolean m93503(b bVar) {
            int i3 = f99262;
            f99259 = (i3 + 51) % 128;
            boolean z2 = bVar.f99269;
            int i4 = i3 + 31;
            f99259 = i4 % 128;
            if (i4 % 2 == 0) {
                return z2;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﭸ */
        static /* synthetic */ boolean m93504(b bVar) {
            int i3 = f99262 + 27;
            f99259 = i3 % 128;
            int i4 = i3 % 2;
            boolean z2 = bVar.f99274;
            if (i4 == 0) {
                return z2;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﮉ */
        static /* synthetic */ List m93505(b bVar) {
            int i3 = f99259 + 65;
            f99262 = i3 % 128;
            int i4 = i3 % 2;
            List<String> list = bVar.f99268;
            if (i4 == 0) {
                int i5 = 98 / 0;
            }
            return list;
        }

        /* JADX INFO: renamed from: ﮌ */
        static /* synthetic */ String m93506(b bVar) {
            int i3 = (f99262 + 33) % 128;
            f99259 = i3;
            String str = bVar.f99277;
            f99262 = (i3 + 87) % 128;
            return str;
        }

        /* JADX INFO: renamed from: ﮐ */
        static /* synthetic */ boolean m93507(b bVar) {
            int i3 = f99262;
            f99259 = (i3 + 125) % 128;
            boolean z2 = bVar.f99270;
            int i4 = i3 + 11;
            f99259 = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 31 / 0;
            }
            return z2;
        }

        /* JADX INFO: renamed from: ﱟ */
        static /* synthetic */ boolean m93508(b bVar) {
            int i3 = f99259 + 49;
            f99262 = i3 % 128;
            int i4 = i3 % 2;
            boolean z2 = bVar.f99272;
            if (i4 == 0) {
                int i5 = 18 / 0;
            }
            return z2;
        }

        /* JADX INFO: renamed from: ﱡ */
        static /* synthetic */ String m93509(b bVar) {
            int i3 = f99259;
            f99262 = (i3 + 15) % 128;
            String str = bVar.f99276;
            f99262 = (i3 + 13) % 128;
            return str;
        }

        /* JADX INFO: renamed from: ﺙ */
        private b m93510(boolean z2) {
            int i3 = (f99259 + 39) % 128;
            f99262 = i3;
            this.f99269 = z2;
            int i4 = i3 + BuildConfig.API_LEVEL;
            f99259 = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 0 / 0;
            }
            return this;
        }

        /* JADX INFO: renamed from: ﺙ */
        static /* synthetic */ String m93511(b bVar) {
            int i3 = f99262;
            f99259 = (i3 + 27) % 128;
            String str = bVar.f99275;
            f99259 = (i3 + BuildConfig.API_LEVEL) % 128;
            return str;
        }

        /* JADX INFO: renamed from: ﻏ */
        private b m93512(boolean z2) {
            int i3 = f99259 + 81;
            f99262 = i3 % 128;
            if (i3 % 2 == 0) {
                this.f99266 = z2;
                int i4 = 74 / 0;
            } else {
                this.f99266 = z2;
            }
            return this;
        }

        /* JADX INFO: renamed from: ﻏ */
        static /* synthetic */ boolean m93513(b bVar) {
            int i3 = f99262 + 39;
            f99259 = i3 % 128;
            int i4 = i3 % 2;
            boolean z2 = bVar.f99266;
            if (i4 != 0) {
                int i5 = 29 / 0;
            }
            return z2;
        }

        /* JADX INFO: renamed from: ﻐ */
        private b m93514(String str) {
            int i3 = (f99262 + 117) % 128;
            f99259 = i3;
            this.f99277 = str;
            f99262 = (i3 + 95) % 128;
            return this;
        }

        /* JADX INFO: renamed from: ﻐ */
        private b m93515(List<String> list) {
            int i3 = f99259;
            int i4 = i3 + 31;
            f99262 = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
            if (list != null) {
                this.f99267 = list;
            }
            f99262 = (i3 + 95) % 128;
            return this;
        }

        /* JADX INFO: renamed from: ﻐ */
        private b m93516(boolean z2) {
            int i3 = f99262;
            int i4 = i3 + 113;
            f99259 = i4 % 128;
            if (i4 % 2 != 0) {
                this.f99274 = z2;
                throw null;
            }
            this.f99274 = z2;
            f99259 = (i3 + 91) % 128;
            return this;
        }

        /* JADX INFO: renamed from: ﻐ */
        private static String m93517(int i3, String str, byte b3) {
            String str2;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (C13185h.f98353) {
                try {
                    char[] cArr2 = f99263;
                    char c3 = f99261;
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

        /* JADX INFO: renamed from: ﻐ */
        static /* synthetic */ boolean m93518(b bVar) {
            int i3 = (f99259 + 7) % 128;
            f99262 = i3;
            boolean z2 = bVar.f99273;
            f99259 = (i3 + 29) % 128;
            return z2;
        }

        /* JADX INFO: renamed from: ﻛ */
        private b m93519(String str) {
            int i3 = f99262;
            this.f99275 = str;
            f99259 = (i3 + 117) % 128;
            return this;
        }

        /* JADX INFO: renamed from: ﻛ */
        private b m93520(boolean z2) {
            int i3 = f99262 + 75;
            f99259 = i3 % 128;
            if (i3 % 2 != 0) {
                this.f99271 = z2;
                int i4 = 1 / 0;
            } else {
                this.f99271 = z2;
            }
            return this;
        }

        /* JADX INFO: renamed from: ﻛ */
        static /* synthetic */ String m93521(b bVar) {
            int i3 = (f99259 + 25) % 128;
            f99262 = i3;
            String str = bVar.f99278;
            int i4 = i3 + 107;
            f99259 = i4 % 128;
            if (i4 % 2 == 0) {
                return str;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ｋ */
        private b m93522(String str) {
            int i3 = f99259;
            this.f99276 = str;
            f99262 = (i3 + 107) % 128;
            return this;
        }

        /* JADX INFO: renamed from: ｋ */
        private b m93523(List<String> list) {
            if (list != null) {
                int i3 = f99259 + 101;
                f99262 = i3 % 128;
                if (i3 % 2 == 0) {
                    this.f99264 = list;
                    int i4 = 69 / 0;
                } else {
                    this.f99264 = list;
                }
            }
            f99259 = (f99262 + 95) % 128;
            return this;
        }

        /* JADX INFO: renamed from: ｋ */
        private b m93524(boolean z2) {
            int i3 = f99262;
            int i4 = i3 + 87;
            f99259 = i4 % 128;
            if (i4 % 2 != 0) {
                this.f99272 = z2;
                throw null;
            }
            this.f99272 = z2;
            f99259 = (i3 + 53) % 128;
            return this;
        }

        /* JADX INFO: renamed from: ｋ */
        static /* synthetic */ List m93525(b bVar) {
            int i3 = (f99262 + InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR) % 128;
            f99259 = i3;
            List<String> list = bVar.f99267;
            int i4 = i3 + 65;
            f99262 = i4 % 128;
            if (i4 % 2 != 0) {
                return list;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﾇ */
        private b m93526(List<Integer> list) {
            int i3 = f99259 + 27;
            int i4 = i3 % 128;
            f99262 = i4;
            if (i3 % 2 == 0) {
                throw null;
            }
            if (list != null) {
                this.f99265 = list;
            }
            f99259 = (i4 + 79) % 128;
            return this;
        }

        /* JADX INFO: renamed from: ﾇ */
        private b m93527(boolean z2) {
            int i3 = f99262;
            this.f99273 = z2;
            int i4 = i3 + 29;
            f99259 = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 49 / 0;
            }
            return this;
        }

        /* JADX INFO: renamed from: ﾇ */
        private static String m93528(boolean z2, int i3, int i4, int i5, String str) {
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
                        cArr2[C12995a.f96253] = (char) (C12995a.f96251 + i5);
                        int i7 = C12995a.f96253;
                        cArr2[i7] = (char) (cArr2[i7] - f99260);
                        C12995a.f96253 = i7 + 1;
                    }
                    if (i3 > 0) {
                        C12995a.f96252 = i3;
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

        /* JADX INFO: renamed from: ﾇ */
        static /* synthetic */ List m93529(b bVar) {
            int i3 = f99259;
            f99262 = (i3 + 81) % 128;
            List<Integer> list = bVar.f99265;
            f99262 = (i3 + 21) % 128;
            return list;
        }

        /* JADX INFO: renamed from: ﾒ */
        private b m93530(String str) {
            int i3 = f99259;
            this.f99278 = str;
            int i4 = i3 + 99;
            f99262 = i4 % 128;
            if (i4 % 2 != 0) {
                return this;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﾒ */
        private b m93531(List<String> list) {
            int i3 = f99262 + 75;
            int i4 = i3 % 128;
            f99259 = i4;
            if (i3 % 2 != 0) {
                throw null;
            }
            if (list != null) {
                this.f99268 = list;
            }
            f99262 = (i4 + 29) % 128;
            return this;
        }

        /* JADX INFO: renamed from: ﾒ */
        private b m93532(boolean z2) {
            int i3 = (f99262 + 83) % 128;
            f99259 = i3;
            this.f99270 = z2;
            f99262 = (i3 + 77) % 128;
            return this;
        }

        /* JADX INFO: renamed from: ﾒ */
        static /* synthetic */ List m93533(b bVar) {
            int i3 = f99259;
            f99262 = (i3 + 67) % 128;
            List<String> list = bVar.f99264;
            int i4 = i3 + 31;
            f99262 = i4 % 128;
            if (i4 % 2 != 0) {
                return list;
            }
            throw null;
        }
    }

    C13284z(JSONObject jSONObject, InterfaceC13224il interfaceC13224il) {
        m93498(jSONObject, interfaceC13224il);
        m93483();
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ List m93481(C13284z c13284z) {
        int i3 = f99233;
        int i4 = i3 + 23;
        f99237 = i4 % 128;
        int i5 = i4 % 2;
        List<View> list = c13284z.f99240;
        if (i5 == 0) {
            throw null;
        }
        f99237 = (i3 + 89) % 128;
        return list;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ Map m93482(C13284z c13284z) {
        int i3 = f99233;
        int i4 = i3 + 25;
        f99237 = i4 % 128;
        int i5 = i4 % 2;
        Map<View, View.OnLayoutChangeListener> map = c13284z.f99242;
        if (i5 == 0) {
            throw null;
        }
        int i6 = i3 + 13;
        f99237 = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 75 / 0;
        }
        return map;
    }

    /* JADX INFO: renamed from: ﻛ */
    private void m93483() {
        this.f99246 = new View.OnLayoutChangeListener() { // from class: com.ironsource.adqualitysdk.sdk.i.z.1

            /* JADX INFO: renamed from: ﻐ */
            private static int f99248 = 140;

            /* JADX INFO: renamed from: ｋ */
            private static int f99249 = 1;

            /* JADX INFO: renamed from: ﾒ */
            private static int f99250;

            /* JADX INFO: renamed from: ｋ */
            private static String m93501(boolean z2, int i3, int i4, int i5, String str) {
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
                            cArr2[C12995a.f96253] = (char) (C12995a.f96251 + i5);
                            int i7 = C12995a.f96253;
                            cArr2[i7] = (char) (cArr2[i7] - f99248);
                            C12995a.f96253 = i7 + 1;
                        }
                        if (i3 > 0) {
                            C12995a.f96252 = i3;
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

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                f99250 = (f99249 + 25) % 128;
                try {
                    C13284z.this.m93499(view);
                    f99249 = (f99250 + 73) % 128;
                } catch (Throwable th) {
                    C13262jw.m93190(m93501(true, View.resolveSizeAndState(0, 0, 0) + 8, 15 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 238, "￥\u0010\u0001\uffde\u0014\u0002\u0006\ufff3\u000f\u0002\t\u0001\u000b\ufffe").intern(), m93501(true, (KeyEvent.getMaxKeyCode() >> 16) + 1, 22 - ImageFormat.getBitsPerPixel(0), 236 - TextUtils.lastIndexOf("", '0', 0, 0), "￤\u0004\u0006\r\u0000\u0007￢\u0013\u0014\u000e\u0018\u0000￫\r\u000e\uffbf\r\b\uffbf\u0011\u000e\u0011\u0011").intern(), th, false);
                }
            }
        };
        this.f99243 = new InterfaceC13246jg() { // from class: com.ironsource.adqualitysdk.sdk.i.z.4
            @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13246jg
            /* JADX INFO: renamed from: ﻐ */
            public final void mo90751(View view) {
                view.addOnLayoutChangeListener(C13284z.m93486(C13284z.this));
                C13284z.m93482(C13284z.this).put(view, C13284z.m93486(C13284z.this));
            }

            @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13246jg
            /* JADX INFO: renamed from: ﻛ */
            public final void mo90753(View view) {
                view.removeOnLayoutChangeListener(C13284z.m93486(C13284z.this));
                C13284z.m93482(C13284z.this).remove(view);
            }
        };
        C13241jb.m93026().m93028(this.f99243);
        f99237 = (f99233 + 71) % 128;
    }

    /* JADX INFO: renamed from: ﻛ */
    private boolean m93484(View view) {
        if (this.f99244 == null) {
            f99233 = (f99237 + 95) % 128;
            return true;
        }
        if (!m93485(view, (List<String>) b.m93505(this.f99241))) {
            return false;
        }
        f99233 = (f99237 + 125) % 128;
        return this.f99244.mo92111(view);
    }

    /* JADX INFO: renamed from: ﻛ */
    private static boolean m93485(View view, List<String> list) {
        if (list == null || list.isEmpty()) {
            return true;
        }
        int i3 = f99237 + 83;
        f99233 = i3 % 128;
        if (i3 % 2 != 0) {
            view.getClass().getPackage().getName();
            list.iterator();
            throw null;
        }
        String name = view.getClass().getPackage().getName();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String strM93497 = m93497(it.next());
            if (!TextUtils.isEmpty(strM93497) && name.startsWith(strM93497)) {
                int i4 = f99237 + 93;
                f99233 = i4 % 128;
                if (i4 % 2 == 0) {
                    return true;
                }
                throw null;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ View.OnLayoutChangeListener m93486(C13284z c13284z) {
        int i3 = (f99237 + 3) % 128;
        f99233 = i3;
        View.OnLayoutChangeListener onLayoutChangeListener = c13284z.f99246;
        f99237 = (i3 + 3) % 128;
        return onLayoutChangeListener;
    }

    /* JADX INFO: renamed from: ｋ */
    private InterfaceC13275q<WebView, Activity> m93487() {
        C13017au.c cVar = new C13017au.c() { // from class: com.ironsource.adqualitysdk.sdk.i.z.3
            @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ﻐ */
            public final /* bridge */ /* synthetic */ void mo90781(JSONObject jSONObject, Object obj, Object obj2) {
                C13284z.this.mo90781(jSONObject, (WebView) obj, (Activity) obj2);
            }

            @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ﻛ */
            public final /* bridge */ /* synthetic */ void mo92068(JSONObject jSONObject, Object obj, Object obj2) {
                C13284z.this.mo92068(jSONObject, (WebView) obj, (Activity) obj2);
            }

            @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ﻛ */
            public final /* bridge */ /* synthetic */ void mo92069(JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                C13284z.this.mo92069(jSONObject, (WebView) obj, obj2, (Activity) obj3);
            }

            @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ｋ */
            public final /* bridge */ /* synthetic */ void mo92071(JSONObject jSONObject, Object obj, Object obj2) {
                C13284z.this.mo92071(jSONObject, (WebView) obj, (Activity) obj2);
            }

            @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ｋ */
            public final /* bridge */ /* synthetic */ void mo92072(JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                C13284z.this.mo92072(jSONObject, (WebView) obj, obj2, (Activity) obj3);
            }

            @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ﾇ */
            public final /* bridge */ /* synthetic */ void mo92075(JSONObject jSONObject, Object obj, Object obj2) {
                C13284z.this.mo92075(jSONObject, (WebView) obj, (Activity) obj2);
            }

            @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ﾒ */
            public final /* bridge */ /* synthetic */ void mo90789(JSONObject jSONObject, Object obj, Object obj2) {
                C13284z.this.mo90789(jSONObject, (WebView) obj, (Activity) obj2);
            }

            @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ﾒ */
            public final /* bridge */ /* synthetic */ void mo92077(JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                C13284z.this.mo92077(jSONObject, (WebView) obj, obj2, (Activity) obj3);
            }
        };
        int i3 = f99233 + 63;
        f99237 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 23 / 0;
        }
        return cVar;
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m93488(String str, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13265k.f98996) {
            try {
                char[] cArr2 = new char[cArr.length];
                C13265k.f98995 = 0;
                char[] cArr3 = new char[2];
                while (true) {
                    int i4 = C13265k.f98995;
                    if (i4 < cArr.length) {
                        cArr3[0] = cArr[i4];
                        cArr3[1] = cArr[i4 + 1];
                        int i5 = 58224;
                        for (int i6 = 0; i6 < 16; i6++) {
                            char c3 = cArr3[1];
                            char c4 = cArr3[0];
                            char c5 = (char) (c3 - (((c4 + i5) ^ ((c4 << 4) + f99235)) ^ ((c4 >>> 5) + f99234)));
                            cArr3[1] = c5;
                            cArr3[0] = (char) (c4 - (((c5 >>> 5) + f99236) ^ ((c5 + i5) ^ ((c5 << 4) + f99238))));
                            i5 -= 40503;
                        }
                        int i7 = C13265k.f98995;
                        cArr2[i7] = cArr3[0];
                        cArr2[i7 + 1] = cArr3[1];
                        C13265k.f98995 = i7 + 2;
                    } else {
                        str2 = new String(cArr2, 0, i3);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ void m93489(Activity activity, View view, Class cls, boolean z2, List list, List list2, List list3) {
        f99233 = (f99237 + 69) % 128;
        m93492(activity, view, cls, z2, list, list2, list3);
        f99233 = (f99237 + 69) % 128;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ Class m93490(C13284z c13284z) {
        int i3 = f99237 + 89;
        f99233 = i3 % 128;
        int i4 = i3 % 2;
        Class cls = c13284z.f99239;
        if (i4 == 0) {
            return cls;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static String m93491() {
        int i3 = f99237;
        int i4 = i3 + 107;
        f99233 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
        int i5 = i3 + 107;
        f99233 = i5 % 128;
        if (i5 % 2 == 0) {
            return null;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static <E extends View> void m93492(Activity activity, View view, Class<E> cls, boolean z2, List<Integer> list, List<String> list2, List<E> list3) {
        int i3 = f99237;
        int i4 = i3 + 61;
        f99233 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
        if (view == null) {
            C13269kd.m93281(activity, cls, z2, list, list2, list3);
        } else {
            f99233 = (i3 + 57) % 128;
            C13269kd.m93283(view, cls, false, z2, list, list2, list3);
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    private void m93493(View view, b bVar) {
        if (m93484(view)) {
            int i3 = f99233 + 7;
            f99237 = i3 % 128;
            if (i3 % 2 == 0) {
                b.m93508(bVar);
                throw null;
            }
            if (b.m93508(bVar)) {
                f99233 = (f99237 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS) % 128;
                if (this.f99245.get(view) == null) {
                    this.f99245.put(view, this);
                    mo90781(new JSONObject(), view, (Object) null);
                    return;
                } else {
                    if (b.m93507(bVar)) {
                        mo90781(new JSONObject(), view, (Object) null);
                        f99237 = (f99233 + 101) % 128;
                        return;
                    }
                    return;
                }
            }
            ArrayList<WebView> arrayList = new ArrayList();
            C13269kd.m93283(view, WebView.class, false, b.m93518(bVar), b.m93529(bVar), b.m93525(bVar), arrayList);
            if (view instanceof WebView) {
                arrayList.add((WebView) view);
            }
            for (WebView webView : arrayList) {
                if (this.f99245.get(webView) == null) {
                    int i4 = f99233 + 63;
                    f99237 = i4 % 128;
                    if (i4 % 2 == 0) {
                        webView.getClass().getName().startsWith(b.m93509(bVar));
                        throw null;
                    }
                    if (webView.getClass().getName().startsWith(b.m93509(bVar))) {
                        C12997aa c12997aa = new C12997aa();
                        this.f99247.put(webView, c12997aa);
                        c12997aa.m90783(b.m93511(bVar), TextUtils.isEmpty(b.m93506(bVar)) ? null : Arrays.asList(b.m93506(bVar).split(m93488("稺閏", (ViewConfiguration.getLongPressTimeout() >> 16) + 1).intern())), b.m93502(bVar), b.m93504(bVar), b.m93503(bVar));
                        c12997aa.m93396(m93487());
                        c12997aa.m90788(webView);
                        c12997aa.m90786(Integer.toHexString(webView.hashCode()));
                        this.f99245.put(webView, this);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ void m93494(C13284z c13284z, List list) {
        int i3 = f99233 + 25;
        f99237 = i3 % 128;
        int i4 = i3 % 2;
        c13284z.m93495((List<View>) list);
        if (i4 == 0) {
            throw null;
        }
        f99233 = (f99237 + 105) % 128;
    }

    /* JADX INFO: renamed from: ﾇ */
    private void m93495(List<View> list) {
        int i3 = 0;
        while (i3 < list.size()) {
            f99233 = (f99237 + 45) % 128;
            m93493(list.get(i3), this.f99241);
            i3++;
            f99237 = (f99233 + 95) % 128;
        }
        f99237 = (f99233 + 95) % 128;
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ b m93496(C13284z c13284z) {
        int i3 = f99237;
        f99233 = (i3 + 71) % 128;
        b bVar = c13284z.f99241;
        int i4 = i3 + 17;
        f99233 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 70 / 0;
        }
        return bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002a, code lost:
    
        if ((r5 % 2) == 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002c, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002e, code lost:
    
        r0 = java.util.Arrays.asList(r5.split(m93488("㘟㓝翿ꪵ", 3 - (android.view.ViewConfiguration.getLongPressTimeout() >> 16)).intern()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004d, code lost:
    
        if (r0.size() > 3) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004f, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0069, code lost:
    
        return android.text.TextUtils.join(m93488("ퟁ挙", (android.view.ViewConfiguration.getScrollBarSize() >> 8) + 1).intern(), r0.subList(0, 3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0016, code lost:
    
        if ((!android.text.TextUtils.isEmpty(r5)) != true) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001d, code lost:
    
        if (android.text.TextUtils.isEmpty(r5) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        r5 = com.json.adqualitysdk.sdk.p209i.C13284z.f99233 + 71;
        com.json.adqualitysdk.sdk.p209i.C13284z.f99237 = r5 % 128;
     */
    /* JADX INFO: renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String m93497(String str) {
        int i3 = f99233 + 43;
        f99237 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 38 / 0;
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13279u
    /* JADX INFO: renamed from: ｋ */
    protected final /* synthetic */ String mo90785(Activity activity) {
        int i3 = f99233 + 43;
        f99237 = i3 % 128;
        if (i3 % 2 != 0) {
            return m93491();
        }
        m93491();
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    final void m93498(JSONObject jSONObject, InterfaceC13224il interfaceC13224il) {
        this.f99241 = new b(jSONObject);
        this.f99244 = interfaceC13224il;
        f99233 = (f99237 + 89) % 128;
    }

    /* JADX INFO: renamed from: ﾇ */
    public final void m93499(final View view) {
        int i3 = f99233 + 57;
        f99237 = i3 % 128;
        try {
            if (i3 % 2 == 0) {
                throw null;
            }
            if (this.f99239 == null) {
                this.f99239 = Class.forName(b.m93521(this.f99241));
            }
            final Activity activityMo93011 = AbstractC13240ja.m93009().mo93011();
            if (activityMo93011 == null) {
                return;
            }
            if (!b.m93533(this.f99241).isEmpty()) {
                f99233 = (f99237 + 67) % 128;
                Activity activityM93279 = C13269kd.m93279(view);
                if (activityM93279 != null) {
                    int i4 = f99237 + 51;
                    f99233 = i4 % 128;
                    if (i4 % 2 != 0) {
                        int i5 = 50 / 0;
                        if (b.m93533(this.f99241).contains(activityM93279.getClass().getName())) {
                            return;
                        }
                    } else if (b.m93533(this.f99241).contains(activityM93279.getClass().getName())) {
                        return;
                    }
                }
            }
            C13278t.m93381(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.z.5
                @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                /* JADX INFO: renamed from: ｋ */
                public final void mo90808() {
                    C13284z.m93481(C13284z.this).clear();
                    C13284z.m93489(activityMo93011, view, C13284z.m93490(C13284z.this), b.m93518(C13284z.m93496(C13284z.this)), b.m93529(C13284z.m93496(C13284z.this)), b.m93525(C13284z.m93496(C13284z.this)), C13284z.m93481(C13284z.this));
                    if (C13269kd.m93286(view, C13284z.m93490(C13284z.this), null, b.m93529(C13284z.m93496(C13284z.this)), b.m93525(C13284z.m93496(C13284z.this)))) {
                        C13284z.m93481(C13284z.this).add(view);
                    }
                    final ArrayList arrayList = new ArrayList(C13284z.m93481(C13284z.this));
                    if (b.m93513(C13284z.m93496(C13284z.this))) {
                        C13278t.m93386(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.z.5.1
                            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                            /* JADX INFO: renamed from: ｋ */
                            public final void mo90808() {
                                C13284z.m93494(C13284z.this, arrayList);
                            }
                        });
                    } else {
                        C13284z.m93494(C13284z.this, arrayList);
                    }
                }
            });
        } catch (Throwable th) {
            String strIntern = m93488("꼩ଋ蟘\udc41桝\uf190柝⮑떳딏\uf1b8搎廒宐", 14 - TextUtils.getTrimmedLength("")).intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m93488("ꔶ\uf476䰩㳘쭯㴩轛⯶ꐶ槬\ue739펻륏컣鰛㠋ϋ鞻硬鏁", 20 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))).intern());
            sb.append(b.m93521(this.f99241));
            sb.append(m93488("\uf745걘樁⣶", 3 - KeyEvent.keyCodeFromString("")).intern());
            sb.append(th.getLocalizedMessage());
            C13270l.m93301(strIntern, sb.toString());
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    final void m93500() {
        m93396((InterfaceC13275q) null);
        C13241jb.m93026().m93029(this.f99243);
        HashSet hashSet = new HashSet(this.f99242.keySet());
        this.f99242.clear();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            f99237 = (f99233 + 1) % 128;
            ((View) it.next()).removeOnLayoutChangeListener(this.f99246);
            f99233 = (f99237 + 67) % 128;
        }
    }
}
