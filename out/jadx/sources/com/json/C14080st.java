package com.json;

import android.text.TextUtils;
import com.json.mediationsdk.model.NetworkSettings;
import java.util.ArrayList;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.st */
/* JADX INFO: loaded from: classes11.dex */
public class C14080st {

    /* JADX INFO: renamed from: b */
    private NetworkSettings f103590b;

    /* JADX INFO: renamed from: a */
    private ArrayList<String> f103589a = new ArrayList<>();

    /* JADX INFO: renamed from: c */
    private JSONObject f103591c = null;

    /* JADX INFO: renamed from: d */
    private boolean f103592d = true;

    C14080st() {
    }

    /* JADX INFO: renamed from: a */
    public static C14080st m98295a() {
        return new C14080st();
    }

    /* JADX INFO: renamed from: a */
    public void m98296a(NetworkSettings networkSettings) {
        this.f103590b = networkSettings;
    }

    /* JADX INFO: renamed from: a */
    public void m98297a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f103589a.add(str);
    }

    /* JADX INFO: renamed from: a */
    public void m98298a(JSONObject jSONObject) {
        this.f103591c = jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public void m98299a(boolean z2) {
        this.f103592d = z2;
    }

    /* JADX INFO: renamed from: b */
    public JSONObject m98300b() {
        return this.f103591c;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public NetworkSettings m98301c() {
        return this.f103590b;
    }

    /* JADX INFO: renamed from: d */
    public ArrayList<String> m98302d() {
        return this.f103589a;
    }

    /* JADX INFO: renamed from: e */
    public boolean m98303e() {
        return this.f103592d;
    }
}
