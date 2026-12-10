package io.appmetrica.analytics.impl;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.o1 */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC24330o1 {
    /* JADX INFO: renamed from: a */
    /* synthetic */ void mo143999a(Intent intent);

    /* JADX INFO: renamed from: a */
    /* synthetic */ void mo144000a(Intent intent, int i3);

    /* JADX INFO: renamed from: a */
    /* synthetic */ void mo144001a(Intent intent, int i3, int i4);

    /* JADX INFO: renamed from: a */
    void mo144003a(@NonNull InterfaceC24304n1 interfaceC24304n1);

    /* JADX INFO: renamed from: b */
    /* synthetic */ void mo144005b(Intent intent);

    /* JADX INFO: renamed from: c */
    /* synthetic */ void mo144007c(Intent intent);

    /* synthetic */ void onConfigurationChanged(Configuration configuration);

    /* synthetic */ void onCreate();

    /* synthetic */ void onDestroy();

    void pauseUserSession(@NonNull Bundle bundle);

    void reportData(int i3, Bundle bundle);

    void resumeUserSession(@NonNull Bundle bundle);
}
