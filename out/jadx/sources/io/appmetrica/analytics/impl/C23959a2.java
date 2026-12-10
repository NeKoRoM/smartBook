package io.appmetrica.analytics.impl;

import androidx.annotation.MainThread;
import io.appmetrica.analytics.appsetid.internal.AppSetIdListener;
import io.appmetrica.analytics.coreapi.internal.identifiers.AppSetId;
import io.appmetrica.analytics.coreapi.internal.identifiers.AppSetIdScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.a2 */
/* JADX INFO: loaded from: classes.dex */
public final class C23959a2 implements AppSetIdListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23986b2 f164334a;

    public C23959a2(C23986b2 c23986b2) {
        this.f164334a = c23986b2;
    }

    @Override // io.appmetrica.analytics.appsetid.internal.AppSetIdListener
    @MainThread
    public final void onAppSetIdRetrieved(@Nullable String str, @NotNull AppSetIdScope appSetIdScope) {
        this.f164334a.f164384c = new AppSetId(str, appSetIdScope);
        this.f164334a.f164385d.countDown();
    }

    @Override // io.appmetrica.analytics.appsetid.internal.AppSetIdListener
    @MainThread
    public final void onFailure(@Nullable Throwable th) {
        this.f164334a.f164385d.countDown();
    }
}
