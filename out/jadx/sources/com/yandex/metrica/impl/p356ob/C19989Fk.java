package com.yandex.metrica.impl.p356ob;

import android.app.Activity;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Fk */
/* JADX INFO: loaded from: classes2.dex */
class C19989Fk implements InterfaceC20949ql {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final Bundle f145191a;

    C19989Fk(@NonNull Context context) {
        this(context, new C20416Wn());
    }

    @VisibleForTesting
    C19989Fk(@NonNull Context context, @NonNull C20416Wn c20416Wn) {
        ApplicationInfo applicationInfoM131577a = c20416Wn.m131577a(context, context.getPackageName(), 128);
        if (applicationInfoM131577a != null) {
            this.f145191a = applicationInfoM131577a.metaData;
        } else {
            this.f145191a = null;
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20949ql
    @Nullable
    /* JADX INFO: renamed from: a */
    public Bundle mo130186a(@NonNull Activity activity) {
        return this.f145191a;
    }
}
