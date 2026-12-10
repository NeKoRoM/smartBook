package io.appmetrica.analytics.networktasks.internal;

/* JADX INFO: loaded from: classes11.dex */
public interface HostRetryInfoProvider {
    long getLastAttemptTimeSeconds();

    int getNextSendAttemptNumber();

    void saveLastAttemptTimeSeconds(long j3);

    void saveNextSendAttemptNumber(int i3);
}
