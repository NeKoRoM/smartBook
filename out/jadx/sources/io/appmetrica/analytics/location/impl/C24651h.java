package io.appmetrica.analytics.location.impl;

import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;

/* JADX INFO: renamed from: io.appmetrica.analytics.location.impl.h */
/* JADX INFO: loaded from: classes12.dex */
public final class C24651h implements Consumer {

    /* JADX INFO: renamed from: a */
    public final C24656m f166108a;

    public C24651h(@NonNull C24656m c24656m) {
        this.f166108a = c24656m;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.backport.Consumer
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void consume(@Nullable Location location) {
        if (location != null) {
            this.f166108a.updateData(location);
        }
    }
}
