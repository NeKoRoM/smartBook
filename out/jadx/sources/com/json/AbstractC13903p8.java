package com.json;

import android.content.Context;
import android.os.Build;
import com.json.sdk.service.Connectivity.BroadcastReceiverStrategy;
import com.json.sdk.utils.Logger;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.p8 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC13903p8 implements InterfaceC14323zd {

    /* JADX INFO: renamed from: a */
    private InterfaceC14286yd f102484a;

    protected AbstractC13903p8(JSONObject jSONObject, Context context) {
        this.f102484a = m97382a(jSONObject, context);
        Logger.m98226i(AbstractC13903p8.class.getSimpleName(), "created ConnectivityAdapter with strategy " + this.f102484a.getClass().getSimpleName());
    }

    /* JADX INFO: renamed from: a */
    private InterfaceC14286yd m97382a(JSONObject jSONObject, Context context) {
        if (jSONObject.optInt(C14170v8.i.f104253g0) == 1) {
            return new BroadcastReceiverStrategy(this);
        }
        return (Build.VERSION.SDK_INT < 23 || !C14165v3.m98621c(context, "android.permission.ACCESS_NETWORK_STATE")) ? new BroadcastReceiverStrategy(this) : new C13330bm(this);
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m97383a(Context context) {
        return this.f102484a.mo93755c(context);
    }

    @Override // com.json.InterfaceC14323zd
    /* JADX INFO: renamed from: a */
    public void mo97384a() {
    }

    @Override // com.json.InterfaceC14323zd
    /* JADX INFO: renamed from: a */
    public void mo97385a(String str, JSONObject jSONObject) {
    }

    /* JADX INFO: renamed from: b */
    public void m97386b() {
        this.f102484a.mo93752a();
    }

    /* JADX INFO: renamed from: b */
    public void m97387b(Context context) {
        this.f102484a.mo93754b(context);
    }

    @Override // com.json.InterfaceC14323zd
    /* JADX INFO: renamed from: b */
    public void mo97388b(String str, JSONObject jSONObject) {
    }

    /* JADX INFO: renamed from: c */
    public void m97389c(Context context) {
        this.f102484a.mo93753a(context);
    }
}
