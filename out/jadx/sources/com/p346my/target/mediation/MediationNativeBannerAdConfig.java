package com.p346my.target.mediation;

import androidx.annotation.Nullable;
import com.p346my.target.common.menu.MenuFactory;

/* JADX INFO: loaded from: classes14.dex */
public interface MediationNativeBannerAdConfig extends MediationAdConfig {
    int getAdChoicesPlacement();

    int getCachePolicy();

    @Nullable
    MenuFactory getMenuFactory();
}
