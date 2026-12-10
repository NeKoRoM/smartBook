package androidx.core.app;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.io.Closeable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes.dex */
public final class PendingIntentCompat {

    /* JADX INFO: loaded from: classes9.dex */
    @RequiresApi
    private static class Api23Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static void m26805a(@NonNull PendingIntent pendingIntent, @NonNull Context context, int i3, @NonNull Intent intent, @Nullable PendingIntent.OnFinished onFinished, @Nullable Handler handler, @Nullable String str, @Nullable Bundle bundle) throws PendingIntent.CanceledException {
            pendingIntent.send(context, i3, intent, onFinished, handler, str, bundle);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @RequiresApi
    private static class Api26Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static PendingIntent m26806a(Context context, int i3, Intent intent, int i4) {
            return PendingIntent.getForegroundService(context, i3, intent, i4);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface Flags {
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static class GatedCallback implements Closeable {

        /* JADX INFO: renamed from: b */
        private final CountDownLatch f35340b;

        /* JADX INFO: renamed from: c */
        private PendingIntent.OnFinished f35341c;

        /* JADX INFO: renamed from: d */
        private boolean f35342d;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!this.f35342d) {
                this.f35341c = null;
            }
            this.f35340b.countDown();
        }
    }
}
