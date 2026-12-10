package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.browser.customtabs.CustomTabsCallback;

/* JADX INFO: loaded from: classes14.dex */
final class zzbdl extends CustomTabsCallback {
    final /* synthetic */ zzbdm zza;

    zzbdl(zzbdm zzbdmVar) {
        this.zza = zzbdmVar;
    }

    @Override // androidx.browser.customtabs.CustomTabsCallback
    public final void onNavigationEvent(int i3, @Nullable Bundle bundle) {
        this.zza.zze(i3);
    }
}
