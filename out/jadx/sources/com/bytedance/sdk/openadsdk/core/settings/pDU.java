package com.bytedance.sdk.openadsdk.core.settings;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.DSW.C5495Sg;
import com.bytedance.sdk.component.DSW.C5913Sg;
import com.bytedance.sdk.component.DSW.p111Sg.AbstractC5917tN;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.sdk.component.utils.C6124Ne;
import com.bytedance.sdk.component.utils.C6136wN;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.dXO;
import com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService;
import com.bytedance.sdk.openadsdk.p178lG.C6859tN;
import com.bytedance.sdk.openadsdk.pDU.YFl.C6896wN;
import com.bytedance.sdk.openadsdk.rkt.C6929tN;
import com.bytedance.sdk.openadsdk.utils.C6969YI;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.json.C12918ad;
import com.json.C14170v8;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes11.dex */
public class pDU extends com.bytedance.sdk.component.qsH.qsH {

    /* JADX INFO: renamed from: Sg */
    private final C6777GA f66994Sg;
    private final YFl YFl;

    /* JADX INFO: renamed from: tN */
    private final Set<InterfaceC6799wN> f66995tN;

    /* JADX INFO: loaded from: classes10.dex */
    public interface YFl {
        void YFl(boolean z2);
    }

    public pDU(YFl yFl, C6777GA c6777ga, InterfaceC6799wN... interfaceC6799wNArr) {
        super("SetF");
        HashSet hashSet = new HashSet();
        this.f66995tN = hashSet;
        this.YFl = yFl;
        this.f66994Sg = c6777ga;
        hashSet.addAll(Arrays.asList(interfaceC6799wNArr));
    }

    /* JADX INFO: renamed from: Sg */
    private JSONObject m59689Sg(JSONObject jSONObject) {
        return com.bytedance.sdk.component.utils.YFl.YFl(jSONObject);
    }

    public static JSONObject YFl(int i3) {
        JSONObject jSONObject = new JSONObject();
        try {
            InterfaceC6798vc interfaceC6798vcAlY = C6707lG.AlY();
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("device_city", Sco.m60099EH());
            if (interfaceC6798vcAlY.dXO(C12918ad.f95392D0)) {
                jSONObject.put(C12918ad.f95392D0, com.bytedance.sdk.openadsdk.Wwa.YFl.p152Sg.YFl.YFl().m58006Sg());
            }
            jSONObject.put("gdpr", com.bytedance.sdk.openadsdk.core.NjR.m58904Sg().NjR());
            jSONObject.put("coppa", com.bytedance.sdk.openadsdk.core.NjR.m58904Sg().qsH());
            jSONObject.put("ccpa", com.bytedance.sdk.openadsdk.core.NjR.m58904Sg().aIu());
            if (interfaceC6798vcAlY.dXO("mcc")) {
                jSONObject.put("mcc", C6969YI.m60141Sg());
            }
            Context contextYFl = C6707lG.YFl();
            jSONObject.put("conn_type", Sco.DSW(i3));
            int i4 = 1;
            jSONObject.put(C12918ad.f95495y, 1);
            jSONObject.put("oversea_version_type", 1);
            jSONObject.put(CommonUrlParts.OS_VERSION, Build.VERSION.RELEASE);
            jSONObject.put("aos_api_level", Build.VERSION.SDK_INT);
            jSONObject.put("sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put("language", com.bytedance.sdk.openadsdk.core.YoT.YFl());
            jSONObject.put("time_zone", Sco.Wwa());
            jSONObject.put("package_name", Sco.m60132wN());
            if (!Sco.YFl()) {
                i4 = 2;
            }
            jSONObject.put(C14170v8.h.f104147L, i4);
            jSONObject.put("app_version", Sco.DSW());
            jSONObject.put("vendor", Build.MANUFACTURER);
            jSONObject.put(CommonUrlParts.UUID, com.bytedance.sdk.openadsdk.core.YoT.m58979tN(contextYFl));
            String strAlY = com.bytedance.sdk.openadsdk.core.NjR.m58904Sg().AlY();
            if (strAlY != null) {
                jSONObject.put("app_id", strAlY);
            }
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            jSONObject.put("ts", jCurrentTimeMillis);
            jSONObject.put("req_sign", C6136wN.YFl(strAlY != null ? strAlY.concat(String.valueOf(jCurrentTimeMillis)).concat(BuildConfig.VERSION_NAME) : ""));
            jSONObject.put("tcstring", rkt.m59698tN(contextYFl));
            jSONObject.put("tcf_gdpr", rkt.m59692Sg(contextYFl));
            jSONObject.put("lmt", DeviceUtils.m60065tN());
            jSONObject.put("locale_language", DeviceUtils.AlY());
            jSONObject.put("channel", C14170v8.h.f104162Z);
            JSONObject jSONObjectMo59682wN = interfaceC6798vcAlY.mo59682wN();
            if (jSONObjectMo59682wN != null) {
                jSONObject.put("digest", jSONObjectMo59682wN);
            }
            jSONObject.put("data_time", interfaceC6798vcAlY.mo59680vc());
            jSONObject.put(CommonUrlParts.APP_SET_ID_SCOPE, AlY.m59611Sg());
            jSONObject.put(CommonUrlParts.APP_SET_ID, AlY.m59613tN());
            jSONObject.put("installed_source", AlY.AlY());
            if (interfaceC6798vcAlY.dXO(C12918ad.f95392D0)) {
                jSONObject.put("did", com.bytedance.sdk.openadsdk.core.YoT.YFl(C6707lG.YFl()));
            }
            String strM58927wN = com.bytedance.sdk.openadsdk.core.NjR.m58904Sg().m58927wN();
            if (!TextUtils.isEmpty(strM58927wN)) {
                jSONObject.put("mediation", strM58927wN);
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(String str, Map<String, String> map) {
        int i3 = 1;
        try {
            if (!TextUtils.isEmpty(str) && map != null) {
                HashMap map2 = new HashMap();
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key != null) {
                        map2.put(key.toLowerCase(Locale.US), entry.getValue());
                    }
                }
                int i4 = Integer.parseInt((String) map2.get("active-control"));
                long j3 = Long.parseLong((String) map2.get("ts"));
                String str2 = (String) map2.get("pst");
                String strM55679a = C5495Sg.m55679a(str + i4 + j3);
                if (strM55679a != null && strM55679a.equalsIgnoreCase(str2)) {
                    i3 = i4;
                }
            }
        } catch (Throwable unused) {
        }
        YoT.YFl(i3);
    }

    public static boolean YFl() {
        return BinderPoolService.YFl;
    }

    public boolean YFl(@NonNull JSONObject jSONObject) throws Throwable {
        this.f66994Sg.YFl(jSONObject);
        for (InterfaceC6799wN interfaceC6799wN : this.f66995tN) {
            if (interfaceC6799wN != null) {
                interfaceC6799wN.YFl(jSONObject);
            }
        }
        return this.f66994Sg.f66962tN;
    }

    @Override // java.lang.Runnable
    public void run() {
        Log.d("TTAD.SdkSettingsFetch", "Start Try");
        int iYFl = C6124Ne.YFl(C6707lG.YFl(), 0L);
        if (iYFl == 0) {
            Log.d("TTAD.SdkSettingsFetch", "No net");
            this.YFl.YFl(false);
            return;
        }
        final C6896wN c6896wN = new C6896wN(1);
        JSONObject jSONObjectYFl = YFl(iYFl);
        com.bytedance.sdk.component.DSW.p111Sg.AlY alYM56733Sg = C6859tN.YFl().m59796Sg().m56733Sg();
        try {
            String strYFl = com.bytedance.sdk.openadsdk.qsH.AlY.YFl(alYM56733Sg, Sco.AlY("/api/ad/union/sdk/settings/"));
            alYM56733Sg.m56729Sg(strYFl);
            alYM56733Sg.m56730Sg("User-Agent", Sco.m60122tN());
            c6896wN.YFl(strYFl);
        } catch (Exception unused) {
        }
        String string = m59689Sg(jSONObjectYFl).toString();
        if (C6707lG.AlY().mo59622Bh() && dXO.YFl().DSW() == 1) {
            Sco.YFl("Pangle_Debug_Mode", string, C6707lG.YFl());
        }
        alYM56733Sg.YFl(string, C6707lG.AlY().mo59662lG());
        c6896wN.YFl(alYM56733Sg.AlY()).YFl();
        alYM56733Sg.YFl(6);
        alYM56733Sg.YFl("setting");
        C6929tN.YFl(new com.bytedance.sdk.openadsdk.rkt.AlY() { // from class: com.bytedance.sdk.openadsdk.core.settings.pDU.1
            @Override // com.bytedance.sdk.openadsdk.rkt.AlY
            public com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl generatorModel() {
                com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl yFl = new com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl();
                yFl.m59991Sg("settings_fetch");
                return yFl;
            }
        });
        alYM56733Sg.YFl(new com.bytedance.sdk.component.DSW.YFl.YFl() { // from class: com.bytedance.sdk.openadsdk.core.settings.pDU.2
            @Override // com.bytedance.sdk.component.DSW.YFl.YFl
            public void YFl(AbstractC5917tN abstractC5917tN, C5913Sg c5913Sg) {
                JSONObject jSONObject;
                int iOptInt;
                int iYFl2 = c5913Sg.YFl();
                String strAlY = c5913Sg.AlY();
                if (C6707lG.AlY().mo59622Bh() && dXO.YFl().DSW() == 1) {
                    Sco.YFl("Pangle_Debug_Mode", strAlY, C6707lG.YFl());
                }
                if (!c5913Sg.m56721vc() || TextUtils.isEmpty(strAlY)) {
                    C6929tN.m60013tN(new com.bytedance.sdk.openadsdk.rkt.AlY() { // from class: com.bytedance.sdk.openadsdk.core.settings.pDU.2.2
                        @Override // com.bytedance.sdk.openadsdk.rkt.AlY
                        public com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl generatorModel() {
                            com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl yFl = new com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl();
                            yFl.m59991Sg("settings_fetch");
                            return yFl;
                        }
                    });
                } else {
                    c6896wN.m59894tN(strAlY).YFl(iYFl2).YFl(true).m59895tN();
                    String strM57484tN = null;
                    try {
                        jSONObject = new JSONObject(strAlY);
                    } catch (JSONException unused2) {
                        jSONObject = null;
                    }
                    if (jSONObject != null && (iOptInt = jSONObject.optInt("cypher", -1)) != -1) {
                        if (iOptInt == 3) {
                            strM57484tN = com.bytedance.sdk.component.utils.YFl.m57484tN(jSONObject.optString(PglCryptUtils.KEY_MESSAGE));
                            if (!TextUtils.isEmpty(strM57484tN)) {
                                try {
                                    jSONObject = new JSONObject(strM57484tN);
                                } catch (Throwable unused3) {
                                }
                            }
                        }
                        try {
                            pDU.this.YFl(strM57484tN, c5913Sg.m56720tN());
                        } catch (Throwable unused4) {
                        }
                        try {
                            pDU.this.YFl(jSONObject);
                            C6707lG.AlY().YFl(System.currentTimeMillis());
                            C6929tN.m60011Sg(new com.bytedance.sdk.openadsdk.rkt.AlY() { // from class: com.bytedance.sdk.openadsdk.core.settings.pDU.2.1
                                @Override // com.bytedance.sdk.openadsdk.rkt.AlY
                                public com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl generatorModel() {
                                    com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl yFl = new com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl();
                                    yFl.m59991Sg("settings_fetch");
                                    return yFl;
                                }
                            });
                        } catch (Throwable unused5) {
                        }
                        pDU.this.YFl.YFl(true);
                        com.bytedance.sdk.openadsdk.core.p173nc.YFl.YFl();
                        return;
                    }
                }
                c6896wN.m59894tN(strAlY).YFl(iYFl2).AlY(c5913Sg.m56719Sg()).YFl(c5913Sg.m56721vc()).m59895tN();
                pDU.this.YFl.YFl(false);
            }

            @Override // com.bytedance.sdk.component.DSW.YFl.YFl
            public void YFl(AbstractC5917tN abstractC5917tN, IOException iOException) {
                c6896wN.AlY(iOException != null ? iOException.getMessage() : null).YFl(false).m59895tN();
                pDU.this.YFl.YFl(false);
                com.bytedance.sdk.openadsdk.core.p173nc.YFl.YFl();
                C6929tN.m60013tN(new com.bytedance.sdk.openadsdk.rkt.AlY() { // from class: com.bytedance.sdk.openadsdk.core.settings.pDU.2.3
                    @Override // com.bytedance.sdk.openadsdk.rkt.AlY
                    public com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl generatorModel() {
                        com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl yFl = new com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl();
                        yFl.m59991Sg("settings_fetch");
                        return yFl;
                    }
                });
            }
        });
        DeviceUtils.m60059eT();
    }
}
