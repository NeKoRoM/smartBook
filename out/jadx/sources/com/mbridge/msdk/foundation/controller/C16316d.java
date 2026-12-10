package com.mbridge.msdk.foundation.controller;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.MBridgeSDK;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.C16377a;
import com.mbridge.msdk.foundation.entity.C16388l;
import com.mbridge.msdk.foundation.p246a.p247a.C16303a;
import com.mbridge.msdk.foundation.p252db.C16329g;
import com.mbridge.msdk.foundation.p252db.C16334l;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.same.net.p265e.C16431d;
import com.mbridge.msdk.foundation.same.p255b.C16401e;
import com.mbridge.msdk.foundation.same.p255b.EnumC16399c;
import com.mbridge.msdk.foundation.same.p259f.C16416a;
import com.mbridge.msdk.foundation.same.report.C16465h;
import com.mbridge.msdk.foundation.same.report.C16466i;
import com.mbridge.msdk.foundation.same.report.p268b.C16448c;
import com.mbridge.msdk.foundation.same.report.p268b.C16449d;
import com.mbridge.msdk.foundation.same.report.p269c.C16451a;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16491ah;
import com.mbridge.msdk.foundation.tools.C16492ai;
import com.mbridge.msdk.foundation.tools.C16508f;
import com.mbridge.msdk.foundation.tools.C16510h;
import com.mbridge.msdk.foundation.tools.C16528z;
import com.mbridge.msdk.foundation.tools.FastKV;
import com.mbridge.msdk.interstitialvideo.out.MBInterstitialVideoHandler;
import com.mbridge.msdk.out.MBRewardVideoHandler;
import com.mbridge.msdk.out.MBridgeSDKFactory;
import com.mbridge.msdk.p227b.C16165a;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.p229c.C16183j;
import com.mbridge.msdk.p229c.p230a.C16170b;
import com.mbridge.msdk.p234d.C16207b;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.controller.d */
/* JADX INFO: loaded from: classes3.dex */
public class C16316d {

    /* JADX INFO: renamed from: c */
    private static volatile C16316d f122747c;

    /* JADX INFO: renamed from: d */
    private int f122750d;

    /* JADX INFO: renamed from: e */
    private Map<String, Object> f122751e;

    /* JADX INFO: renamed from: f */
    private FastKV f122752f;

    /* JADX INFO: renamed from: h */
    private String f122754h;

    /* JADX INFO: renamed from: i */
    private String f122755i;

    /* JADX INFO: renamed from: j */
    private String f122756j;

    /* JADX INFO: renamed from: k */
    private Context f122757k;

    /* JADX INFO: renamed from: l */
    private String f122758l;

    /* JADX INFO: renamed from: m */
    private C16165a f122759m;

    /* JADX INFO: renamed from: n */
    private String f122760n;

    /* JADX INFO: renamed from: a */
    public final int f122748a = 2;

    /* JADX INFO: renamed from: g */
    private boolean f122753g = false;

    /* JADX INFO: renamed from: b */
    Handler f122749b = new Handler(Looper.getMainLooper()) { // from class: com.mbridge.msdk.foundation.controller.d.6
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            List list;
            List list2;
            try {
                int i3 = message.what;
                if (i3 == 2) {
                    Object obj = message.obj;
                    if (!(obj instanceof List) || (list = (List) obj) == null || list.size() <= 0) {
                        return;
                    }
                    C16465h c16465h = new C16465h(C16316d.this.f122757k, 0);
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        C16388l c16388l = (C16388l) list.get(i4);
                        Boolean bool = Boolean.FALSE;
                        if (i4 == list.size() - 1) {
                            bool = Boolean.TRUE;
                        }
                        c16465h.m112807a(c16388l, bool);
                    }
                    return;
                }
                if (i3 == 7) {
                    Object obj2 = message.obj;
                    if (obj2 == null || !(obj2 instanceof List) || (list2 = (List) obj2) == null) {
                        return;
                    }
                    list2.size();
                    return;
                }
                if (i3 != 9) {
                    return;
                }
                C16180g c16180g = (C16180g) message.obj;
                C16510h c16510hM111987d = C16315c.m112030m().m111987d();
                if (c16510hM111987d != null && c16510hM111987d.m113141b() && c16180g != null && c16180g.m111272L() == 1) {
                    C16449d.m112653a(C16316d.this.f122757k).m112667b();
                }
                if (c16510hM111987d == null || !c16510hM111987d.m113140a()) {
                    return;
                }
                C16448c.m112645a();
            } catch (Exception unused) {
                C16489af.m112967b("SDKController", "REPORT HANDLE ERROR!");
            }
        }
    };

    private C16316d() {
    }

    /* JADX INFO: renamed from: a */
    public static C16316d m112031a() {
        if (f122747c == null) {
            synchronized (C16316d.class) {
                try {
                    if (f122747c == null) {
                        f122747c = new C16316d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f122747c;
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m112032a(C16316d c16316d) {
        try {
            C16207b.class.getDeclaredMethod("start", null).invoke(C16207b.class.getMethod("getInstance", null).invoke(null, null), null);
        } catch (Throwable th) {
            C16489af.m112968b("SDKController", th.getMessage(), th);
        }
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m112033a(C16316d c16316d, final String str) {
        if (C16181h.m111482a() == null) {
            return;
        }
        C16181h c16181hM111482a = C16181h.m111482a();
        if (c16181hM111482a != null) {
            C16180g c16180gM111490b = c16181hM111482a.m111490b(str);
            if (c16180gM111490b != null) {
                MBridgeConstans.OMID_JS_SERVICE_URL = c16180gM111490b.m111284X();
                MBridgeConstans.OMID_JS_H5_URL = c16180gM111490b.m111283W();
                if (!TextUtils.isEmpty(c16180gM111490b.m111262B())) {
                    C16431d.m112589f().f123275h = c16180gM111490b.m111262B();
                    C16431d.m112589f().m112595b();
                }
                if (!TextUtils.isEmpty(c16180gM111490b.m111263C())) {
                    C16431d.m112589f().f123279l = c16180gM111490b.m111263C();
                    C16431d.m112589f().m112596c();
                }
            } else {
                MBridgeConstans.OMID_JS_SERVICE_URL = C16170b.f121697b;
                MBridgeConstans.OMID_JS_H5_URL = C16170b.f121696a;
            }
        }
        if (C16181h.m111482a().m111495d(str) && C16181h.m111482a().m111489a(str, 1, (String) null)) {
            if (C16303a.m111877a().m111879a("is_first_init", 0) != 0) {
                new C16183j().m111515b(c16316d.f122757k, str, c16316d.f122755i);
                return;
            }
            try {
                C16303a.m111877a().m111884b("is_first_init", 1);
                if (TextUtils.isEmpty(C16508f.m113135c())) {
                    c16316d.f122749b.postDelayed(new Runnable() { // from class: com.mbridge.msdk.foundation.controller.d.5
                        @Override // java.lang.Runnable
                        public final void run() {
                            new C16183j().m111515b(C16316d.this.f122757k, str, C16316d.this.f122755i);
                        }
                    }, 350L);
                } else {
                    new C16183j().m111515b(c16316d.f122757k, str, c16316d.f122755i);
                }
            } catch (Throwable unused) {
                new C16183j().m111515b(c16316d.f122757k, str, c16316d.f122755i);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    static /* synthetic */ void m112034b(C16316d c16316d) {
        List<C16377a> listM111367n;
        Object objNewInstance;
        Object objNewInstance2;
        try {
            C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
            if (c16180gM111490b == null || (listM111367n = c16180gM111490b.m111367n()) == null || listM111367n.size() <= 0) {
                return;
            }
            for (C16377a c16377a : listM111367n) {
                if (c16377a.m112257a() == 287) {
                    if (c16316d.f122757k != null && (objNewInstance = MBInterstitialVideoHandler.class.getConstructor(String.class, String.class).newInstance("", c16377a.m112258b())) != null) {
                        MBInterstitialVideoHandler.class.getMethod("loadFormSelfFilling", null).invoke(objNewInstance, null);
                    }
                } else if (c16377a.m112257a() == 94 && (objNewInstance2 = MBRewardVideoHandler.class.getConstructor(String.class, String.class).newInstance("", c16377a.m112258b())) != null) {
                    MBRewardVideoHandler.class.getMethod("loadFormSelfFilling", null).invoke(objNewInstance2, null);
                }
            }
        } catch (Throwable th) {
            if (MBridgeConstans.DEBUG) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m112038a(Map<String, Object> map, int i3) {
        if (MBridgeSDKFactory.getMBridgeSDK().getStatus() != MBridgeSDK.PLUGIN_LOAD_STATUS.COMPLETED) {
            C16489af.m112967b("SDKController", "preloaad failed,sdk do not inited");
            return;
        }
        this.f122751e = map;
        this.f122750d = i3;
        C16315c.m112030m().m111997k();
        if (map != null) {
            if (this.f122759m == null) {
                this.f122759m = new C16165a();
            }
            try {
                Map<String, Object> map2 = this.f122751e;
                if (map2 != null && map2.size() > 0 && this.f122751e.containsKey(MBridgeConstans.PROPERTIES_LAYOUT_TYPE)) {
                    int iIntValue = ((Integer) this.f122751e.get(MBridgeConstans.PROPERTIES_LAYOUT_TYPE)).intValue();
                    if (iIntValue == 0) {
                        Map<String, Object> map3 = this.f122751e;
                        int i4 = this.f122750d;
                        try {
                            Class<?> cls = Class.forName("com.mbridge.msdk.mbnative.f.a");
                            cls.getMethod("preload", Map.class, Integer.TYPE).invoke(cls.newInstance(), map3, Integer.valueOf(i4));
                        } catch (Exception unused) {
                        }
                    } else if (1 != iIntValue && 2 != iIntValue) {
                        C16489af.m112967b("SDKController", "unknow layout type in preload");
                    }
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m112039a(Map map, final Context context) {
        Object obj;
        String string;
        if (context != null) {
            if (!TextUtils.isEmpty(MBridgeConstans.DEVELOPER_CUSTOM_PACKAGE)) {
                C16315c.m112030m().m111992f(MBridgeConstans.DEVELOPER_CUSTOM_PACKAGE);
            } else if (map.containsKey(MBridgeConstans.KEY_MBRIDGE_CUSTOM_PACKAGE_NAME) && (obj = map.get(MBridgeConstans.KEY_MBRIDGE_CUSTOM_PACKAGE_NAME)) != null) {
                String str = (String) obj;
                if (!TextUtils.isEmpty(str)) {
                    C16315c.m112030m().m111992f(str);
                }
            }
            if (map != null) {
                if (map.containsKey(MBridgeConstans.ID_MBRIDGE_APPID)) {
                    this.f122754h = (String) map.get(MBridgeConstans.ID_MBRIDGE_APPID);
                }
                if (map.containsKey(MBridgeConstans.ID_MBRIDGE_APPKEY)) {
                    this.f122755i = (String) map.get(MBridgeConstans.ID_MBRIDGE_APPKEY);
                }
                if (map.containsKey(MBridgeConstans.ID_MBRIDGE_WX_APPID)) {
                    this.f122760n = (String) map.get(MBridgeConstans.ID_MBRIDGE_WX_APPID);
                }
                if (map.containsKey(MBridgeConstans.PACKAGE_NAME_MANIFEST)) {
                    this.f122756j = (String) map.get(MBridgeConstans.PACKAGE_NAME_MANIFEST);
                }
                if (map.containsKey(MBridgeConstans.ID_MBRIDGE_STARTUPCRASH)) {
                    this.f122758l = (String) map.get(MBridgeConstans.ID_MBRIDGE_STARTUPCRASH);
                }
            }
            this.f122757k = context.getApplicationContext();
            C16315c.m112030m().m111982b(this.f122757k);
            C16315c.m112030m().m111988d(this.f122754h);
            C16315c.m112030m().m111990e(this.f122755i);
            C16315c.m112030m().m111976a(this.f122760n);
            C16315c.m112030m().m111986c(this.f122756j);
            C16315c.m112030m().m111975a(new AbstractC16310a.a() { // from class: com.mbridge.msdk.foundation.controller.d.4
            }, this.f122749b);
            try {
                C16431d.m112589f().m112598e();
            } catch (Throwable th) {
                C16489af.m112967b("SDKController", th.getMessage());
            }
            if (this.f122753g) {
                return;
            }
            C16492ai.m112993a(this.f122757k);
            Context applicationContext = this.f122757k.getApplicationContext();
            try {
                if (this.f122752f == null) {
                    try {
                        this.f122752f = new FastKV.Builder(C16401e.m112503a(EnumC16399c.MBRIDGE_700_CONFIG), C16528z.m113184a("H+tU+FeXHM==")).build();
                    } catch (Exception unused) {
                        this.f122752f = null;
                    }
                }
                FastKV fastKV = this.f122752f;
                String string2 = "";
                if (fastKV != null) {
                    String string3 = fastKV.getString(C16528z.m113184a("H+tU+bfPhM=="), "");
                    String string4 = this.f122752f.getString(C16528z.m113184a("H+tU+Fz8"), "");
                    if (TextUtils.isEmpty(C16393a.f123074V) && TextUtils.isEmpty(C16393a.f123083g)) {
                        C16393a.f123074V = C16303a.m111877a().m111880a(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B);
                        C16393a.f123083g = C16303a.m111877a().m111880a("c");
                    }
                    if (!TextUtils.isEmpty(string3) || !TextUtils.isEmpty(string4)) {
                        C16393a.f123074V = string3;
                        C16393a.f123083g = string4;
                        C16303a.m111877a().m111882a(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, C16393a.f123074V);
                        C16303a.m111877a().m111882a("c", C16393a.f123083g);
                    } else if (!TextUtils.isEmpty(C16393a.f123074V) || !TextUtils.isEmpty(C16393a.f123083g)) {
                        this.f122752f.putString(C16528z.m113184a("H+tU+bfPhM=="), C16393a.f123074V);
                        this.f122752f.putString(C16528z.m113184a("H+tU+Fz8"), C16393a.f123083g);
                    }
                } else {
                    SharedPreferences sharedPreferences = applicationContext.getSharedPreferences(C16528z.m113184a("H+tU+FeXHM=="), 0);
                    if (sharedPreferences != null) {
                        string2 = sharedPreferences.getString(C16528z.m113184a("H+tU+bfPhM=="), "");
                        string = sharedPreferences.getString(C16528z.m113184a("H+tU+Fz8"), "");
                    } else {
                        string = "";
                    }
                    if (TextUtils.isEmpty(C16393a.f123074V) && TextUtils.isEmpty(C16393a.f123083g)) {
                        C16393a.f123074V = C16303a.m111877a().m111880a(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B);
                        C16393a.f123083g = C16303a.m111877a().m111880a("c");
                    }
                    if (!TextUtils.isEmpty(string2) || !TextUtils.isEmpty(string)) {
                        C16393a.f123074V = string2;
                        C16393a.f123083g = string;
                        C16303a.m111877a().m111882a(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, C16393a.f123074V);
                        C16303a.m111877a().m111882a("c", C16393a.f123083g);
                    } else if ((!TextUtils.isEmpty(C16393a.f123074V) || !TextUtils.isEmpty(C16393a.f123083g)) && sharedPreferences != null) {
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        editorEdit.putString(C16528z.m113184a("H+tU+bfPhM=="), C16393a.f123074V);
                        editorEdit.putString(C16528z.m113184a("H+tU+Fz8"), C16393a.f123083g);
                        editorEdit.apply();
                    }
                }
            } catch (Throwable th2) {
                C16489af.m112968b("SDKController", th2.getMessage(), th2);
            }
            try {
                C16416a.m112553b().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.controller.d.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        Looper.prepare();
                        C16316d.m112032a(C16316d.this);
                        C16316d.m112034b(C16316d.this);
                        Looper.loop();
                    }
                });
                C16416a.m112553b().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.controller.d.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        C16316d c16316d = C16316d.this;
                        C16316d.m112033a(c16316d, c16316d.f122754h);
                        if (!TextUtils.isEmpty(C16316d.this.f122754h)) {
                            C16303a.m111877a().m111882a(MBridgeConstans.SDK_APP_ID, C16316d.this.f122754h);
                        }
                        new C16465h(C16316d.this.f122757k).m112804a();
                        C16316d.this.m112040b();
                    }
                });
                C16466i.m112834c();
            } catch (Exception unused2) {
                C16489af.m112967b("SDKController", "get app setting failed");
            }
            this.f122753g = true;
            C16485ab.m112903g(context);
            long jM111292aA = C16181h.m111482a().m111485a(this.f122754h).m111292aA();
            if (jM111292aA != 1300) {
                this.f122749b.postDelayed(new Runnable() { // from class: com.mbridge.msdk.foundation.controller.d.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C16485ab.m112899e(context);
                    }
                }, jM111292aA);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m112040b() {
        if (this.f122757k == null || this.f122749b == null) {
            return;
        }
        try {
            int i3 = C16491ah.m112977a().m112988a("e_r_r_c_t_r_l", false) ? 5 : 1;
            C16451a.m112676a();
            Context context = this.f122757k;
            List<C16388l> listM112216a = (context != null && C16334l.m112212a(C16329g.m112189a(context)).m112214a() > 0) ? C16334l.m112212a(C16329g.m112189a(context)).m112216a(i3) : null;
            if (listM112216a == null || listM112216a.size() <= 0) {
                return;
            }
            Message messageObtainMessage = this.f122749b.obtainMessage();
            messageObtainMessage.what = 2;
            messageObtainMessage.obj = listM112216a;
            this.f122749b.sendMessage(messageObtainMessage);
        } catch (Exception unused) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("SDKController", "report netstate error !");
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m112041c() {
        Handler handler = this.f122749b;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }
}
