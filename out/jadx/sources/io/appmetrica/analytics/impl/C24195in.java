package io.appmetrica.analytics.impl;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.internal.IdentifiersResult;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.in */
/* JADX INFO: loaded from: classes4.dex */
public final class C24195in implements InterfaceC23512Ha {
    @Override // io.appmetrica.analytics.impl.InterfaceC23512Ha
    @Nullable
    /* JADX INFO: renamed from: a */
    public final String mo144216a(@NonNull Context context) {
        IdentifiersResult identifiersResultM145504q = new C24291me(C23939Z6.m144815a(context.getApplicationContext()).m144817a()).m145504q();
        if (TextUtils.isEmpty(identifiersResultM145504q.f166092id)) {
            return null;
        }
        return identifiersResultM145504q.f166092id;
    }
}
