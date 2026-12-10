package com.yandex.metrica.impl.p355ac;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes10.dex */
@RequiresApi
public class CrashpadHelper {
    public static native void cancelSetUpNativeUncaughtExceptionHandler();

    @Nullable
    public static native String getLibDirInsideApk();

    public static native String getLibraryVersion();

    public static native void logsEnabled(boolean z2);

    public static native void setUpNativeUncaughtExceptionHandler(@NonNull Bundle bundle);

    public static native void updateRuntimeConfig(@NonNull String str);
}
