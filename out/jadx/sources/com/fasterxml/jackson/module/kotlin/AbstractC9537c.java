package com.fasterxml.jackson.module.kotlin;

/* JADX INFO: renamed from: com.fasterxml.jackson.module.kotlin.c */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class AbstractC9537c {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ long m65819a(long j3, long j4) {
        if (j4 < 0) {
            return (j3 ^ Long.MIN_VALUE) < (j4 ^ Long.MIN_VALUE) ? 0L : 1L;
        }
        if (j3 >= 0) {
            return j3 / j4;
        }
        long j5 = ((j3 >>> 1) / j4) << 1;
        return j5 + ((long) (((j3 - (j5 * j4)) ^ Long.MIN_VALUE) < (j4 ^ Long.MIN_VALUE) ? 0 : 1));
    }
}
