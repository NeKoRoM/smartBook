package io.appmetrica.analytics.networktasks.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import io.appmetrica.analytics.coreutils.internal.time.TimePassedChecker;
import io.appmetrica.analytics.coreutils.internal.time.TimeProvider;

/* JADX INFO: loaded from: classes2.dex */
public class ExponentialBackoffDataHolder {

    /* JADX INFO: renamed from: a */
    private final TimePassedChecker f166251a;

    /* JADX INFO: renamed from: b */
    private final TimeProvider f166252b;

    /* JADX INFO: renamed from: c */
    private final HostRetryInfoProvider f166253c;

    /* JADX INFO: renamed from: d */
    private long f166254d;

    /* JADX INFO: renamed from: e */
    private int f166255e;

    public ExponentialBackoffDataHolder(@NonNull HostRetryInfoProvider hostRetryInfoProvider) {
        this(hostRetryInfoProvider, new SystemTimeProvider(), new TimePassedChecker());
    }

    ExponentialBackoffDataHolder(HostRetryInfoProvider hostRetryInfoProvider, SystemTimeProvider systemTimeProvider, TimePassedChecker timePassedChecker) {
        this.f166253c = hostRetryInfoProvider;
        this.f166252b = systemTimeProvider;
        this.f166251a = timePassedChecker;
        this.f166254d = hostRetryInfoProvider.getLastAttemptTimeSeconds();
        this.f166255e = hostRetryInfoProvider.getNextSendAttemptNumber();
    }

    public void reset() {
        this.f166255e = 1;
        this.f166254d = 0L;
        this.f166253c.saveNextSendAttemptNumber(1);
        this.f166253c.saveLastAttemptTimeSeconds(this.f166254d);
    }

    public void updateLastAttemptInfo() {
        long jCurrentTimeSeconds = this.f166252b.currentTimeSeconds();
        this.f166254d = jCurrentTimeSeconds;
        this.f166255e++;
        this.f166253c.saveLastAttemptTimeSeconds(jCurrentTimeSeconds);
        this.f166253c.saveNextSendAttemptNumber(this.f166255e);
    }

    public boolean wasLastAttemptLongAgoEnough(@Nullable RetryPolicyConfig retryPolicyConfig) {
        if (retryPolicyConfig != null) {
            long j3 = this.f166254d;
            if (j3 != 0) {
                TimePassedChecker timePassedChecker = this.f166251a;
                int i3 = ((1 << (this.f166255e - 1)) - 1) * retryPolicyConfig.exponentialMultiplier;
                int i4 = retryPolicyConfig.maxIntervalSeconds;
                if (i3 > i4) {
                    i3 = i4;
                }
                return timePassedChecker.didTimePassSeconds(j3, i3, "last send attempt");
            }
        }
        return true;
    }
}
