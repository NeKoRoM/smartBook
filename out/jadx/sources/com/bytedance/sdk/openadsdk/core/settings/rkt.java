package com.bytedance.sdk.openadsdk.core.settings;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.SystemClock;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.applovin.sdk.AppLovinMediationProvider;
import com.bytedance.sdk.component.adexpress.AlY.C5975Sg;
import com.bytedance.sdk.component.adexpress.YFl.p117Sg.C5991Sg;
import com.bytedance.sdk.component.adexpress.YFl.p117Sg.C5994wN;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.utils.C6122EH;
import com.bytedance.sdk.component.utils.C6135vc;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.multipro.C6863Sg;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.json.C13467f5;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;
import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p416o.AbstractC25372a;

/* JADX INFO: loaded from: classes7.dex */
public class rkt implements pDU.YFl, InterfaceC6798vc {
    private final InterfaceC6799wN.Sg<Set<String>> Cfr;
    final InterfaceC6799wN.Sg<ConcurrentHashMap<String, Integer>> DSW;

    /* JADX INFO: renamed from: EH */
    private final C6777GA f67008EH;

    /* JADX INFO: renamed from: GA */
    private final C6781nc f67009GA;

    /* JADX INFO: renamed from: Ga */
    private final InterfaceC6799wN.Sg<Map<String, Integer>> f67010Ga;
    private final BroadcastReceiver UZM;
    private NjR VOe;
    private boolean Wwa;

    /* JADX INFO: renamed from: YI */
    private final Runnable f67011YI;
    private int aIu;
    private final Set<String> dXO;

    /* JADX INFO: renamed from: hQ */
    private InterfaceC6799wN.Sg<JSONObject> f67012hQ;

    /* JADX INFO: renamed from: lG */
    private volatile boolean f67013lG;

    /* JADX INFO: renamed from: nc */
    private Set<String> f67014nc;
    private final com.bytedance.sdk.openadsdk.core.settings.YFl pDU;

    /* JADX INFO: renamed from: qO */
    private int f67015qO;
    InterfaceC6799wN.Sg<com.bytedance.sdk.openadsdk.AlY.YFl.pDU> qsH;
    private final AtomicBoolean rkt;
    private boolean wXo;
    public static final String YFl = AbstractC25372a.m161934a("_", new CharSequence[]{"bus_con_collect", Sco.wXo()});

    /* JADX INFO: renamed from: Sg */
    public static final String f67002Sg = AbstractC25372a.m161934a("_", new CharSequence[]{"bus_con", Sco.wXo(), Sco.aIu(), "timeout"});

    /* JADX INFO: renamed from: tN */
    public static final String f67005tN = AbstractC25372a.m161934a("_", new CharSequence[]{"bus_con", Sco.wXo(), Sco.aIu(), "alpha"});
    private static final String NjR = Sco.pDU();

    /* JADX INFO: renamed from: eT */
    private static final com.bytedance.sdk.component.qsH.qsH f67004eT = new com.bytedance.sdk.component.qsH.qsH("TemplateReInitTask") { // from class: com.bytedance.sdk.openadsdk.core.settings.rkt.1
        @Override // java.lang.Runnable
        public void run() {
            C5994wN.m57040Sg().NjR();
            C5994wN.m57040Sg().m57043Sg(false);
            C5991Sg.m57018Sg();
            C5994wN.m57040Sg().m57044tN();
        }
    };
    public static String AlY = "";

    /* JADX INFO: renamed from: wN */
    public static String f67007wN = AndroidTcfDataSource.TCF_TCSTRING_KEY;
    private static boolean YoT = false;

    /* JADX INFO: renamed from: Ne */
    private static final ConcurrentLinkedQueue<AbstractC6776EH.YFl> f67001Ne = new ConcurrentLinkedQueue<>();

    /* JADX INFO: renamed from: bZ */
    private static final C6780eT f67003bZ = new C6780eT();

    /* JADX INFO: renamed from: vc */
    static final ConcurrentHashMap<String, Integer> f67006vc = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.settings.rkt$11 */
    /* JADX INFO: loaded from: classes10.dex */
    class C678611 extends BroadcastReceiver {

        /* JADX INFO: renamed from: Sg */
        private final Runnable f67016Sg = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.settings.rkt.11.1
            @Override // java.lang.Runnable
            public void run() {
                C6979mn.m60174Sg(new com.bytedance.sdk.component.qsH.qsH("LoadLocalData") { // from class: com.bytedance.sdk.openadsdk.core.settings.rkt.11.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            rkt.this.mo59639Sg();
                        } catch (Exception unused) {
                        }
                    }
                });
            }
        };

        C678611() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, final Intent intent) {
            if (intent == null) {
                return;
            }
            C6979mn.m60174Sg(new com.bytedance.sdk.component.qsH.qsH("setting_receiver") { // from class: com.bytedance.sdk.openadsdk.core.settings.rkt.11.2
                @Override // java.lang.Runnable
                public void run() {
                    String action = intent.getAction();
                    if ("_tryFetRemoDat".equals(action)) {
                        rkt.this.YFl(intent.getIntExtra("_source", 0), intent.getBooleanExtra("_force", false));
                    } else if ("_dataChanged".equals(action)) {
                        com.bytedance.sdk.component.utils.DSW.YFl().removeCallbacks(C678611.this.f67016Sg);
                        com.bytedance.sdk.component.utils.DSW.YFl().postDelayed(C678611.this.f67016Sg, 10000L);
                    }
                }
            });
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static final class YFl {
        static final rkt YFl = new rkt();
    }

    private rkt() {
        this.f67014nc = Collections.synchronizedSet(new HashSet());
        this.f67009GA = new C6781nc();
        this.pDU = new com.bytedance.sdk.openadsdk.core.settings.YFl();
        this.f67008EH = new C6777GA(new AbstractC6776EH.YFl() { // from class: com.bytedance.sdk.openadsdk.core.settings.rkt.6
            @Override // com.bytedance.sdk.openadsdk.core.settings.AbstractC6776EH.YFl
            /* JADX INFO: renamed from: Sg */
            public void mo59620Sg() {
                if (rkt.f67001Ne == null || rkt.f67001Ne.isEmpty()) {
                    return;
                }
                Iterator it = rkt.f67001Ne.iterator();
                while (it.hasNext()) {
                    ((AbstractC6776EH.YFl) it.next()).mo59620Sg();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.settings.AbstractC6776EH.YFl
            public void YFl() {
                AbstractC6776EH.YFl[] yFlArr;
                boolean unused = rkt.YoT = true;
                if (rkt.f67001Ne == null || rkt.f67001Ne.size() == 0 || (yFlArr = (AbstractC6776EH.YFl[]) rkt.f67001Ne.toArray()) == null) {
                    return;
                }
                for (AbstractC6776EH.YFl yFl : yFlArr) {
                    yFl.YFl();
                }
            }
        });
        this.rkt = new AtomicBoolean(false);
        this.f67013lG = false;
        this.Wwa = false;
        this.f67015qO = 5000;
        this.aIu = 10;
        C678611 c678611 = new C678611();
        this.UZM = c678611;
        this.f67011YI = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.settings.rkt.12
            @Override // java.lang.Runnable
            public void run() {
                rkt.this.AlY(2);
                rkt.this.m59699qf();
            }
        };
        this.DSW = new InterfaceC6799wN.Sg<ConcurrentHashMap<String, Integer>>() { // from class: com.bytedance.sdk.openadsdk.core.settings.rkt.13
            @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6799wN.Sg
            /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
            public ConcurrentHashMap<String, Integer> mo59700Sg(String str) {
                if (TextUtils.isEmpty(str)) {
                    return rkt.f67006vc;
                }
                ConcurrentHashMap<String, Integer> concurrentHashMap = new ConcurrentHashMap<>();
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        int iOptInt = jSONObject.optInt(next, 100);
                        if (!TextUtils.isEmpty(next) && iOptInt >= 0 && iOptInt <= 100) {
                            concurrentHashMap.put(next, Integer.valueOf(iOptInt));
                        }
                    }
                } catch (JSONException e3) {
                    Log.i("TTAD.SdkSettings", e3.getMessage());
                }
                return concurrentHashMap;
            }
        };
        this.f67010Ga = new InterfaceC6799wN.Sg<Map<String, Integer>>() { // from class: com.bytedance.sdk.openadsdk.core.settings.rkt.2
            @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6799wN.Sg
            /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
            public Map<String, Integer> mo59700Sg(String str) {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    HashMap map = new HashMap(jSONObject.length());
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        if (!TextUtils.isEmpty(next)) {
                            int iOptInt = jSONObject.optInt(next, 100);
                            if (iOptInt < 0 || iOptInt > 100) {
                                map.put(next, 100);
                            } else {
                                map.put(next, Integer.valueOf(iOptInt));
                            }
                        }
                    }
                    return map;
                } catch (Exception e3) {
                    com.bytedance.sdk.component.utils.YoT.m57490Sg("get applog rate from sp failed:" + e3.getMessage());
                    return null;
                }
            }
        };
        this.dXO = new HashSet();
        this.Cfr = new InterfaceC6799wN.Sg<Set<String>>() { // from class: com.bytedance.sdk.openadsdk.core.settings.rkt.3
            @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6799wN.Sg
            /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
            public Set<String> mo59700Sg(String str) {
                HashSet hashSet = new HashSet();
                if (!TextUtils.isEmpty(str)) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        int iOptInt = jSONObject.optInt("applog_count");
                        if (iOptInt >= 2 && iOptInt <= 100) {
                            rkt.this.aIu = iOptInt;
                        }
                        int iOptInt2 = jSONObject.optInt("applog_interval");
                        if (iOptInt2 >= 100 && iOptInt2 <= 30000) {
                            rkt.this.f67015qO = iOptInt2;
                        }
                        JSONArray jSONArray = jSONObject.getJSONArray("core_label_arr");
                        if (jSONArray != null) {
                            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                                String string = jSONArray.getString(i3);
                                if (!TextUtils.isEmpty(string)) {
                                    hashSet.add(string);
                                }
                            }
                        }
                    } catch (JSONException e3) {
                        Log.i("TTAD.SdkSettings", e3.getMessage());
                    }
                }
                return hashSet.size() == 0 ? new HashSet(Arrays.asList("click", C13467f5.f100134u, "insight_log", "mrc_show")) : hashSet;
            }
        };
        this.f67012hQ = new InterfaceC6799wN.Sg<JSONObject>() { // from class: com.bytedance.sdk.openadsdk.core.settings.rkt.4
            @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6799wN.Sg
            /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
            public JSONObject mo59700Sg(String str) {
                JSONObject jSONObject;
                try {
                    jSONObject = new JSONObject(str);
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.YoT.YFl("TTAD.SdkSettings", th.getMessage());
                    jSONObject = null;
                }
                return jSONObject == null ? new JSONObject() : jSONObject;
            }
        };
        this.qsH = new InterfaceC6799wN.Sg<com.bytedance.sdk.openadsdk.AlY.YFl.pDU>() { // from class: com.bytedance.sdk.openadsdk.core.settings.rkt.5
            private com.bytedance.sdk.openadsdk.AlY.YFl.pDU.YFl YFl(JSONObject jSONObject) {
                if (jSONObject != null) {
                    return new com.bytedance.sdk.openadsdk.AlY.YFl.pDU.YFl(jSONObject.optInt("retry_times", -1), jSONObject.optInt("time_interval", -1));
                }
                return null;
            }

            @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6799wN.Sg
            /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
            public com.bytedance.sdk.openadsdk.AlY.YFl.pDU mo59700Sg(String str) {
                com.bytedance.sdk.openadsdk.AlY.YFl.pDU pdu = new com.bytedance.sdk.openadsdk.AlY.YFl.pDU();
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    pdu.YFl(jSONObject.optInt("enable_strategy", 0) == 1);
                    pdu.YFl(YFl(jSONObject.optJSONObject("default")));
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("adid_configs");
                    if (jSONObjectOptJSONObject != null) {
                        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            pdu.YFl(next, YFl(jSONObjectOptJSONObject.getJSONObject(next)));
                        }
                    }
                } catch (Exception unused) {
                }
                return pdu;
            }
        };
        try {
            Context contextYFl = C6707lG.YFl();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("_dataChanged");
            if (Build.VERSION.SDK_INT >= 33) {
                contextYFl.registerReceiver(c678611, intentFilter, 4);
            } else {
                contextYFl.registerReceiver(c678611, intentFilter);
            }
        } catch (Exception e3) {
            com.bytedance.sdk.component.utils.YoT.YFl("TTAD.SdkSettings", "", e3);
        }
    }

    @Nullable
    private static SharedPreferences AlY(Context context) {
        try {
            return PreferenceManager.getDefaultSharedPreferences(context);
        } catch (Exception unused) {
            return null;
        }
    }

    private String EAq() {
        return this.f67008EH.YFl("force_language", "");
    }

    public static boolean HVP() {
        return YoT;
    }

    /* JADX INFO: renamed from: JT */
    private long m59690JT() {
        long jYFl = this.f67008EH.YFl("req_inter_min", TTAdConstant.AD_MAX_EVENT_TIME);
        return (jYFl < 0 || jYFl > 86400000) ? TTAdConstant.AD_MAX_EVENT_TIME : jYFl;
    }

    public static InterfaceC6798vc JwO() {
        if (C6707lG.YFl() != null) {
            return YFl.YFl;
        }
        IllegalStateException illegalStateException = new IllegalStateException("context is null");
        Log.e("Pangle", "context is null", illegalStateException);
        ApmHelper.reportCustomError("context is null", "context is null", illegalStateException);
        return f67003bZ;
    }

    /* JADX INFO: renamed from: Sg */
    public static int m59692Sg(Context context) {
        SharedPreferences sharedPreferencesAlY;
        if (context == null || (sharedPreferencesAlY = AlY(context)) == null) {
            return -2;
        }
        int i3 = sharedPreferencesAlY.getInt("IABTCF_CmpSdkID", Integer.MIN_VALUE);
        int i4 = sharedPreferencesAlY.getInt("IABTCF_CmpSdkVersion", Integer.MIN_VALUE);
        if (i3 == Integer.MIN_VALUE && i4 == Integer.MIN_VALUE) {
            return -2;
        }
        return sharedPreferencesAlY.getInt("IABTCF_gdprApplies", -1);
    }

    /* JADX INFO: renamed from: Sg */
    private static void m59694Sg(int i3, boolean z2) {
        Context contextYFl = C6707lG.YFl();
        if (contextYFl != null) {
            try {
                Intent intent = new Intent();
                intent.setPackage(contextYFl.getPackageName());
                intent.setAction("_tryFetRemoDat");
                intent.putExtra("_force", z2);
                intent.putExtra("_source", i3);
                contextYFl.sendBroadcast(intent);
            } catch (Throwable unused) {
            }
        }
    }

    public static void YFl(AbstractC6776EH.YFl yFl) {
        ConcurrentLinkedQueue<AbstractC6776EH.YFl> concurrentLinkedQueue = f67001Ne;
        if (concurrentLinkedQueue.contains(yFl)) {
            return;
        }
        concurrentLinkedQueue.add(yFl);
    }

    private Set<String> agS() {
        return (Set) this.f67008EH.YFl("perf_con_applog_send", this.dXO, this.Cfr);
    }

    private long dBO() {
        return this.f67008EH.YFl("last_req_time", 0L);
    }

    private int rog() {
        return this.f67008EH.YFl("coppa", -99);
    }

    /* JADX INFO: renamed from: tN */
    private static int m59697tN(boolean z2) {
        return z2 ? 20 : 5;
    }

    /* JADX INFO: renamed from: tN */
    public static String m59698tN(Context context) {
        SharedPreferences sharedPreferencesAlY;
        return (context == null || (sharedPreferencesAlY = AlY(context)) == null) ? "" : sharedPreferencesAlY.getString(f67007wN, "");
    }

    public static void wqc() {
        Context contextYFl;
        if (C6863Sg.m59812tN() && (contextYFl = C6707lG.YFl()) != null) {
            try {
                Intent intent = new Intent();
                intent.setPackage(contextYFl.getPackageName());
                intent.setAction("_dataChanged");
                contextYFl.sendBroadcast(intent);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.YoT.YFl("TTAD.SdkSettings", "", th);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: Af */
    public int mo59621Af() {
        return this.f67008EH.YFl("perf_con_close_button_delay_check_time", -1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public String AfY() {
        return this.f67008EH.YFl("bus_con_express_host", "https://sf16-static.i18n-pglstatp.com/obj/ad-pattern-sg/");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public int AlY() {
        return this.f67008EH.YFl("max_tpl_cnts", 100);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public void AlY(@TTSdkSettings.FETCH_REQUEST_SOURCE int i3) {
        YFl(i3, false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public boolean AlY(String str) {
        return mo59630Ga(str).Cfr;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public boolean BPI() {
        int iYFl = this.f67008EH.YFl("privacy_ad_enable", Integer.MAX_VALUE);
        if (iYFl == 1) {
            return true;
        }
        if (iYFl == 0) {
            return false;
        }
        int iRkt = Sco.rkt();
        return iRkt == 1 || iRkt == 2 || iRkt == 3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: Bh */
    public boolean mo59622Bh() {
        return this.f67008EH.YFl("privacy_debug_unlock", 1) != 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: Bn */
    public int mo59623Bn() {
        return this.f67008EH.YFl("perf_con_thread_stack_size", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public int Cfr(String str) {
        Integer num;
        Map map = (Map) this.f67008EH.YFl("perf_con_applog_rate", null, this.f67010Ga);
        if (map == null || (num = (Integer) map.get(str)) == null || num.intValue() < 0 || num.intValue() > 100) {
            return 100;
        }
        return num.intValue();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public void Cfr() {
        String strEAq = EAq();
        if (TextUtils.isEmpty(strEAq)) {
            return;
        }
        if (strEAq.equals("zh-Hant")) {
            com.bytedance.sdk.component.utils.NjR.YFl(C6707lG.YFl(), "zh", "tw");
        } else {
            com.bytedance.sdk.component.utils.NjR.YFl(C6707lG.YFl(), strEAq, null);
        }
        try {
            TTAdDislikeToast.onResourceUpdated();
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.YFl("TTAD.SdkSettings", th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public boolean Cqy() {
        return this.f67008EH.YFl("read_video_from_cache", 1) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public int DSW(String str) {
        return mo59630Ga(str).Wwa;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public void DSW() {
        this.f67008EH.YFl().YFl("tt_sdk_settings").YFl("ab_test_param").YFl();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public boolean DjU() {
        return this.f67008EH.YFl("perf_con_adlog_turn_off_retry_stats", 0) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public int ECi() {
        return this.f67008EH.YFl(f67002Sg, 10000);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: EH */
    public int mo59624EH() {
        agS();
        return this.f67015qO;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: EH */
    public int mo59625EH(String str) {
        return mo59630Ga(str).f66986nc;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: GA */
    public int mo59626GA(String str) {
        return mo59630Ga(String.valueOf(str)).qsH;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: GA */
    public Set<String> mo59627GA() {
        return agS();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: GS */
    public int mo59628GS() {
        return this.f67008EH.YFl("ivrv_downward", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: Ga */
    public int mo59629Ga() {
        int iYFl = this.f67008EH.YFl("fetch_tpl_timeout_ctrl", 3000);
        if (iYFl <= 0) {
            return 3000;
        }
        return iYFl;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    @NonNull
    /* JADX INFO: renamed from: Ga */
    public C6778Sg mo59630Ga(String str) {
        return C6797tN.YFl(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public JSONObject Gmi() {
        return (JSONObject) this.f67008EH.YFl("perf_con_thread_pool_config", new JSONObject(), this.f67012hQ);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public com.bytedance.sdk.openadsdk.AlY.YFl.pDU Gnp() {
        return (com.bytedance.sdk.openadsdk.AlY.YFl.pDU) this.f67008EH.YFl("perf_con_track_url_strategy", com.bytedance.sdk.openadsdk.AlY.YFl.pDU.YFl, this.qsH);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public int Hjb() {
        return this.f67008EH.YFl("blank_detect_rate", 30);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public boolean IXB() {
        return this.f67008EH.YFl("bus_con_rewardedfull_link", 0) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: Jc */
    public int mo59631Jc() {
        int iYFl = this.f67008EH.YFl("perf_con_webview_cache_count_v3", 0);
        if (iYFl < 0) {
            return 0;
        }
        return iYFl;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: Ld */
    public boolean mo59632Ld() {
        return this.f67008EH.YFl("global_rate", 1.0f) == 1.0f;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: Ne */
    public int mo59633Ne(String str) {
        return mo59630Ga(str).f66971Ga;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: Ne */
    public boolean mo59634Ne() {
        return this.f67008EH.YFl("landingpage_new_style", -1) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public int NjR(String str) {
        if (str == null) {
            return 1500;
        }
        return mo59630Ga(str).rkt;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public boolean NjR() {
        return this.f67008EH.YFl("support_tnc", 1) != 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: PT */
    public boolean mo59635PT() {
        return this.f67008EH.YFl("bus_con_video_keep_screen_on", 1) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: RX */
    public int mo59636RX() {
        int iYFl = this.f67008EH.YFl("perf_con_webview_preload_cache", 0);
        if (iYFl < 0) {
            return 0;
        }
        if (iYFl > 5) {
            return 5;
        }
        int iMo59643VB = mo59643VB();
        return iYFl > iMo59643VB ? iMo59643VB : iYFl;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public boolean SVa() {
        return this.f67008EH.YFl("perf_con_use_new_thread_pool", 0) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public String Sco() {
        return this.f67008EH.YFl("policy_url", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: Sg */
    public int mo59637Sg(int i3) {
        return mo59630Ga(String.valueOf(i3)).f66973Sg;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: Sg */
    public int mo59638Sg(String str) {
        Integer num;
        Map map = (Map) this.f67008EH.YFl("perf_con_stats_rate", f67006vc, this.DSW);
        if (map == null || (num = (Integer) map.get(str)) == null || num.intValue() < 0 || num.intValue() > 100) {
            return 100;
        }
        return num.intValue();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    @WorkerThread
    /* JADX INFO: renamed from: Sg */
    public synchronized void mo59639Sg() {
        SystemClock.elapsedRealtime();
        boolean z2 = this.f67013lG;
        this.f67009GA.YFl(this.f67013lG);
        this.pDU.YFl(this.f67013lG);
        this.f67008EH.YFl(this.f67013lG);
        C6797tN.YFl(!z2);
        com.bytedance.sdk.openadsdk.core.NjR.m58904Sg().AlY(rog());
        this.f67013lG = true;
        SystemClock.elapsedRealtime();
        if (!z2) {
            com.bytedance.sdk.openadsdk.core.pDU.m59522Sg().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.settings.rkt.7
                @Override // java.lang.Runnable
                public void run() {
                    if (!pDU.YFl()) {
                        com.bytedance.sdk.openadsdk.multipro.aidl.YFl.YFl().m59825Sg();
                    } else {
                        rkt.this.AlY(1);
                        rkt.this.m59699qf();
                    }
                }
            }, 1000L);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: Sg */
    public void mo59640Sg(JSONObject jSONObject, InterfaceC6799wN.YFl yFl) {
        if (jSONObject.has("is_gdpr_user")) {
            int iOptInt = jSONObject.optInt("is_gdpr_user", -1);
            yFl.YFl("isGdprUser", (iOptInt == -1 || iOptInt == 1 || iOptInt == 0) ? iOptInt : -1);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: UI */
    public int mo59641UI() {
        return this.f67008EH.YFl("isGdprUser", -1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: UT */
    public boolean mo59642UT() {
        return this.f67008EH.YFl("perf_con_adlog_turn_off_retry_ad", 0) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public int UZM(String str) {
        return mo59630Ga(str).f66985mn;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public DSW UZM() {
        return (DSW) this.f67008EH.YFl("insert_js_config", DSW.YFl, new InterfaceC6799wN.Sg<DSW>() { // from class: com.bytedance.sdk.openadsdk.core.settings.rkt.10
            @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6799wN.Sg
            /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
            public DSW mo59700Sg(String str) {
                return new DSW(str);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: VB */
    public int mo59643VB() {
        int iYFl = this.f67008EH.YFl("perf_con_webview_cache_count", 0);
        if (iYFl < 0) {
            return 0;
        }
        return iYFl;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public float VJb() {
        return this.f67008EH.YFl(f67005tN, 1.0f);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public int VOe(String str) {
        return mo59630Ga(str).dXO;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public long VOe() {
        return this.f67008EH.YFl(IronSourceConstants.EVENTS_DURATION, 10000L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public int Vmj() {
        return this.f67008EH.YFl("bus_con_send_log_type", 1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public JSONObject Wwa(String str) {
        JSONObject jSONObject = null;
        try {
            JSONObject jSONObject2 = new JSONObject(this.f67008EH.YFl("core_settings", ""));
            try {
                jSONObject2.put("ad_slot_setting", mo59630Ga(str).f66980iY);
                return jSONObject2;
            } catch (JSONException e3) {
                e = e3;
                jSONObject = jSONObject2;
                com.bytedance.sdk.component.utils.YoT.YFl("TTAD.SdkSettings", "getCoreSettingJsonObj", e.getMessage());
                return jSONObject;
            }
        } catch (JSONException e4) {
            e = e4;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public boolean Wwa() {
        return this.f67008EH.YFl("ad_revenue_enable", false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public int YFl(int i3) {
        return mo59630Ga(String.valueOf(i3)).f66992zB;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public int YFl(String str) {
        if (str == null) {
            return 0;
        }
        return C6707lG.AlY().mo59630Ga(str).f66988qO;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public int YFl(String str, boolean z2) {
        int i3;
        return (str == null || (i3 = mo59630Ga(str).UZM) == -1) ? m59697tN(z2) : i3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public void YFl() {
        try {
            C6797tN.YFl();
            this.f67008EH.m59619tN();
            this.f67009GA.m59619tN();
            this.pDU.m59619tN();
            Context contextYFl = C6707lG.YFl();
            int i3 = Build.VERSION.SDK_INT;
            File file = new File(i3 >= 24 ? new File(contextYFl.getDataDir(), "shared_prefs") : new File(contextYFl.getDatabasePath("1").getParentFile().getParentFile(), "shared_prefs"), "tt_sdk_settings.xml");
            if (file.exists() && file.isFile()) {
                String strReplace = file.getName().replace(".xml", "");
                if (i3 >= 24) {
                    contextYFl.deleteSharedPreferences(strReplace);
                } else {
                    contextYFl.getSharedPreferences(strReplace, 0).edit().clear().apply();
                    C6135vc.m57516tN(file);
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public void YFl(@TTSdkSettings.FETCH_REQUEST_SOURCE int i3, boolean z2) {
        if (!com.bytedance.sdk.openadsdk.core.pDU.m59525wN() && i3 != 1 && i3 != 2) {
            if (z2) {
                this.wXo = true;
                return;
            }
            return;
        }
        try {
            if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.NjR.m58904Sg().AlY())) {
                return;
            }
            if (this.wXo) {
                this.wXo = false;
                if (!z2) {
                    z2 = true;
                }
            }
            long jDBO = dBO();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jM59690JT = m59690JT();
            long j3 = jCurrentTimeMillis - jDBO;
            if (!z2 && j3 < jM59690JT) {
                com.bytedance.sdk.openadsdk.core.p173nc.YFl.YFl();
                return;
            }
            if (!pDU.YFl()) {
                m59694Sg(i3, z2);
            } else if (this.rkt.compareAndSet(false, true)) {
                C6979mn.m60174Sg((com.bytedance.sdk.component.qsH.qsH) new pDU(this, this.f67008EH, this.f67009GA, this.pDU));
                com.bytedance.sdk.openadsdk.core.pDU.m59522Sg().removeCallbacks(this.f67011YI);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public void YFl(long j3) {
        this.f67008EH.YFl().YFl("last_req_time", j3).YFl();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public void YFl(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("_tryFetRemoDat");
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this.UZM, intentFilter, 4);
            } else {
                context.registerReceiver(this.UZM, intentFilter);
            }
        } catch (Exception e3) {
            com.bytedance.sdk.component.utils.YoT.YFl("TTAD.SdkSettings", "", e3);
        }
        if (dGX()) {
            AlY(1);
            m59699qf();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public void YFl(JSONObject jSONObject, InterfaceC6799wN.YFl yFl) {
        if (jSONObject == null || !jSONObject.has("dyn_draw_engine_url")) {
            return;
        }
        C6777GA c6777ga = this.f67008EH;
        String str = NjR;
        String strYFl = c6777ga.YFl("dyn_draw_engine_url", str);
        final String strOptString = jSONObject.optString("dyn_draw_engine_url", str);
        if (!TextUtils.isEmpty(strYFl) && !TextUtils.isEmpty(strOptString) && !strOptString.equals(strYFl)) {
            com.bytedance.sdk.openadsdk.core.pDU.m59522Sg().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.settings.rkt.8
                @Override // java.lang.Runnable
                public void run() {
                    if (TextUtils.equals(rkt.this.f67008EH.YFl("dyn_draw_engine_url", rkt.NjR), strOptString)) {
                        C5994wN.m57040Sg().m57044tN();
                    }
                }
            }, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        }
        yFl.YFl("dyn_draw_engine_url", strOptString);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.pDU.YFl
    public void YFl(boolean z2) {
        this.rkt.set(false);
        m59699qf();
        if (z2) {
            wqc();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public boolean YFl(PangleEncryptConstant.CryptDataScene cryptDataScene) {
        if (cryptDataScene == PangleEncryptConstant.CryptDataScene.GET_ADS || cryptDataScene == PangleEncryptConstant.CryptDataScene.BIDDING_TOKEN) {
            return this.f67008EH.YFl("perf_con_crypt_V4_get_ad", false);
        }
        return cryptDataScene == PangleEncryptConstant.CryptDataScene.APP_LOG ? this.f67008EH.YFl("perf_con_crypt_V4_applog", false) : this.f67008EH.YFl("perf_con_crypt_V4", false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: YI */
    public String mo59644YI() {
        return this.f67008EH.YFl("playableLoadH5Url", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: YI */
    public boolean mo59645YI(String str) {
        return C6707lG.AlY().mo59630Ga(str).f66968EH == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: YP */
    public long mo59646YP() {
        long jYFl = this.f67008EH.YFl("bus_con_tnc_interval", TTAdConstant.AD_MAX_EVENT_TIME);
        if (jYFl < 10000) {
            return 10000L;
        }
        return jYFl;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public int YoT() {
        return this.f67008EH.YFl("splash_video_load_strategy", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public boolean YoT(String str) {
        try {
            return mo59630Ga(str).VOe != null;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public long ZLB() {
        return this.f67008EH.YFl("perf_con_adlog_expire_time", 0L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: ZS */
    public boolean mo59647ZS() {
        return this.f67008EH.YFl("perf_con_is_new_net_thread", 0) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: ZU */
    public int mo59648ZU() {
        return this.f67008EH.YFl("vbtt", 5);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public String aIu() {
        return this.f67008EH.YFl("ab_test_param", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public boolean aIu(String str) {
        return mo59630Ga(str).wXo;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: bZ */
    public int mo59649bZ() {
        return this.f67008EH.YFl(AppLovinMediationProvider.MAX, 50);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: bZ */
    public boolean mo59650bZ(String str) {
        return mo59630Ga(str).f66987pq;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public boolean dGX() {
        return this.f67013lG;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: dU */
    public boolean mo59651dU() {
        return this.f67008EH.YFl(YFl, false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public int dXO() {
        int iYFl = this.f67008EH.YFl("fetch_tpl_second", 0);
        if (iYFl <= 0) {
            return 0;
        }
        return iYFl;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public boolean dXO(@NonNull String str) {
        Set set = (Set) this.f67008EH.YFl("privacy_fields_allowed", Collections.emptySet(), InterfaceC6799wN.f67019Sg);
        if (!set.isEmpty()) {
            return set.contains(str);
        }
        int iRkt = Sco.rkt();
        if (iRkt != 1) {
            if (iRkt != 2 && iRkt != 3) {
                return false;
            }
            if (!"mcc".equals(str) && !"mnc".equals(str)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: dd */
    public JSONObject mo59652dd() {
        return (JSONObject) this.f67008EH.YFl("video_cache_config", null, InterfaceC6799wN.YFl);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: eT */
    public int mo59653eT() {
        return this.f67008EH.YFl("load_callback_strategy", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: eT */
    public int mo59654eT(String str) {
        return mo59630Ga(str).YoT;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public boolean fIu() {
        return this.f67008EH.YFl("bus_con_sec_type", Integer.MAX_VALUE) != 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: hQ */
    public boolean mo59655hQ() {
        return this.f67008EH.m59618Sg();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: iY */
    public boolean mo59656iY() {
        return this.f67008EH.YFl("bus_con_dislike_report_raw", false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: ib */
    public String[] mo59657ib() {
        try {
            Set<String> set = this.f67014nc;
            if (set == null || set.size() == 0) {
                JSONArray jSONArray = new JSONArray(this.f67008EH.YFl("gecko_hosts", (String) null));
                if (jSONArray.length() != 0) {
                    for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                        this.f67014nc.add(jSONArray.getString(i3));
                    }
                }
                Set<String> setYFl = C6777GA.YFl(this.f67014nc);
                this.f67014nc = setYFl;
                if (setYFl != null) {
                    if (setYFl.size() == 0) {
                    }
                }
                return null;
            }
            return (String[]) this.f67014nc.toArray(new String[0]);
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: in */
    public boolean mo59658in() {
        return this.f67008EH.YFl("perf_con_apm_native", Integer.MAX_VALUE) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: jz */
    public int mo59659jz() {
        int iYFl = this.f67008EH.YFl("bus_con_auto_click_delay", 3000);
        if (iYFl <= 0) {
            return 3000;
        }
        return iYFl;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: kA */
    public int mo59660kA() {
        return this.f67008EH.YFl("bus_con_behavior_count", 300);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: ko */
    public boolean mo59661ko() {
        int iYFl = this.pDU.YFl("perf_con_apm", 100);
        if (iYFl == 0) {
            return false;
        }
        return iYFl < 0 || iYFl >= 100 || iYFl > ((int) (Math.random() * 100.0d));
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: lG */
    public boolean mo59662lG() {
        return this.f67008EH.YFl("support_gzip", false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: lG */
    public boolean mo59663lG(String str) {
        return str == null || DeviceUtils.qsH(C6707lG.YFl()) == 0 || mo59630Ga(str).f66969GA == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: lL */
    public void mo59664lL() {
        this.Wwa = true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: lu */
    public String mo59665lu() {
        return this.f67008EH.YFl("dyn_draw_engine_url", NjR);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: mB */
    public String mo59666mB() {
        return this.f67008EH.YFl("dc", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: mn */
    public String mo59667mn() {
        return this.f67008EH.YFl("app_log_url", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: nc */
    public int mo59668nc(String str) {
        return mo59630Ga(str).f66978eT;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: nc */
    public String mo59669nc() {
        return this.f67008EH.YFl("ab_test_version", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: ni */
    public int mo59670ni() {
        return this.f67008EH.YFl("perf_con_drawable_code", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public int pDU() {
        agS();
        return this.aIu;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public boolean pDU(String str) {
        return mo59626GA(str) != 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: pm */
    public Set<String> mo59671pm() {
        return (Set) this.f67008EH.YFl("perf_con_drop2rt_skip_label_list", Collections.emptySet(), InterfaceC6799wN.f67019Sg);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: pq */
    public String mo59672pq() {
        return this.f67008EH.YFl("ads_url", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: qO */
    public int mo59673qO() {
        return this.f67008EH.YFl("loadedCallbackOpportunity", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: qO */
    public int mo59674qO(String str) {
        return mo59630Ga(str).aIu;
    }

    /* JADX INFO: renamed from: qf */
    void m59699qf() {
        if (pDU.YFl()) {
            com.bytedance.sdk.openadsdk.core.pDU.m59522Sg().removeCallbacks(this.f67011YI);
            com.bytedance.sdk.openadsdk.core.pDU.m59522Sg().postDelayed(this.f67011YI, m59690JT());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public String qjy() {
        return this.f67008EH.YFl("dual_event_url", (String) null);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public boolean qsH() {
        return this.f67008EH.YFl("if_both_open", 0) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public boolean qsH(String str) {
        return str == null || mo59630Ga(str).pDU == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: rE */
    public int mo59675rE() {
        int iYFl = this.f67008EH.YFl("bus_con_token_thread_count", 4);
        if (iYFl <= 0 || iYFl > 30) {
            return 4;
        }
        return iYFl;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public boolean rkt() {
        return this.f67008EH.YFl("allow_blind_mode_request_ad", false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public boolean rkt(String str) {
        return mo59630Ga(str).f66972Ne == 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: tN */
    public int mo59676tN(int i3) {
        return mo59630Ga(String.valueOf(i3)).NjR;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: tN */
    public String mo59677tN() {
        return this.f67008EH.YFl("aes_key", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: tN */
    public boolean mo59678tN(String str) {
        return mo59630Ga(str).f66989tN == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: tQ */
    public int mo59679tQ() {
        int iYFl = this.f67008EH.YFl("perf_con_webview_preload_cache_v3", 0);
        if (iYFl < 0) {
            return 0;
        }
        if (iYFl > 5) {
            return 5;
        }
        int iMo59631Jc = mo59631Jc();
        return iYFl > iMo59631Jc ? iMo59631Jc : iYFl;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public boolean uGS() {
        return this.f67008EH.YFl("bus_con_adshow_check_enable", true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: vc */
    public long mo59680vc() {
        return this.f67008EH.YFl("data_time", 0L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: vc */
    public boolean mo59681vc(String str) {
        return mo59630Ga(str).DSW == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    @Nullable
    /* JADX INFO: renamed from: wN */
    public JSONObject mo59682wN() {
        return (JSONObject) this.f67008EH.YFl("digest", null, InterfaceC6799wN.YFl);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: wN */
    public boolean mo59683wN(String str) {
        int i3 = mo59630Ga(str).f66991wN;
        if (i3 != 1) {
            return i3 == 2 && C6122EH.m57470tN(C6707lG.YFl()) != 0;
        }
        return C6122EH.AlY(C6707lG.YFl());
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    public int wXo(String str) {
        return mo59630Ga(str).f66975YI;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    @NonNull
    public NjR wXo() {
        NjR njR = this.VOe;
        if (njR != null) {
            return njR;
        }
        NjR njR2 = (NjR) this.f67009GA.YFl("mediation_init_conf", NjR.YFl, new InterfaceC6799wN.Sg<NjR>() { // from class: com.bytedance.sdk.openadsdk.core.settings.rkt.9
            @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6799wN.Sg
            /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
            public NjR mo59700Sg(String str) {
                return new NjR(str);
            }
        });
        this.VOe = njR2;
        return njR2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: xg */
    public String mo59684xg() {
        return this.f67008EH.YFl("bus_con_check_clz", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: yn */
    public boolean mo59685yn() {
        return this.f67008EH.YFl("bus_con_url_check", 1) != 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: zB */
    public String mo59686zB() {
        return this.pDU.YFl("apm_url", "pangolin16.sgsnssdk.com");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: zG */
    public int mo59687zG() {
        int iYFl = this.f67008EH.YFl("privacy_personalized_ad", Integer.MAX_VALUE);
        if (iYFl != Integer.MAX_VALUE) {
            return iYFl;
        }
        int iRkt = Sco.rkt();
        if (iRkt == 1 || iRkt == 2) {
            return 2;
        }
        return iRkt != 3 ? 0 : 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc
    /* JADX INFO: renamed from: zz */
    public boolean mo59688zz() {
        if (C5975Sg.YFl(C6707lG.YFl())) {
            return this.f67008EH.YFl("support_rtl", false);
        }
        return false;
    }
}
