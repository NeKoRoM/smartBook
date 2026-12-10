package com.unity3d.scar.adapter.v2300.scarads;

import android.content.Context;
import com.google.android.gms.ads.AdRequest;
import com.unity3d.scar.adapter.common.IAdsErrorHandler;
import com.unity3d.scar.adapter.common.scarads.IScarAd;
import com.unity3d.scar.adapter.common.scarads.IScarLoadListener;
import com.unity3d.scar.adapter.common.scarads.ScarAdMetadata;
import com.unity3d.scar.adapter.v2300.requests.AdRequestFactory;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ScarAdBase<T> implements IScarAd {

    /* JADX INFO: renamed from: a */
    protected Object f131460a;

    /* JADX INFO: renamed from: b */
    protected Context f131461b;

    /* JADX INFO: renamed from: c */
    protected ScarAdMetadata f131462c;

    /* JADX INFO: renamed from: d */
    protected AdRequestFactory f131463d;

    /* JADX INFO: renamed from: e */
    protected ScarAdListener f131464e;

    /* JADX INFO: renamed from: f */
    protected IAdsErrorHandler f131465f;

    public ScarAdBase(Context context, ScarAdMetadata scarAdMetadata, AdRequestFactory adRequestFactory, IAdsErrorHandler iAdsErrorHandler) {
        this.f131461b = context;
        this.f131462c = scarAdMetadata;
        this.f131463d = adRequestFactory;
        this.f131465f = iAdsErrorHandler;
    }

    /* JADX INFO: renamed from: a */
    public void m119832a(IScarLoadListener iScarLoadListener) {
        AdRequest adRequestM119830b = this.f131463d.m119830b(this.f131462c.m119765a());
        if (iScarLoadListener != null) {
            this.f131464e.m119835a(iScarLoadListener);
        }
        mo119833b(adRequestM119830b, iScarLoadListener);
    }

    /* JADX INFO: renamed from: b */
    protected abstract void mo119833b(AdRequest adRequest, IScarLoadListener iScarLoadListener);

    /* JADX INFO: renamed from: c */
    public void m119834c(Object obj) {
        this.f131460a = obj;
    }
}
