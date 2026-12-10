package com.google.firebase.database.logging;

/* JADX INFO: loaded from: classes10.dex */
public interface Logger {

    /* JADX INFO: loaded from: classes5.dex */
    public enum Level {
        DEBUG,
        INFO,
        WARN,
        ERROR,
        NONE
    }

    /* JADX INFO: renamed from: a */
    Level mo84754a();

    /* JADX INFO: renamed from: b */
    void mo84755b(Level level, String str, String str2, long j3);
}
