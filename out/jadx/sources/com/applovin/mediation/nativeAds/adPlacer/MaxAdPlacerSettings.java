package com.applovin.mediation.nativeAds.adPlacer;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.impl.sdk.C5030n;
import java.util.Set;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes12.dex */
public class MaxAdPlacerSettings {
    public static final int MIN_REPEATING_INTERVAL = 2;

    /* JADX INFO: renamed from: a */
    private final String f61043a;

    /* JADX INFO: renamed from: b */
    private String f61044b;

    /* JADX INFO: renamed from: c */
    private final Set f61045c = new TreeSet();

    /* JADX INFO: renamed from: d */
    private int f61046d = 0;

    /* JADX INFO: renamed from: e */
    private int f61047e = 256;

    /* JADX INFO: renamed from: f */
    private int f61048f = 4;

    public MaxAdPlacerSettings(String str) {
        this.f61043a = str;
    }

    public void addFixedPosition(int i3) {
        this.f61045c.add(Integer.valueOf(i3));
    }

    public String getAdUnitId() {
        return this.f61043a;
    }

    public Set<Integer> getFixedPositions() {
        return this.f61045c;
    }

    public int getMaxAdCount() {
        return this.f61047e;
    }

    public int getMaxPreloadedAdCount() {
        return this.f61048f;
    }

    @Nullable
    public String getPlacement() {
        return this.f61044b;
    }

    public int getRepeatingInterval() {
        return this.f61046d;
    }

    public boolean hasValidPositioning() {
        return !this.f61045c.isEmpty() || isRepeatingEnabled();
    }

    public boolean isRepeatingEnabled() {
        return this.f61046d >= 2;
    }

    public void resetFixedPositions() {
        this.f61045c.clear();
    }

    public void setMaxAdCount(int i3) {
        this.f61047e = i3;
    }

    public void setMaxPreloadedAdCount(int i3) {
        this.f61048f = i3;
    }

    public void setPlacement(@Nullable String str) {
        this.f61044b = str;
    }

    public void setRepeatingInterval(int i3) {
        if (i3 >= 2) {
            this.f61046d = i3;
            C5030n.m52222g("MaxAdPlacerSettings", "Repeating interval set to " + i3);
            return;
        }
        this.f61046d = 0;
        C5030n.m52225j("MaxAdPlacerSettings", "Repeating interval has been disabled, since it has been set to " + i3 + ", which is less than minimum value of 2");
    }

    @NonNull
    public String toString() {
        return "MaxAdPlacerSettings{adUnitId='" + this.f61043a + "', fixedPositions=" + this.f61045c + ", repeatingInterval=" + this.f61046d + ", maxAdCount=" + this.f61047e + ", maxPreloadedAdCount=" + this.f61048f + '}';
    }
}
