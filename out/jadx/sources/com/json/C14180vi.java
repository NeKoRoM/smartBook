package com.json;

import android.content.Context;
import android.text.TextUtils;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.WaterfallConfiguration;
import com.json.mediationsdk.metadata.C13781a;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.vi */
/* JADX INFO: loaded from: classes13.dex */
public class C14180vi {

    /* JADX INFO: renamed from: a */
    C13431ed f104323a = new C13431ed();

    /* JADX INFO: renamed from: a */
    public void m98694a(int i3) {
        this.f104323a.m94389a(C12918ad.f95433Y, Integer.valueOf(i3));
    }

    /* JADX INFO: renamed from: a */
    public void m98695a(Context context) {
        this.f104323a.m94387a(context);
    }

    /* JADX INFO: renamed from: a */
    public void m98696a(@NotNull IronSource.AD_UNIT ad_unit, WaterfallConfiguration waterfallConfiguration) {
        JSONObject jSONObject = new JSONObject();
        if (waterfallConfiguration != null) {
            try {
                jSONObject.put(C12918ad.f95445c1, waterfallConfiguration.getFloor());
                jSONObject.put(C12918ad.f95448d1, waterfallConfiguration.getCeiling());
            } catch (JSONException e3) {
                C13582i9.m95343d().m95345a(e3);
            }
        }
        if (jSONObject.length() == 0) {
            this.f104323a.m94388a(C12918ad.f95442b1, C13934q2.m97565a(ad_unit));
        } else {
            this.f104323a.m94390a(C12918ad.f95442b1, jSONObject, C13934q2.m97565a(ad_unit));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m98697a(@NotNull C14139ue c14139ue) {
        try {
            HashMap map = new HashMap();
            map.put(C12918ad.f95493x, c14139ue.m98518a());
            map.put(C12918ad.f95491w, c14139ue.m98519b());
            map.put(C12918ad.f95409M, c14139ue.m98520c());
            this.f104323a.m94392a(map);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m98698a(Boolean bool) {
        this.f104323a.m94389a(C12918ad.f95390C0, bool);
    }

    /* JADX INFO: renamed from: a */
    public void m98699a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f104323a.m94389a(C12918ad.f95494x0, str);
    }

    /* JADX INFO: renamed from: a */
    public void m98700a(JSONObject jSONObject) {
        this.f104323a.m94389a(C12918ad.f95483s, (Object) jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public void m98701a(boolean z2) {
        this.f104323a.m94389a(C12918ad.f95498z0, Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: b */
    public void m98702b(int i3) {
        if (i3 >= 0) {
            this.f104323a.m94389a(C12918ad.f95388B0, Integer.valueOf(i3));
        }
    }

    /* JADX INFO: renamed from: b */
    public void m98703b(String str) {
        this.f104323a.m94389a(C12918ad.f95486t0, str);
    }

    /* JADX INFO: renamed from: b */
    public void m98704b(JSONObject jSONObject) {
        this.f104323a.m94389a(C12918ad.f95412N0, (Object) jSONObject);
    }

    /* JADX INFO: renamed from: b */
    public void m98705b(boolean z2) {
        this.f104323a.m94389a("gpi", Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: c */
    public void m98706c(int i3) {
        this.f104323a.m94389a(C12918ad.f95429W, Integer.valueOf(i3));
    }

    /* JADX INFO: renamed from: c */
    public void m98707c(String str) {
        this.f104323a.m94389a(C12918ad.f95490v0, str);
    }

    /* JADX INFO: renamed from: d */
    public void m98708d(String str) {
        this.f104323a.m94389a(C13781a.f101798i, str);
    }

    /* JADX INFO: renamed from: e */
    public void m98709e(String str) {
        this.f104323a.m94389a(C12918ad.f95402I0, str);
    }

    /* JADX INFO: renamed from: f */
    public void m98710f(String str) {
        this.f104323a.m94389a(C12918ad.f95487u, str);
    }

    /* JADX INFO: renamed from: g */
    public void m98711g(String str) {
        this.f104323a.m94389a(C12918ad.f95393E, str);
    }

    /* JADX INFO: renamed from: h */
    public void m98712h(String str) {
        this.f104323a.m94389a(C12918ad.f95408L0, str);
    }

    /* JADX INFO: renamed from: i */
    public void m98713i(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f104323a.m94389a(C12918ad.f95427V, str);
    }
}
