package com.bytedance.sdk.openadsdk.component.DSW;

import android.content.Context;
import com.bytedance.sdk.component.utils.C6135vc;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.component.C6579vc;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.NjR;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.multipro.C6863Sg;
import com.bytedance.sdk.openadsdk.utils.C6980nc;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes11.dex */
public class YFl {
    /* JADX INFO: renamed from: Sg */
    public static File m58298Sg(String str) {
        return YFl(C6707lG.YFl(), C6579vc.YFl(C6707lG.YFl()).m58622Sg(), str);
    }

    /* JADX INFO: renamed from: Sg */
    public static String m58299Sg() {
        return C6135vc.YFl(C6707lG.YFl(), C6863Sg.m59812tN(), C6579vc.YFl(C6707lG.YFl()).m58622Sg()).getAbsolutePath();
    }

    public static int YFl(Wwa wwa, int i3) {
        return i3 - wwa.mo59307ep();
    }

    public static File YFl(Context context, String str, String str2) {
        return C6135vc.YFl(context, C6863Sg.m59812tN(), str, str2);
    }

    public static File YFl(String str) {
        return new File(CacheDirFactory.getICacheDir(0).mo55621Sg() + File.separator + str);
    }

    public static String YFl() {
        return C6980nc.YFl();
    }

    public static void YFl(Context context) {
        try {
            C6579vc.YFl(context).YFl();
        } catch (Throwable unused) {
        }
    }

    public static void YFl(File file) {
        if (file == null) {
            return;
        }
        try {
            C6135vc.m57515Sg(file);
        } catch (Throwable unused) {
        }
    }

    public static void YFl(JSONObject jSONObject, int i3) {
        try {
            String strM58923vc = NjR.m58904Sg().m58923vc();
            int iDSW = NjR.m58904Sg().DSW();
            JSONObject jSONObject2 = jSONObject.getJSONObject("creative");
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("app_name", strM58923vc);
            jSONObject3.put("app_icon_id", "@".concat(String.valueOf(iDSW)));
            jSONObject2.put("open_app_info", jSONObject3);
            if (jSONObject2.optJSONObject("video") == null) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("video_duration", C6707lG.AlY().VOe(String.valueOf(i3)));
                jSONObject2.put("video", jSONObject4);
            }
        } catch (Exception e3) {
            YoT.YFl("TTAppOpenUtils", e3.getMessage());
        }
    }
}
