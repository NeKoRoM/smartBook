package com.p346my.target.mediation;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import com.p346my.target.ads.MyTargetView;
import com.p346my.target.common.models.IAdLoadingError;

/* JADX INFO: loaded from: classes4.dex */
public interface MediationStandardAdAdapter extends MediationAdapter {

    /* JADX INFO: loaded from: classes14.dex */
    public interface MediationStandardAdListener {
        void onClick(@NonNull MediationStandardAdAdapter mediationStandardAdAdapter);

        void onLoad(@NonNull View view, @NonNull MediationStandardAdAdapter mediationStandardAdAdapter);

        void onNoAd(@NonNull IAdLoadingError iAdLoadingError, @NonNull MediationStandardAdAdapter mediationStandardAdAdapter);

        void onShow(@NonNull MediationStandardAdAdapter mediationStandardAdAdapter);
    }

    void load(@NonNull MediationAdConfig mediationAdConfig, @NonNull MyTargetView.AdSize adSize, @NonNull MediationStandardAdListener mediationStandardAdListener, @NonNull Context context);
}
