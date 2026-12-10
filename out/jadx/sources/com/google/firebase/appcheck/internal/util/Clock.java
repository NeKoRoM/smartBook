package com.google.firebase.appcheck.internal.util;

/* JADX INFO: loaded from: classes6.dex */
public interface Clock {

    /* JADX INFO: loaded from: classes11.dex */
    public static class DefaultClock implements Clock {
        @Override // com.google.firebase.appcheck.internal.util.Clock
        public long currentTimeMillis() {
            return System.currentTimeMillis();
        }
    }

    long currentTimeMillis();
}
