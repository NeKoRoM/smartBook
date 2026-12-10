package p000a;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.logging.HttpLoggingInterceptor;
import timber.log.Timber;

/* JADX INFO: renamed from: a.s8 */
/* JADX INFO: loaded from: classes6.dex */
public final class C0194s8 implements HttpLoggingInterceptor.Logger {
    @Override // okhttp3.logging.HttpLoggingInterceptor.Logger
    public final void log(String message) {
        Intrinsics.m151744j(message, "message");
        Timber.INSTANCE.mo168040g(message, new Object[0]);
    }
}
