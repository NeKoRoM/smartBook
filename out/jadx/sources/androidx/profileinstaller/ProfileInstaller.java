package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.util.Log;
import androidx.annotation.RestrictTo;
import androidx.privacysandbox.ads.adservices.adid.ExecutorC3173e;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes13.dex */
public class ProfileInstaller {

    /* JADX INFO: renamed from: a */
    private static final DiagnosticsCallback f46370a = new DiagnosticsCallback() { // from class: androidx.profileinstaller.ProfileInstaller.1
        @Override // androidx.profileinstaller.ProfileInstaller.DiagnosticsCallback
        /* JADX INFO: renamed from: a */
        public void mo39468a(int i3, Object obj) {
        }

        @Override // androidx.profileinstaller.ProfileInstaller.DiagnosticsCallback
        /* JADX INFO: renamed from: b */
        public void mo39469b(int i3, Object obj) {
        }
    };

    /* JADX INFO: renamed from: b */
    static final DiagnosticsCallback f46371b = new DiagnosticsCallback() { // from class: androidx.profileinstaller.ProfileInstaller.2
        @Override // androidx.profileinstaller.ProfileInstaller.DiagnosticsCallback
        /* JADX INFO: renamed from: a */
        public void mo39468a(int i3, Object obj) {
            String str;
            switch (i3) {
                case 1:
                    str = "RESULT_INSTALL_SUCCESS";
                    break;
                case 2:
                    str = "RESULT_ALREADY_INSTALLED";
                    break;
                case 3:
                    str = "RESULT_UNSUPPORTED_ART_VERSION";
                    break;
                case 4:
                    str = "RESULT_NOT_WRITABLE";
                    break;
                case 5:
                    str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                    break;
                case 6:
                    str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                    break;
                case 7:
                    str = "RESULT_IO_EXCEPTION";
                    break;
                case 8:
                    str = "RESULT_PARSE_EXCEPTION";
                    break;
                case 9:
                default:
                    str = "";
                    break;
                case 10:
                    str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                    break;
                case 11:
                    str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                    break;
            }
            if (i3 == 6 || i3 == 7 || i3 == 8) {
                Log.e("ProfileInstaller", str, (Throwable) obj);
            } else {
                Log.d("ProfileInstaller", str);
            }
        }

        @Override // androidx.profileinstaller.ProfileInstaller.DiagnosticsCallback
        /* JADX INFO: renamed from: b */
        public void mo39469b(int i3, Object obj) {
            String str;
            if (i3 == 1) {
                str = "DIAGNOSTIC_CURRENT_PROFILE_EXISTS";
            } else if (i3 == 2) {
                str = "DIAGNOSTIC_CURRENT_PROFILE_DOES_NOT_EXIST";
            } else if (i3 == 3) {
                str = "DIAGNOSTIC_REF_PROFILE_EXISTS";
            } else if (i3 != 4) {
                str = i3 != 5 ? "" : "DIAGNOSTIC_PROFILE_IS_COMPRESSED";
            } else {
                str = "DIAGNOSTIC_REF_PROFILE_DOES_NOT_EXIST";
            }
            Log.d("ProfileInstaller", str);
        }
    };

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface DiagnosticCode {
    }

    /* JADX INFO: loaded from: classes6.dex */
    public interface DiagnosticsCallback {
        /* JADX INFO: renamed from: a */
        void mo39468a(int i3, Object obj);

        /* JADX INFO: renamed from: b */
        void mo39469b(int i3, Object obj);
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ResultCode {
    }

    /* JADX INFO: renamed from: b */
    static boolean m39471b(File file) {
        return new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat").delete();
    }

    /* JADX INFO: renamed from: c */
    static void m39472c(Context context, Executor executor, DiagnosticsCallback diagnosticsCallback) {
        m39471b(context.getFilesDir());
        m39476g(executor, diagnosticsCallback, 11, null);
    }

    /* JADX INFO: renamed from: d */
    static boolean m39473d(PackageInfo packageInfo, File file, DiagnosticsCallback diagnosticsCallback) {
        File file2 = new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
        if (!file2.exists()) {
            return false;
        }
        try {
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file2));
            try {
                long j3 = dataInputStream.readLong();
                dataInputStream.close();
                boolean z2 = j3 == packageInfo.lastUpdateTime;
                if (z2) {
                    diagnosticsCallback.mo39468a(2, null);
                }
                return z2;
            } catch (Throwable th) {
                try {
                    dataInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: f */
    static void m39475f(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
        }
    }

    /* JADX INFO: renamed from: g */
    static void m39476g(Executor executor, final DiagnosticsCallback diagnosticsCallback, final int i3, final Object obj) {
        executor.execute(new Runnable() { // from class: androidx.profileinstaller.c
            @Override // java.lang.Runnable
            public final void run() {
                diagnosticsCallback.mo39468a(i3, obj);
            }
        });
    }

    /* JADX INFO: renamed from: h */
    private static boolean m39477h(AssetManager assetManager, String str, PackageInfo packageInfo, File file, String str2, Executor executor, DiagnosticsCallback diagnosticsCallback) {
        DeviceProfileWriter deviceProfileWriter = new DeviceProfileWriter(assetManager, executor, diagnosticsCallback, str2, "dexopt/baseline.prof", "dexopt/baseline.profm", new File(new File("/data/misc/profiles/cur/0", str), "primary.prof"));
        if (!deviceProfileWriter.m39443e()) {
            return false;
        }
        boolean zM39446n = deviceProfileWriter.m39444i().m39445m().m39446n();
        if (zM39446n) {
            m39475f(packageInfo, file);
        }
        return zM39446n;
    }

    /* JADX INFO: renamed from: i */
    public static void m39478i(Context context) {
        m39479j(context, new ExecutorC3173e(), f46370a);
    }

    /* JADX INFO: renamed from: j */
    public static void m39479j(Context context, Executor executor, DiagnosticsCallback diagnosticsCallback) {
        m39480k(context, executor, diagnosticsCallback, false);
    }

    /* JADX INFO: renamed from: k */
    static void m39480k(Context context, Executor executor, DiagnosticsCallback diagnosticsCallback, boolean z2) {
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        boolean z3 = false;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!z2 && m39473d(packageInfo, filesDir, diagnosticsCallback)) {
                Log.d("ProfileInstaller", "Skipping profile installation for " + context.getPackageName());
                ProfileVerifier.m39539c(context, false);
                return;
            }
            Log.d("ProfileInstaller", "Installing profile for " + context.getPackageName());
            if (m39477h(assets, packageName, packageInfo, filesDir, name, executor, diagnosticsCallback) && z2) {
                z3 = true;
            }
            ProfileVerifier.m39539c(context, z3);
        } catch (PackageManager.NameNotFoundException e3) {
            diagnosticsCallback.mo39468a(7, e3);
            ProfileVerifier.m39539c(context, false);
        }
    }

    /* JADX INFO: renamed from: l */
    static void m39481l(Context context, Executor executor, DiagnosticsCallback diagnosticsCallback) {
        try {
            m39475f(context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 0), context.getFilesDir());
            m39476g(executor, diagnosticsCallback, 10, null);
        } catch (PackageManager.NameNotFoundException e3) {
            m39476g(executor, diagnosticsCallback, 7, e3);
        }
    }
}
