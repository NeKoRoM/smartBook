package com.google.firebase.analytics;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresPermission;
import androidx.annotation.Size;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzdy;
import com.google.android.gms.measurement.internal.zzlb;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.installations.FirebaseInstallations;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class FirebaseAnalytics {

    /* JADX INFO: renamed from: c */
    private static volatile FirebaseAnalytics f88808c;

    /* JADX INFO: renamed from: a */
    private final zzdy f88809a;

    /* JADX INFO: renamed from: b */
    private ExecutorService f88810b;

    /* JADX INFO: loaded from: classes8.dex */
    public enum ConsentStatus {
        GRANTED,
        DENIED
    }

    /* JADX INFO: loaded from: classes4.dex */
    public enum ConsentType {
        AD_STORAGE,
        ANALYTICS_STORAGE,
        AD_USER_DATA,
        AD_PERSONALIZATION
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static class Event {
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static class Param {
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static class UserProperty {
    }

    private FirebaseAnalytics(zzdy zzdyVar) {
        Preconditions.checkNotNull(zzdyVar);
        this.f88809a = zzdyVar;
    }

    /* JADX INFO: renamed from: e */
    private final ExecutorService m82346e() {
        ExecutorService executorService;
        synchronized (FirebaseAnalytics.class) {
            try {
                if (this.f88810b == null) {
                    this.f88810b = new zza(this, 0, 1, 30L, TimeUnit.SECONDS, new ArrayBlockingQueue(100));
                }
                executorService = this.f88810b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return executorService;
    }

    @NonNull
    @RequiresPermission
    @Keep
    public static FirebaseAnalytics getInstance(@NonNull Context context) {
        if (f88808c == null) {
            synchronized (FirebaseAnalytics.class) {
                try {
                    if (f88808c == null) {
                        f88808c = new FirebaseAnalytics(zzdy.zza(context));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f88808c;
    }

    @Nullable
    @Keep
    public static zzlb getScionFrontendApiImplementation(Context context, @Nullable Bundle bundle) {
        zzdy zzdyVarZza = zzdy.zza(context, (String) null, (String) null, (String) null, bundle);
        if (zzdyVarZza == null) {
            return null;
        }
        return new zzd(zzdyVarZza);
    }

    /* JADX INFO: renamed from: a */
    public final Task m82347a() {
        try {
            return Tasks.call(m82346e(), new zzc(this));
        } catch (RuntimeException e3) {
            this.f88809a.zza(5, "Failed to schedule task for getAppInstanceId", (Object) null, (Object) null, (Object) null);
            return Tasks.forException(e3);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m82348b(String str, Bundle bundle) {
        this.f88809a.zza(str, bundle);
    }

    /* JADX INFO: renamed from: c */
    public final void m82349c(String str, String str2) {
        this.f88809a.zzb(str, str2);
    }

    @NonNull
    @Keep
    public final String getFirebaseInstanceId() {
        try {
            return (String) Tasks.await(FirebaseInstallations.m85099p().getId(), 30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e3) {
            throw new IllegalStateException(e3);
        } catch (ExecutionException e4) {
            throw new IllegalStateException(e4.getCause());
        } catch (TimeoutException unused) {
            throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
        }
    }

    @Keep
    @MainThread
    @Deprecated
    public final void setCurrentScreen(@NonNull Activity activity, @Nullable @Size String str, @Nullable @Size String str2) {
        this.f88809a.zza(activity, str, str2);
    }
}
