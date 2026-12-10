package com.google.android.datatransport.runtime.retries;

/* JADX INFO: loaded from: classes12.dex */
public final class Retries {
    /* JADX INFO: renamed from: a */
    public static Object m66908a(int i3, Object obj, Function function, RetryStrategy retryStrategy) {
        Object objApply;
        if (i3 < 1) {
            return function.apply(obj);
        }
        do {
            objApply = function.apply(obj);
            obj = retryStrategy.mo66618a(obj, objApply);
            if (obj == null) {
                break;
            }
            i3--;
        } while (i3 >= 1);
        return objApply;
    }
}
