package kotlin.internal;

/* JADX INFO: renamed from: kotlin.internal.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC24810c {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ long m151474a(long j3, long j4) {
        if (j4 < 0) {
            return (j3 ^ Long.MIN_VALUE) < (Long.MIN_VALUE ^ j4) ? j3 : j3 - j4;
        }
        if (j3 >= 0) {
            return j3 % j4;
        }
        long j5 = j3 - ((((j3 >>> 1) / j4) << 1) * j4);
        if ((j5 ^ Long.MIN_VALUE) < (Long.MIN_VALUE ^ j4)) {
            j4 = 0;
        }
        return j5 - j4;
    }
}
