package com.bytedance.sdk.openadsdk.p182nc;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.DSW;
import com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.InterfaceC6291vc;
import com.bytedance.sdk.openadsdk.core.AlY;
import com.bytedance.sdk.openadsdk.core.model.C6734tN;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.utils.Sco;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class YFl implements InterfaceC6888tN {

    /* JADX INFO: renamed from: Sg */
    private final InterfaceC6887Sg f67204Sg;
    private final Wwa YFl;

    /* JADX INFO: renamed from: tN */
    private final Map<String, InterfaceC6291vc> f67205tN = new HashMap();

    private YFl(InterfaceC6887Sg interfaceC6887Sg, Wwa wwa) {
        this.f67204Sg = interfaceC6887Sg;
        this.YFl = wwa;
    }

    private InterfaceC6291vc YFl(@NonNull Context context, @NonNull Wwa wwa, @NonNull JSONObject jSONObject, @NonNull String str, boolean z2) {
        InterfaceC6291vc interfaceC6291vcYFl = DSW.YFl(context, wwa, str);
        interfaceC6291vcYFl.YFl(true);
        return interfaceC6291vcYFl;
    }

    private Wwa YFl(JSONObject jSONObject, String str) {
        String strYFl;
        if (jSONObject == null) {
            return null;
        }
        Wwa wwaM59378tN = Wwa.m59378tN();
        wwaM59378tN.AlY(jSONObject);
        if (!TextUtils.isEmpty(str)) {
            wwaM59378tN.aIu(str);
        }
        if (this.YFl == null) {
            return wwaM59378tN;
        }
        String strYFl2 = wwaM59378tN.mo59314in() != null ? wwaM59378tN.mo59314in().YFl() : null;
        if (TextUtils.isEmpty(strYFl2)) {
            return this.YFl;
        }
        C6734tN c6734tNMo59314in = this.YFl.mo59314in();
        if (c6734tNMo59314in != null && strYFl2.equals(c6734tNMo59314in.YFl())) {
            return this.YFl;
        }
        JSONObject jSONObject2 = new JSONObject();
        if (c6734tNMo59314in != null) {
            try {
                strYFl = c6734tNMo59314in.YFl();
            } catch (JSONException unused) {
            }
        } else {
            strYFl = "null";
        }
        jSONObject2.put("lu", strYFl);
        jSONObject2.put("ju", strYFl2);
        Wwa wwa = this.YFl;
        AlY.YFl(wwa, Sco.YFl(wwa), -5, jSONObject2);
        if (c6734tNMo59314in != null && strYFl2.contains("play.google.com/store") && !strYFl2.contains("referrer")) {
            wwaM59378tN.mo59314in().YFl(c6734tNMo59314in.YFl());
        }
        return wwaM59378tN;
    }

    public static YFl YFl(InterfaceC6887Sg interfaceC6887Sg, Wwa wwa) {
        return new YFl(interfaceC6887Sg, wwa);
    }

    private void YFl(Context context, Wwa wwa, JSONObject jSONObject, int i3, boolean z2) {
        if (context == null || wwa == null || wwa.mo59314in() == null || jSONObject == null || this.f67204Sg == null || this.f67205tN.get(wwa.mo59314in().YFl()) != null) {
            return;
        }
        String strM60107Sg = Sco.m60107Sg(i3);
        if (TextUtils.isEmpty(strM60107Sg)) {
            return;
        }
        this.f67205tN.put(wwa.mo59314in().YFl(), YFl(context, wwa, jSONObject, strM60107Sg, z2));
    }

    private void YFl(Wwa wwa, JSONObject jSONObject) {
        if (this.f67204Sg == null || wwa == null || wwa.mo59314in() == null) {
            return;
        }
        String strYFl = wwa.mo59314in().YFl();
        if (this.f67205tN.containsKey(strYFl)) {
            this.f67205tN.remove(strYFl);
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(PglCryptUtils.KEY_MESSAGE, "success");
                jSONObject2.put("status", "unsubscribed");
                jSONObject2.put("appad", jSONObject);
                this.f67204Sg.YFl("app_ad_event", jSONObject2);
            } catch (JSONException e3) {
                YoT.YFl("JsAppAdDownloadManager", e3.getMessage());
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.p182nc.InterfaceC6888tN
    public void YFl() {
        this.f67205tN.clear();
    }

    @Override // com.bytedance.sdk.openadsdk.p182nc.InterfaceC6888tN
    public void YFl(Context context, JSONObject jSONObject, String str) {
        Wwa wwa;
        if (context == null || (wwa = this.YFl) == null) {
            return;
        }
        DSW.YFl(context, wwa, str).AlY();
    }

    @Override // com.bytedance.sdk.openadsdk.p182nc.InterfaceC6888tN
    public void YFl(Context context, JSONObject jSONObject, String str, int i3, boolean z2) {
        JSONObject jSONObjectOptJSONObject;
        if (context == null || jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null) {
            return;
        }
        YFl(context, YFl(jSONObjectOptJSONObject, str), jSONObjectOptJSONObject, i3, z2);
    }

    @Override // com.bytedance.sdk.openadsdk.p182nc.InterfaceC6888tN
    public void YFl(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null) {
            return;
        }
        YFl(YFl(jSONObjectOptJSONObject, (String) null), jSONObjectOptJSONObject);
    }
}
