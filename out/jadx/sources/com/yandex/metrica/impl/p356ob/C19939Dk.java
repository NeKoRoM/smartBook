package com.yandex.metrica.impl.p356ob;

import android.app.Activity;
import android.content.ComponentName;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Dk */
/* JADX INFO: loaded from: classes2.dex */
class C19939Dk implements InterfaceC20949ql {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20416Wn f145011a;

    C19939Dk() {
        this(new C20416Wn());
    }

    @VisibleForTesting
    C19939Dk(@NonNull C20416Wn c20416Wn) {
        this.f145011a = c20416Wn;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20949ql
    @Nullable
    /* JADX INFO: renamed from: a */
    public Bundle mo130186a(@NonNull Activity activity) {
        ActivityInfo activityInfo;
        C20416Wn c20416Wn = this.f145011a;
        ComponentName componentName = activity.getComponentName();
        c20416Wn.getClass();
        try {
            activityInfo = activity.getPackageManager().getActivityInfo(componentName, 128);
        } catch (Throwable unused) {
            activityInfo = null;
        }
        if (activityInfo != null) {
            return activityInfo.metaData;
        }
        return null;
    }
}
