package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import io.appmetrica.analytics.appsetid.internal.IAppSetIdRetriever;
import io.appmetrica.analytics.coreapi.internal.identifiers.AppSetId;
import io.appmetrica.analytics.coreapi.internal.identifiers.AppSetIdProvider;
import io.appmetrica.analytics.coreapi.internal.identifiers.AppSetIdScope;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.b2 */
/* JADX INFO: loaded from: classes.dex */
public final class C23986b2 implements AppSetIdProvider {

    /* JADX INFO: renamed from: a */
    public final Context f164382a;

    /* JADX INFO: renamed from: b */
    public final IAppSetIdRetriever f164383b;

    /* JADX INFO: renamed from: c */
    public volatile AppSetId f164384c;

    /* JADX INFO: renamed from: d */
    public CountDownLatch f164385d;

    /* JADX INFO: renamed from: e */
    public final long f164386e;

    /* JADX INFO: renamed from: f */
    public final C23959a2 f164387f;

    public C23986b2(@NotNull Context context) {
        this(context, AbstractC24013c2.m144961a());
    }

    @VisibleForTesting
    public C23986b2(@NotNull Context context, @NotNull IAppSetIdRetriever iAppSetIdRetriever) {
        this.f164382a = context;
        this.f164383b = iAppSetIdRetriever;
        this.f164385d = new CountDownLatch(1);
        this.f164386e = 20L;
        this.f164387f = new C23959a2(this);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.identifiers.AppSetIdProvider
    @WorkerThread
    @NotNull
    public final synchronized AppSetId getAppSetId() {
        AppSetId appSetId;
        if (this.f164384c == null) {
            try {
                this.f164385d = new CountDownLatch(1);
                this.f164383b.retrieveAppSetId(this.f164382a, this.f164387f);
                this.f164385d.await(this.f164386e, TimeUnit.SECONDS);
            } catch (Throwable unused) {
            }
        }
        appSetId = this.f164384c;
        if (appSetId == null) {
            appSetId = new AppSetId(null, AppSetIdScope.UNKNOWN);
            this.f164384c = appSetId;
        }
        return appSetId;
    }
}
