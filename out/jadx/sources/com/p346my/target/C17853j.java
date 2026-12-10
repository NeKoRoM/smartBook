package com.p346my.target;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.p346my.target.common.CustomParams;
import com.p346my.target.mediation.AdNetworkConfig;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.my.target.j */
/* JADX INFO: loaded from: classes5.dex */
public final class C17853j {
    private int bannersCount;

    @Nullable
    private String bidId;

    @NonNull
    private volatile String format;
    private int slotId;

    @NonNull
    private final CustomParams customParams = new CustomParams();

    @NonNull
    private final Map<String, AdNetworkConfig> adNetworkConfigs = Collections.synchronizedMap(new HashMap());
    private long cachePeriod = 86400000;
    private boolean mediationEnabled = true;
    private boolean refreshAd = true;
    private int videoQuality = 360;
    private int cachePolicy = 0;

    private C17853j(int i3, @NonNull String str) {
        this.slotId = i3;
        this.format = str;
    }

    @NonNull
    public static C17853j newConfig(int i3, @NonNull String str) {
        return new C17853j(i3, str);
    }

    @Nullable
    public AdNetworkConfig getAdNetworkConfig(@NonNull String str) {
        return this.adNetworkConfigs.get(str.toLowerCase());
    }

    @NonNull
    public Collection<AdNetworkConfig> getAdNetworkConfigs() {
        return this.adNetworkConfigs.values();
    }

    public int getBannersCount() {
        return this.bannersCount;
    }

    @Nullable
    public String getBidId() {
        return this.bidId;
    }

    public long getCachePeriod() {
        return this.cachePeriod;
    }

    public int getCachePolicy() {
        return this.cachePolicy;
    }

    @NonNull
    public CustomParams getCustomParams() {
        return this.customParams;
    }

    @NonNull
    public String getFormat() {
        return this.format;
    }

    public int getSlotId() {
        return this.slotId;
    }

    public int getVideoQuality() {
        return this.videoQuality;
    }

    public boolean isMediationEnabled() {
        return this.mediationEnabled;
    }

    public boolean isRefreshAd() {
        return this.refreshAd;
    }

    public void setAdNetworkConfig(@NonNull String str, @NonNull AdNetworkConfig adNetworkConfig) {
        this.adNetworkConfigs.put(str.toLowerCase(), adNetworkConfig);
    }

    public void setBannersCount(int i3) {
        this.bannersCount = i3;
    }

    public void setBidId(@Nullable String str) {
        this.bidId = str;
    }

    public void setCachePeriod(long j3) {
        if (j3 < 0) {
            this.cachePeriod = 0L;
        } else {
            this.cachePeriod = j3;
        }
    }

    public void setCachePolicy(int i3) {
        this.cachePolicy = i3;
    }

    public void setFormat(@NonNull String str) {
        this.format = str;
    }

    public void setMediationEnabled(boolean z2) {
        this.mediationEnabled = z2;
    }

    public void setRefreshAd(boolean z2) {
        this.refreshAd = z2;
    }

    public void setSlotId(int i3) {
        this.slotId = i3;
    }

    public void setVideoQuality(int i3) {
        this.videoQuality = i3;
    }
}
