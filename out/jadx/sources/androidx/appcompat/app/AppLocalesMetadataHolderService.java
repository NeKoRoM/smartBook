package androidx.appcompat.app;

import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.IBinder;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes10.dex */
public final class AppLocalesMetadataHolderService extends Service {

    @RequiresApi
    private static class Api24Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static int m792a() {
            return 512;
        }
    }

    /* JADX INFO: renamed from: a */
    public static ServiceInfo m791a(Context context) {
        return context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) AppLocalesMetadataHolderService.class), Build.VERSION.SDK_INT >= 24 ? Api24Impl.m792a() | 128 : 640);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        throw new UnsupportedOperationException();
    }
}
