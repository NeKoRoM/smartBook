package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.ICrashTransformer;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Vg */
/* JADX INFO: loaded from: classes12.dex */
public final class C23853Vg extends AbstractC24283m6 {

    /* JADX INFO: renamed from: d */
    public final AbstractC23787Sm f163962d;

    public C23853Vg(@NonNull Context context, @NonNull AbstractC23787Sm abstractC23787Sm, @NonNull InterfaceC24257l6 interfaceC24257l6, @Nullable ICrashTransformer iCrashTransformer) {
        this(abstractC23787Sm, interfaceC24257l6, iCrashTransformer, new C23559J9(context));
    }

    public C23853Vg(AbstractC23787Sm abstractC23787Sm, InterfaceC24257l6 interfaceC24257l6, ICrashTransformer iCrashTransformer, C23559J9 c23559j9) {
        super(interfaceC24257l6, iCrashTransformer, c23559j9);
        this.f163962d = abstractC23787Sm;
    }

    @NonNull
    @VisibleForTesting
    /* JADX INFO: renamed from: c */
    public final AbstractC23787Sm m144670c() {
        return this.f163962d;
    }
}
