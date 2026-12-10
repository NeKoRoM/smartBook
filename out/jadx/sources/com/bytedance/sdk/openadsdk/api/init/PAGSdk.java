package com.bytedance.sdk.openadsdk.api.init;

import android.app.Application;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutManager;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.webkit.WebView;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.C5499tN;
import com.bytedance.sdk.component.C5939Sg;
import com.bytedance.sdk.component.DSW.p112tN.InterfaceC5924tN;
import com.bytedance.sdk.component.NjR.AlY;
import com.bytedance.sdk.component.NjR.C5937tN;
import com.bytedance.sdk.component.adexpress.YFl.p117Sg.C5993vc;
import com.bytedance.sdk.component.qsH.C6119vc;
import com.bytedance.sdk.component.qsH.C6120wN;
import com.bytedance.sdk.component.qsH.InterfaceC6113nc;
import com.bytedance.sdk.component.qsH.p127tN.C6116tN;
import com.bytedance.sdk.component.qsH.qsH;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.component.utils.DSW;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.DSW.C6263Sg;
import com.bytedance.sdk.openadsdk.InitConfig;
import com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory;
import com.bytedance.sdk.openadsdk.api.factory.ISDKTypeFactory;
import com.bytedance.sdk.openadsdk.api.factory.SDKTypeConfig;
import com.bytedance.sdk.openadsdk.core.C6594EH;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.InterfaceC6595GA;
import com.bytedance.sdk.openadsdk.core.NjR;
import com.bytedance.sdk.openadsdk.core.NjR.C6637tN;
import com.bytedance.sdk.openadsdk.core.dXO;
import com.bytedance.sdk.openadsdk.core.p168eT.C6685Sg;
import com.bytedance.sdk.openadsdk.core.pDU;
import com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc;
import com.bytedance.sdk.openadsdk.core.settings.rkt;
import com.bytedance.sdk.openadsdk.multipro.C6863Sg;
import com.bytedance.sdk.openadsdk.multipro.C6885tN;
import com.bytedance.sdk.openadsdk.multipro.aidl.InterfaceC6866Sg;
import com.bytedance.sdk.openadsdk.p178lG.C6859tN;
import com.bytedance.sdk.openadsdk.pDU.C6897tN;
import com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg;
import com.bytedance.sdk.openadsdk.pDU.YFl.InterfaceC6895tN;
import com.bytedance.sdk.openadsdk.rkt.C6929tN;
import com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl;
import com.bytedance.sdk.openadsdk.utils.C6955EH;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6977lG;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class PAGSdk {
    public static final int INIT_LOCAL_FAIL_CODE = 4000;
    private static long YFl;

    /* JADX INFO: loaded from: classes10.dex */
    public interface PAGInitCallback {
        void fail(int i3, String str);

        void success();
    }

    static {
        try {
            C5939Sg.YFl(new C5939Sg.YFl() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.1
                @Override // com.bytedance.sdk.component.C5939Sg.YFl
                public ExecutorService getExecutorService() {
                    return C6979mn.AlY();
                }
            });
            C6979mn.YFl(new qsH("tt_init_memory_data") { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.2
                @Override // java.lang.Runnable
                public void run() {
                    PAGInitHelper.initAPM();
                    PAGInitHelper.initMemoryData();
                }
            });
            pDU.YFl(System.currentTimeMillis());
            pDU.m59522Sg();
            AlY.setWebViewProvider(new AlY.InterfaceC5930tN() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.3
                @Override // com.bytedance.sdk.component.NjR.AlY.InterfaceC5930tN
                public WebView createWebView(Context context, AttributeSet attributeSet, int i3) {
                    if (!(context instanceof MutableContextWrapper)) {
                        context = context.getApplicationContext();
                    }
                    try {
                        return i3 == 0 ? new C5937tN(context, attributeSet) : new C5937tN(context, attributeSet, i3);
                    } catch (Exception unused) {
                        return i3 == 0 ? new C5937tN(context, attributeSet) : new C5937tN(context, attributeSet, i3);
                    }
                }
            });
        } catch (Throwable th) {
            Log.i("TTAD.PAGSdk", th.getMessage());
        }
        YFl = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void AlY() {
        pDU.YFl(1);
        try {
            List<PAGInitCallback> list = PAGInitHelper.CALLBACK_LIST;
            synchronized (list) {
                try {
                    Iterator<PAGInitCallback> it = list.iterator();
                    while (it.hasNext()) {
                        PAGInitCallback next = it.next();
                        if (next != null) {
                            it.remove();
                            next.success();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            C6929tN.m60011Sg(new com.bytedance.sdk.openadsdk.rkt.AlY() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.11
                @Override // com.bytedance.sdk.openadsdk.rkt.AlY
                public YFl generatorModel() {
                    YFl yFl = new YFl();
                    yFl.m59991Sg(C14170v8.a.f103990e);
                    return yFl;
                }
            });
        } catch (Throwable th2) {
            YoT.m57490Sg(th2.getMessage());
        }
    }

    private static void AlY(Context context, InitConfig initConfig) {
        if (TextUtils.isEmpty(initConfig.getPackageName())) {
            C6133qO.YFl((String) null);
            com.bytedance.adsdk.ugeno.DSW.AlY.YFl((String) null);
        } else {
            C6133qO.YFl(initConfig.getPackageName());
            com.bytedance.adsdk.ugeno.DSW.AlY.YFl(initConfig.getPackageName());
        }
        C6707lG.m59191Sg(context);
        if (initConfig.isSupportMultiProcess()) {
            C6863Sg.YFl();
        } else {
            C6863Sg.m59811Sg();
        }
        com.bytedance.sdk.openadsdk.core.qsH.YoT.YFl();
        C6685Sg.YFl(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public static void m58231Sg(int i3, String str) {
        pDU.YFl(2);
        try {
            List<PAGInitCallback> list = PAGInitHelper.CALLBACK_LIST;
            synchronized (list) {
                try {
                    Iterator<PAGInitCallback> it = list.iterator();
                    while (it.hasNext()) {
                        PAGInitCallback next = it.next();
                        if (next != null) {
                            it.remove();
                            next.fail(i3, str);
                        }
                    }
                    C6929tN.m60013tN(new com.bytedance.sdk.openadsdk.rkt.AlY() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.12
                        @Override // com.bytedance.sdk.openadsdk.rkt.AlY
                        public YFl generatorModel() {
                            YFl yFl = new YFl();
                            yFl.m59991Sg(C14170v8.a.f103990e);
                            return yFl;
                        }
                    });
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            YoT.m57490Sg(th2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public static void m58232Sg(Context context, InitConfig initConfig) {
        long j3;
        try {
            if (isInitSuccess()) {
                AlY();
                return;
            }
            m58239wN(context, initConfig);
            rkt.JwO().wXo();
            long jElapsedRealtime = SystemClock.elapsedRealtime() - YFl;
            AlY();
            m58238vc(context, initConfig);
            j3 = jElapsedRealtime;
            YFl(context, isInitSuccess(), initConfig, SystemClock.elapsedRealtime() - YFl, j3);
        } catch (Throwable th) {
            th.getMessage();
            YoT.YFl("TTAD.PAGSdk", th.getMessage());
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - YFl;
            m58231Sg(4000, th.getMessage());
            j3 = jElapsedRealtime2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public static void m58233Sg(final Context context, final InitConfig initConfig, PAGInitCallback pAGInitCallback) {
        Context applicationContext;
        YFl = SystemClock.elapsedRealtime();
        C6707lG.m59191Sg(context);
        if (pAGInitCallback != null) {
            List<PAGInitCallback> list = PAGInitHelper.CALLBACK_LIST;
            synchronized (list) {
                if (!list.contains(pAGInitCallback)) {
                    list.add(pAGInitCallback);
                    if (pDU.AlY() == 3) {
                        return;
                    }
                }
            }
        }
        if (com.bytedance.sdk.openadsdk.common.AlY.YFl()) {
            m58231Sg(-1, "DisableSDK is called, interrupt initialization");
            return;
        }
        if (isInitSuccess()) {
            AlY();
            return;
        }
        pDU.YFl(3);
        if (context == null) {
            m58231Sg(4000, "Context is null, please check. ");
            return;
        }
        if (!(context instanceof Application) && (applicationContext = context.getApplicationContext()) != null) {
            context = applicationContext;
        }
        if (initConfig == null) {
            m58231Sg(4000, "PAGConfig is null, please check.");
            return;
        }
        AlY(context, initConfig);
        ApmHelper.initApm(context, initConfig);
        try {
            NjR.YFl(new InterfaceC6595GA() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.4
                @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6595GA
                public void fail(int i3, String str) {
                    PAGSdk.m58231Sg(i3, str);
                }

                public void success() {
                    PAGSdk.AlY();
                }
            });
            try {
                C6133qO.YFl(C6707lG.YFl(), "tt_ad_logo_txt");
                if (C6133qO.AlY(context, "tt_ad_logo") == 0) {
                    YFl(initConfig, pAGInitCallback);
                    return;
                }
                if (isInitSuccess()) {
                    if (pAGInitCallback != null) {
                        AlY();
                        return;
                    }
                    return;
                }
                final com.bytedance.sdk.openadsdk.p190wN.YFl yFl = new com.bytedance.sdk.openadsdk.p190wN.YFl();
                SDKTypeConfig.setSdkTypeFactory(new ISDKTypeFactory() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.5
                    @Override // com.bytedance.sdk.openadsdk.api.factory.ISDKTypeFactory
                    public IADTypeLoaderFactory createADTypeLoaderFactory(String str) {
                        return yFl;
                    }
                });
                if (!initConfig.isSupportMultiProcess()) {
                    m58232Sg(context, initConfig);
                } else {
                    com.bytedance.sdk.openadsdk.multipro.aidl.YFl.YFl().YFl(new InterfaceC6866Sg() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.6
                        @Override // com.bytedance.sdk.openadsdk.multipro.aidl.InterfaceC6866Sg
                        public void onServiceConnected() {
                            pDU.m59522Sg().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.6.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    C64366 c64366 = C64366.this;
                                    PAGSdk.m58232Sg(context, initConfig);
                                }
                            });
                        }
                    });
                    com.bytedance.sdk.openadsdk.multipro.aidl.YFl.YFl().m59826tN();
                }
            } catch (Throwable unused) {
                YFl(initConfig, pAGInitCallback);
            }
        } catch (Throwable unused2) {
            m58231Sg(4000, "Internal Error, setting exception. ");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public static boolean m58234Sg(InitConfig initConfig) {
        return ((PAGConfig) initConfig).getDebugLog();
    }

    private static void YFl(final Context context, final boolean z2, final InitConfig initConfig, final long j3, final long j4) {
        C6897tN.YFl();
        C6897tN.YFl("pangle_sdk_init", false, new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.10
            @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
            public InterfaceC6895tN getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    boolean zM58922tN = NjR.m58904Sg().m58922tN();
                    jSONObject.put(IronSourceConstants.EVENTS_DURATION, j3);
                    jSONObject.put("sdk_init_time", j4);
                    jSONObject.put("is_async", true);
                    jSONObject.put("is_multi_process", initConfig.isSupportMultiProcess());
                    jSONObject.put("is_debug", PAGSdk.m58234Sg(initConfig));
                    jSONObject.put("is_use_texture_view", initConfig.isUseTextureView());
                    jSONObject.put("is_activate_init", zM58922tN);
                    jSONObject.put("minSdkVersion", Sco.m60113eT(context));
                    jSONObject.put("targetSdkVersion", Sco.m60116nc(context));
                    jSONObject.put("apm_is_init", ApmHelper.isIsInit());
                    jSONObject.put("is_success", z2);
                    NjR.m58904Sg().m58914Sg(false);
                } catch (Exception e3) {
                    YoT.YFl("TTAD.PAGSdk", "run: ", e3);
                }
                return com.bytedance.sdk.openadsdk.pDU.YFl.AlY.m59839Sg().YFl("pangle_sdk_init").m59842Sg(jSONObject.toString());
            }
        });
    }

    private static void YFl(InitConfig initConfig, PAGInitCallback pAGInitCallback) {
        pDU.YFl(2);
        if (pAGInitCallback != null) {
            if (initConfig instanceof PAGConfig) {
                m58231Sg(4000, "resources not found, if you use aab please call PAGConfig.setPackageName");
            } else {
                m58231Sg(4000, "resources not found, if you use aab please call TTAdConfig.setPackageName");
            }
        }
    }

    public static void addPAGInitCallback(PAGInitCallback pAGInitCallback) {
        if (pAGInitCallback != null && pDU.AlY() == 0) {
            PAGInitHelper.CALLBACK_LIST.add(pAGInitCallback);
        }
    }

    public static void closeMultiWebViewFileLock() {
        C6885tN.YFl();
    }

    public static String getApplicationName(Context context) {
        try {
            PackageManager packageManager = context.getApplicationContext().getPackageManager();
            return (String) packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 128));
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    public static String getBiddingToken() {
        if (com.bytedance.sdk.openadsdk.common.AlY.YFl()) {
            return null;
        }
        return (C6707lG.YFl() == null || dXO.YFl() == null) ? "" : dXO.YFl().mo58651wN();
    }

    public static String getBiddingToken(Context context) {
        if (com.bytedance.sdk.openadsdk.common.AlY.YFl()) {
            return null;
        }
        C6707lG.m59191Sg(context);
        return getBiddingToken();
    }

    public static String getBiddingToken(Context context, String str) {
        if (com.bytedance.sdk.openadsdk.common.AlY.YFl()) {
            return null;
        }
        C6707lG.m59191Sg(context);
        return getBiddingToken(str);
    }

    public static String getBiddingToken(String str) {
        if (com.bytedance.sdk.openadsdk.common.AlY.YFl()) {
            return null;
        }
        return (C6707lG.YFl() == null || dXO.YFl() == null) ? "" : dXO.YFl().mo58646tN(str);
    }

    public static void getBiddingToken(final BiddingTokenCallback biddingTokenCallback) {
        if (biddingTokenCallback == null) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.common.AlY.YFl()) {
            biddingTokenCallback.onBiddingTokenCollected(null);
        } else {
            C6979mn.m60184wN(new qsH("getBiddingToken") { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.14
                @Override // java.lang.Runnable
                public void run() {
                    biddingTokenCallback.onBiddingTokenCollected(PAGSdk.getBiddingToken());
                }
            });
        }
    }

    public static void getBiddingToken(final String str, final BiddingTokenCallback biddingTokenCallback) {
        if (biddingTokenCallback == null) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.common.AlY.YFl()) {
            biddingTokenCallback.onBiddingTokenCollected(null);
        } else {
            C6979mn.m60184wN(new qsH("getBiddingToken") { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.15
                @Override // java.lang.Runnable
                public void run() {
                    biddingTokenCallback.onBiddingTokenCollected(PAGSdk.getBiddingToken(str));
                }
            });
        }
    }

    public static String getSDKVersion() {
        return dXO.YFl() != null ? dXO.YFl().AlY() : "";
    }

    public static void init(final Context context, final PAGConfig pAGConfig, final PAGInitCallback pAGInitCallback) {
        pDU.m59522Sg().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.13
            @Override // java.lang.Runnable
            public void run() {
                PAGSdk.m58233Sg(context, pAGConfig, pAGInitCallback);
            }
        });
        pDU.DSW();
    }

    public static boolean isInitSuccess() {
        return pDU.AlY() == 1;
    }

    public static boolean onlyVerityPlayable(String str, int i3, String str2, String str3, String str4) {
        if (dXO.YFl() != null) {
            return dXO.YFl().YFl(str, i3, str2, str3, str4);
        }
        return false;
    }

    public static void setAabPackageName(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C6133qO.YFl(str);
        com.bytedance.adsdk.ugeno.DSW.AlY.YFl(str);
    }

    public static void setAdRevenue(JSONObject jSONObject) {
        if (jSONObject != null && C6707lG.AlY().Wwa() && isInitSuccess()) {
            C6897tN.YFl().YFl(jSONObject);
        }
    }

    private static void setSdkDisable(boolean z2) {
        com.bytedance.sdk.openadsdk.common.AlY.YFl(z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tN */
    public static void m58235tN() {
        ShortcutManager shortcutManagerM58241a;
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                Context contextYFl = C6707lG.YFl();
                if (contextYFl == null || (shortcutManagerM58241a = AbstractC6441b.m58241a(contextYFl.getSystemService(AbstractC6440a.m58240a()))) == null) {
                    return;
                }
                NjR.m58904Sg().YFl(shortcutManagerM58241a.isRequestPinShortcutSupported());
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: tN */
    private static void m58236tN(Context context, InitConfig initConfig) {
        pDU.YFl = true;
        dXO.YFl().YFl(initConfig.getAppId()).mo58642Sg(initConfig.getCoppa()).mo58645tN(initConfig.getGdpr()).AlY(initConfig.getCcpa()).mo58648vc(initConfig.getAppIconId()).YFl(initConfig.getTitleBarTheme());
        NjR.VOe();
        if (initConfig instanceof PAGConfig) {
            dXO.YFl().mo58650wN(((PAGConfig) initConfig).getDebugLog() ? 1 : 0);
        }
        try {
            if (m58234Sg(initConfig)) {
                dXO.YFl().YFl();
                C6955EH.YFl();
            }
        } catch (Throwable unused) {
        }
        DSW.YFl();
    }

    /* JADX INFO: renamed from: tN */
    private static void m58237tN(InitConfig initConfig) {
        if (!TextUtils.isEmpty(initConfig.getData())) {
            NjR.m58904Sg().m58920tN(initConfig.getData());
        }
        NjR.m58904Sg().m58921tN(m58234Sg(initConfig));
    }

    /* JADX INFO: renamed from: vc */
    private static void m58238vc(final Context context, final InitConfig initConfig) {
        SystemClock.elapsedRealtime();
        C6979mn.YFl(new qsH("init_sync") { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.9
            @Override // java.lang.Runnable
            public void run() {
                pDU.YFl(initConfig.getData());
                com.bytedance.sdk.openadsdk.aIu.YFl.YFl(context, initConfig.getAppId());
                com.bytedance.sdk.openadsdk.aIu.YFl.YFl();
                C6929tN.YFl();
                C6929tN.m60010Sg();
                new C6956GA();
                C5993vc.YFl(C6977lG.YFl() * 10);
                com.bytedance.sdk.openadsdk.AlY.YFl.AlY.YFl(context, initConfig.isSupportMultiProcess());
                C6594EH.YFl().m58668Sg();
                C6637tN.YFl();
                com.bytedance.sdk.openadsdk.p150Ne.YFl.YFl(new com.bytedance.sdk.openadsdk.p150Ne.YFl.InterfaceC28293YFl() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.9.1
                    public void onGdprChanged(int i3) {
                        PAGConfig.setGDPRConsent(i3);
                    }
                });
                rkt.AlY = rkt.m59698tN(context);
                com.bytedance.sdk.openadsdk.VOe.YFl.DSW.m57992Sg();
                com.bykv.p040vk.openvk.YFl.YFl.p041Sg.YFl.m55571f(C6707lG.AlY().mo59652dd());
                com.bykv.p040vk.openvk.YFl.YFl.p041Sg.YFl.m55570e(CacheDirFactory.getICacheDir(0));
                InterfaceC6798vc interfaceC6798vcAlY = C6707lG.AlY();
                if (!interfaceC6798vcAlY.dGX()) {
                    synchronized (interfaceC6798vcAlY) {
                        try {
                            if (!interfaceC6798vcAlY.dGX()) {
                                interfaceC6798vcAlY.mo59639Sg();
                                interfaceC6798vcAlY.Cfr();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                DeviceUtils.m60062nc();
                PAGInitHelper.maybeAsyncInitTask(context);
                PAGSdk.getBiddingToken();
                C6119vc.YFl(true);
                C6119vc.YFl(new com.bytedance.sdk.openadsdk.pDU.p183Sg.YFl());
                DeviceUtils.YFl(context);
                DeviceUtils.m60063nc(context);
                DeviceUtils.m60060eT(context);
                com.bytedance.sdk.openadsdk.pDU.YFl.YFl();
                com.bytedance.sdk.openadsdk.core.settings.AlY.YFl();
                C6897tN.AlY();
                Sco.m60101GA(context);
                C6247tN.YFl();
                PAGSdk.m58235tN();
                C6637tN.m58943Sg();
                com.bytedance.sdk.openadsdk.core.AlY.YFl.YFl().m58639Sg();
                C6116tN.YFl(pDU.m59522Sg());
            }
        });
    }

    /* JADX INFO: renamed from: wN */
    private static void m58239wN(Context context, InitConfig initConfig) {
        if (com.bytedance.sdk.openadsdk.core.settings.YoT.YFl()) {
            C6119vc.m57452tN(-1);
            C6120wN.YFl(new InterfaceC6113nc() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.7
                @Override // com.bytedance.sdk.component.qsH.InterfaceC6113nc
                public com.bytedance.sdk.component.qsH.NjR createThreadFactory(int i3, String str) {
                    return new com.bytedance.sdk.component.qsH.NjR(i3, str) { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.7.1
                        @Override // com.bytedance.sdk.component.qsH.NjR, java.util.concurrent.ThreadFactory
                        public Thread newThread(Runnable runnable) {
                            int iMo59623Bn = rkt.JwO().mo59623Bn();
                            if (iMo59623Bn < -524288 || iMo59623Bn >= 0) {
                                return super.newThread(runnable);
                            }
                            Thread thread = new Thread(this.YFl, runnable, this.f64568Sg, iMo59623Bn);
                            if (thread.isDaemon()) {
                                thread.setDaemon(false);
                            }
                            int i4 = this.f64569tN;
                            if (i4 > 10 || i4 <= 0) {
                                this.f64569tN = 5;
                            }
                            thread.setPriority(this.f64569tN);
                            return thread;
                        }
                    };
                }
            });
            C6885tN.YFl(context);
            com.bytedance.sdk.component.DSW.p112tN.YFl.YFl(new InterfaceC5924tN() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.8
                @Override // com.bytedance.sdk.component.DSW.p112tN.InterfaceC5924tN
                public ExecutorService getThreadPool() {
                    return C6979mn.AlY();
                }
            });
            C6263Sg.m57969tN();
            pDU.f66821Sg.set(true);
            try {
                com.bytedance.sdk.component.adexpress.YFl.YFl.YFl.YFl().YFl(new com.bytedance.sdk.openadsdk.NjR.YFl());
            } catch (Exception e3) {
                YoT.YFl("TTAD.PAGSdk", e3.getMessage());
            }
            m58237tN(initConfig);
            m58236tN(context, initConfig);
            C5499tN.m55700e(context, null);
            C5499tN.m55699d(2);
            C5499tN.m55702g(initConfig.isSupportMultiProcess());
            C5499tN.m55701f(C6859tN.YFl().m59796Sg().m56735wN());
            if (Build.VERSION.SDK_INT < 23) {
                com.bykv.p040vk.openvk.YFl.YFl.p041Sg.YFl.m55569d(context);
            }
        }
    }
}
