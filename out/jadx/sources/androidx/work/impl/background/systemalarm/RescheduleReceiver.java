package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.work.Logger;
import androidx.work.impl.WorkManagerImpl;

/* JADX INFO: loaded from: classes6.dex */
public class RescheduleReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    private static final String f48998a = Logger.m41906i("RescheduleReceiver");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Logger.m41904e().mo41907a(f48998a, "Received intent " + intent);
        if (Build.VERSION.SDK_INT < 23) {
            context.startService(CommandHandler.m42137e(context));
            return;
        }
        try {
            WorkManagerImpl.m42073l(context).m42084u(goAsync());
        } catch (IllegalStateException e3) {
            Logger.m41904e().mo41910d(f48998a, "Cannot reschedule jobs. WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e3);
        }
    }
}
