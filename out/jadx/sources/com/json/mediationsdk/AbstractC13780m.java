package com.json.mediationsdk;

import com.json.C13467f5;
import com.json.C13968r;
import com.json.mediationsdk.adunit.adapter.utility.AdInfo;
import com.json.mediationsdk.impressionData.ImpressionData;
import com.json.mediationsdk.impressionData.ImpressionDataListener;
import com.json.mediationsdk.logger.IronLog;
import java.util.HashSet;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.mediationsdk.m */
/* JADX INFO: loaded from: classes12.dex */
public abstract class AbstractC13780m {

    /* JADX INFO: renamed from: a */
    private HashSet<ImpressionDataListener> f101782a;

    /* JADX INFO: renamed from: b */
    protected C13968r f101783b;

    /* JADX INFO: renamed from: c */
    protected IronSourceSegment f101784c;

    /* JADX INFO: renamed from: d */
    protected AdInfo f101785d;

    public AbstractC13780m(HashSet<ImpressionDataListener> hashSet, IronSourceSegment ironSourceSegment) {
        new HashSet();
        this.f101782a = hashSet;
        this.f101783b = new C13968r();
        this.f101784c = ironSourceSegment;
    }

    /* JADX INFO: renamed from: a */
    protected void m96497a(C13467f5 c13467f5, String str) {
        HashSet<ImpressionDataListener> hashSet;
        if (c13467f5 == null) {
            IronLog.INTERNAL.verbose("no auctionResponseItem or listener");
            return;
        }
        ImpressionData impressionDataM94602a = c13467f5.m94602a(str);
        if (impressionDataM94602a != null) {
            synchronized (this) {
                hashSet = (HashSet) this.f101782a.clone();
            }
            for (ImpressionDataListener impressionDataListener : hashSet) {
                IronLog.CALLBACK.info("onImpressionSuccess " + impressionDataListener.getClass().getSimpleName() + ": " + impressionDataM94602a);
                impressionDataListener.onImpressionSuccess(impressionDataM94602a);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    protected void m96498a(IronSource.AD_UNIT ad_unit) {
        this.f101783b.mo97598a(ad_unit, false);
    }

    /* JADX INFO: renamed from: a */
    public void m96499a(IronSourceSegment ironSourceSegment) {
        this.f101784c = ironSourceSegment;
    }

    /* JADX INFO: renamed from: a */
    public void m96500a(ImpressionData impressionData) {
        if (impressionData != null) {
            this.f101785d = new AdInfo(impressionData);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m96501a(@NotNull ImpressionDataListener impressionDataListener) {
        synchronized (this) {
            this.f101782a.remove(impressionDataListener);
        }
    }

    /* JADX INFO: renamed from: a */
    protected void m96502a(JSONObject jSONObject, IronSource.AD_UNIT ad_unit) {
        this.f101783b.mo97598a(ad_unit, jSONObject != null ? jSONObject.optBoolean(C13748d.f101432e, false) : false);
    }

    /* JADX INFO: renamed from: b */
    public void m96503b(@NotNull ImpressionDataListener impressionDataListener) {
        synchronized (this) {
            this.f101782a.add(impressionDataListener);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m96504c() {
        synchronized (this) {
            this.f101782a.clear();
        }
    }

    /* JADX INFO: renamed from: e */
    protected String m96505e() {
        return "fallback_" + System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: f */
    public void m96506f() {
        this.f101785d = null;
    }
}
