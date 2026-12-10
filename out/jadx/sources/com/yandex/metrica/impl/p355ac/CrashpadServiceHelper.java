package com.yandex.metrica.impl.p355ac;

import android.os.Bundle;
import androidx.annotation.RequiresApi;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
@RequiresApi
public class CrashpadServiceHelper {
    /* JADX INFO: renamed from: a */
    public static boolean m130008a(String str) {
        return markCrashCompleted(str) && deleteCompletedReports();
    }

    public static native void cancelSetUpServiceHelper();

    public static native boolean deleteCompletedReports();

    private static native boolean markCrashCompleted(String str);

    public static native Bundle readCrash(String str);

    public static native List<Bundle> readOldCrashes();

    public static native void setUpServiceHelper(String str);
}
