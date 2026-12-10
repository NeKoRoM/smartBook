package com.applovin.impl.mediation;

import androidx.annotation.NonNull;
import com.applovin.mediation.MaxReward;

/* JADX INFO: loaded from: classes6.dex */
public class MaxRewardImpl implements MaxReward {

    /* JADX INFO: renamed from: a */
    private final String f56330a;

    /* JADX INFO: renamed from: b */
    private final int f56331b;

    private MaxRewardImpl(int i3, String str) {
        if (i3 < 0) {
            throw new IllegalArgumentException("Reward amount must be greater than or equal to 0");
        }
        this.f56330a = str;
        this.f56331b = i3;
    }

    public static MaxReward create(int i3, String str) {
        return new MaxRewardImpl(i3, str);
    }

    public static MaxReward createDefault() {
        return create(0, "");
    }

    @Override // com.applovin.mediation.MaxReward
    public final int getAmount() {
        return this.f56331b;
    }

    @Override // com.applovin.mediation.MaxReward
    public final String getLabel() {
        return this.f56330a;
    }

    @NonNull
    public String toString() {
        return "MaxReward{amount=" + this.f56331b + ", label=" + this.f56330a + "}";
    }
}
