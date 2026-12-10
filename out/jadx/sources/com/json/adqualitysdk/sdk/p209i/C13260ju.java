package com.json.adqualitysdk.sdk.p209i;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.TrafficStats;
import android.net.wifi.SupplicantState;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.support.v4.media.session.PlaybackStateCompat;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import android.widget.ExpandableListView;
import com.json.InterfaceC13347c3;
import io.appmetrica.analytics.BuildConfig;
import java.io.UnsupportedEncodingException;
import okhttp3.internal.http2.Settings;
import okhttp3.internal.p420ws.WebSocketProtocol;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ju */
/* JADX INFO: loaded from: classes8.dex */
public final class C13260ju {

    /* JADX INFO: renamed from: ﭖ */
    private static int f98963 = 1;

    /* JADX INFO: renamed from: ﮐ */
    private static boolean f98964;

    /* JADX INFO: renamed from: ﱟ */
    private static boolean f98965;

    /* JADX INFO: renamed from: ﱡ */
    private static int f98966;

    /* JADX INFO: renamed from: ﺙ */
    private static int f98967;

    /* JADX INFO: renamed from: ﻏ */
    private static char[] f98968;

    /* JADX INFO: renamed from: ﻐ */
    private static int f98969;

    /* JADX INFO: renamed from: ﻛ */
    private static JSONObject f98970;

    /* JADX INFO: renamed from: ｋ */
    private static char f98971;

    /* JADX INFO: renamed from: ﾇ */
    private static JSONObject f98972;

    /* JADX INFO: renamed from: ﾒ */
    private static long f98973;

    static {
        m93176();
        f98972 = null;
        f98963 = (f98966 + 3) % 128;
    }

    /* JADX INFO: renamed from: ﱟ */
    private static JSONObject m93159() {
        int i3 = f98963 + 37;
        f98966 = i3 % 128;
        if (i3 % 2 == 0) {
            return C13263jx.m93199(m93161());
        }
        int i4 = 29 / 0;
        return C13263jx.m93199(m93161());
    }

    /* JADX INFO: renamed from: ﱡ */
    private static synchronized JSONObject m93160() {
        JSONObject jSONObject;
        try {
            f98966 = (f98963 + 89) % 128;
            if (f98972 == null) {
                JSONObject jSONObject2 = new JSONObject();
                f98972 = jSONObject2;
                try {
                    jSONObject2.put(m93168("啾瘭ﾭ䋗", "뻂", "暪ഔﱸ䂣", (char) (41980 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))), TextUtils.getTrimmedLength("") + 2014123110).intern(), -1);
                    f98972.put(m93168("啾瘭ﾭ䋗", "釜", "핗꾎胩ﰕ", (char) (5504 - (ViewConfiguration.getTapTimeout() >> 16)), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) - 374370603).intern(), -1);
                    f98966 = (f98963 + 107) % 128;
                } catch (JSONException unused) {
                }
            }
            jSONObject = f98972;
            int i3 = f98966 + 107;
            f98963 = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ﻏ */
    private static synchronized JSONObject m93161() {
        JSONObject jSONObject;
        int i3 = (f98963 + InterfaceC13347c3.d.b.f99513d) % 128;
        f98966 = i3;
        jSONObject = f98970;
        f98963 = (i3 + 29) % 128;
        return jSONObject;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static int m93162() {
        f98963 = (f98966 + BuildConfig.API_LEVEL) % 128;
        int iOptInt = m93169().optInt(m93168("啾瘭ﾭ䋗", "釜", "핗꾎胩ﰕ", (char) ((ViewConfiguration.getTouchSlop() >> 8) + 5504), View.resolveSize(0, 0) - 374370603).intern());
        f98966 = (f98963 + 61) % 128;
        return iOptInt;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static void m93163(int i3, int i4) {
        if (i3 > 0) {
            int i5 = f98966;
            f98963 = (i5 + 119) % 128;
            if (i4 > 0) {
                f98963 = (i5 + 47) % 128;
                try {
                    JSONObject jSONObjectM93160 = m93160();
                    jSONObjectM93160.put(m93168("啾瘭ﾭ䋗", "뻂", "暪ഔﱸ䂣", (char) (41980 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)), (ViewConfiguration.getScrollBarSize() >> 8) + 2014123110).intern(), i4);
                    jSONObjectM93160.put(m93168("啾瘭ﾭ䋗", "釜", "핗꾎胩ﰕ", (char) (TextUtils.getOffsetBefore("", 0) + 5504), (-374370603) - (ViewConfiguration.getJumpTapTimeout() >> 16)).intern(), i3);
                } catch (Throwable th) {
                    C13270l.m93303(m93181(null, null, (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + WebSocketProtocol.PAYLOAD_SHORT, "\u0089\u0088\u0084\u0087\u0086\u0082\u0085\u0084\u0083\u0082\u0081").intern(), m93181(null, null, 127 - (ViewConfiguration.getLongPressTimeout() >> 16), "\u0082\u0097\u0084\u0089\u008d\u008e\u0082\u0082\u008b\u0085\u0089\u008d\u008f\u008e\u0084\u0087\u0087\u0082\u0089\u008d\u008b\u008c\u008b\u008b\u008a").intern(), th);
                    return;
                }
            }
        }
        int i6 = f98966 + InterfaceC13347c3.d.b.f99513d;
        f98963 = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 99 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    public static synchronized void m93164(Activity activity) {
        int i3 = f98963;
        int i4 = i3 + 83;
        f98966 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
        if (activity != null) {
            f98966 = (i3 + 61) % 128;
            m93165(activity.getApplicationContext());
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    private static synchronized void m93165(Context context) {
        f98963 = (f98966 + 117) % 128;
        if (context != null) {
            try {
                WindowManager windowManager = (WindowManager) context.getSystemService(m93168("啾瘭ﾭ䋗", "鐬잤鄵ɸ㌾ꘖ", "\ue469悄蠆磆", (char) (TextUtils.lastIndexOf("", '0', 0) + 50825), Drawable.resolveOpacity(0, 0)).intern());
                if (windowManager != null && Build.VERSION.SDK_INT >= 30) {
                    try {
                        Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
                        if (bounds != null) {
                            m93163(bounds.height(), bounds.width());
                            f98963 = (f98966 + 101) % 128;
                            return;
                        }
                    } catch (Throwable th) {
                        C13270l.m93303(m93181(null, null, 127 - View.MeasureSpec.getSize(0), "\u0089\u0088\u0084\u0087\u0086\u0082\u0085\u0084\u0083\u0082\u0081").intern(), m93168("啾瘭ﾭ䋗", "㹒\uf6f8뜙禚㼐ꬽ懦륰スⵌ齙댥\ue471䏡泀욖圈翑嘤ﰪ嗅럝ং͊ⳅ칶淈좸侎\u17ebյⷽਿ姵ᐔ櫉\ueb4b䦷澠Δ쏘僠ӷ⁎펷⻈蚩쩡", "\uf0e4\ue331㯬⑂", (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1), ExpandableListView.getPackedPositionGroup(0L)).intern(), th);
                    }
                    throw th;
                }
                Resources resources = context.getResources();
                if (resources != null) {
                    m93177(resources.getDisplayMetrics());
                }
            } catch (Throwable th2) {
                C13270l.m93303(m93181(null, null, 126 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), "\u0089\u0088\u0084\u0087\u0086\u0082\u0085\u0084\u0083\u0082\u0081").intern(), m93181(null, null, (-16777089) - Color.rgb(0, 0, 0), "\u0087\u0096\u0082\u0087\u008e\u008c\u0085\u008d\u0095\u008c\u008b\u0094\u008d\u0089\u0085\u0084\u008b\u0087\u0082\u0093\u0092\u0091\u0088\u0090\u0089\u0084\u0081\u008d\u008f\u008e\u0084\u0087\u0087\u0082\u008f\u008d\u008e\u0084\u008d\u008b\u008c\u008b\u008b\u008a").intern(), th2);
            }
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    public static void m93166(Context context, JSONObject jSONObject) {
        String strIntern;
        boolean z2;
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService(m93181(null, null, MotionEvent.axisFromString("") + 128, "\u0092\u0087\u0084\u0083\u0084\u0087\u0085\u0091").intern());
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            jSONObject.put(m93181(null, null, 128 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), "\u0083\u0091\u0095\u0095").intern(), memoryInfo.availMem / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
            jSONObject.put(m93168("啾瘭ﾭ䋗", "ᖨ\uf85f智常", "\uddcdồ\ueb9d䙘", (char) (KeyEvent.getDeadChar(0, 0) + 22763), ExpandableListView.getPackedPositionType(0L)).intern(), memoryInfo.threshold / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
            if (memoryInfo.lowMemory) {
                int i3 = f98966 + 67;
                f98963 = i3 % 128;
                if (i3 % 2 == 0) {
                    strIntern = m93168("啾瘭ﾭ䋗", "炰ッ\udb43ⴳ", "ꝃ纽䦑켷", (char) (14493 << View.MeasureSpec.makeMeasureSpec(0, 0)), View.MeasureSpec.makeMeasureSpec(0, 0)).intern();
                    z2 = memoryInfo.lowMemory;
                } else {
                    strIntern = m93168("啾瘭ﾭ䋗", "炰ッ\udb43ⴳ", "ꝃ纽䦑켷", (char) (View.MeasureSpec.makeMeasureSpec(0, 0) + 14153), View.MeasureSpec.makeMeasureSpec(0, 0)).intern();
                    z2 = memoryInfo.lowMemory;
                }
                jSONObject.put(strIntern, z2);
            }
            jSONObject.put(m93181(null, null, TextUtils.indexOf((CharSequence) "", '0', 0) + 128, "\u0087\u0087\u0095\u0095").intern(), memoryInfo.totalMem / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
            f98963 = (f98966 + 87) % 128;
        } catch (Throwable th) {
            String strIntern2 = m93181(null, null, TextUtils.indexOf("", "") + 127, "\u0089\u0088\u0084\u0087\u0086\u0082\u0085\u0084\u0083\u0082\u0081").intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m93168("啾瘭ﾭ䋗", "Ӊ䛿閭⥫鷕饆굜唜鉓랷놞┆ﵒ\ue785量㉬睩ᙄ芸\ue2adﯴີ쬗\uf0b0쭻逖\uf112ﮂ", "ꅿꧭ䣑\udf23", (char) (9032 - View.combineMeasuredStates(0, 0)), KeyEvent.normalizeMetaState(0)).intern());
            sb.append(th.getLocalizedMessage());
            C13270l.m93301(strIntern2, sb.toString());
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    public static void m93167(JSONObject jSONObject) {
        int i3 = f98963 + 35;
        f98966 = i3 % 128;
        try {
            jSONObject.put(i3 % 2 != 0 ? m93168("啾瘭ﾭ䋗", "\ud822ݙ喡⛶", "╯腲윹됩", (char) ((ViewConfiguration.getJumpTapTimeout() + 45) * 10740), (Process.getThreadPriority(1) * 87) / 107).intern() : m93168("啾瘭ﾭ䋗", "\ud822ݙ喡⛶", "╯腲윹됩", (char) (10695 - (ViewConfiguration.getJumpTapTimeout() >> 16)), (Process.getThreadPriority(0) + 20) >> 6).intern(), m93169());
            f98963 = (f98966 + 75) % 128;
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m93168(String str, String str2, String str3, char c3, int i3) {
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
                        cArr6[i8] = (char) (((((long) (c5 ^ cArr2[i8])) ^ f98973) ^ ((long) f98969)) ^ ((long) f98971));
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

    /* JADX INFO: renamed from: ﻛ */
    private static JSONObject m93169() {
        int i3 = f98966 + 59;
        f98963 = i3 % 128;
        if (i3 % 2 != 0) {
            return C13263jx.m93199(m93160());
        }
        C13263jx.m93199(m93160());
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    public static void m93170(Application application) {
        int i3 = f98963;
        f98966 = (i3 + 125) % 128;
        if (application != null) {
            int i4 = i3 + 5;
            f98966 = i4 % 128;
            int i5 = i4 % 2;
            m93165(application.getApplicationContext());
            if (i5 != 0) {
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    public static void m93171(Context context, JSONObject jSONObject) {
        f98963 = (f98966 + 91) % 128;
        try {
            if (C13259jt.m93154(context, m93168("啾瘭ﾭ䋗", "挝룱ㆎ偊唚ﵒ⒢\ue546갧埀ኒ\ude3bᾇ\uf644䰛\uedcd枭ṣ왪栝၃\uf4bdڷ貸너긯\ueb0f\ud955됂\uf85f൩蜦\ueb72ୋ汣࣑", "囒\uedc3ﻗ컖", (char) View.MeasureSpec.getMode(0), ViewConfiguration.getPressedStateDuration() >> 16).intern())) {
                WifiInfo connectionInfo = ((WifiManager) context.getSystemService(m93168("啾瘭ﾭ䋗", "钻\ue765₎\ud8ae", "\uefd3Ζꕒ젵", (char) (ExpandableListView.getPackedPositionGroup(0L) + 13733), TextUtils.indexOf("", "")).intern())).getConnectionInfo();
                jSONObject.put(m93168("啾瘭ﾭ䋗", "薘ﭬ谠\uf5ed", "貶\uea8c嶑ᅭ", (char) (KeyEvent.getDeadChar(0, 0) + 27997), MotionEvent.axisFromString("") + 1).intern(), connectionInfo.getSupplicantState());
                if (connectionInfo.getSupplicantState() == SupplicantState.COMPLETED) {
                    f98963 = (f98966 + 73) % 128;
                    jSONObject.put(m93181(null, null, (ViewConfiguration.getFadingEdgeLength() >> 16) + 127, "\u0089\u008b\u0094\u0098").intern(), connectionInfo.getRssi());
                    jSONObject.put(m93181(null, null, TextUtils.indexOf((CharSequence) "", '0', 0) + 128, "\u0090\u0089\u0094\u0098").intern(), connectionInfo.getLinkSpeed());
                }
            }
            int i3 = f98963 + 99;
            f98966 = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
        } catch (Throwable th) {
            C13270l.m93303(m93181(null, null, 126 - MotionEvent.axisFromString(""), "\u0089\u0088\u0084\u0087\u0086\u0082\u0085\u0084\u0083\u0082\u0081").intern(), m93181(null, null, 127 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), "\u0087\u008e\u0082\u0083\u0082\u008d\u008c\u0087\u008d\u008c\u0094\u008e\u0084\u008d\u0084\u0094\u0084\u0098\u008d\u008f\u008e\u0084\u009a\u009a\u0091\u008d\u008b\u008c\u008b\u008b\u008a").intern(), th);
        }
    }

    /* JADX INFO: renamed from: ｋ */
    private static int m93172() {
        f98963 = (f98966 + 83) % 128;
        int iOptInt = m93169().optInt(m93168("啾瘭ﾭ䋗", "뻂", "暪ഔﱸ䂣", (char) (41980 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))), 2014123109 - TextUtils.indexOf((CharSequence) "", '0')).intern());
        int i3 = f98966 + 101;
        f98963 = i3 % 128;
        if (i3 % 2 != 0) {
            return iOptInt;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    public static void m93173(Context context, JSONObject jSONObject, boolean z2) {
        f98966 = (f98963 + 93) % 128;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(m93168("啾瘭ﾭ䋗", "䅱헿\udee8૪ማ겿\ue47e\ude44뿮虶廳맶", "㶤ꘁ橦㒔", (char) ((-1) - ((byte) KeyEvent.getModifierMetaStateMask())), ViewConfiguration.getScrollDefaultDelay() >> 16).intern());
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(m93168("啾瘭ﾭ䋗", "璟편쀯Ɵ㕤", "ꖏꑾ훐ꪘ", (char) (TextUtils.indexOf("", "") + 39126), (-794526043) - Gravity.getAbsoluteGravity(0, 0)).intern());
            NetworkInfo networkInfo = connectivityManager.getNetworkInfo(0);
            if (networkInfo != null) {
                jSONObject.put(m93168("啾瘭ﾭ䋗", "䭌\ue44e\ue930䨲", "㋨ﶛ伬瘤", (char) (9295 - View.combineMeasuredStates(0, 0)), Color.alpha(0)).intern(), networkInfo.getState());
                if (networkInfo.getState() == NetworkInfo.State.CONNECTED) {
                    f98963 = (f98966 + 85) % 128;
                    jSONObject.put(m93168("啾瘭ﾭ䋗", "겥䱂\ud950깛జ", "쁦袣膭৾", (char) (65153 - (ViewConfiguration.getFadingEdgeLength() >> 16)), (-1383554112) - (ViewConfiguration.getFadingEdgeLength() >> 16)).intern(), networkInfo.getType());
                    jSONObject.put(m93168("啾瘭ﾭ䋗", "쨇ﺏ욢\u0cd4", "뮩㣅볢䮈", (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 35005), TextUtils.indexOf("", "")).intern(), networkInfo.getTypeName());
                    jSONObject.put(m93168("啾瘭ﾭ䋗", "⏊䏭돔빺Õ", "㑔쵑諵钾", (char) (ExpandableListView.getPackedPositionChild(0L) + 48779), KeyEvent.getDeadChar(0, 0) - 171093708).intern(), networkInfo.getSubtype());
                    jSONObject.put(m93181(null, null, ExpandableListView.getPackedPositionGroup(0L) + 127, "\u0090\u0089\u0099\u0095").intern(), networkInfo.getSubtypeName());
                    jSONObject.put(m93168("啾瘭ﾭ䋗", "\uda37앫㛰\udc58", "孜淡ᩳ齙", (char) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 22810), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern(), telephonyManager.getNetworkOperator());
                    jSONObject.put(m93181(null, null, 126 - TextUtils.indexOf((CharSequence) "", '0', 0), "\u008e\u008c\u0099\u0095").intern(), telephonyManager.getNetworkOperatorName());
                    jSONObject.put(m93168("啾瘭ﾭ䋗", "藌䧘㴚ㄎ", "譺軫प绐", (char) (TextUtils.indexOf("", "", 0, 0) + 53257), KeyEvent.normalizeMetaState(0)).intern(), telephonyManager.getNetworkCountryIso());
                    if (z2) {
                        f98963 = (f98966 + 43) % 128;
                        jSONObject.put(m93168("啾瘭ﾭ䋗", "ｨ䦢♼랳", "ᆜ덝虤雱", (char) ((KeyEvent.getMaxKeyCode() >> 16) + 61830), View.MeasureSpec.makeMeasureSpec(0, 0)).intern(), telephonyManager.getSimOperator());
                        jSONObject.put(m93181(null, null, TextUtils.indexOf("", "") + 127, "\u008e\u0089\u0099\u0095").intern(), telephonyManager.getSimOperatorName());
                    }
                }
            }
        } catch (Throwable th) {
            C13270l.m93303(m93181(null, null, View.resolveSize(0, 0) + 127, "\u0089\u0088\u0084\u0087\u0086\u0082\u0085\u0084\u0083\u0082\u0081").intern(), m93168("啾瘭ﾭ䋗", "㦃鈥昘俖Ѥ\u0081\ue0f1໎Ꞵ꿬㱟㣦獁쥞\ued78\u0091⣿뾄ᘯ囃鮐ᕐ\u1759\ue75b쀾䉷\uf3b0殸ᭉ읙뜯策ƫ", "璢䃺꠹꽝", (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1), 960559732 - Color.red(0)).intern(), th);
        }
    }

    /* JADX INFO: renamed from: ｋ */
    public static void m93174(Intent intent) {
        int intExtra;
        JSONObject jSONObject = new JSONObject();
        if (intent != null) {
            try {
                int intExtra2 = -1;
                jSONObject.put(m93181(null, null, (ViewConfiguration.getTapTimeout() >> 16) + 127, "\u0088\u0090\u0087\u0099").intern(), intent.hasExtra(m93181(null, null, 127 - Color.blue(0), "\u009a\u0082\u008f\u008f\u009b\u0088\u0090").intern()) ? intent.getIntExtra(m93181(null, null, KeyEvent.getDeadChar(0, 0) + 127, "\u009a\u0082\u008f\u008f\u009b\u0088\u0090").intern(), -1) : -1);
                if (intent.hasExtra(m93168("啾瘭ﾭ䋗", "謋普酪쏬\uf52f", "\uf817ᇷ⛞妘", (char) ((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 38950), Color.argb(0, 0, 0, 0) - 569247752).intern())) {
                    int i3 = f98963 + 93;
                    f98966 = i3 % 128;
                    intExtra = intent.getIntExtra(i3 % 2 != 0 ? m93168("啾瘭ﾭ䋗", "謋普酪쏬\uf52f", "\uf817ᇷ⛞妘", (char) (38951 % TextUtils.indexOf((CharSequence) "", '#')), (-569247753) - TextUtils.lastIndexOf("", 'Z', 1, 0)).intern() : m93168("啾瘭ﾭ䋗", "謋普酪쏬\uf52f", "\uf817ᇷ⛞妘", (char) (TextUtils.indexOf((CharSequence) "", '0') + 38951), (-569247753) - TextUtils.lastIndexOf("", '0', 0, 0)).intern(), -1);
                    f98966 = (f98963 + 95) % 128;
                } else {
                    intExtra = -1;
                }
                if (intent.hasExtra(m93168("啾瘭ﾭ䋗", "\ud82bⅷ顀鱴뢁", "㪐⣆\ue0b8궸", (char) (47328 - TextUtils.getOffsetAfter("", 0)), ExpandableListView.getPackedPositionChild(0L) - 1205287365).intern())) {
                    int i4 = f98966 + 89;
                    f98963 = i4 % 128;
                    intExtra2 = intent.getIntExtra(i4 % 2 == 0 ? m93168("啾瘭ﾭ䋗", "\ud82bⅷ顀鱴뢁", "㪐⣆\ue0b8궸", (char) (47328 - (TypedValue.complexToFraction(1, 1.0f, 1.0f) > 1.0f ? 1 : (TypedValue.complexToFraction(1, 1.0f, 1.0f) == 1.0f ? 0 : -1))), (-1205287366) >>> TextUtils.getOffsetAfter("", 1)).intern() : m93168("啾瘭ﾭ䋗", "\ud82bⅷ顀鱴뢁", "㪐⣆\ue0b8궸", (char) ((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 47328), (-1205287366) - TextUtils.getOffsetAfter("", 0)).intern(), -1);
                }
                jSONObject.put(m93168("啾瘭ﾭ䋗", "௹㖒ꜭ춏", "ⰼ\ue41a\ue371\uf7f5", (char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 62946), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern(), Math.round((intExtra * 100.0f) / intExtra2));
                f98963 = (f98966 + 123) % 128;
                f98966 = (f98963 + InterfaceC13347c3.d.b.f99518i) % 128;
            } catch (Throwable th) {
                String strIntern = m93181(null, null, (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + WebSocketProtocol.PAYLOAD_SHORT, "\u0089\u0088\u0084\u0087\u0086\u0082\u0085\u0084\u0083\u0082\u0081").intern();
                StringBuilder sb = new StringBuilder();
                sb.append(m93168("啾瘭ﾭ䋗", "뽬ᑓ褐㒦럡뀷\ueeb2姾Ǖ\uf225ꅿ⊂\ue77d㎭\ue7f7\udd2b땢闫㗄ꀎꀶ\uec5b⯽\ue98d玏ꗡ㶨鳪ᏹɗ⊋ꤧ톔⊴는䵠踷", "؇掕භֆ", (char) Color.green(0), View.getDefaultSize(0, 0) - 1218210554).intern());
                sb.append(th.getLocalizedMessage());
                C13270l.m93301(strIntern, sb.toString());
            }
        } else {
            f98966 = (f98963 + InterfaceC13347c3.d.b.f99518i) % 128;
        }
        m93182(jSONObject);
    }

    /* JADX INFO: renamed from: ｋ */
    public static void m93175(JSONObject jSONObject) {
        f98963 = (f98966 + 21) % 128;
        JSONObject jSONObjectM93159 = m93159();
        if (jSONObjectM93159 != null) {
            C13263jx.m93210(jSONObject, jSONObjectM93159);
            f98966 = (f98963 + 113) % 128;
        }
        int i3 = f98963 + 7;
        f98966 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    static void m93176() {
        f98973 = 4816599446973142398L;
        f98969 = 0;
        f98971 = (char) 0;
        f98964 = true;
        f98965 = true;
        f98967 = 62;
        f98968 = new char[]{130, 163, 180, 167, 161, 147, 178, 170, 177, 131, 176, 173, '^', 172, 165, 174, 159, 183, 139, 164, 171, 182, 184, 181, 160, 162, 179};
    }

    /* JADX INFO: renamed from: ﾇ */
    private static void m93177(DisplayMetrics displayMetrics) {
        f98966 = (f98963 + 95) % 128;
        if (displayMetrics != null) {
            m93163(displayMetrics.heightPixels, displayMetrics.widthPixels);
            f98963 = (f98966 + 27) % 128;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    public static void m93178(JSONObject jSONObject) {
        try {
            long totalRxBytes = TrafficStats.getTotalRxBytes();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (totalRxBytes != -1) {
                f98966 = (f98963 + 81) % 128;
                long totalRxBytes2 = TrafficStats.getTotalRxBytes();
                jSONObject.put(m93181(null, null, 126 - TextUtils.lastIndexOf("", '0', 0, 0), "\u0090\u0089\u0098\u008e").intern(), Math.round((totalRxBytes2 - totalRxBytes) * (1000.0f / (jCurrentTimeMillis2 - jCurrentTimeMillis))));
                jSONObject.put(m93181(null, null, (ViewConfiguration.getPressedStateDuration() >> 16) + 127, "\u0096\u008b\u0098\u008e").intern(), totalRxBytes2);
            }
            f98963 = (f98966 + 73) % 128;
        } catch (Throwable th) {
            C13270l.m93303(m93181(null, null, TextUtils.getTrimmedLength("") + 127, "\u0089\u0088\u0084\u0087\u0086\u0082\u0085\u0084\u0083\u0082\u0081").intern(), m93168("啾瘭ﾭ䋗", "陝㿋萋㥖ꨀ⏔遦䉃ὂ騕\ue2b2傏⨙矔萺領\u0013᭪㱊ꄦቜᤩ뭺㥤旐峡ﺙ凛ộ렫쁕\uf8ac촃ᄔ㛒", "\ufe6d極䥕鸴", (char) (1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))), Color.alpha(0) + 1432974846).intern(), th);
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    public static boolean m93179(int i3, int i4) {
        int i5 = (f98963 + 7) % 128;
        f98966 = i5;
        if (i3 < 0 || i4 < 0) {
            return false;
        }
        f98963 = (i5 + 33) % 128;
        return i3 <= m93172() && i4 <= m93162();
    }

    /* JADX INFO: renamed from: ﾒ */
    public static String m93180() {
        f98966 = (f98963 + 113) % 128;
        String str = Build.VERSION.RELEASE;
        f98963 = (f98966 + 113) % 128;
        return str;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m93181(String str, int[] iArr, int i3, String str2) throws UnsupportedEncodingException {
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
                char[] cArr2 = f98968;
                int i4 = f98967;
                if (f98965) {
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
                if (f98964) {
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
    private static synchronized void m93182(JSONObject jSONObject) {
        int i3 = f98966;
        f98970 = jSONObject;
        int i4 = i3 + 97;
        f98963 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }
}
