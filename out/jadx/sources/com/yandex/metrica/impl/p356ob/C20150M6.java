package com.yandex.metrica.impl.p356ob;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.IBinder;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.M6 */
/* JADX INFO: loaded from: classes9.dex */
public class C20150M6 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private Context f145663a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private ServiceConnection f145664b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.M6$a */
    /* JADX INFO: loaded from: classes8.dex */
    class a implements ServiceConnection {
        a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public C20150M6(@NonNull Context context) {
        this(context, new a());
    }

    @VisibleForTesting
    C20150M6(@NonNull Context context, @NonNull ServiceConnection serviceConnection) {
        this.f145663a = context;
        this.f145664b = serviceConnection;
    }

    /* JADX INFO: renamed from: a */
    public void m130777a() {
        this.f145663a.unbindService(this.f145664b);
    }

    /* JADX INFO: renamed from: a */
    public void m130778a(@Nullable String str) {
        Intent action;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Context context = this.f145663a;
        try {
            ResolveInfo resolveInfoResolveService = context.getPackageManager().resolveService(C20021H2.m130391a(context).setPackage(str), 0);
            if (resolveInfoResolveService != null) {
                Intent intent = new Intent();
                ServiceInfo serviceInfo = resolveInfoResolveService.serviceInfo;
                action = intent.setClassName(serviceInfo.packageName, serviceInfo.name).setAction("com.yandex.metrica.ACTION_C_BG_L");
            } else {
                action = null;
            }
        } catch (Throwable unused) {
        }
        if (action != null) {
            this.f145663a.bindService(action, this.f145664b, 1);
        }
    }
}
