package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.n3 */
/* JADX INFO: loaded from: classes2.dex */
public final class C24306n3 extends AbstractC23782Sh {
    public C24306n3(@NonNull Context context, @NonNull String str) {
        super(context, str, "bool");
    }

    @Override // io.appmetrica.analytics.impl.AbstractC23782Sh
    @Nullable
    /* JADX INFO: renamed from: a */
    public final Object mo144568a(int i3) {
        return Boolean.valueOf(this.f163839a.getResources().getBoolean(i3));
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final Boolean m145548b(int i3) {
        return Boolean.valueOf(this.f163839a.getResources().getBoolean(i3));
    }
}
