package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.AppMetrica;
import io.appmetrica.analytics.internal.CounterConfiguration;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Y3 */
/* JADX INFO: loaded from: classes14.dex */
public class C23912Y3 {

    /* JADX INFO: renamed from: a */
    public final C23755Re f164186a;

    /* JADX INFO: renamed from: b */
    public final CounterConfiguration f164187b;

    public C23912Y3(C23755Re c23755Re, CounterConfiguration counterConfiguration) {
        this.f164186a = c23755Re;
        this.f164187b = counterConfiguration;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static C23912Y3 m144769a(@NonNull Context context, @NonNull Bundle bundle) {
        C23755Re c23755Re;
        String str = C23755Re.f163792c;
        if (bundle != null) {
            try {
                c23755Re = (C23755Re) bundle.getParcelable("PROCESS_CFG_OBJ");
            } catch (Throwable unused) {
                c23755Re = null;
            }
        } else {
            c23755Re = null;
        }
        CounterConfiguration counterConfigurationFromBundle = CounterConfiguration.fromBundle(bundle);
        if (counterConfigurationFromBundle == null || c23755Re == null || !context.getPackageName().equals(c23755Re.f163793a.getAsString("PROCESS_CFG_PACKAGE_NAME")) || c23755Re.f163793a.getAsInteger("PROCESS_CFG_SDK_API_LEVEL").intValue() != AppMetrica.getLibraryApiLevel()) {
            return null;
        }
        return new C23912Y3(c23755Re, counterConfigurationFromBundle);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final C23755Re m144770a() {
        return this.f164186a;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public final CounterConfiguration m144771b() {
        return this.f164187b;
    }

    public final String toString() {
        return "ClientConfiguration{mProcessConfiguration=" + this.f164186a + ", mCounterConfiguration=" + this.f164187b + '}';
    }
}
