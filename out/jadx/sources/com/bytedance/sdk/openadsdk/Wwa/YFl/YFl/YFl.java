package com.bytedance.sdk.openadsdk.Wwa.YFl.YFl;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.AlY.YoT;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.google.android.gms.drive.DriveFile;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes14.dex */
public class YFl extends AlY {
    public YFl(Context context, Wwa wwa, String str) {
        super(context, wwa, str);
    }

    private static void YFl(Wwa wwa, Map<String, Object> map) {
        if (map == null) {
            return;
        }
        if (wwa != null && wwa.mo59257Ja() == 0) {
            map.put("auto_click", Boolean.valueOf(!wwa.AlY()));
        }
        map.put("can_query_install", 0);
    }

    public static boolean YFl(Wwa wwa, String str, Context context, String str2, Map<String, Object> map) {
        Intent intentYFl;
        if (wwa != null && wwa.mo59300dU() == 0) {
            return false;
        }
        try {
            if (TextUtils.isEmpty(str) || (intentYFl = Sco.YFl(context, str)) == null) {
                return false;
            }
            intentYFl.putExtra("START_ONLY_FOR_ANDROID", true);
            if (!(context instanceof Activity)) {
                intentYFl.addFlags(DriveFile.MODE_READ_ONLY);
            }
            context.startActivity(intentYFl);
            if (map == null) {
                map = new HashMap<>();
            }
            YFl(wwa, map);
            C6247tN.YFl(wwa, str2, "click_open", map);
            return true;
        } catch (Throwable unused) {
        }
        return false;
    }

    public static boolean YFl(String str, Context context, String str2, Wwa wwa, Map<String, Object> map) {
        Intent intent = null;
        try {
            if (TextUtils.isEmpty(str)) {
                com.bytedance.sdk.openadsdk.core.AlY.YFl(wwa, str2, -2, null);
                return false;
            }
            Uri uri = Uri.parse(str);
            Intent intent2 = new Intent("android.intent.action.VIEW");
            try {
                intent2.setData(uri);
                if (!(context instanceof Activity)) {
                    intent2.addFlags(DriveFile.MODE_READ_ONLY);
                }
                if (map == null) {
                    map = new HashMap<>();
                }
                YFl(wwa, map);
                map.put("url", str);
                C6247tN.YFl(wwa, str2, "open_url_app", map);
                context.startActivity(intent2);
                YoT.YFl().YFl(map).YFl(wwa, str2);
                C6247tN.YFl("dp_start_act_success", wwa, str2, map);
                return true;
            } catch (Throwable th) {
                th = th;
                intent = intent2;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("exception", th.getMessage());
                    if (intent != null) {
                        jSONObject.put("intent", intent.toString());
                    }
                    jSONObject.put("can_query_install", 0);
                } catch (Exception unused) {
                }
                com.bytedance.sdk.openadsdk.core.AlY.YFl(wwa, str2, -4, jSONObject);
                return false;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.AlY
    /* JADX INFO: renamed from: Sg */
    public boolean mo58008Sg() {
        com.bytedance.sdk.openadsdk.core.AlY.YFl(this.f65267Sg, this.f65268tN, 1, null);
        if (this.f65267Sg.mo59237Bn() != null) {
            HashMap map = new HashMap();
            Wwa wwa = this.f65267Sg;
            if (wwa != null && wwa.mo59257Ja() == 0) {
                map.put("dpl_probability_jump", Boolean.valueOf(this.f65269vc >= 11));
            }
            if (YFl(this.f65267Sg.mo59237Bn().YFl(), m58009tN(), this.f65268tN, this.f65267Sg, map)) {
                return true;
            }
            if (!this.AlY || this.f65270wN.get()) {
                this.AlY = true;
                YFl(this.f65267Sg, map);
                C6247tN.YFl(this.f65267Sg, this.f65268tN, "open_fallback_url", map);
            }
        } else {
            com.bytedance.sdk.openadsdk.core.AlY.YFl(this.f65267Sg, this.f65268tN, -1, null);
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.AlY, com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.InterfaceC6291vc
    public boolean YFl() {
        HashMap map;
        if (this.YFl == null) {
            return false;
        }
        Wwa wwa = this.f65267Sg;
        if (wwa == null || wwa.mo59257Ja() != 0) {
            map = null;
        } else {
            map = new HashMap();
            map.put("dpl_probability_jump", Boolean.valueOf(this.f65269vc >= 11));
        }
        return YFl(this.f65267Sg, this.YFl.m59505tN(), m58009tN(), this.f65268tN, map);
    }
}
