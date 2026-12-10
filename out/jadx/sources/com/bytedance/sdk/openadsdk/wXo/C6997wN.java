package com.bytedance.sdk.openadsdk.wXo;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.wXo.wN */
/* JADX INFO: loaded from: classes3.dex */
public class C6997wN implements AlY {

    /* JADX INFO: renamed from: Sg */
    private AlY f67621Sg;
    Handler YFl = null;

    C6997wN(AlY alY) {
        this.f67621Sg = alY;
    }

    private Context qsH() {
        try {
            Method method = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", null);
            method.setAccessible(true);
            Object objInvoke = method.invoke(null, null);
            return (Application) objInvoke.getClass().getMethod("getApplication", null).invoke(objInvoke, null);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.wXo.AlY
    public Handler AlY() {
        AlY alY = this.f67621Sg;
        if (alY != null && alY.DSW() != null) {
            return this.f67621Sg.AlY();
        }
        HandlerThread handlerThread = new HandlerThread("pag_strategy", -1);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.YFl = handler;
        return handler;
    }

    @Override // com.bytedance.sdk.openadsdk.wXo.AlY
    public Map<String, String> DSW() {
        AlY alY = this.f67621Sg;
        return (alY == null || alY.DSW() == null) ? new HashMap() : this.f67621Sg.DSW();
    }

    @Override // com.bytedance.sdk.openadsdk.wXo.AlY
    /* JADX INFO: renamed from: Sg */
    public Context mo58046Sg() {
        AlY alY = this.f67621Sg;
        return (alY == null || alY.mo58046Sg() == null) ? qsH() : this.f67621Sg.mo58046Sg();
    }

    @Override // com.bytedance.sdk.openadsdk.wXo.AlY
    public ExecutorService YFl() {
        AlY alY = this.f67621Sg;
        return (alY == null || alY.YFl() == null) ? Executors.newCachedThreadPool() : this.f67621Sg.YFl();
    }

    @Override // com.bytedance.sdk.openadsdk.wXo.AlY
    public JSONObject YFl(JSONObject jSONObject) {
        AlY alY = this.f67621Sg;
        return alY != null ? alY.YFl(jSONObject) : jSONObject;
    }

    @Override // com.bytedance.sdk.openadsdk.wXo.AlY
    /* JADX INFO: renamed from: tN */
    public String mo58047tN() {
        AlY alY = this.f67621Sg;
        return (alY == null || TextUtils.isEmpty(alY.mo58047tN())) ? "null" : this.f67621Sg.mo58047tN();
    }

    @Override // com.bytedance.sdk.openadsdk.wXo.AlY
    /* JADX INFO: renamed from: vc */
    public JSONObject mo58048vc() {
        AlY alY = this.f67621Sg;
        if (alY != null) {
            return alY.mo58048vc();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.wXo.AlY
    /* JADX INFO: renamed from: wN */
    public String mo58049wN() {
        AlY alY = this.f67621Sg;
        if (alY != null) {
            return alY.mo58049wN();
        }
        return null;
    }
}
