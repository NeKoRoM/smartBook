package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.RestrictTo;
import androidx.work.Logger;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import androidx.work.impl.workers.DiagnosticsWorker;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class DiagnosticsReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    private static final String f49107a = Logger.m41906i("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        Logger.m41904e().mo41907a(f49107a, "Requesting diagnostics");
        try {
            WorkManager.m41938f(context).m41943d(OneTimeWorkRequest.m41918e(DiagnosticsWorker.class));
        } catch (IllegalStateException e3) {
            Logger.m41904e().mo41910d(f49107a, "WorkManager is not initialized", e3);
        }
    }
}
