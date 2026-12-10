package com.p346my.tracker.campaign;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import com.p346my.tracker.obfuscated.C18276z0;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class MultipleInstallReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    private static final String f129695a = CampaignReceiver.class.getName();

    /* JADX INFO: renamed from: b */
    private static final String f129696b = MultipleInstallReceiver.class.getName();

    /* JADX INFO: renamed from: c */
    private static final AtomicBoolean f129697c = new AtomicBoolean();

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null || !"com.android.vending.INSTALL_REFERRER".equals(intent.getAction())) {
            return;
        }
        if (!f129697c.compareAndSet(false, true)) {
            C18276z0.m119114a("MultipleInstallReceiver: attempt to call, but it was called before");
            return;
        }
        C18276z0.m119114a("MultipleInstallReceiver called");
        CampaignReceiver.m118420a(context, intent);
        Iterator<ResolveInfo> it = context.getPackageManager().queryBroadcastReceivers(new Intent("com.android.vending.INSTALL_REFERRER").setPackage(context.getPackageName()), 0).iterator();
        while (it.hasNext()) {
            ActivityInfo activityInfo = it.next().activityInfo;
            if (activityInfo != null) {
                String str = activityInfo.name;
                if (!f129695a.equals(str) && !f129696b.equals(str)) {
                    C18276z0.m119114a("MultipleInstallReceiver: trigger onReceive class " + str);
                    try {
                        ((BroadcastReceiver) Class.forName(str).newInstance()).onReceive(context, intent);
                    } catch (Throwable th) {
                        C18276z0.m119114a("MultipleInstallReceiver: error in BroadcastReceiver " + str + " : " + th.getMessage());
                    }
                }
            }
        }
    }
}
