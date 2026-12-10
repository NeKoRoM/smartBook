package com.yandex.metrica.impl.p356ob;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.j0 */
/* JADX INFO: loaded from: classes9.dex */
public class C20739j0 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final BroadcastReceiver f147629a;

    /* JADX INFO: renamed from: b */
    private boolean f147630b = false;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.j0$a */
    /* JADX INFO: loaded from: classes2.dex */
    public static class a {
        @NonNull
        /* JADX INFO: renamed from: a */
        public C20739j0 m132293a(@Nullable BroadcastReceiver broadcastReceiver) {
            return new C20739j0(broadcastReceiver);
        }
    }

    public C20739j0(@Nullable BroadcastReceiver broadcastReceiver) {
        this.f147629a = broadcastReceiver;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public synchronized Intent m132291a(@NonNull Context context, @NonNull IntentFilter intentFilter) {
        Intent intentRegisterReceiver;
        try {
            intentRegisterReceiver = context.registerReceiver(this.f147629a, intentFilter);
            try {
                this.f147630b = true;
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            intentRegisterReceiver = null;
        }
        return intentRegisterReceiver;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m132292a(@NonNull Context context) {
        if (this.f147630b) {
            try {
                context.unregisterReceiver(this.f147629a);
                this.f147630b = false;
            } catch (Throwable unused) {
            }
        }
    }
}
