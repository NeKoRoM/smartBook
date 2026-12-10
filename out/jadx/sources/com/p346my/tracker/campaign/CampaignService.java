package com.p346my.tracker.campaign;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.text.TextUtils;
import com.p346my.tracker.obfuscated.C18181g;
import com.p346my.tracker.obfuscated.C18261w;
import com.p346my.tracker.obfuscated.C18276z0;

/* JADX INFO: loaded from: classes2.dex */
public final class CampaignService extends Service {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m118422a(String str, Runnable runnable) {
        C18261w.m119079a(str, this, runnable);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        C18276z0.m119114a("CampaignService: onCreate");
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        C18276z0.m119114a("CampaignService: onDestroy");
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i3, int i4) {
        final Runnable runnable = new Runnable() { // from class: com.my.tracker.campaign.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f129698b.stopSelf();
            }
        };
        if (intent != null) {
            final String stringExtra = intent.getStringExtra("referrer");
            if (!TextUtils.isEmpty(stringExtra)) {
                C18181g.m118569a(new Runnable() { // from class: com.my.tracker.campaign.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f129699b.m118422a(stringExtra, runnable);
                    }
                });
                return super.onStartCommand(null, i3, i4);
            }
        }
        C18181g.m118569a(runnable);
        return 2;
    }
}
