package com.yandex.metrica.impl.p356ob;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Mm */
/* JADX INFO: loaded from: classes.dex */
public class C20166Mm {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20191Nm f145713a;

    public C20166Mm() {
        this(new C20191Nm());
    }

    @VisibleForTesting
    public C20166Mm(@NonNull C20191Nm c20191Nm) {
        this.f145713a = c20191Nm;
    }

    /* JADX INFO: renamed from: a */
    public long m130805a(long j3, @NonNull TimeUnit timeUnit) {
        TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
        long millis = timeUnit.toMillis(j3);
        this.f145713a.getClass();
        return timeUnit2.toSeconds(SystemClock.elapsedRealtime() - millis);
    }

    /* JADX INFO: renamed from: b */
    public long m130806b(long j3, @NonNull TimeUnit timeUnit) {
        if (j3 == 0) {
            return 0L;
        }
        return this.f145713a.mo130850b() - timeUnit.toSeconds(j3);
    }

    /* JADX INFO: renamed from: c */
    public long m130807c(long j3, @NonNull TimeUnit timeUnit) {
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        this.f145713a.getClass();
        return timeUnit2.toSeconds(System.nanoTime() - timeUnit.toNanos(j3));
    }
}
