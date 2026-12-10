package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import androidx.annotation.RequiresApi;
import java.io.File;

/* JADX INFO: loaded from: classes8.dex */
class BenchmarkOperation {

    /* JADX INFO: loaded from: classes7.dex */
    @RequiresApi
    private static class Api21ContextHelper {
        /* JADX INFO: renamed from: a */
        static File m39431a(Context context) {
            return context.getCodeCacheDir();
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @RequiresApi
    private static class Api24ContextHelper {
        /* JADX INFO: renamed from: a */
        static File m39432a(Context context) {
            return context.createDeviceProtectedStorageContext().getCodeCacheDir();
        }
    }

    /* JADX INFO: renamed from: a */
    static boolean m39429a(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z2 = true;
        for (File file2 : fileArrListFiles) {
            z2 = m39429a(file2) && z2;
        }
        return z2;
    }

    /* JADX INFO: renamed from: b */
    static void m39430b(Context context, ProfileInstallReceiver.ResultDiagnostics resultDiagnostics) {
        File fileM39431a;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 24) {
            fileM39431a = Api24ContextHelper.m39432a(context);
        } else {
            fileM39431a = i3 >= 23 ? Api21ContextHelper.m39431a(context) : context.getCacheDir();
        }
        if (m39429a(fileM39431a)) {
            resultDiagnostics.mo39468a(14, null);
        } else {
            resultDiagnostics.mo39468a(15, null);
        }
    }
}
