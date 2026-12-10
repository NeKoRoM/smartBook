package com.unity3d.scar.adapter.v2000.scarads;

import android.content.Context;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.query.AdInfo;
import com.google.android.gms.ads.query.QueryInfo;
import com.unity3d.scar.adapter.common.GMAAdsError;
import com.unity3d.scar.adapter.common.IAdsErrorHandler;
import com.unity3d.scar.adapter.common.scarads.IScarAd;
import com.unity3d.scar.adapter.common.scarads.IScarLoadListener;
import com.unity3d.scar.adapter.common.scarads.ScarAdMetadata;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ScarAdBase<T> implements IScarAd {

    /* JADX INFO: renamed from: a */
    protected Object f131370a;

    /* JADX INFO: renamed from: b */
    protected Context f131371b;

    /* JADX INFO: renamed from: c */
    protected ScarAdMetadata f131372c;

    /* JADX INFO: renamed from: d */
    protected QueryInfo f131373d;

    /* JADX INFO: renamed from: e */
    protected ScarAdListener f131374e;

    /* JADX INFO: renamed from: f */
    protected IAdsErrorHandler f131375f;

    public ScarAdBase(Context context, ScarAdMetadata scarAdMetadata, QueryInfo queryInfo, IAdsErrorHandler iAdsErrorHandler) {
        this.f131371b = context;
        this.f131372c = scarAdMetadata;
        this.f131373d = queryInfo;
        this.f131375f = iAdsErrorHandler;
    }

    /* JADX INFO: renamed from: a */
    public void m119786a(IScarLoadListener iScarLoadListener) {
        if (this.f131373d == null) {
            this.f131375f.handleError(GMAAdsError.m119753g(this.f131372c));
            return;
        }
        AdRequest adRequestBuild = new AdRequest.Builder().setAdInfo(new AdInfo(this.f131373d, this.f131372c.m119765a())).build();
        if (iScarLoadListener != null) {
            this.f131374e.m119789a(iScarLoadListener);
        }
        mo119787b(adRequestBuild, iScarLoadListener);
    }

    /* JADX INFO: renamed from: b */
    protected abstract void mo119787b(AdRequest adRequest, IScarLoadListener iScarLoadListener);

    /* JADX INFO: renamed from: c */
    public void m119788c(Object obj) {
        this.f131370a = obj;
    }
}
