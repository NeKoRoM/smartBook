package com.applovin.impl.mediation;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.impl.AbstractC4360fe;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdWaterfallInfo;
import com.applovin.mediation.MaxNetworkResponseInfo;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MaxAdWaterfallInfoImpl implements MaxAdWaterfallInfo {

    /* JADX INFO: renamed from: a */
    private final AbstractC4360fe f56302a;

    /* JADX INFO: renamed from: b */
    private final String f56303b;

    /* JADX INFO: renamed from: c */
    private final String f56304c;

    /* JADX INFO: renamed from: d */
    private final List f56305d;

    /* JADX INFO: renamed from: e */
    private final long f56306e;

    /* JADX INFO: renamed from: f */
    private final List f56307f;

    /* JADX INFO: renamed from: g */
    private final String f56308g;

    public MaxAdWaterfallInfoImpl(AbstractC4360fe abstractC4360fe, long j3, List<MaxNetworkResponseInfo> list, String str) {
        this(abstractC4360fe, abstractC4360fe.m47986V(), abstractC4360fe.m47987W(), j3, list, abstractC4360fe.m47985U(), str);
    }

    public MaxAdWaterfallInfoImpl(@Nullable AbstractC4360fe abstractC4360fe, String str, String str2, long j3, List<MaxNetworkResponseInfo> list, List<String> list2, String str3) {
        this.f56302a = abstractC4360fe;
        this.f56303b = str;
        this.f56304c = str2;
        this.f56305d = list;
        this.f56306e = j3;
        this.f56307f = list2;
        this.f56308g = str3;
    }

    @Override // com.applovin.mediation.MaxAdWaterfallInfo
    public long getLatencyMillis() {
        return this.f56306e;
    }

    @Override // com.applovin.mediation.MaxAdWaterfallInfo
    public MaxAd getLoadedAd() {
        return this.f56302a;
    }

    public String getMCode() {
        return this.f56308g;
    }

    @Override // com.applovin.mediation.MaxAdWaterfallInfo
    public String getName() {
        return this.f56303b;
    }

    @Override // com.applovin.mediation.MaxAdWaterfallInfo
    public List<MaxNetworkResponseInfo> getNetworkResponses() {
        return this.f56305d;
    }

    public List<String> getPostbackUrls() {
        return this.f56307f;
    }

    @Override // com.applovin.mediation.MaxAdWaterfallInfo
    public String getTestName() {
        return this.f56304c;
    }

    @NonNull
    public String toString() {
        return "MaxAdWaterfallInfo{name=" + this.f56303b + ", testName=" + this.f56304c + ", networkResponses=" + this.f56305d + ", latencyMillis=" + this.f56306e + '}';
    }
}
