package com.google.firebase.heartbeatinfo;

import com.google.auto.value.AutoValue;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
@AutoValue
public abstract class HeartBeatResult {
    /* JADX INFO: renamed from: a */
    public static HeartBeatResult m85062a(String str, List list) {
        return new AutoValue_HeartBeatResult(str, list);
    }

    /* JADX INFO: renamed from: b */
    public abstract List mo85030b();

    /* JADX INFO: renamed from: c */
    public abstract String mo85031c();
}
