package com.unity3d.scar.adapter.v2100.scarads;

import android.content.Context;
import com.google.android.gms.ads.AdRequest;
import com.unity3d.scar.adapter.common.IAdsErrorHandler;
import com.unity3d.scar.adapter.common.scarads.IScarAd;
import com.unity3d.scar.adapter.common.scarads.IScarLoadListener;
import com.unity3d.scar.adapter.common.scarads.ScarAdMetadata;
import com.unity3d.scar.adapter.v2100.requests.AdRequestFactory;

/* JADX INFO: loaded from: classes12.dex */
public abstract class ScarAdBase<T> implements IScarAd {

    /* JADX INFO: renamed from: a */
    protected Object f131415a;

    /* JADX INFO: renamed from: b */
    protected Context f131416b;

    /* JADX INFO: renamed from: c */
    protected ScarAdMetadata f131417c;

    /* JADX INFO: renamed from: d */
    protected AdRequestFactory f131418d;

    /* JADX INFO: renamed from: e */
    protected ScarAdListener f131419e;

    /* JADX INFO: renamed from: f */
    protected IAdsErrorHandler f131420f;

    public ScarAdBase(Context context, ScarAdMetadata scarAdMetadata, AdRequestFactory adRequestFactory, IAdsErrorHandler iAdsErrorHandler) {
        this.f131416b = context;
        this.f131417c = scarAdMetadata;
        this.f131418d = adRequestFactory;
        this.f131420f = iAdsErrorHandler;
    }

    /* JADX INFO: renamed from: a */
    public void m119809a(IScarLoadListener iScarLoadListener) {
        AdRequest adRequestM119807b = this.f131418d.m119807b(this.f131417c.m119765a());
        if (iScarLoadListener != null) {
            this.f131419e.m119812a(iScarLoadListener);
        }
        mo119810b(adRequestM119807b, iScarLoadListener);
    }

    /* JADX INFO: renamed from: b */
    protected abstract void mo119810b(AdRequest adRequest, IScarLoadListener iScarLoadListener);

    /* JADX INFO: renamed from: c */
    public void m119811c(Object obj) {
        this.f131415a = obj;
    }
}
