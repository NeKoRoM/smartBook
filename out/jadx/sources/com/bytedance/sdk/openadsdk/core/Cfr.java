package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.DSW.C5496tN;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.embedapplog.PangleEncryptManager;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.NjR.C6637tN;
import com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc;
import com.bytedance.sdk.openadsdk.p189vc.C6988Sg;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.C6969YI;
import com.bytedance.sdk.openadsdk.utils.C6973bZ;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.json.C12918ad;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
public class Cfr implements InterfaceC6645YI {

    /* JADX INFO: renamed from: wN */
    private static final Map<Integer, String> f66069wN = new HashMap<Integer, String>(12) { // from class: com.bytedance.sdk.openadsdk.core.Cfr.1
        {
            put(1, "abtest");
            put(2, "user_data");
            put(3, C12918ad.f95392D0);
            put(4, "apk-sign");
            put(5, CommonUrlParts.APP_SET_ID_SCOPE);
            put(6, CommonUrlParts.APP_SET_ID);
            put(7, "installed_source");
            put(8, "app_running_time");
            put(9, "vendor");
            put(10, "model");
            put(11, "user_agent_device");
            put(12, "user_agent_webview");
            put(13, "sys_compiling_time");
            put(14, "sec_did");
            put(15, "url");
            put(16, "X-Argus");
            put(17, "X-Ladon");
            put(18, "X-Khronos");
            put(19, "X-Gorgon");
            put(20, "pangle_m");
            put(21, CommonUrlParts.SCREEN_HEIGHT);
            put(22, CommonUrlParts.SCREEN_WIDTH);
            put(23, "rom_version");
            put(24, "carrier_name");
            put(25, CommonUrlParts.OS_VERSION);
            put(26, "conn_type");
            put(27, "boot");
            put(28, "feature_data");
        }
    };
    boolean YFl = false;

    /* JADX INFO: renamed from: Sg */
    boolean f66070Sg = false;

    /* JADX INFO: renamed from: tN */
    String f66071tN = "com.union_test.internationad";
    String AlY = "8025677";

    /* JADX INFO: renamed from: vc */
    private int f66072vc = 0;

    private JSONObject YFl(JSONObject jSONObject, boolean z2) {
        JSONObject jSONObjectYFl;
        if (z2) {
            jSONObjectYFl = PangleEncryptManager.encryptType4(jSONObject, new wXo(PangleEncryptConstant.CryptDataScene.BIDDING_TOKEN));
            C6626Ne.YFl(jSONObjectYFl);
        } else {
            jSONObjectYFl = com.bytedance.sdk.component.utils.YFl.YFl(jSONObject);
        }
        return jSONObjectYFl != null ? jSONObjectYFl : new JSONObject();
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6645YI
    /* JADX INFO: renamed from: AlY, reason: merged with bridge method [inline-methods] */
    public Cfr YFl(String str) {
        NjR.m58904Sg().YFl(str);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6645YI
    public InterfaceC6645YI AlY(int i3) {
        NjR.m58904Sg().m58924vc(i3);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6645YI
    public String AlY() {
        return BuildConfig.VERSION_NAME;
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6645YI
    public int DSW() {
        return this.f66072vc;
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6645YI
    /* JADX INFO: renamed from: Sg */
    public int mo58641Sg() {
        return NjR.m58904Sg().qsH();
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6645YI
    /* JADX INFO: renamed from: Sg */
    public InterfaceC6645YI mo58642Sg(int i3) {
        NjR.m58904Sg().m58912Sg(i3);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6645YI
    public InterfaceC6645YI YFl() {
        com.bytedance.sdk.component.utils.YoT.YFl("PangleSDK-6304");
        C5496tN.m55686d("PangleSDK-6304");
        com.bytedance.sdk.component.utils.YoT.m57489Sg();
        com.bytedance.sdk.component.DSW.YFl.YFl();
        C5496tN.m55684b();
        com.bytedance.sdk.openadsdk.utils.aIu.YFl();
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6645YI
    public InterfaceC6645YI YFl(int i3) {
        NjR.m58904Sg().m58928wN(i3);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6645YI
    public boolean YFl(String str, int i3, String str2, String str3, String str4) {
        if (!this.f66071tN.equals(C6707lG.YFl().getPackageName()) || !this.AlY.equals(NjR.m58904Sg().AlY()) || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Method methodYFl = com.bytedance.sdk.component.utils.VOe.YFl("com.bytedance.sdk.openadsdk.TTC3Proxy", "verityPlayable", String.class, Integer.TYPE, String.class, String.class, String.class);
            if (methodYFl != null) {
                methodYFl.invoke(null, str, Integer.valueOf(i3), str2, str3, str4);
            }
        } catch (Throwable unused) {
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6645YI
    /* JADX INFO: renamed from: tN */
    public int mo58644tN() {
        return NjR.m58904Sg().NjR();
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6645YI
    /* JADX INFO: renamed from: tN */
    public InterfaceC6645YI mo58645tN(int i3) {
        NjR.m58904Sg().m58919tN(i3);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6645YI
    /* JADX INFO: renamed from: tN */
    public String mo58646tN(String str) {
        int size;
        Sco.m60118nc("getBiddingToken");
        C6637tN.YFl();
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z2 = false;
            jSONObject.put("is_init", pDU.m59525wN() ? 1 : 0);
            String strMo59669nc = C6707lG.AlY().mo59669nc();
            String strAIu = C6707lG.AlY().aIu();
            if (strMo59669nc != null && strAIu != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("version", strMo59669nc);
                jSONObject2.put("param", strAIu);
                jSONObject.put("abtest", jSONObject2);
            }
            jSONObject.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put("package_name", Sco.m60132wN());
            jSONObject.put("user_data", aIu.YFl(TextUtils.isEmpty(str) ? null : new AdSlot.Builder().setCodeId(str).build()));
            jSONObject.put("ts", System.currentTimeMillis() / 1000);
            if (jSONObject.toString().getBytes().length <= 2680) {
                InterfaceC6798vc interfaceC6798vcAlY = C6707lG.AlY();
                if (interfaceC6798vcAlY.dXO(C12918ad.f95392D0)) {
                    jSONObject.put(C12918ad.f95392D0, com.bytedance.sdk.openadsdk.Wwa.YFl.p152Sg.YFl.YFl().m58006Sg());
                }
                Context contextYFl = C6707lG.YFl();
                jSONObject.put("apk-sign", com.bytedance.sdk.openadsdk.common.YFl.DSW());
                jSONObject.put(CommonUrlParts.APP_SET_ID_SCOPE, com.bytedance.sdk.openadsdk.core.settings.AlY.m59611Sg());
                jSONObject.put(CommonUrlParts.APP_SET_ID, com.bytedance.sdk.openadsdk.core.settings.AlY.m59613tN());
                jSONObject.put("installed_source", com.bytedance.sdk.openadsdk.core.settings.AlY.AlY());
                jSONObject.put("app_running_time", (System.currentTimeMillis() - pDU.YFl()) / 1000);
                jSONObject.put("rewardedfull_link", com.bytedance.sdk.openadsdk.core.settings.rkt.JwO().IXB() ? 1 : 0);
                jSONObject.put("js_render_ver", com.bytedance.sdk.openadsdk.core.qsH.YoT.m59566Sg());
                jSONObject.put("js_render_v3_ver", com.bytedance.sdk.openadsdk.core.qsH.YoT.m59567tN());
                jSONObject.put("vendor", Build.MANUFACTURER);
                jSONObject.put("model", Build.MODEL);
                jSONObject.put("user_agent_device", Sco.m60106Sg());
                jSONObject.put("user_agent_webview", Sco.m60122tN());
                jSONObject.put("sys_compiling_time", YoT.m58978Sg(contextYFl));
                jSONObject.put(CommonUrlParts.SCREEN_HEIGHT, C6957GS.AlY(contextYFl));
                jSONObject.put(CommonUrlParts.SCREEN_WIDTH, C6957GS.m60089tN(contextYFl));
                jSONObject.put("rom_version", C6973bZ.YFl());
                jSONObject.put("carrier_name", C6969YI.YFl());
                jSONObject.put(CommonUrlParts.OS_VERSION, Build.VERSION.RELEASE);
                jSONObject.put("conn_type", Sco.YoT(contextYFl));
                if (interfaceC6798vcAlY.dXO("boot")) {
                    jSONObject.put("boot", String.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime()));
                }
                Sco.YFl(jSONObject);
                C6637tN.YFl(jSONObject);
                size = f66069wN.size();
            } else {
                size = 2;
            }
            while (size > 0 && jSONObject.toString().getBytes().length > 2680) {
                jSONObject.remove(f66069wN.get(Integer.valueOf(size)));
                size--;
            }
            C6988Sg.YFl().YFl(jSONObject);
            if (com.bytedance.sdk.openadsdk.core.settings.rkt.HVP() && com.bytedance.sdk.openadsdk.core.settings.rkt.JwO().YFl(PangleEncryptConstant.CryptDataScene.BIDDING_TOKEN)) {
                z2 = true;
            }
            JSONObject jSONObjectYFl = YFl(jSONObject, z2);
            while (size > 0 && jSONObjectYFl.toString().getBytes().length > 4096) {
                jSONObject.remove(f66069wN.get(Integer.valueOf(size)));
                jSONObjectYFl = YFl(jSONObject, z2);
                size--;
            }
            if (com.bytedance.sdk.component.utils.YoT.AlY()) {
                Objects.toString(jSONObjectYFl);
                int length = jSONObjectYFl.toString().getBytes().length;
            }
            Objects.toString(jSONObjectYFl);
            return jSONObjectYFl.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6645YI
    /* JADX INFO: renamed from: vc */
    public int mo58647vc() {
        return NjR.m58904Sg().aIu();
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6645YI
    /* JADX INFO: renamed from: vc */
    public InterfaceC6645YI mo58648vc(int i3) {
        NjR.m58904Sg().YFl(i3);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6645YI
    /* JADX INFO: renamed from: wN, reason: merged with bridge method [inline-methods] */
    public Cfr mo58643Sg(String str) {
        NjR.m58904Sg().m58920tN(str);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6645YI
    /* JADX INFO: renamed from: wN */
    public InterfaceC6645YI mo58650wN(int i3) {
        this.f66072vc = i3;
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6645YI
    /* JADX INFO: renamed from: wN */
    public String mo58651wN() {
        return mo58646tN((String) null);
    }
}
