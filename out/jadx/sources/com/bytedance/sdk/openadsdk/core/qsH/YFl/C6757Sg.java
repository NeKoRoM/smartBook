package com.bytedance.sdk.openadsdk.core.qsH.YFl;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.C5500Sg;
import com.bytedance.sdk.component.adexpress.YFl.p117Sg.C5991Sg;
import com.bytedance.sdk.component.adexpress.YFl.p118tN.C5998Sg;
import com.bytedance.sdk.openadsdk.core.C6706hQ;
import com.bytedance.sdk.openadsdk.core.YoT;
import com.bytedance.sdk.openadsdk.core.model.C6709EH;
import com.bytedance.sdk.openadsdk.core.model.C6719qO;
import com.bytedance.sdk.openadsdk.core.model.UZM;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.p168eT.YFl.C6697Sg;
import com.bytedance.sdk.openadsdk.core.p168eT.p172wN.InterfaceC6705tN;
import com.json.C12918ad;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.qsH.YFl.Sg */
/* JADX INFO: loaded from: classes5.dex */
public class C6757Sg {
    private static String YFl = "";

    /* JADX INFO: renamed from: Sg */
    private static String m59562Sg(Wwa.YFl yFl) {
        C5998Sg c5998SgM57020tN;
        if (yFl == null) {
            return "";
        }
        String strNjR = yFl.NjR();
        return (!TextUtils.isEmpty(strNjR) || (c5998SgM57020tN = C5991Sg.m57020tN(yFl.m59397vc())) == null) ? strNjR : c5998SgM57020tN.m57070wN();
    }

    /* JADX INFO: renamed from: Sg */
    private static JSONObject m59563Sg(Wwa wwa) {
        JSONObject jSONObject = new JSONObject();
        try {
            C6706hQ.YFl(jSONObject, wwa);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: Sg */
    public static boolean m59564Sg() {
        return true;
    }

    public static String YFl() {
        return YFl;
    }

    private static String YFl(Wwa.YFl yFl) {
        return yFl != null ? yFl.m59393nc() : "";
    }

    public static String YFl(Wwa wwa, String str) {
        List<C6709EH> listMo59284VB;
        if (wwa != null && (listMo59284VB = wwa.mo59284VB()) != null && listMo59284VB.size() > 0) {
            for (C6709EH c6709eh : listMo59284VB) {
                if (c6709eh != null && TextUtils.equals(str, c6709eh.YFl())) {
                    return c6709eh.DSW();
                }
            }
        }
        return null;
    }

    public static Map<String, String> YFl(Wwa wwa) {
        HashMap map = null;
        if (wwa == null) {
            return null;
        }
        List<C6709EH> listMo59284VB = wwa.mo59284VB();
        if (listMo59284VB != null && listMo59284VB.size() > 0) {
            map = new HashMap();
            for (C6709EH c6709eh : listMo59284VB) {
                if (c6709eh != null) {
                    map.put(c6709eh.YFl(), c6709eh.DSW());
                }
            }
        }
        return map;
    }

    public static JSONObject YFl(float f3, float f4, boolean z2, @NonNull Wwa wwa) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(C12918ad.f95385A, "android");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("width", f3);
            jSONObject2.put("height", f4);
            if (z2) {
                jSONObject2.put("isLandscape", true);
            }
            jSONObject.put("AdSize", jSONObject2);
            if (!(wwa instanceof C6719qO) || !((C6719qO) wwa).m59469Wm()) {
                jSONObject.put("creative", YFl(false, wwa));
                jSONObject.put("template_Plugin", m59562Sg(wwa.mo59327lu()));
                jSONObject.put("diff_template_Plugin", YFl(wwa.mo59327lu()));
                return jSONObject;
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject.put("choose_ui_data", jSONObject3);
            com.bytedance.sdk.openadsdk.core.model.YFl.C28309YFl c28309YFlM59468KY = ((C6719qO) wwa).m59468KY();
            JSONObject jSONObjectM59411Sg = c28309YFlM59468KY.m59411Sg();
            if (TextUtils.isEmpty(c28309YFlM59468KY.NjR())) {
                jSONObjectM59411Sg.put("data", m59562Sg(c28309YFlM59468KY));
            }
            jSONObject3.put("tpl_info", jSONObjectM59411Sg);
            JSONArray jSONArray = new JSONArray();
            jSONObject.put("creatives", jSONArray);
            for (Wwa wwa2 : ((C6719qO) wwa).OIY()) {
                JSONObject jSONObjectYFl = YFl(false, wwa2);
                if (jSONObjectYFl != null) {
                    jSONObjectYFl.put("template_Plugin", m59562Sg(wwa2.mo59327lu()));
                    jSONObjectYFl.put("diff_template_Plugin", YFl(wwa2.mo59327lu()));
                    jSONArray.put(jSONObjectYFl);
                }
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public static JSONObject YFl(float f3, float f4, boolean z2, @NonNull Wwa wwa, InterfaceC6705tN interfaceC6705tN) {
        YFl = "";
        JSONObject jSONObjectMo59336ni = wwa.mo59336ni();
        try {
            JSONObject jSONObjectM59154Sg = C6706hQ.m59154Sg(wwa);
            jSONObjectM59154Sg.put("language", YoT.YFl());
            jSONObjectMo59336ni.put("xSetting", jSONObjectM59154Sg);
            jSONObjectMo59336ni.put("xAdInfo", m59563Sg(wwa));
            JSONObject jSONObject = new JSONObject();
            C6706hQ.m59157Sg(jSONObject);
            jSONObject.put(C12918ad.f95385A, "android");
            jSONObjectMo59336ni.put("xAppInfo", jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("width", f3);
            jSONObject2.put("height", f4);
            if (z2) {
                jSONObject2.put("isLandscape", true);
            }
            jSONObjectMo59336ni.put("xSize", jSONObject2);
            interfaceC6705tN.YFl("adv3");
            UZM uzmMo59280UI = wwa.mo59280UI();
            if (uzmMo59280UI != null) {
                String strAlY = uzmMo59280UI.AlY();
                if (TextUtils.isEmpty(strAlY)) {
                    String strYFl = C6697Sg.YFl().YFl("adv3", uzmMo59280UI.YFl(), uzmMo59280UI.m59228Sg());
                    if (TextUtils.isEmpty(strYFl)) {
                        String str = "local db data is null id is " + uzmMo59280UI.YFl() + " md5 is " + uzmMo59280UI.m59228Sg();
                        YFl = str;
                        interfaceC6705tN.YFl(3, str, "net");
                    } else {
                        jSONObjectMo59336ni.put("xTemplate", new JSONObject(strYFl));
                        YFl = "getTemplate success by db data";
                        interfaceC6705tN.mo58371Sg("local");
                    }
                } else {
                    jSONObjectMo59336ni.put("xTemplate", new JSONObject(strAlY));
                    YFl = "getTemplate success by local data";
                    interfaceC6705tN.mo58371Sg("local");
                }
            }
        } catch (Exception e3) {
            String str2 = "load template exception " + e3.getMessage();
            YFl = str2;
            interfaceC6705tN.YFl(3, str2, "net");
        }
        return jSONObjectMo59336ni;
    }

    public static JSONObject YFl(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 == null) {
            return jSONObject;
        }
        JSONObject jSONObject3 = new JSONObject();
        if (jSONObject == null) {
            return jSONObject3;
        }
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("keys");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i3);
                    if (jSONObject.has(strOptString)) {
                        jSONObject3.put(strOptString, jSONObject.opt(strOptString));
                    }
                }
                jSONObject3.put("xSetting", jSONObject.opt("xSetting"));
                jSONObject3.put("xAdInfo", jSONObject.opt("xAdInfo"));
                jSONObject3.put("xAppInfo", jSONObject.opt("xAppInfo"));
                jSONObject3.put("xSize", jSONObject.opt("xSize"));
                jSONObject3.put("xTemplate", jSONObject.opt("xTemplate"));
                return jSONObject3;
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static JSONObject YFl(boolean z2, @NonNull Wwa wwa) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("button_text", wwa.mo59325lL());
            if (wwa.dGX() != null) {
                if (wwa.dGX() == null || TextUtils.isEmpty(wwa.dGX().YFl())) {
                    jSONObject.put("icon", "");
                } else {
                    jSONObject.put("icon", wwa.dGX().YFl());
                }
            }
            JSONArray jSONArray = new JSONArray();
            if (wwa.mo59284VB() != null) {
                for (int i3 = 0; i3 < wwa.mo59284VB().size(); i3++) {
                    C6709EH c6709eh = wwa.mo59284VB().get(i3);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("height", c6709eh.m59203tN());
                    jSONObject2.put("width", c6709eh.m59200Sg());
                    jSONObject2.put("url", c6709eh.YFl());
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.put("image", jSONArray);
            jSONObject.put("image_mode", wwa.ZLB());
            jSONObject.put("interaction_type", wwa.mo59320ko());
            jSONObject.put("interaction_method", wwa.mo59322lG());
            jSONObject.put("is_compliance_template", m59564Sg());
            jSONObject.put("title", wwa.Hjb());
            jSONObject.put("description", wwa.mo59302dd());
            jSONObject.put("source", wwa.mo59371zG());
            if (wwa.mo59314in() != null) {
                jSONObject.put("comment_num", wwa.mo59314in().m59508wN());
                jSONObject.put("score", wwa.mo59314in().AlY());
                jSONObject.put(CampaignEx.JSON_KEY_APP_SIZE, wwa.mo59314in().m59507vc());
                jSONObject.put(MBridgeConstans.DYNAMIC_VIEW_WX_APP, wwa.mo59314in().qsH());
            }
            C5500Sg c5500SgBPI = wwa.BPI();
            if (c5500SgBPI != null) {
                JSONObject jSONObjectM55733n = c5500SgBPI.m55733n();
                jSONObjectM55733n.put("video_duration", c5500SgBPI.m55713H() * ((double) c5500SgBPI.m55727h()));
                jSONObject.put("video", jSONObjectM55733n);
            }
            if (wwa.mo59327lu() != null) {
                jSONObject.put("dynamic_creative", wwa.mo59327lu().m59390eT());
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }
}
