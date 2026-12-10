package com.bytedance.sdk.openadsdk.aIu;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.sdk.component.utils.C6124Ne;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.NjR;
import com.bytedance.sdk.openadsdk.core.pDU;
import com.bytedance.sdk.openadsdk.rkt.C6929tN;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.bytedance.sdk.openadsdk.wXo.AlY;
import com.bytedance.sdk.openadsdk.wXo.C6996tN;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class YFl {

    /* JADX INFO: renamed from: Sg */
    private static volatile C6996tN f65318Sg;
    public static final ConcurrentHashMap<String, Object> YFl = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: Sg */
    private static C6996tN m58045Sg() {
        return YFl(C6707lG.YFl(), NjR.m58904Sg().AlY());
    }

    public static int YFl(String str, int i3) {
        C6996tN c6996tNM58045Sg = m58045Sg();
        return c6996tNM58045Sg != null ? c6996tNM58045Sg.YFl(str, i3) : i3;
    }

    public static int YFl(String str, String str2, int i3) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            String str3 = str + "_" + str2;
            ConcurrentHashMap<String, Object> concurrentHashMap = YFl;
            Object obj = concurrentHashMap.get(str3);
            if (obj != null && (obj instanceof Integer)) {
                return ((Integer) obj).intValue();
            }
            try {
                String strYFl = m58045Sg().YFl(str, "");
                if (TextUtils.isEmpty(strYFl)) {
                    return i3;
                }
                int iOptInt = new JSONObject(strYFl).optInt(str2, i3);
                concurrentHashMap.put(str3, Integer.valueOf(iOptInt));
                return iOptInt;
            } catch (Throwable th) {
                YoT.YFl("StrategyUtils", th.getMessage());
            }
        }
        return i3;
    }

    public static C6996tN YFl(final Context context, final String str) {
        if (f65318Sg == null) {
            synchronized (YFl.class) {
                try {
                    if (f65318Sg == null) {
                        try {
                            C6996tN c6996tN = new C6996tN(new AlY() { // from class: com.bytedance.sdk.openadsdk.aIu.YFl.1
                                @Override // com.bytedance.sdk.openadsdk.wXo.AlY
                                public Handler AlY() {
                                    return pDU.m59522Sg();
                                }

                                @Override // com.bytedance.sdk.openadsdk.wXo.AlY
                                public Map<String, String> DSW() {
                                    HashMap map = new HashMap();
                                    map.put("User-Agent", Sco.m60122tN());
                                    return map;
                                }

                                @Override // com.bytedance.sdk.openadsdk.wXo.AlY
                                /* JADX INFO: renamed from: Sg */
                                public Context mo58046Sg() {
                                    Context context2 = context;
                                    return context2 != null ? context2 : C6707lG.YFl();
                                }

                                @Override // com.bytedance.sdk.openadsdk.wXo.AlY
                                public ExecutorService YFl() {
                                    return C6979mn.AlY();
                                }

                                @Override // com.bytedance.sdk.openadsdk.wXo.AlY
                                public JSONObject YFl(JSONObject jSONObject) {
                                    int iOptInt = jSONObject.optInt("cypher", -1);
                                    if (iOptInt == -1 || iOptInt != 3) {
                                        return jSONObject;
                                    }
                                    String strM57484tN = com.bytedance.sdk.component.utils.YFl.m57484tN(jSONObject.optString(PglCryptUtils.KEY_MESSAGE));
                                    if (TextUtils.isEmpty(strM57484tN)) {
                                        return jSONObject;
                                    }
                                    try {
                                        return new JSONObject(strM57484tN);
                                    } catch (Throwable unused) {
                                        return jSONObject;
                                    }
                                }

                                @Override // com.bytedance.sdk.openadsdk.wXo.AlY
                                /* JADX INFO: renamed from: tN */
                                public String mo58047tN() {
                                    return "pag_adn_strategy_center";
                                }

                                @Override // com.bytedance.sdk.openadsdk.wXo.AlY
                                /* JADX INFO: renamed from: vc */
                                public JSONObject mo58048vc() {
                                    try {
                                        JSONObject jSONObjectYFl = com.bytedance.sdk.openadsdk.core.settings.pDU.YFl(C6124Ne.YFl(C6707lG.YFl(), 0L));
                                        if (!jSONObjectYFl.has("app_id")) {
                                            if (!TextUtils.isEmpty(str)) {
                                                jSONObjectYFl.put("app_id", str);
                                            } else {
                                                if (TextUtils.isEmpty(NjR.m58904Sg().AlY())) {
                                                    return null;
                                                }
                                                jSONObjectYFl.put("app_id", NjR.m58904Sg().AlY());
                                            }
                                        }
                                        return com.bytedance.sdk.component.utils.YFl.YFl(jSONObjectYFl);
                                    } catch (Throwable th) {
                                        YoT.YFl("StrategyUtils", th.getMessage());
                                        return null;
                                    }
                                }

                                @Override // com.bytedance.sdk.openadsdk.wXo.AlY
                                /* JADX INFO: renamed from: wN */
                                public String mo58049wN() {
                                    return Sco.AlY("/api/ad/union/sdk/strategies/adn");
                                }
                            });
                            f65318Sg = c6996tN;
                            c6996tN.YFl(new com.bytedance.sdk.openadsdk.wXo.YFl() { // from class: com.bytedance.sdk.openadsdk.aIu.YFl.2
                                @Override // com.bytedance.sdk.openadsdk.wXo.YFl
                                /* JADX INFO: renamed from: Sg */
                                public void mo58050Sg() {
                                    C6929tN.m60011Sg(new com.bytedance.sdk.openadsdk.rkt.AlY() { // from class: com.bytedance.sdk.openadsdk.aIu.YFl.2.2
                                        @Override // com.bytedance.sdk.openadsdk.rkt.AlY
                                        public com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl generatorModel() {
                                            com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl yFl = new com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl();
                                            yFl.m59991Sg("strategy_fetch");
                                            return yFl;
                                        }
                                    });
                                    com.bytedance.sdk.openadsdk.p189vc.YFl.YFl().m60217Sg();
                                }

                                @Override // com.bytedance.sdk.openadsdk.wXo.YFl
                                public void YFl() {
                                    C6929tN.YFl(new com.bytedance.sdk.openadsdk.rkt.AlY() { // from class: com.bytedance.sdk.openadsdk.aIu.YFl.2.1
                                        @Override // com.bytedance.sdk.openadsdk.rkt.AlY
                                        public com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl generatorModel() {
                                            com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl yFl = new com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl();
                                            yFl.m59991Sg("strategy_fetch");
                                            return yFl;
                                        }
                                    });
                                }

                                @Override // com.bytedance.sdk.openadsdk.wXo.YFl
                                public void YFl(int i3, String str2) {
                                    C6929tN.m60013tN(new com.bytedance.sdk.openadsdk.rkt.AlY() { // from class: com.bytedance.sdk.openadsdk.aIu.YFl.2.3
                                        @Override // com.bytedance.sdk.openadsdk.rkt.AlY
                                        public com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl generatorModel() {
                                            com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl yFl = new com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl();
                                            yFl.m59991Sg("strategy_fetch");
                                            return yFl;
                                        }
                                    });
                                }
                            });
                        } catch (Throwable th) {
                            th.getMessage();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f65318Sg;
    }

    public static String YFl(String str, String str2) {
        C6996tN c6996tNM58045Sg = m58045Sg();
        return c6996tNM58045Sg != null ? c6996tNM58045Sg.YFl(str, str2) : str2;
    }

    public static void YFl() {
        C6996tN c6996tNM58045Sg = m58045Sg();
        if (c6996tNM58045Sg != null) {
            c6996tNM58045Sg.YFl();
        }
    }

    public static boolean YFl(String str, boolean z2) {
        C6996tN c6996tNM58045Sg = m58045Sg();
        return c6996tNM58045Sg != null ? c6996tNM58045Sg.YFl(str, z2) : z2;
    }
}
