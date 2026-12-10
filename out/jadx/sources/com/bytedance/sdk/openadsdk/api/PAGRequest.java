package com.bytedance.sdk.openadsdk.api;

import android.os.Bundle;
import java.util.Map;

/* JADX INFO: loaded from: classes14.dex */
public class PAGRequest {

    /* JADX INFO: renamed from: Sg */
    private Map<String, Object> f65568Sg;
    private String YFl;

    /* JADX INFO: renamed from: tN */
    private Bundle f65569tN = null;

    public final void addNetworkExtrasBundle(Class<?> cls, Bundle bundle) {
        if (this.f65569tN == null) {
            this.f65569tN = new Bundle();
        }
        this.f65569tN.putBundle(cls.getName(), bundle);
    }

    public String getAdString() {
        return this.YFl;
    }

    public Map<String, Object> getExtraInfo() {
        return this.f65568Sg;
    }

    public Bundle getNetworkExtrasBundle() {
        return this.f65569tN;
    }

    public void setAdString(String str) {
        this.YFl = str;
    }

    public void setExtraInfo(Map<String, Object> map) {
        this.f65568Sg = map;
    }
}
