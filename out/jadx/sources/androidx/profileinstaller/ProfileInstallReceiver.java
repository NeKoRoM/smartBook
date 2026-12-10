package androidx.profileinstaller;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import androidx.privacysandbox.ads.adservices.adid.ExecutorC3173e;

/* JADX INFO: loaded from: classes7.dex */
public class ProfileInstallReceiver extends BroadcastReceiver {

    /* JADX INFO: loaded from: classes6.dex */
    class ResultDiagnostics implements ProfileInstaller.DiagnosticsCallback {
        ResultDiagnostics() {
        }

        @Override // androidx.profileinstaller.ProfileInstaller.DiagnosticsCallback
        /* JADX INFO: renamed from: a */
        public void mo39468a(int i3, Object obj) {
            ProfileInstaller.f46371b.mo39468a(i3, obj);
            ProfileInstallReceiver.this.setResultCode(i3);
        }

        @Override // androidx.profileinstaller.ProfileInstaller.DiagnosticsCallback
        /* JADX INFO: renamed from: b */
        public void mo39469b(int i3, Object obj) {
            ProfileInstaller.f46371b.mo39469b(i3, obj);
        }
    }

    /* JADX INFO: renamed from: a */
    static void m39467a(ProfileInstaller.DiagnosticsCallback diagnosticsCallback) {
        if (Build.VERSION.SDK_INT < 24) {
            diagnosticsCallback.mo39468a(13, null);
        } else {
            Process.sendSignal(Process.myPid(), 10);
            diagnosticsCallback.mo39468a(12, null);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Bundle extras;
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        if ("androidx.profileinstaller.action.INSTALL_PROFILE".equals(action)) {
            ProfileInstaller.m39480k(context, new ExecutorC3173e(), new ResultDiagnostics(), true);
            return;
        }
        if ("androidx.profileinstaller.action.SKIP_FILE".equals(action)) {
            Bundle extras2 = intent.getExtras();
            if (extras2 != null) {
                String string = extras2.getString("EXTRA_SKIP_FILE_OPERATION");
                if ("WRITE_SKIP_FILE".equals(string)) {
                    ProfileInstaller.m39481l(context, new ExecutorC3173e(), new ResultDiagnostics());
                    return;
                } else {
                    if ("DELETE_SKIP_FILE".equals(string)) {
                        ProfileInstaller.m39472c(context, new ExecutorC3173e(), new ResultDiagnostics());
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if ("androidx.profileinstaller.action.SAVE_PROFILE".equals(action)) {
            m39467a(new ResultDiagnostics());
            return;
        }
        if (!"androidx.profileinstaller.action.BENCHMARK_OPERATION".equals(action) || (extras = intent.getExtras()) == null) {
            return;
        }
        String string2 = extras.getString("EXTRA_BENCHMARK_OPERATION");
        ResultDiagnostics resultDiagnostics = new ResultDiagnostics();
        if ("DROP_SHADER_CACHE".equals(string2)) {
            BenchmarkOperation.m39430b(context, resultDiagnostics);
        } else {
            resultDiagnostics.mo39468a(16, null);
        }
    }
}
