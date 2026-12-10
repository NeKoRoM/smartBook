package com.applovin.mediation.hybridAds;

import android.os.Bundle;
import android.view.View;
import com.applovin.impl.AbstractActivityC4132ad;
import com.applovin.impl.C4210bd;
import com.applovin.impl.sdk.C5018j;
import com.applovin.mediation.adapter.listeners.MaxAdapterListener;

/* JADX INFO: loaded from: classes8.dex */
public class MaxHybridMRecAdActivity extends AbstractActivityC4132ad {

    /* JADX INFO: renamed from: f */
    private View f60988f;

    /* JADX INFO: renamed from: a */
    public void m54560a(C4210bd c4210bd, View view, C5018j c5018j, MaxAdapterListener maxAdapterListener) {
        super.m45857a(c4210bd, c5018j, maxAdapterListener);
        this.f60988f = view;
    }

    @Override // com.applovin.impl.AbstractActivityC4132ad, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m45856a(this.f60988f, "MaxHybridMRecAdActivity");
    }
}
