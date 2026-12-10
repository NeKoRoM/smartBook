package com.p346my.target.mediation;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.p346my.target.common.models.IAdLoadingError;
import com.p346my.target.common.models.ImageData;
import com.p346my.target.nativeads.banners.NativeBanner;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public interface MediationNativeBannerAdAdapter extends MediationAdapter {

    /* JADX INFO: loaded from: classes12.dex */
    public interface MediationNativeBannerAdListener {
        void closeIfAutomaticallyDisabled(@NonNull MediationNativeBannerAdAdapter mediationNativeBannerAdAdapter);

        void onAdChoicesIconLoad(@Nullable ImageData imageData, boolean z2, @NonNull MediationNativeBannerAdAdapter mediationNativeBannerAdAdapter);

        void onClick(@NonNull MediationNativeBannerAdAdapter mediationNativeBannerAdAdapter);

        void onCloseAutomatically(@NonNull MediationNativeBannerAdAdapter mediationNativeBannerAdAdapter);

        void onLoad(@NonNull NativeBanner nativeBanner, @NonNull MediationNativeBannerAdAdapter mediationNativeBannerAdAdapter);

        void onNoAd(@NonNull IAdLoadingError iAdLoadingError, @NonNull MediationNativeBannerAdAdapter mediationNativeBannerAdAdapter);

        void onShow(@NonNull MediationNativeBannerAdAdapter mediationNativeBannerAdAdapter);

        boolean shouldCloseAutomatically();
    }

    @Nullable
    View getIconView(@NonNull Context context);

    void load(@NonNull MediationNativeBannerAdConfig mediationNativeBannerAdConfig, @NonNull MediationNativeBannerAdListener mediationNativeBannerAdListener, @NonNull Context context);

    void registerView(@NonNull View view, @Nullable List<View> list, int i3);

    void unregisterView();
}
