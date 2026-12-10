package io.appmetrica.analytics.networktasks.internal;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public interface ExponentialBackoffPolicy {
    boolean canBeExecuted(@Nullable RetryPolicyConfig retryPolicyConfig);

    void onAllHostsAttemptsFinished(boolean z2);

    void onHostAttemptFinished(boolean z2);
}
