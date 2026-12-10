package androidx.webkit.internal;

import android.content.ComponentName;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes10.dex */
@RequiresApi
public class ApiHelperForTiramisu {
    @DoNotInline
    /* JADX INFO: renamed from: a */
    static ServiceInfo m41533a(PackageManager packageManager, ComponentName componentName, PackageManager.ComponentInfoFlags componentInfoFlags) throws PackageManager.NameNotFoundException {
        return packageManager.getServiceInfo(componentName, componentInfoFlags);
    }

    @DoNotInline
    /* JADX INFO: renamed from: b */
    static PackageManager.ComponentInfoFlags m41534b(long j3) {
        return PackageManager.ComponentInfoFlags.of(j3);
    }
}
