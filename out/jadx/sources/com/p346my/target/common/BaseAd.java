package com.p346my.target.common;

import androidx.annotation.NonNull;
import com.p346my.target.C17853j;
import com.p346my.target.C18024s5;
import com.p346my.target.mediation.AdNetworkConfig;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes8.dex */
public abstract class BaseAd {

    @NonNull
    protected final C17853j adConfig;

    @NonNull
    private final AtomicBoolean isLoaded = new AtomicBoolean();

    @NonNull
    protected final C18024s5.a metricFactory;

    public BaseAd(int i3, @NonNull String str) {
        this.adConfig = C17853j.newConfig(i3, str);
        this.metricFactory = C18024s5.m117896a(i3);
    }

    @NonNull
    public CustomParams getCustomParams() {
        return this.adConfig.getCustomParams();
    }

    public boolean isLoadCalled() {
        return !this.isLoaded.compareAndSet(false, true);
    }

    public void setAdNetworkConfig(@NonNull String str, @NonNull AdNetworkConfig adNetworkConfig) {
        this.adConfig.setAdNetworkConfig(str, adNetworkConfig);
    }
}
