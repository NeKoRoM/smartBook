package ru.sberbank.mobile.clickstream.network;

import java.util.Arrays;
import ru.sberbank.mobile.clickstream.models.data.AnalyticsRequestBean;

/* JADX INFO: loaded from: classes2.dex */
public class SberbankAnalyticsNetworkResult implements ISberbankAnalyticsNetworkResult {

    /* JADX INFO: renamed from: a */
    private final AnalyticsRequestBean f188001a;

    /* JADX INFO: renamed from: b */
    private boolean f188002b;

    public SberbankAnalyticsNetworkResult(AnalyticsRequestBean analyticsRequestBean) {
        this(false, analyticsRequestBean);
    }

    public SberbankAnalyticsNetworkResult(boolean z2, AnalyticsRequestBean analyticsRequestBean) {
        this.f188002b = z2;
        this.f188001a = analyticsRequestBean;
    }

    @Override // ru.sberbank.mobile.clickstream.network.ISberbankAnalyticsNetworkResult
    /* JADX INFO: renamed from: a */
    public boolean mo165856a() {
        return this.f188002b;
    }

    @Override // ru.sberbank.mobile.clickstream.network.ISberbankAnalyticsNetworkResult
    /* JADX INFO: renamed from: b */
    public AnalyticsRequestBean mo165857b() {
        return this.f188001a;
    }

    /* JADX INFO: renamed from: c */
    public void m165864c(boolean z2) {
        this.f188002b = z2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SberbankAnalyticsNetworkResult sberbankAnalyticsNetworkResult = (SberbankAnalyticsNetworkResult) obj;
        return this.f188001a.equals(sberbankAnalyticsNetworkResult.f188001a) && this.f188002b == sberbankAnalyticsNetworkResult.f188002b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f188001a, Boolean.valueOf(this.f188002b)});
    }

    public String toString() {
        return "SberbankAnalyticsNetworkResult{mRequestBean=" + this.f188001a + ", mWasSuccessfulSent=" + this.f188002b + '}';
    }
}
