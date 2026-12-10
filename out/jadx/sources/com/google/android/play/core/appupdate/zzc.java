package com.google.android.play.core.appupdate;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.google.android.play.core.install.InstallState;

/* JADX INFO: loaded from: classes5.dex */
public final class zzc extends com.google.android.play.core.appupdate.internal.zzl {
    public zzc(Context context) {
        super(new com.google.android.play.core.appupdate.internal.zzm("AppUpdateListenerRegistry"), new IntentFilter("com.google.android.play.core.install.ACTION_INSTALL_STATUS"), context);
    }

    @Override // com.google.android.play.core.appupdate.internal.zzl
    /* JADX INFO: renamed from: a */
    protected final void mo78941a(Context context, Intent intent) {
        if (!context.getPackageName().equals(intent.getStringExtra("package.name"))) {
            this.f85536a.m78946a("ListenerRegistryBroadcastReceiver received broadcast for third party app: %s", intent.getStringExtra("package.name"));
            return;
        }
        this.f85536a.m78946a("List of extras in received intent:", new Object[0]);
        for (String str : intent.getExtras().keySet()) {
            this.f85536a.m78946a("Key: %s; value: %s", str, intent.getExtras().get(str));
        }
        InstallState installStateM79002f = InstallState.m79002f(intent, this.f85536a);
        this.f85536a.m78946a("ListenerRegistryBroadcastReceiver.onReceive: %s", installStateM79002f);
        m78944d(installStateM79002f);
    }
}
