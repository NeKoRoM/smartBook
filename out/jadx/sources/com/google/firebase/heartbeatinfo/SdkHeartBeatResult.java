package com.google.firebase.heartbeatinfo;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes2.dex */
@AutoValue
public abstract class SdkHeartBeatResult implements Comparable<SdkHeartBeatResult> {
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(SdkHeartBeatResult sdkHeartBeatResult) {
        return mo85032b() < sdkHeartBeatResult.mo85032b() ? -1 : 1;
    }

    /* JADX INFO: renamed from: b */
    public abstract long mo85032b();

    /* JADX INFO: renamed from: c */
    public abstract String mo85033c();
}
