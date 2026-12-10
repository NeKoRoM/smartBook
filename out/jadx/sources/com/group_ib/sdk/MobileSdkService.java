package com.group_ib.sdk;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.provider.Settings;
import android.webkit.CookieManager;
import android.webkit.WebView;
import com.json.C13832nb;
import com.json.C14170v8;
import com.unity3d.services.UnityAdsConstants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.impl.C23480G2;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class MobileSdkService extends Service implements C12534f1.b {

    /* JADX INFO: renamed from: O */
    public static final String f94126O = C12508a0.m88981b(6);

    /* JADX INFO: renamed from: b */
    public final BinderC12504b f94141b = new BinderC12504b();

    /* JADX INFO: renamed from: c */
    public Thread f94142c = null;

    /* JADX INFO: renamed from: d */
    public Looper f94143d = null;

    /* JADX INFO: renamed from: f */
    public ExecutorC12506d f94144f = null;

    /* JADX INFO: renamed from: g */
    public HandlerThread f94145g = null;

    /* JADX INFO: renamed from: h */
    public boolean f94146h = false;

    /* JADX INFO: renamed from: i */
    public boolean f94147i = false;

    /* JADX INFO: renamed from: j */
    public volatile HandlerC12586r f94148j = null;

    /* JADX INFO: renamed from: k */
    public final LinkedHashMap f94149k = new LinkedHashMap();

    /* JADX INFO: renamed from: l */
    public HandlerC12518c0 f94150l = null;

    /* JADX INFO: renamed from: m */
    public boolean f94151m = true;

    /* JADX INFO: renamed from: n */
    public C12603v0 f94152n = null;

    /* JADX INFO: renamed from: o */
    public final Handler f94153o = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: p */
    public final Object f94154p = new Object();

    /* JADX INFO: renamed from: q */
    public HandlerC12505c f94155q = null;

    /* JADX INFO: renamed from: r */
    public HandlerC12590s f94156r = null;

    /* JADX INFO: renamed from: s */
    public JSONObject f94157s = null;

    /* JADX INFO: renamed from: t */
    public C12543h0 f94158t = null;

    /* JADX INFO: renamed from: u */
    public JSONArray f94159u = null;

    /* JADX INFO: renamed from: v */
    public JSONArray f94160v = null;

    /* JADX INFO: renamed from: w */
    public JSONArray f94161w = null;

    /* JADX INFO: renamed from: x */
    public C12568m1 f94162x = null;

    /* JADX INFO: renamed from: y */
    public C12568m1 f94163y = null;

    /* JADX INFO: renamed from: z */
    public JSONArray f94164z = null;

    /* JADX INFO: renamed from: A */
    public JSONArray f94127A = null;

    /* JADX INFO: renamed from: B */
    public C12583q0 f94128B = null;

    /* JADX INFO: renamed from: C */
    public JSONObject f94129C = null;

    /* JADX INFO: renamed from: D */
    public JSONObject f94130D = null;

    /* JADX INFO: renamed from: E */
    public JSONArray f94131E = null;

    /* JADX INFO: renamed from: F */
    public JSONArray f94132F = null;

    /* JADX INFO: renamed from: G */
    public JSONArray f94133G = null;

    /* JADX INFO: renamed from: H */
    public String f94134H = null;

    /* JADX INFO: renamed from: I */
    public C12598u f94135I = null;

    /* JADX INFO: renamed from: J */
    public JSONArray f94136J = null;

    /* JADX INFO: renamed from: K */
    public JSONObject f94137K = null;

    /* JADX INFO: renamed from: L */
    public volatile String f94138L = null;

    /* JADX INFO: renamed from: M */
    public JSONArray f94139M = null;

    /* JADX INFO: renamed from: N */
    public C12568m1 f94140N = null;

    /* JADX INFO: renamed from: com.group_ib.sdk.MobileSdkService$a */
    /* JADX INFO: loaded from: classes6.dex */
    public static /* synthetic */ class C12503a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f94165a;

        static {
            int[] iArr = new int[C12517c.b.values().length];
            f94165a = iArr;
            try {
                iArr[3] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f94165a[4] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f94165a[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f94165a[0] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f94165a[7] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f94165a[5] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f94165a[6] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: com.group_ib.sdk.MobileSdkService$b */
    public class BinderC12504b extends Binder {
        public BinderC12504b() {
        }
    }

    /* JADX INFO: renamed from: com.group_ib.sdk.MobileSdkService$c */
    /* JADX INFO: loaded from: classes12.dex */
    public class HandlerC12505c extends Handler {
        public HandlerC12505c() {
        }

        /* JADX INFO: renamed from: a */
        public final void m88977a() {
            removeMessages(0);
            removeMessages(1);
            if (getLooper().getThread().isAlive()) {
                sendEmptyMessage(1);
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m88978b(boolean z2) {
            removeMessages(0);
            removeMessages(1);
            if (getLooper().getThread().isAlive()) {
                if (z2) {
                    sendMessageAtFrontOfQueue(obtainMessage(2));
                } else {
                    sendEmptyMessage(0);
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:100:0x02d6 A[Catch: all -> 0x003d, Exception -> 0x0040, TryCatch #0 {Exception -> 0x0040, blocks: (B:16:0x0028, B:18:0x0037, B:23:0x0043, B:25:0x009d, B:27:0x00aa, B:29:0x00c9, B:30:0x00ed, B:32:0x00f5, B:33:0x0113, B:35:0x011b, B:36:0x0133, B:38:0x0158, B:39:0x0167, B:41:0x016f, B:43:0x0177, B:46:0x01a6, B:47:0x01af, B:49:0x01b6, B:51:0x01bc, B:53:0x01c0, B:55:0x01c8, B:56:0x01d8, B:58:0x01e0, B:59:0x01f0, B:60:0x01f5, B:62:0x01fb, B:63:0x0200, B:65:0x0207, B:66:0x020c, B:68:0x0214, B:70:0x021c, B:71:0x0225, B:72:0x022a, B:74:0x022e, B:76:0x0236, B:78:0x0242, B:79:0x0247, B:81:0x0253, B:82:0x0258, B:84:0x0264, B:85:0x0269, B:86:0x026e, B:88:0x0276, B:89:0x0286, B:91:0x028e, B:92:0x029e, B:94:0x02a6, B:95:0x02b6, B:97:0x02be, B:98:0x02ce, B:100:0x02d6, B:101:0x02ea, B:103:0x02f2, B:105:0x02fe, B:106:0x030e, B:108:0x0316, B:110:0x0322, B:111:0x0332, B:113:0x033a, B:115:0x0346, B:116:0x0356, B:118:0x035e, B:120:0x036a, B:122:0x0376, B:123:0x037b, B:124:0x0380, B:125:0x0385, B:127:0x038d, B:133:0x03c2, B:132:0x03b9, B:134:0x03c7, B:136:0x03cf, B:137:0x03f2, B:139:0x03f6, B:140:0x03fa, B:44:0x0191, B:45:0x019c), top: B:151:0x0028, outer: #2 }] */
        /* JADX WARN: Code duplicated, block: B:122:0x0376 A[Catch: all -> 0x003d, Exception -> 0x0040, TryCatch #0 {Exception -> 0x0040, blocks: (B:16:0x0028, B:18:0x0037, B:23:0x0043, B:25:0x009d, B:27:0x00aa, B:29:0x00c9, B:30:0x00ed, B:32:0x00f5, B:33:0x0113, B:35:0x011b, B:36:0x0133, B:38:0x0158, B:39:0x0167, B:41:0x016f, B:43:0x0177, B:46:0x01a6, B:47:0x01af, B:49:0x01b6, B:51:0x01bc, B:53:0x01c0, B:55:0x01c8, B:56:0x01d8, B:58:0x01e0, B:59:0x01f0, B:60:0x01f5, B:62:0x01fb, B:63:0x0200, B:65:0x0207, B:66:0x020c, B:68:0x0214, B:70:0x021c, B:71:0x0225, B:72:0x022a, B:74:0x022e, B:76:0x0236, B:78:0x0242, B:79:0x0247, B:81:0x0253, B:82:0x0258, B:84:0x0264, B:85:0x0269, B:86:0x026e, B:88:0x0276, B:89:0x0286, B:91:0x028e, B:92:0x029e, B:94:0x02a6, B:95:0x02b6, B:97:0x02be, B:98:0x02ce, B:100:0x02d6, B:101:0x02ea, B:103:0x02f2, B:105:0x02fe, B:106:0x030e, B:108:0x0316, B:110:0x0322, B:111:0x0332, B:113:0x033a, B:115:0x0346, B:116:0x0356, B:118:0x035e, B:120:0x036a, B:122:0x0376, B:123:0x037b, B:124:0x0380, B:125:0x0385, B:127:0x038d, B:133:0x03c2, B:132:0x03b9, B:134:0x03c7, B:136:0x03cf, B:137:0x03f2, B:139:0x03f6, B:140:0x03fa, B:44:0x0191, B:45:0x019c), top: B:151:0x0028, outer: #2 }] */
        /* JADX WARN: Code duplicated, block: B:136:0x03cf A[Catch: all -> 0x003d, Exception -> 0x0040, TryCatch #0 {Exception -> 0x0040, blocks: (B:16:0x0028, B:18:0x0037, B:23:0x0043, B:25:0x009d, B:27:0x00aa, B:29:0x00c9, B:30:0x00ed, B:32:0x00f5, B:33:0x0113, B:35:0x011b, B:36:0x0133, B:38:0x0158, B:39:0x0167, B:41:0x016f, B:43:0x0177, B:46:0x01a6, B:47:0x01af, B:49:0x01b6, B:51:0x01bc, B:53:0x01c0, B:55:0x01c8, B:56:0x01d8, B:58:0x01e0, B:59:0x01f0, B:60:0x01f5, B:62:0x01fb, B:63:0x0200, B:65:0x0207, B:66:0x020c, B:68:0x0214, B:70:0x021c, B:71:0x0225, B:72:0x022a, B:74:0x022e, B:76:0x0236, B:78:0x0242, B:79:0x0247, B:81:0x0253, B:82:0x0258, B:84:0x0264, B:85:0x0269, B:86:0x026e, B:88:0x0276, B:89:0x0286, B:91:0x028e, B:92:0x029e, B:94:0x02a6, B:95:0x02b6, B:97:0x02be, B:98:0x02ce, B:100:0x02d6, B:101:0x02ea, B:103:0x02f2, B:105:0x02fe, B:106:0x030e, B:108:0x0316, B:110:0x0322, B:111:0x0332, B:113:0x033a, B:115:0x0346, B:116:0x0356, B:118:0x035e, B:120:0x036a, B:122:0x0376, B:123:0x037b, B:124:0x0380, B:125:0x0385, B:127:0x038d, B:133:0x03c2, B:132:0x03b9, B:134:0x03c7, B:136:0x03cf, B:137:0x03f2, B:139:0x03f6, B:140:0x03fa, B:44:0x0191, B:45:0x019c), top: B:151:0x0028, outer: #2 }] */
        /* JADX WARN: Code duplicated, block: B:139:0x03f6 A[Catch: all -> 0x003d, Exception -> 0x0040, TryCatch #0 {Exception -> 0x0040, blocks: (B:16:0x0028, B:18:0x0037, B:23:0x0043, B:25:0x009d, B:27:0x00aa, B:29:0x00c9, B:30:0x00ed, B:32:0x00f5, B:33:0x0113, B:35:0x011b, B:36:0x0133, B:38:0x0158, B:39:0x0167, B:41:0x016f, B:43:0x0177, B:46:0x01a6, B:47:0x01af, B:49:0x01b6, B:51:0x01bc, B:53:0x01c0, B:55:0x01c8, B:56:0x01d8, B:58:0x01e0, B:59:0x01f0, B:60:0x01f5, B:62:0x01fb, B:63:0x0200, B:65:0x0207, B:66:0x020c, B:68:0x0214, B:70:0x021c, B:71:0x0225, B:72:0x022a, B:74:0x022e, B:76:0x0236, B:78:0x0242, B:79:0x0247, B:81:0x0253, B:82:0x0258, B:84:0x0264, B:85:0x0269, B:86:0x026e, B:88:0x0276, B:89:0x0286, B:91:0x028e, B:92:0x029e, B:94:0x02a6, B:95:0x02b6, B:97:0x02be, B:98:0x02ce, B:100:0x02d6, B:101:0x02ea, B:103:0x02f2, B:105:0x02fe, B:106:0x030e, B:108:0x0316, B:110:0x0322, B:111:0x0332, B:113:0x033a, B:115:0x0346, B:116:0x0356, B:118:0x035e, B:120:0x036a, B:122:0x0376, B:123:0x037b, B:124:0x0380, B:125:0x0385, B:127:0x038d, B:133:0x03c2, B:132:0x03b9, B:134:0x03c7, B:136:0x03cf, B:137:0x03f2, B:139:0x03f6, B:140:0x03fa, B:44:0x0191, B:45:0x019c), top: B:151:0x0028, outer: #2 }] */
        /* JADX WARN: Code duplicated, block: B:140:0x03fa A[Catch: all -> 0x003d, Exception -> 0x0040, TRY_LEAVE, TryCatch #0 {Exception -> 0x0040, blocks: (B:16:0x0028, B:18:0x0037, B:23:0x0043, B:25:0x009d, B:27:0x00aa, B:29:0x00c9, B:30:0x00ed, B:32:0x00f5, B:33:0x0113, B:35:0x011b, B:36:0x0133, B:38:0x0158, B:39:0x0167, B:41:0x016f, B:43:0x0177, B:46:0x01a6, B:47:0x01af, B:49:0x01b6, B:51:0x01bc, B:53:0x01c0, B:55:0x01c8, B:56:0x01d8, B:58:0x01e0, B:59:0x01f0, B:60:0x01f5, B:62:0x01fb, B:63:0x0200, B:65:0x0207, B:66:0x020c, B:68:0x0214, B:70:0x021c, B:71:0x0225, B:72:0x022a, B:74:0x022e, B:76:0x0236, B:78:0x0242, B:79:0x0247, B:81:0x0253, B:82:0x0258, B:84:0x0264, B:85:0x0269, B:86:0x026e, B:88:0x0276, B:89:0x0286, B:91:0x028e, B:92:0x029e, B:94:0x02a6, B:95:0x02b6, B:97:0x02be, B:98:0x02ce, B:100:0x02d6, B:101:0x02ea, B:103:0x02f2, B:105:0x02fe, B:106:0x030e, B:108:0x0316, B:110:0x0322, B:111:0x0332, B:113:0x033a, B:115:0x0346, B:116:0x0356, B:118:0x035e, B:120:0x036a, B:122:0x0376, B:123:0x037b, B:124:0x0380, B:125:0x0385, B:127:0x038d, B:133:0x03c2, B:132:0x03b9, B:134:0x03c7, B:136:0x03cf, B:137:0x03f2, B:139:0x03f6, B:140:0x03fa, B:44:0x0191, B:45:0x019c), top: B:151:0x0028, outer: #2 }] */
        /* JADX WARN: Code duplicated, block: B:49:0x01b6 A[Catch: all -> 0x003d, Exception -> 0x0040, TryCatch #0 {Exception -> 0x0040, blocks: (B:16:0x0028, B:18:0x0037, B:23:0x0043, B:25:0x009d, B:27:0x00aa, B:29:0x00c9, B:30:0x00ed, B:32:0x00f5, B:33:0x0113, B:35:0x011b, B:36:0x0133, B:38:0x0158, B:39:0x0167, B:41:0x016f, B:43:0x0177, B:46:0x01a6, B:47:0x01af, B:49:0x01b6, B:51:0x01bc, B:53:0x01c0, B:55:0x01c8, B:56:0x01d8, B:58:0x01e0, B:59:0x01f0, B:60:0x01f5, B:62:0x01fb, B:63:0x0200, B:65:0x0207, B:66:0x020c, B:68:0x0214, B:70:0x021c, B:71:0x0225, B:72:0x022a, B:74:0x022e, B:76:0x0236, B:78:0x0242, B:79:0x0247, B:81:0x0253, B:82:0x0258, B:84:0x0264, B:85:0x0269, B:86:0x026e, B:88:0x0276, B:89:0x0286, B:91:0x028e, B:92:0x029e, B:94:0x02a6, B:95:0x02b6, B:97:0x02be, B:98:0x02ce, B:100:0x02d6, B:101:0x02ea, B:103:0x02f2, B:105:0x02fe, B:106:0x030e, B:108:0x0316, B:110:0x0322, B:111:0x0332, B:113:0x033a, B:115:0x0346, B:116:0x0356, B:118:0x035e, B:120:0x036a, B:122:0x0376, B:123:0x037b, B:124:0x0380, B:125:0x0385, B:127:0x038d, B:133:0x03c2, B:132:0x03b9, B:134:0x03c7, B:136:0x03cf, B:137:0x03f2, B:139:0x03f6, B:140:0x03fa, B:44:0x0191, B:45:0x019c), top: B:151:0x0028, outer: #2 }] */
        /* JADX WARN: Code duplicated, block: B:51:0x01bc A[Catch: all -> 0x003d, Exception -> 0x0040, TryCatch #0 {Exception -> 0x0040, blocks: (B:16:0x0028, B:18:0x0037, B:23:0x0043, B:25:0x009d, B:27:0x00aa, B:29:0x00c9, B:30:0x00ed, B:32:0x00f5, B:33:0x0113, B:35:0x011b, B:36:0x0133, B:38:0x0158, B:39:0x0167, B:41:0x016f, B:43:0x0177, B:46:0x01a6, B:47:0x01af, B:49:0x01b6, B:51:0x01bc, B:53:0x01c0, B:55:0x01c8, B:56:0x01d8, B:58:0x01e0, B:59:0x01f0, B:60:0x01f5, B:62:0x01fb, B:63:0x0200, B:65:0x0207, B:66:0x020c, B:68:0x0214, B:70:0x021c, B:71:0x0225, B:72:0x022a, B:74:0x022e, B:76:0x0236, B:78:0x0242, B:79:0x0247, B:81:0x0253, B:82:0x0258, B:84:0x0264, B:85:0x0269, B:86:0x026e, B:88:0x0276, B:89:0x0286, B:91:0x028e, B:92:0x029e, B:94:0x02a6, B:95:0x02b6, B:97:0x02be, B:98:0x02ce, B:100:0x02d6, B:101:0x02ea, B:103:0x02f2, B:105:0x02fe, B:106:0x030e, B:108:0x0316, B:110:0x0322, B:111:0x0332, B:113:0x033a, B:115:0x0346, B:116:0x0356, B:118:0x035e, B:120:0x036a, B:122:0x0376, B:123:0x037b, B:124:0x0380, B:125:0x0385, B:127:0x038d, B:133:0x03c2, B:132:0x03b9, B:134:0x03c7, B:136:0x03cf, B:137:0x03f2, B:139:0x03f6, B:140:0x03fa, B:44:0x0191, B:45:0x019c), top: B:151:0x0028, outer: #2 }] */
        /* JADX WARN: Code duplicated, block: B:53:0x01c0 A[Catch: all -> 0x003d, Exception -> 0x0040, TryCatch #0 {Exception -> 0x0040, blocks: (B:16:0x0028, B:18:0x0037, B:23:0x0043, B:25:0x009d, B:27:0x00aa, B:29:0x00c9, B:30:0x00ed, B:32:0x00f5, B:33:0x0113, B:35:0x011b, B:36:0x0133, B:38:0x0158, B:39:0x0167, B:41:0x016f, B:43:0x0177, B:46:0x01a6, B:47:0x01af, B:49:0x01b6, B:51:0x01bc, B:53:0x01c0, B:55:0x01c8, B:56:0x01d8, B:58:0x01e0, B:59:0x01f0, B:60:0x01f5, B:62:0x01fb, B:63:0x0200, B:65:0x0207, B:66:0x020c, B:68:0x0214, B:70:0x021c, B:71:0x0225, B:72:0x022a, B:74:0x022e, B:76:0x0236, B:78:0x0242, B:79:0x0247, B:81:0x0253, B:82:0x0258, B:84:0x0264, B:85:0x0269, B:86:0x026e, B:88:0x0276, B:89:0x0286, B:91:0x028e, B:92:0x029e, B:94:0x02a6, B:95:0x02b6, B:97:0x02be, B:98:0x02ce, B:100:0x02d6, B:101:0x02ea, B:103:0x02f2, B:105:0x02fe, B:106:0x030e, B:108:0x0316, B:110:0x0322, B:111:0x0332, B:113:0x033a, B:115:0x0346, B:116:0x0356, B:118:0x035e, B:120:0x036a, B:122:0x0376, B:123:0x037b, B:124:0x0380, B:125:0x0385, B:127:0x038d, B:133:0x03c2, B:132:0x03b9, B:134:0x03c7, B:136:0x03cf, B:137:0x03f2, B:139:0x03f6, B:140:0x03fa, B:44:0x0191, B:45:0x019c), top: B:151:0x0028, outer: #2 }] */
        /* JADX WARN: Code duplicated, block: B:55:0x01c8 A[Catch: all -> 0x003d, Exception -> 0x0040, TryCatch #0 {Exception -> 0x0040, blocks: (B:16:0x0028, B:18:0x0037, B:23:0x0043, B:25:0x009d, B:27:0x00aa, B:29:0x00c9, B:30:0x00ed, B:32:0x00f5, B:33:0x0113, B:35:0x011b, B:36:0x0133, B:38:0x0158, B:39:0x0167, B:41:0x016f, B:43:0x0177, B:46:0x01a6, B:47:0x01af, B:49:0x01b6, B:51:0x01bc, B:53:0x01c0, B:55:0x01c8, B:56:0x01d8, B:58:0x01e0, B:59:0x01f0, B:60:0x01f5, B:62:0x01fb, B:63:0x0200, B:65:0x0207, B:66:0x020c, B:68:0x0214, B:70:0x021c, B:71:0x0225, B:72:0x022a, B:74:0x022e, B:76:0x0236, B:78:0x0242, B:79:0x0247, B:81:0x0253, B:82:0x0258, B:84:0x0264, B:85:0x0269, B:86:0x026e, B:88:0x0276, B:89:0x0286, B:91:0x028e, B:92:0x029e, B:94:0x02a6, B:95:0x02b6, B:97:0x02be, B:98:0x02ce, B:100:0x02d6, B:101:0x02ea, B:103:0x02f2, B:105:0x02fe, B:106:0x030e, B:108:0x0316, B:110:0x0322, B:111:0x0332, B:113:0x033a, B:115:0x0346, B:116:0x0356, B:118:0x035e, B:120:0x036a, B:122:0x0376, B:123:0x037b, B:124:0x0380, B:125:0x0385, B:127:0x038d, B:133:0x03c2, B:132:0x03b9, B:134:0x03c7, B:136:0x03cf, B:137:0x03f2, B:139:0x03f6, B:140:0x03fa, B:44:0x0191, B:45:0x019c), top: B:151:0x0028, outer: #2 }] */
        /* JADX WARN: Code duplicated, block: B:58:0x01e0 A[Catch: all -> 0x003d, Exception -> 0x0040, TryCatch #0 {Exception -> 0x0040, blocks: (B:16:0x0028, B:18:0x0037, B:23:0x0043, B:25:0x009d, B:27:0x00aa, B:29:0x00c9, B:30:0x00ed, B:32:0x00f5, B:33:0x0113, B:35:0x011b, B:36:0x0133, B:38:0x0158, B:39:0x0167, B:41:0x016f, B:43:0x0177, B:46:0x01a6, B:47:0x01af, B:49:0x01b6, B:51:0x01bc, B:53:0x01c0, B:55:0x01c8, B:56:0x01d8, B:58:0x01e0, B:59:0x01f0, B:60:0x01f5, B:62:0x01fb, B:63:0x0200, B:65:0x0207, B:66:0x020c, B:68:0x0214, B:70:0x021c, B:71:0x0225, B:72:0x022a, B:74:0x022e, B:76:0x0236, B:78:0x0242, B:79:0x0247, B:81:0x0253, B:82:0x0258, B:84:0x0264, B:85:0x0269, B:86:0x026e, B:88:0x0276, B:89:0x0286, B:91:0x028e, B:92:0x029e, B:94:0x02a6, B:95:0x02b6, B:97:0x02be, B:98:0x02ce, B:100:0x02d6, B:101:0x02ea, B:103:0x02f2, B:105:0x02fe, B:106:0x030e, B:108:0x0316, B:110:0x0322, B:111:0x0332, B:113:0x033a, B:115:0x0346, B:116:0x0356, B:118:0x035e, B:120:0x036a, B:122:0x0376, B:123:0x037b, B:124:0x0380, B:125:0x0385, B:127:0x038d, B:133:0x03c2, B:132:0x03b9, B:134:0x03c7, B:136:0x03cf, B:137:0x03f2, B:139:0x03f6, B:140:0x03fa, B:44:0x0191, B:45:0x019c), top: B:151:0x0028, outer: #2 }] */
        /* JADX WARN: Code duplicated, block: B:62:0x01fb A[Catch: all -> 0x003d, Exception -> 0x0040, TryCatch #0 {Exception -> 0x0040, blocks: (B:16:0x0028, B:18:0x0037, B:23:0x0043, B:25:0x009d, B:27:0x00aa, B:29:0x00c9, B:30:0x00ed, B:32:0x00f5, B:33:0x0113, B:35:0x011b, B:36:0x0133, B:38:0x0158, B:39:0x0167, B:41:0x016f, B:43:0x0177, B:46:0x01a6, B:47:0x01af, B:49:0x01b6, B:51:0x01bc, B:53:0x01c0, B:55:0x01c8, B:56:0x01d8, B:58:0x01e0, B:59:0x01f0, B:60:0x01f5, B:62:0x01fb, B:63:0x0200, B:65:0x0207, B:66:0x020c, B:68:0x0214, B:70:0x021c, B:71:0x0225, B:72:0x022a, B:74:0x022e, B:76:0x0236, B:78:0x0242, B:79:0x0247, B:81:0x0253, B:82:0x0258, B:84:0x0264, B:85:0x0269, B:86:0x026e, B:88:0x0276, B:89:0x0286, B:91:0x028e, B:92:0x029e, B:94:0x02a6, B:95:0x02b6, B:97:0x02be, B:98:0x02ce, B:100:0x02d6, B:101:0x02ea, B:103:0x02f2, B:105:0x02fe, B:106:0x030e, B:108:0x0316, B:110:0x0322, B:111:0x0332, B:113:0x033a, B:115:0x0346, B:116:0x0356, B:118:0x035e, B:120:0x036a, B:122:0x0376, B:123:0x037b, B:124:0x0380, B:125:0x0385, B:127:0x038d, B:133:0x03c2, B:132:0x03b9, B:134:0x03c7, B:136:0x03cf, B:137:0x03f2, B:139:0x03f6, B:140:0x03fa, B:44:0x0191, B:45:0x019c), top: B:151:0x0028, outer: #2 }] */
        /* JADX WARN: Code duplicated, block: B:65:0x0207 A[Catch: all -> 0x003d, Exception -> 0x0040, TryCatch #0 {Exception -> 0x0040, blocks: (B:16:0x0028, B:18:0x0037, B:23:0x0043, B:25:0x009d, B:27:0x00aa, B:29:0x00c9, B:30:0x00ed, B:32:0x00f5, B:33:0x0113, B:35:0x011b, B:36:0x0133, B:38:0x0158, B:39:0x0167, B:41:0x016f, B:43:0x0177, B:46:0x01a6, B:47:0x01af, B:49:0x01b6, B:51:0x01bc, B:53:0x01c0, B:55:0x01c8, B:56:0x01d8, B:58:0x01e0, B:59:0x01f0, B:60:0x01f5, B:62:0x01fb, B:63:0x0200, B:65:0x0207, B:66:0x020c, B:68:0x0214, B:70:0x021c, B:71:0x0225, B:72:0x022a, B:74:0x022e, B:76:0x0236, B:78:0x0242, B:79:0x0247, B:81:0x0253, B:82:0x0258, B:84:0x0264, B:85:0x0269, B:86:0x026e, B:88:0x0276, B:89:0x0286, B:91:0x028e, B:92:0x029e, B:94:0x02a6, B:95:0x02b6, B:97:0x02be, B:98:0x02ce, B:100:0x02d6, B:101:0x02ea, B:103:0x02f2, B:105:0x02fe, B:106:0x030e, B:108:0x0316, B:110:0x0322, B:111:0x0332, B:113:0x033a, B:115:0x0346, B:116:0x0356, B:118:0x035e, B:120:0x036a, B:122:0x0376, B:123:0x037b, B:124:0x0380, B:125:0x0385, B:127:0x038d, B:133:0x03c2, B:132:0x03b9, B:134:0x03c7, B:136:0x03cf, B:137:0x03f2, B:139:0x03f6, B:140:0x03fa, B:44:0x0191, B:45:0x019c), top: B:151:0x0028, outer: #2 }] */
        /* JADX WARN: Code duplicated, block: B:74:0x022e A[Catch: all -> 0x003d, Exception -> 0x0040, TryCatch #0 {Exception -> 0x0040, blocks: (B:16:0x0028, B:18:0x0037, B:23:0x0043, B:25:0x009d, B:27:0x00aa, B:29:0x00c9, B:30:0x00ed, B:32:0x00f5, B:33:0x0113, B:35:0x011b, B:36:0x0133, B:38:0x0158, B:39:0x0167, B:41:0x016f, B:43:0x0177, B:46:0x01a6, B:47:0x01af, B:49:0x01b6, B:51:0x01bc, B:53:0x01c0, B:55:0x01c8, B:56:0x01d8, B:58:0x01e0, B:59:0x01f0, B:60:0x01f5, B:62:0x01fb, B:63:0x0200, B:65:0x0207, B:66:0x020c, B:68:0x0214, B:70:0x021c, B:71:0x0225, B:72:0x022a, B:74:0x022e, B:76:0x0236, B:78:0x0242, B:79:0x0247, B:81:0x0253, B:82:0x0258, B:84:0x0264, B:85:0x0269, B:86:0x026e, B:88:0x0276, B:89:0x0286, B:91:0x028e, B:92:0x029e, B:94:0x02a6, B:95:0x02b6, B:97:0x02be, B:98:0x02ce, B:100:0x02d6, B:101:0x02ea, B:103:0x02f2, B:105:0x02fe, B:106:0x030e, B:108:0x0316, B:110:0x0322, B:111:0x0332, B:113:0x033a, B:115:0x0346, B:116:0x0356, B:118:0x035e, B:120:0x036a, B:122:0x0376, B:123:0x037b, B:124:0x0380, B:125:0x0385, B:127:0x038d, B:133:0x03c2, B:132:0x03b9, B:134:0x03c7, B:136:0x03cf, B:137:0x03f2, B:139:0x03f6, B:140:0x03fa, B:44:0x0191, B:45:0x019c), top: B:151:0x0028, outer: #2 }] */
        /* JADX WARN: Code duplicated, block: B:76:0x0236 A[Catch: all -> 0x003d, Exception -> 0x0040, TryCatch #0 {Exception -> 0x0040, blocks: (B:16:0x0028, B:18:0x0037, B:23:0x0043, B:25:0x009d, B:27:0x00aa, B:29:0x00c9, B:30:0x00ed, B:32:0x00f5, B:33:0x0113, B:35:0x011b, B:36:0x0133, B:38:0x0158, B:39:0x0167, B:41:0x016f, B:43:0x0177, B:46:0x01a6, B:47:0x01af, B:49:0x01b6, B:51:0x01bc, B:53:0x01c0, B:55:0x01c8, B:56:0x01d8, B:58:0x01e0, B:59:0x01f0, B:60:0x01f5, B:62:0x01fb, B:63:0x0200, B:65:0x0207, B:66:0x020c, B:68:0x0214, B:70:0x021c, B:71:0x0225, B:72:0x022a, B:74:0x022e, B:76:0x0236, B:78:0x0242, B:79:0x0247, B:81:0x0253, B:82:0x0258, B:84:0x0264, B:85:0x0269, B:86:0x026e, B:88:0x0276, B:89:0x0286, B:91:0x028e, B:92:0x029e, B:94:0x02a6, B:95:0x02b6, B:97:0x02be, B:98:0x02ce, B:100:0x02d6, B:101:0x02ea, B:103:0x02f2, B:105:0x02fe, B:106:0x030e, B:108:0x0316, B:110:0x0322, B:111:0x0332, B:113:0x033a, B:115:0x0346, B:116:0x0356, B:118:0x035e, B:120:0x036a, B:122:0x0376, B:123:0x037b, B:124:0x0380, B:125:0x0385, B:127:0x038d, B:133:0x03c2, B:132:0x03b9, B:134:0x03c7, B:136:0x03cf, B:137:0x03f2, B:139:0x03f6, B:140:0x03fa, B:44:0x0191, B:45:0x019c), top: B:151:0x0028, outer: #2 }] */
        /* JADX WARN: Code duplicated, block: B:78:0x0242 A[Catch: all -> 0x003d, Exception -> 0x0040, TryCatch #0 {Exception -> 0x0040, blocks: (B:16:0x0028, B:18:0x0037, B:23:0x0043, B:25:0x009d, B:27:0x00aa, B:29:0x00c9, B:30:0x00ed, B:32:0x00f5, B:33:0x0113, B:35:0x011b, B:36:0x0133, B:38:0x0158, B:39:0x0167, B:41:0x016f, B:43:0x0177, B:46:0x01a6, B:47:0x01af, B:49:0x01b6, B:51:0x01bc, B:53:0x01c0, B:55:0x01c8, B:56:0x01d8, B:58:0x01e0, B:59:0x01f0, B:60:0x01f5, B:62:0x01fb, B:63:0x0200, B:65:0x0207, B:66:0x020c, B:68:0x0214, B:70:0x021c, B:71:0x0225, B:72:0x022a, B:74:0x022e, B:76:0x0236, B:78:0x0242, B:79:0x0247, B:81:0x0253, B:82:0x0258, B:84:0x0264, B:85:0x0269, B:86:0x026e, B:88:0x0276, B:89:0x0286, B:91:0x028e, B:92:0x029e, B:94:0x02a6, B:95:0x02b6, B:97:0x02be, B:98:0x02ce, B:100:0x02d6, B:101:0x02ea, B:103:0x02f2, B:105:0x02fe, B:106:0x030e, B:108:0x0316, B:110:0x0322, B:111:0x0332, B:113:0x033a, B:115:0x0346, B:116:0x0356, B:118:0x035e, B:120:0x036a, B:122:0x0376, B:123:0x037b, B:124:0x0380, B:125:0x0385, B:127:0x038d, B:133:0x03c2, B:132:0x03b9, B:134:0x03c7, B:136:0x03cf, B:137:0x03f2, B:139:0x03f6, B:140:0x03fa, B:44:0x0191, B:45:0x019c), top: B:151:0x0028, outer: #2 }] */
        /* JADX WARN: Code duplicated, block: B:81:0x0253 A[Catch: all -> 0x003d, Exception -> 0x0040, TryCatch #0 {Exception -> 0x0040, blocks: (B:16:0x0028, B:18:0x0037, B:23:0x0043, B:25:0x009d, B:27:0x00aa, B:29:0x00c9, B:30:0x00ed, B:32:0x00f5, B:33:0x0113, B:35:0x011b, B:36:0x0133, B:38:0x0158, B:39:0x0167, B:41:0x016f, B:43:0x0177, B:46:0x01a6, B:47:0x01af, B:49:0x01b6, B:51:0x01bc, B:53:0x01c0, B:55:0x01c8, B:56:0x01d8, B:58:0x01e0, B:59:0x01f0, B:60:0x01f5, B:62:0x01fb, B:63:0x0200, B:65:0x0207, B:66:0x020c, B:68:0x0214, B:70:0x021c, B:71:0x0225, B:72:0x022a, B:74:0x022e, B:76:0x0236, B:78:0x0242, B:79:0x0247, B:81:0x0253, B:82:0x0258, B:84:0x0264, B:85:0x0269, B:86:0x026e, B:88:0x0276, B:89:0x0286, B:91:0x028e, B:92:0x029e, B:94:0x02a6, B:95:0x02b6, B:97:0x02be, B:98:0x02ce, B:100:0x02d6, B:101:0x02ea, B:103:0x02f2, B:105:0x02fe, B:106:0x030e, B:108:0x0316, B:110:0x0322, B:111:0x0332, B:113:0x033a, B:115:0x0346, B:116:0x0356, B:118:0x035e, B:120:0x036a, B:122:0x0376, B:123:0x037b, B:124:0x0380, B:125:0x0385, B:127:0x038d, B:133:0x03c2, B:132:0x03b9, B:134:0x03c7, B:136:0x03cf, B:137:0x03f2, B:139:0x03f6, B:140:0x03fa, B:44:0x0191, B:45:0x019c), top: B:151:0x0028, outer: #2 }] */
        /* JADX WARN: Code duplicated, block: B:84:0x0264 A[Catch: all -> 0x003d, Exception -> 0x0040, TryCatch #0 {Exception -> 0x0040, blocks: (B:16:0x0028, B:18:0x0037, B:23:0x0043, B:25:0x009d, B:27:0x00aa, B:29:0x00c9, B:30:0x00ed, B:32:0x00f5, B:33:0x0113, B:35:0x011b, B:36:0x0133, B:38:0x0158, B:39:0x0167, B:41:0x016f, B:43:0x0177, B:46:0x01a6, B:47:0x01af, B:49:0x01b6, B:51:0x01bc, B:53:0x01c0, B:55:0x01c8, B:56:0x01d8, B:58:0x01e0, B:59:0x01f0, B:60:0x01f5, B:62:0x01fb, B:63:0x0200, B:65:0x0207, B:66:0x020c, B:68:0x0214, B:70:0x021c, B:71:0x0225, B:72:0x022a, B:74:0x022e, B:76:0x0236, B:78:0x0242, B:79:0x0247, B:81:0x0253, B:82:0x0258, B:84:0x0264, B:85:0x0269, B:86:0x026e, B:88:0x0276, B:89:0x0286, B:91:0x028e, B:92:0x029e, B:94:0x02a6, B:95:0x02b6, B:97:0x02be, B:98:0x02ce, B:100:0x02d6, B:101:0x02ea, B:103:0x02f2, B:105:0x02fe, B:106:0x030e, B:108:0x0316, B:110:0x0322, B:111:0x0332, B:113:0x033a, B:115:0x0346, B:116:0x0356, B:118:0x035e, B:120:0x036a, B:122:0x0376, B:123:0x037b, B:124:0x0380, B:125:0x0385, B:127:0x038d, B:133:0x03c2, B:132:0x03b9, B:134:0x03c7, B:136:0x03cf, B:137:0x03f2, B:139:0x03f6, B:140:0x03fa, B:44:0x0191, B:45:0x019c), top: B:151:0x0028, outer: #2 }] */
        /* JADX WARN: Code duplicated, block: B:88:0x0276 A[Catch: all -> 0x003d, Exception -> 0x0040, TryCatch #0 {Exception -> 0x0040, blocks: (B:16:0x0028, B:18:0x0037, B:23:0x0043, B:25:0x009d, B:27:0x00aa, B:29:0x00c9, B:30:0x00ed, B:32:0x00f5, B:33:0x0113, B:35:0x011b, B:36:0x0133, B:38:0x0158, B:39:0x0167, B:41:0x016f, B:43:0x0177, B:46:0x01a6, B:47:0x01af, B:49:0x01b6, B:51:0x01bc, B:53:0x01c0, B:55:0x01c8, B:56:0x01d8, B:58:0x01e0, B:59:0x01f0, B:60:0x01f5, B:62:0x01fb, B:63:0x0200, B:65:0x0207, B:66:0x020c, B:68:0x0214, B:70:0x021c, B:71:0x0225, B:72:0x022a, B:74:0x022e, B:76:0x0236, B:78:0x0242, B:79:0x0247, B:81:0x0253, B:82:0x0258, B:84:0x0264, B:85:0x0269, B:86:0x026e, B:88:0x0276, B:89:0x0286, B:91:0x028e, B:92:0x029e, B:94:0x02a6, B:95:0x02b6, B:97:0x02be, B:98:0x02ce, B:100:0x02d6, B:101:0x02ea, B:103:0x02f2, B:105:0x02fe, B:106:0x030e, B:108:0x0316, B:110:0x0322, B:111:0x0332, B:113:0x033a, B:115:0x0346, B:116:0x0356, B:118:0x035e, B:120:0x036a, B:122:0x0376, B:123:0x037b, B:124:0x0380, B:125:0x0385, B:127:0x038d, B:133:0x03c2, B:132:0x03b9, B:134:0x03c7, B:136:0x03cf, B:137:0x03f2, B:139:0x03f6, B:140:0x03fa, B:44:0x0191, B:45:0x019c), top: B:151:0x0028, outer: #2 }] */
        /* JADX WARN: Code duplicated, block: B:91:0x028e A[Catch: all -> 0x003d, Exception -> 0x0040, TryCatch #0 {Exception -> 0x0040, blocks: (B:16:0x0028, B:18:0x0037, B:23:0x0043, B:25:0x009d, B:27:0x00aa, B:29:0x00c9, B:30:0x00ed, B:32:0x00f5, B:33:0x0113, B:35:0x011b, B:36:0x0133, B:38:0x0158, B:39:0x0167, B:41:0x016f, B:43:0x0177, B:46:0x01a6, B:47:0x01af, B:49:0x01b6, B:51:0x01bc, B:53:0x01c0, B:55:0x01c8, B:56:0x01d8, B:58:0x01e0, B:59:0x01f0, B:60:0x01f5, B:62:0x01fb, B:63:0x0200, B:65:0x0207, B:66:0x020c, B:68:0x0214, B:70:0x021c, B:71:0x0225, B:72:0x022a, B:74:0x022e, B:76:0x0236, B:78:0x0242, B:79:0x0247, B:81:0x0253, B:82:0x0258, B:84:0x0264, B:85:0x0269, B:86:0x026e, B:88:0x0276, B:89:0x0286, B:91:0x028e, B:92:0x029e, B:94:0x02a6, B:95:0x02b6, B:97:0x02be, B:98:0x02ce, B:100:0x02d6, B:101:0x02ea, B:103:0x02f2, B:105:0x02fe, B:106:0x030e, B:108:0x0316, B:110:0x0322, B:111:0x0332, B:113:0x033a, B:115:0x0346, B:116:0x0356, B:118:0x035e, B:120:0x036a, B:122:0x0376, B:123:0x037b, B:124:0x0380, B:125:0x0385, B:127:0x038d, B:133:0x03c2, B:132:0x03b9, B:134:0x03c7, B:136:0x03cf, B:137:0x03f2, B:139:0x03f6, B:140:0x03fa, B:44:0x0191, B:45:0x019c), top: B:151:0x0028, outer: #2 }] */
        /* JADX WARN: Code duplicated, block: B:94:0x02a6 A[Catch: all -> 0x003d, Exception -> 0x0040, TryCatch #0 {Exception -> 0x0040, blocks: (B:16:0x0028, B:18:0x0037, B:23:0x0043, B:25:0x009d, B:27:0x00aa, B:29:0x00c9, B:30:0x00ed, B:32:0x00f5, B:33:0x0113, B:35:0x011b, B:36:0x0133, B:38:0x0158, B:39:0x0167, B:41:0x016f, B:43:0x0177, B:46:0x01a6, B:47:0x01af, B:49:0x01b6, B:51:0x01bc, B:53:0x01c0, B:55:0x01c8, B:56:0x01d8, B:58:0x01e0, B:59:0x01f0, B:60:0x01f5, B:62:0x01fb, B:63:0x0200, B:65:0x0207, B:66:0x020c, B:68:0x0214, B:70:0x021c, B:71:0x0225, B:72:0x022a, B:74:0x022e, B:76:0x0236, B:78:0x0242, B:79:0x0247, B:81:0x0253, B:82:0x0258, B:84:0x0264, B:85:0x0269, B:86:0x026e, B:88:0x0276, B:89:0x0286, B:91:0x028e, B:92:0x029e, B:94:0x02a6, B:95:0x02b6, B:97:0x02be, B:98:0x02ce, B:100:0x02d6, B:101:0x02ea, B:103:0x02f2, B:105:0x02fe, B:106:0x030e, B:108:0x0316, B:110:0x0322, B:111:0x0332, B:113:0x033a, B:115:0x0346, B:116:0x0356, B:118:0x035e, B:120:0x036a, B:122:0x0376, B:123:0x037b, B:124:0x0380, B:125:0x0385, B:127:0x038d, B:133:0x03c2, B:132:0x03b9, B:134:0x03c7, B:136:0x03cf, B:137:0x03f2, B:139:0x03f6, B:140:0x03fa, B:44:0x0191, B:45:0x019c), top: B:151:0x0028, outer: #2 }] */
        /* JADX WARN: Code duplicated, block: B:97:0x02be A[Catch: all -> 0x003d, Exception -> 0x0040, TryCatch #0 {Exception -> 0x0040, blocks: (B:16:0x0028, B:18:0x0037, B:23:0x0043, B:25:0x009d, B:27:0x00aa, B:29:0x00c9, B:30:0x00ed, B:32:0x00f5, B:33:0x0113, B:35:0x011b, B:36:0x0133, B:38:0x0158, B:39:0x0167, B:41:0x016f, B:43:0x0177, B:46:0x01a6, B:47:0x01af, B:49:0x01b6, B:51:0x01bc, B:53:0x01c0, B:55:0x01c8, B:56:0x01d8, B:58:0x01e0, B:59:0x01f0, B:60:0x01f5, B:62:0x01fb, B:63:0x0200, B:65:0x0207, B:66:0x020c, B:68:0x0214, B:70:0x021c, B:71:0x0225, B:72:0x022a, B:74:0x022e, B:76:0x0236, B:78:0x0242, B:79:0x0247, B:81:0x0253, B:82:0x0258, B:84:0x0264, B:85:0x0269, B:86:0x026e, B:88:0x0276, B:89:0x0286, B:91:0x028e, B:92:0x029e, B:94:0x02a6, B:95:0x02b6, B:97:0x02be, B:98:0x02ce, B:100:0x02d6, B:101:0x02ea, B:103:0x02f2, B:105:0x02fe, B:106:0x030e, B:108:0x0316, B:110:0x0322, B:111:0x0332, B:113:0x033a, B:115:0x0346, B:116:0x0356, B:118:0x035e, B:120:0x036a, B:122:0x0376, B:123:0x037b, B:124:0x0380, B:125:0x0385, B:127:0x038d, B:133:0x03c2, B:132:0x03b9, B:134:0x03c7, B:136:0x03cf, B:137:0x03f2, B:139:0x03f6, B:140:0x03fa, B:44:0x0191, B:45:0x019c), top: B:151:0x0028, outer: #2 }] */
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            HandlerC12586r handlerC12586r;
            C12568m1 c12568m1M89068a;
            JSONObject jSONObjectM89070c;
            JSONArray jSONArrayM89130h;
            JSONArray jSONArrayM89127e;
            JSONObject jSONObjectM89070c2;
            JSONObject jSONObjectM89070c3;
            JSONObject jSONObjectM89070c4;
            int i3 = message.what;
            if ((i3 == 0 || i3 == 1 || i3 == 2) && (handlerC12586r = MobileSdkService.this.f94148j) != null) {
                if (message.what != 1 || handlerC12586r.m89138g()) {
                    synchronized (MobileSdkService.this.f94154p) {
                        try {
                            try {
                                JSONArray jSONArrayPut = new JSONArray().put("mobileSdk");
                                if (message.what == 1) {
                                    jSONArrayPut.put("alive");
                                }
                                JSONObject jSONObjectPut = new JSONObject().put("version", "0.0.1").put("customerHash", C12610x.m89186n()).put("isInitialized", true).put("initiator", jSONArrayPut).put("sysInfo", MobileSdkService.this.f94157s).put("silentAlive", new JSONObject().put("version", "1.0.0").put("data", C12610x.m89188p()));
                                JSONArray jSONArray = MobileSdkService.this.f94159u;
                                if (MobileSdkService.this.f94160v != null) {
                                    jSONArray = MobileSdkService.this.f94160v;
                                    MobileSdkService.this.f94160v = null;
                                }
                                if (jSONArray != null) {
                                    jSONObjectPut.put("attribute", new JSONObject().put("version", "1.0.0").put("data", jSONArray));
                                    if (C12572n1.m89096j(7)) {
                                        C12572n1.m89091e(MobileSdkService.f94126O, "packet id " + jSONObjectPut.hashCode() + " contains attributes: " + jSONArray.toString(5));
                                    }
                                }
                                if (MobileSdkService.this.f94134H != null) {
                                    jSONObjectPut.put("cookieSync", new JSONObject().put("version", "1.0.0").put("data", MobileSdkService.this.f94134H));
                                }
                                String str = MobileSdkService.this.f94138L;
                                if (str != null) {
                                    jSONObjectPut.put("cloudSync", new JSONObject().put("version", "1.0.0").put("data", str));
                                }
                                JSONObject jSONObject = new JSONObject();
                                jSONObjectPut.put("mobileSdk", new JSONObject().put("version", "2.2.0").put("data", jSONObject));
                                if (MobileSdkService.this.f94158t != null) {
                                    jSONObject.put("origPackage", MobileSdkService.this.f94158t.m89038b());
                                }
                                if (MobileSdkService.this.f94162x != null) {
                                    if (MobileSdkService.this.f94163y != null) {
                                        c12568m1M89068a = MobileSdkService.this.f94162x.m89069b(MobileSdkService.this.f94163y);
                                        MobileSdkService.this.f94162x.putAll(c12568m1M89068a);
                                    } else {
                                        c12568m1M89068a = MobileSdkService.this.f94162x.m89068a();
                                    }
                                    MobileSdkService.this.f94163y = null;
                                    if (c12568m1M89068a != null) {
                                        jSONObjectM89070c2 = c12568m1M89068a.m89070c(1);
                                        if (jSONObjectM89070c2 != null) {
                                            if (message.what != 1) {
                                                if (MobileSdkService.this.f94164z != null) {
                                                    jSONObjectM89070c2.put("Telephony", MobileSdkService.this.f94164z);
                                                    MobileSdkService.this.f94164z = null;
                                                }
                                                if (MobileSdkService.this.f94161w != null) {
                                                    jSONObjectM89070c2.put("CustomEvents", MobileSdkService.this.f94161w);
                                                    MobileSdkService.this.f94161w = null;
                                                }
                                            }
                                            jSONObject.put("text", jSONObjectM89070c2);
                                        }
                                        jSONObjectM89070c3 = c12568m1M89068a.m89070c(2);
                                        if (jSONObjectM89070c3 != null) {
                                            jSONObject.put("hashed", jSONObjectM89070c3);
                                        }
                                        jSONObjectM89070c4 = c12568m1M89068a.m89070c(4);
                                        if (jSONObjectM89070c4 != null) {
                                            jSONObject.put("encrypted", jSONObjectM89070c4);
                                        }
                                        if (MobileSdkService.this.f94162x != null && MobileSdkService.this.f94163y != null) {
                                            MobileSdkService.this.f94162x.putAll(c12568m1M89068a);
                                        }
                                        MobileSdkService.this.f94163y = null;
                                    }
                                    if (message.what == 0) {
                                        if (MobileSdkService.this.f94128B != null) {
                                            jSONArrayM89130h = MobileSdkService.this.f94128B.m89130h();
                                            if (jSONArrayM89130h != null) {
                                                jSONObject.put("certs", jSONArrayM89130h);
                                            }
                                            jSONArrayM89127e = MobileSdkService.this.f94128B.m89127e();
                                            if (jSONArrayM89127e != null) {
                                                jSONObject.put("removedPackages", jSONArrayM89127e);
                                            }
                                            if (MobileSdkService.this.f94128B.m89129g()) {
                                                jSONObject.put("finalPackageUpdate", true);
                                            }
                                            MobileSdkService.this.f94128B = null;
                                        }
                                        if (MobileSdkService.this.f94137K != null) {
                                            jSONObject.put("oldestApps", MobileSdkService.this.f94137K);
                                            MobileSdkService.this.f94137K = null;
                                        }
                                        if (MobileSdkService.this.f94129C != null) {
                                            jSONObject.put("partialPkgHash", MobileSdkService.this.f94129C);
                                            MobileSdkService.this.f94129C = null;
                                        }
                                        if (MobileSdkService.this.f94130D != null) {
                                            jSONObject.put("rooted", MobileSdkService.this.f94130D);
                                            MobileSdkService.this.f94130D = null;
                                        }
                                        if (MobileSdkService.this.f94127A != null) {
                                            jSONObject.put("foregroundProcessHistory", MobileSdkService.this.f94127A);
                                            MobileSdkService.this.f94127A = null;
                                        }
                                        if (MobileSdkService.this.f94135I != null) {
                                            jSONObject.put("activity", MobileSdkService.this.f94135I.m89160b());
                                            MobileSdkService.this.f94135I = null;
                                        }
                                        if (MobileSdkService.this.f94131E != null && MobileSdkService.this.f94131E.length() != 0) {
                                            jSONObject.put("locations", MobileSdkService.this.f94131E);
                                            MobileSdkService.this.f94131E = null;
                                        }
                                        if (MobileSdkService.this.f94132F != null && MobileSdkService.this.f94132F.length() != 0) {
                                            jSONObject.put("cells", MobileSdkService.this.f94132F);
                                            MobileSdkService.this.f94132F = null;
                                        }
                                        if (MobileSdkService.this.f94133G != null && MobileSdkService.this.f94133G.length() != 0) {
                                            jSONObject.put("accessPoints", MobileSdkService.this.f94133G);
                                            MobileSdkService.this.f94133G = null;
                                        }
                                        if (MobileSdkService.this.f94140N != null && MobileSdkService.this.f94140N.size() != 0) {
                                            jSONObjectM89070c = MobileSdkService.this.f94140N.m89070c(1);
                                            if (jSONObjectM89070c != null) {
                                                jSONObject.put("cpu", jSONObjectM89070c);
                                            }
                                            MobileSdkService.this.f94140N = null;
                                        }
                                        MobileSdkService.this.getClass();
                                    }
                                    if (MobileSdkService.this.f94136J != null && MobileSdkService.this.f94136J.length() != 0) {
                                        try {
                                            jSONObject.put("accelerometerSamples", new JSONObject().put("version", "1.0.0").put("data", MobileSdkService.this.f94136J));
                                        } catch (Exception e3) {
                                            C12572n1.m89092f(MobileSdkService.f94126O, "failed to build accelerometer samples", e3);
                                        }
                                        MobileSdkService.this.f94136J = null;
                                    }
                                    if (MobileSdkService.this.f94139M != null) {
                                        jSONObject.put("capture", new JSONObject().put("version", "1.0.0").put("data", MobileSdkService.this.f94139M));
                                        MobileSdkService.this.f94139M = null;
                                    }
                                    if (message.what != 1) {
                                        handlerC12586r.m89139h(jSONObjectPut);
                                    } else {
                                        handlerC12586r.m89137f(jSONObjectPut);
                                    }
                                } else {
                                    MobileSdkService mobileSdkService = MobileSdkService.this;
                                    c12568m1M89068a = mobileSdkService.f94162x = mobileSdkService.f94163y;
                                }
                                c12568m1M89068a.m89071d(MobileSdkService.f94126O, "Parameters have changed:");
                                MobileSdkService.this.f94163y = null;
                                if (c12568m1M89068a != null) {
                                    jSONObjectM89070c2 = c12568m1M89068a.m89070c(1);
                                    if (jSONObjectM89070c2 != null) {
                                        if (message.what != 1) {
                                            if (MobileSdkService.this.f94164z != null) {
                                                jSONObjectM89070c2.put("Telephony", MobileSdkService.this.f94164z);
                                                MobileSdkService.this.f94164z = null;
                                            }
                                            if (MobileSdkService.this.f94161w != null) {
                                                jSONObjectM89070c2.put("CustomEvents", MobileSdkService.this.f94161w);
                                                MobileSdkService.this.f94161w = null;
                                            }
                                        }
                                        jSONObject.put("text", jSONObjectM89070c2);
                                    }
                                    jSONObjectM89070c3 = c12568m1M89068a.m89070c(2);
                                    if (jSONObjectM89070c3 != null) {
                                        jSONObject.put("hashed", jSONObjectM89070c3);
                                    }
                                    jSONObjectM89070c4 = c12568m1M89068a.m89070c(4);
                                    if (jSONObjectM89070c4 != null) {
                                        jSONObject.put("encrypted", jSONObjectM89070c4);
                                    }
                                    if (MobileSdkService.this.f94162x != null) {
                                        MobileSdkService.this.f94162x.putAll(c12568m1M89068a);
                                    }
                                    MobileSdkService.this.f94163y = null;
                                }
                                if (message.what == 0) {
                                    if (MobileSdkService.this.f94128B != null) {
                                        jSONArrayM89130h = MobileSdkService.this.f94128B.m89130h();
                                        if (jSONArrayM89130h != null) {
                                            jSONObject.put("certs", jSONArrayM89130h);
                                        }
                                        jSONArrayM89127e = MobileSdkService.this.f94128B.m89127e();
                                        if (jSONArrayM89127e != null) {
                                            jSONObject.put("removedPackages", jSONArrayM89127e);
                                        }
                                        if (MobileSdkService.this.f94128B.m89129g()) {
                                            jSONObject.put("finalPackageUpdate", true);
                                        }
                                        MobileSdkService.this.f94128B = null;
                                    }
                                    if (MobileSdkService.this.f94137K != null) {
                                        jSONObject.put("oldestApps", MobileSdkService.this.f94137K);
                                        MobileSdkService.this.f94137K = null;
                                    }
                                    if (MobileSdkService.this.f94129C != null) {
                                        jSONObject.put("partialPkgHash", MobileSdkService.this.f94129C);
                                        MobileSdkService.this.f94129C = null;
                                    }
                                    if (MobileSdkService.this.f94130D != null) {
                                        jSONObject.put("rooted", MobileSdkService.this.f94130D);
                                        MobileSdkService.this.f94130D = null;
                                    }
                                    if (MobileSdkService.this.f94127A != null) {
                                        jSONObject.put("foregroundProcessHistory", MobileSdkService.this.f94127A);
                                        MobileSdkService.this.f94127A = null;
                                    }
                                    if (MobileSdkService.this.f94135I != null) {
                                        jSONObject.put("activity", MobileSdkService.this.f94135I.m89160b());
                                        MobileSdkService.this.f94135I = null;
                                    }
                                    if (MobileSdkService.this.f94131E != null) {
                                        jSONObject.put("locations", MobileSdkService.this.f94131E);
                                        MobileSdkService.this.f94131E = null;
                                    }
                                    if (MobileSdkService.this.f94132F != null) {
                                        jSONObject.put("cells", MobileSdkService.this.f94132F);
                                        MobileSdkService.this.f94132F = null;
                                    }
                                    if (MobileSdkService.this.f94133G != null) {
                                        jSONObject.put("accessPoints", MobileSdkService.this.f94133G);
                                        MobileSdkService.this.f94133G = null;
                                    }
                                    if (MobileSdkService.this.f94140N != null) {
                                        jSONObjectM89070c = MobileSdkService.this.f94140N.m89070c(1);
                                        if (jSONObjectM89070c != null) {
                                            jSONObject.put("cpu", jSONObjectM89070c);
                                        }
                                        MobileSdkService.this.f94140N = null;
                                    }
                                    MobileSdkService.this.getClass();
                                }
                                if (MobileSdkService.this.f94136J != null) {
                                    jSONObject.put("accelerometerSamples", new JSONObject().put("version", "1.0.0").put("data", MobileSdkService.this.f94136J));
                                    MobileSdkService.this.f94136J = null;
                                }
                                if (MobileSdkService.this.f94139M != null) {
                                    jSONObject.put("capture", new JSONObject().put("version", "1.0.0").put("data", MobileSdkService.this.f94139M));
                                    MobileSdkService.this.f94139M = null;
                                }
                                if (message.what != 1) {
                                    handlerC12586r.m89139h(jSONObjectPut);
                                } else {
                                    handlerC12586r.m89137f(jSONObjectPut);
                                }
                            } catch (Exception e4) {
                                C12572n1.m89095i(MobileSdkService.f94126O, "failed to build pkt", e4);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (MobileSdkService.this.f94147i) {
                        return;
                    }
                    MobileSdkService.this.m88966L();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.group_ib.sdk.MobileSdkService$d */
    /* JADX INFO: loaded from: classes10.dex */
    public static class ExecutorC12506d implements Executor {

        /* JADX INFO: renamed from: b */
        public final Handler f94168b;

        public ExecutorC12506d(Handler handler) {
            this.f94168b = handler;
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            this.f94168b.post(runnable);
        }
    }

    /* JADX INFO: renamed from: A */
    public final void m88958A(JSONArray jSONArray) {
        synchronized (this.f94154p) {
            if (this.f94133G != null) {
                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                    try {
                        this.f94133G.put(jSONArray.getJSONObject(i3));
                    } catch (Exception e3) {
                        C12572n1.m89092f(f94126O, "failed to add access point", e3);
                    }
                }
            } else {
                this.f94133G = jSONArray;
            }
            if (this.f94133G.length() > 50) {
                this.f94155q.m88978b(false);
            }
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m88959B(JSONArray jSONArray, JSONArray jSONArray2, JSONArray jSONArray3) {
        synchronized (this.f94154p) {
            if (jSONArray != null) {
                try {
                    this.f94159u = jSONArray;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (jSONArray2 != null) {
                this.f94160v = jSONArray2;
            }
            if (jSONArray3 != null) {
                this.f94161w = jSONArray3;
            }
            HandlerC12505c handlerC12505c = this.f94155q;
            if (handlerC12505c != null) {
                handlerC12505c.m88978b(false);
            }
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m88960C(JSONObject jSONObject) {
        synchronized (this.f94154p) {
            this.f94129C = jSONObject;
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m88961D() {
        synchronized (this.f94154p) {
            try {
                if (this.f94134H != null) {
                    return;
                }
                URL url = C12610x.f94497s;
                if (url == null) {
                    URL url2 = C12610x.f94480b;
                    String string = url2 != null ? url2.toString() : null;
                    if (string != null) {
                        try {
                            URL url3 = new URL(string.concat("/id.html"));
                            try {
                                C12610x.f94497s = url3;
                                url = url3;
                            } catch (Exception unused) {
                                url = url3;
                                C12572n1.m89094h("SharedSettings", "failed to get Global ID URL");
                            }
                        } catch (Exception unused2) {
                        }
                    }
                }
                if (url != null) {
                    synchronized (this.f94149k) {
                        try {
                            if (((InterfaceC12576o1) this.f94149k.get("GlobalIdentificationCapability")) == null) {
                                HandlerC12524d1 handlerC12524d1 = new HandlerC12524d1(this);
                                this.f94149k.put("GlobalIdentificationCapability", handlerC12524d1);
                                handlerC12524d1.sendEmptyMessage(1);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m88962F(JSONArray jSONArray) {
        synchronized (this.f94154p) {
            this.f94164z = jSONArray;
            this.f94155q.m88978b(false);
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m88963G(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        synchronized (this.f94154p) {
            try {
                if (this.f94131E == null) {
                    this.f94131E = new JSONArray();
                }
                this.f94131E.put(jSONObject);
                if (this.f94131E.length() >= 5) {
                    this.f94155q.m88978b(false);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: H */
    public final String m88964H() {
        C12603v0 c12603v0 = this.f94152n;
        String string = null;
        if (c12603v0 != null) {
            synchronized (c12603v0) {
                try {
                    HashMap mapM89165a = c12603v0.m89165a();
                    if (mapM89165a != null) {
                        StringBuilder sb = new StringBuilder();
                        for (Map.Entry entry : mapM89165a.entrySet()) {
                            sb.append((String) entry.getKey());
                            sb.append(C13832nb.f102278T);
                            sb.append((String) entry.getValue());
                            sb.append(';');
                        }
                        string = sb.toString();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return string;
    }

    /* JADX INFO: renamed from: J */
    public final void m88965J() {
        C12572n1.m89098l(f94126O, "Connection to Internet restored or changed");
        synchronized (this.f94149k) {
            try {
                Iterator it = this.f94149k.values().iterator();
                while (it.hasNext()) {
                    ((InterfaceC12576o1) it.next()).mo88988a(4);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        HandlerC12586r handlerC12586r = this.f94148j;
        if (handlerC12586r != null) {
            handlerC12586r.sendEmptyMessage(1);
        }
        C12572n1.m89093g();
    }

    /* JADX INFO: renamed from: L */
    public final void m88966L() {
        this.f94147i = true;
        synchronized (this.f94149k) {
            try {
                Iterator it = this.f94149k.values().iterator();
                while (it.hasNext()) {
                    ((InterfaceC12576o1) it.next()).mo88988a(64);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: O */
    public final void m88967O() {
        synchronized (this.f94149k) {
            try {
                Iterator it = this.f94149k.values().iterator();
                while (it.hasNext()) {
                    ((InterfaceC12576o1) it.next()).mo88988a(256);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: P */
    public final Looper m88968P() {
        return this.f94143d;
    }

    @Override // com.group_ib.sdk.C12534f1.b
    /* JADX INFO: renamed from: a */
    public final void mo88969a(int i3, Object obj) {
        String str;
        String str2;
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 5) {
                    return;
                }
                if (obj instanceof Boolean) {
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    C12572n1.m89100n(f94126O, "Application has just became ".concat(zBooleanValue ? "foreground" : C23480G2.f163257g));
                    synchronized (this.f94154p) {
                        try {
                            try {
                                if (this.f94127A == null) {
                                    this.f94127A = new JSONArray();
                                }
                                this.f94127A.put(new JSONObject().put("name", zBooleanValue ? C12610x.m89184l() : "null").put("elapsed", System.currentTimeMillis() - C12517c.f94184h));
                            } catch (Exception e3) {
                                C12572n1.m89092f(f94126O, "failed to add foreground history", e3);
                            }
                            HandlerC12505c handlerC12505c = this.f94155q;
                            if (handlerC12505c != null) {
                                handlerC12505c.m88978b(false);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    synchronized (this.f94149k) {
                        int i4 = zBooleanValue ? 16 : 32;
                        try {
                            Iterator it = this.f94149k.values().iterator();
                            while (it.hasNext()) {
                                ((InterfaceC12576o1) it.next()).mo88988a(i4);
                            }
                            this.f94151m = true;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    HandlerC12586r handlerC12586r = this.f94148j;
                    if (zBooleanValue) {
                        if (handlerC12586r != null) {
                            handlerC12586r.sendEmptyMessage(6);
                        }
                        C12572n1.m89099m();
                        return;
                    } else {
                        if (handlerC12586r != null) {
                            handlerC12586r.sendEmptyMessage(7);
                        }
                        C12572n1.m89097k();
                        return;
                    }
                }
                str = f94126O;
                str2 = "GC_FOREGROUND_STATUS_CHANGED called for non-boolean instance";
            } else if (obj instanceof WebView) {
                m88970t((WebView) obj);
                return;
            } else {
                str = f94126O;
                str2 = "GC_DISPATCH_ON_PAGE_STARTED called for non-WebView instance";
            }
        } else if (obj instanceof String) {
            String str3 = C12610x.f94479a;
            m88970t(null);
            return;
        } else {
            str = f94126O;
            str2 = "GC_DISPATCH_ON_SDK_SESSION_OPENED called for non-String value";
        }
        C12572n1.m89091e(str, str2);
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.f94141b;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
    }

    @Override // android.app.Service
    public final void onDestroy() {
        C12572n1.m89100n(f94126O, "onDestroy");
        try {
            C12534f1.f94229b.m89013a(Looper.getMainLooper());
            C12534f1.f94230c.m89013a(null);
            C12534f1.f94228a.shutdown();
            synchronized (this.f94149k) {
                try {
                    Iterator it = this.f94149k.values().iterator();
                    while (it.hasNext()) {
                        ((InterfaceC12576o1) it.next()).mo88987a();
                    }
                    this.f94149k.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            C12610x.f94501w = null;
            C12610x.m89179g();
            Looper looper = this.f94143d;
            if (looper != null) {
                looper.quit();
                this.f94143d = null;
            }
            this.f94145g = null;
            if (this.f94148j != null) {
                this.f94148j.sendEmptyMessage(3);
                this.f94148j = null;
            }
            this.f94142c = null;
            super.onDestroy();
        } catch (Exception e3) {
            C12572n1.m89095i(f94126O, e3.toString(), e3);
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i3, int i4) {
        super.onStartCommand(intent, i3, i4);
        return Build.VERSION.SDK_INT > 22 ? 2 : 1;
    }

    /* JADX INFO: renamed from: t */
    public final void m88970t(WebView webView) {
        String string;
        StringBuilder sb;
        String str;
        String string2;
        if (webView == null) {
            return;
        }
        synchronized (this) {
            try {
                if (!this.f94146h) {
                    C12572n1.m89100n(f94126O, "Mobile SDK still not opened, skip App WebView initialization");
                    return;
                }
                C12603v0 c12603v0 = this.f94152n;
                String string3 = null;
                HashMap mapM89165a = c12603v0 != null ? c12603v0.m89165a() : null;
                if (mapM89165a != null) {
                    try {
                        CookieManager cookieManager = CookieManager.getInstance();
                        cookieManager.setAcceptCookie(true);
                        cookieManager.setAcceptThirdPartyCookies(webView, true);
                        String url = webView.getUrl();
                        if (url == null) {
                            return;
                        }
                        URL url2 = new URL(url);
                        String host = url2.getHost();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(url2.getProtocol());
                        sb2.append("://");
                        sb2.append(host);
                        sb2.append(url2.getPort() != -1 ? StringUtils.PROCESS_POSTFIX_DELIMITER + url2.getPort() : "");
                        sb2.append(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
                        String string4 = sb2.toString();
                        for (Map.Entry entry : mapM89165a.entrySet()) {
                            cookieManager.setCookie(string4, ((String) entry.getKey()) + C14170v8.i.f104242b + ((String) entry.getValue()) + "; Domain=" + host);
                        }
                        cookieManager.flush();
                    } catch (MalformedURLException e3) {
                        C12572n1.m89095i(f94126O, "Application WebView holds malformed url", e3);
                        return;
                    } catch (Exception e4) {
                        C12572n1.m89092f(f94126O, "failed to access webkit cookie manager", e4);
                    }
                }
                try {
                    string = Settings.Secure.getString(getContentResolver(), "android_id");
                } catch (Exception unused) {
                    string = null;
                }
                if (C12548i0.m89047d(this)) {
                    sb = new StringBuilder();
                    sb.append("FHP Web Snippet params:\n\tcid: ");
                    sb.append(C12610x.f94479a);
                    sb.append("\n\tbackUrl: ");
                    URL url3 = C12610x.f94480b;
                    if (url3 != null) {
                        StringBuilder sb3 = new StringBuilder("//");
                        sb3.append(url3.getHost());
                        sb3.append(url3.getPort() != -1 ? StringUtils.PROCESS_POSTFIX_DELIMITER + url3.getPort() : "");
                        sb3.append(url3.getPath());
                        string2 = sb3.toString();
                    } else {
                        string2 = null;
                    }
                    sb.append(string2);
                    sb.append("\n");
                } else {
                    sb = null;
                }
                String str2 = C12610x.f94479a;
                if (mapM89165a == null || mapM89165a.isEmpty()) {
                    str = null;
                } else {
                    String str3 = (String) mapM89165a.get("cfids" + C12610x.f94479a);
                    String str4 = (String) mapM89165a.get("gssc" + C12610x.f94479a);
                    String str5 = (String) mapM89165a.get("__gsac_" + C12610x.f94479a);
                    str = String.format("if (typeof(window.gib.setCFIDS) === 'function') window.gib.setCFIDS('%s');\nif (typeof(window.gib.setGSSC) === 'function') window.gib.setGSSC('%s');\n if (typeof(window.gib.setGSAC) === 'function') window.gib.setGSAC('%s');\n", str3 != null ? str3 : "", str4 != null ? str4 : "", str5 != null ? str5 : "");
                    if (sb != null) {
                        if (str3 != null) {
                            sb.append("\tcfids: ");
                            sb.append(str3);
                            sb.append("\n");
                        }
                        if (str4 != null) {
                            sb.append("\tgssc: ");
                            sb.append(str4);
                            sb.append("\n");
                        }
                        if (str5 != null) {
                            sb.append("\tgsac: ");
                            sb.append(str5);
                            sb.append("\n");
                        }
                    }
                }
                StringBuilder sb4 = new StringBuilder("javascript:window.onGIBLoad=function(){\nwindow.gib.setAttribute('android_id', '");
                sb4.append(string);
                sb4.append("', {persistent: true});\n");
                if (str == null) {
                    str = "";
                }
                sb4.append(str);
                sb4.append("window.gib.init({cid:'");
                sb4.append(C12610x.f94479a);
                sb4.append("', \nbackUrl:'");
                URL url4 = C12610x.f94480b;
                if (url4 != null) {
                    StringBuilder sb5 = new StringBuilder("//");
                    sb5.append(url4.getHost());
                    sb5.append(url4.getPort() != -1 ? StringUtils.PROCESS_POSTFIX_DELIMITER + url4.getPort() : "");
                    sb5.append(url4.getPath());
                    string3 = sb5.toString();
                }
                sb4.append(string3);
                sb4.append("',\nsilentAlive: true});\nwindow.gib.mobileSdkSend = function() { typeof(window.AndroidSdk.send) === 'function' && window.AndroidSdk.send(); }\n};\nif(window.gib != undefined) window.onGIBLoad();\n");
                webView.loadUrl(sb4.toString());
                String str6 = f94126O;
                C12572n1.m89100n(str6, "App WebView notified to run embedded FHP Web Snippet");
                if (sb != null) {
                    C12572n1.m89091e(str6, sb.toString());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m88971u(C12517c.b bVar) {
        synchronized (this.f94149k) {
            try {
                InterfaceC12576o1 c12587r0 = (InterfaceC12576o1) this.f94149k.get(bVar.name());
                if (c12587r0 == null) {
                    switch (C12503a.f94165a[bVar.ordinal()]) {
                        case 1:
                            m88961D();
                            break;
                        case 2:
                            c12587r0 = new C12587r0(this);
                            break;
                        case 3:
                            c12587r0 = new C12580p1(this);
                            break;
                        case 4:
                            c12587r0 = new C12575o0(this);
                            break;
                        case 5:
                            c12587r0 = new HandlerC12579p0(this);
                            break;
                        case 6:
                            if (Thread.currentThread() != getMainLooper().getThread()) {
                                C12572n1.m89094h(f94126O, "Capability 'ActivityCollectionCapability' is tried to enable from non-UI thread, ignore");
                                return;
                            } else {
                                if (this.f94150l == null) {
                                    this.f94150l = new HandlerC12518c0(this);
                                }
                                c12587r0 = this.f94150l;
                            }
                            break;
                        case 7:
                            if (this.f94156r == null) {
                                this.f94156r = new HandlerC12590s(this);
                            }
                            c12587r0 = this.f94156r;
                            break;
                    }
                    if (c12587r0 != null) {
                        this.f94149k.put(bVar.name(), c12587r0);
                        c12587r0.run();
                        if (this.f94151m) {
                            c12587r0.mo88988a(16);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m88972v(C12543h0 c12543h0) {
        synchronized (this.f94154p) {
            this.f94158t = c12543h0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x004e A[Catch: all -> 0x0048, TryCatch #0 {all -> 0x0048, blocks: (B:6:0x0006, B:8:0x000a, B:9:0x0012, B:11:0x0018, B:17:0x0034, B:20:0x0039, B:29:0x005f, B:25:0x004a, B:27:0x004e, B:28:0x0055), top: B:33:0x0006 }] */
    /* JADX INFO: renamed from: w */
    public final void m88973w(C12568m1 c12568m1, boolean z2) {
        if (c12568m1 == null) {
            return;
        }
        synchronized (this.f94154p) {
            try {
                C12568m1 c12568m2 = this.f94162x;
                if (c12568m2 != null) {
                    Iterator<Map.Entry<String, Object>> it = c12568m1.entrySet().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Map.Entry<String, Object> next = it.next();
                            Object value = next.getValue();
                            Object obj = c12568m2.get(next.getKey());
                            if (((value == null) ^ (obj == null)) || (obj != null && !obj.toString().equals(value.toString()))) {
                                break;
                                break;
                            }
                        }
                    }
                    if (this.f94163y == null) {
                        this.f94163y = new C12568m1();
                    }
                    this.f94163y.putAll(c12568m1);
                    this.f94155q.m88978b(z2);
                } else {
                    if (this.f94163y == null) {
                        this.f94163y = new C12568m1();
                    }
                    this.f94163y.putAll(c12568m1);
                    this.f94155q.m88978b(z2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m88974x(C12583q0 c12583q0) {
        synchronized (this.f94154p) {
            try {
                C12583q0 c12583q1 = this.f94128B;
                if (c12583q1 != null) {
                    c12583q1.m89125c(c12583q0);
                } else {
                    this.f94128B = c12583q0;
                }
                this.f94155q.m88978b(false);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m88975y(String str) {
        synchronized (this.f94154p) {
            this.f94134H = str;
        }
        synchronized (this.f94149k) {
            try {
                InterfaceC12576o1 interfaceC12576o1 = (InterfaceC12576o1) this.f94149k.remove("GlobalIdentificationCapability");
                if (interfaceC12576o1 != null) {
                    interfaceC12576o1.mo88987a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public final synchronized void m88976z(String str, String str2) {
        C12603v0 c12603v0;
        try {
            C12603v0 c12603v1 = this.f94152n;
            if (c12603v1 != null) {
                c12603v1.m89166b("cfids" + C12610x.f94479a, str);
            }
            if (str2 != null && (c12603v0 = this.f94152n) != null) {
                c12603v0.m89166b("gssc" + C12610x.f94479a, str2);
            }
            if (!this.f94146h) {
                C12572n1.m89100n(f94126O, "Session opened: ".concat(str));
                InterfaceC12537g interfaceC12537g = C12610x.f94483e;
                if (interfaceC12537g != null) {
                    String str3 = C12610x.f94479a;
                    this.f94153o.post(new RunnableC12532f(interfaceC12537g, str));
                }
                C12534f1.f94229b.m89015c(1, str);
                synchronized (this.f94149k) {
                    try {
                        Iterator it = this.f94149k.values().iterator();
                        while (it.hasNext()) {
                            ((InterfaceC12576o1) it.next()).mo88988a(128);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.f94146h = true;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
