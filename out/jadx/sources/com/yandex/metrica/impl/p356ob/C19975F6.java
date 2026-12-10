package com.yandex.metrica.impl.p356ob;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.NotificationCompat;
import com.yandex.metrica.ConfigurationService;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.F6 */
/* JADX INFO: loaded from: classes8.dex */
public class C19975F6 implements InterfaceC20025H6, InterfaceC19950E6 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Context f145131a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final AlarmManager f145132b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private InterfaceC20216Om f145133c;

    public C19975F6(@NonNull Context context) {
        this(context, (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM), new C20191Nm());
    }

    @VisibleForTesting
    C19975F6(@NonNull Context context, @Nullable AlarmManager alarmManager, @NonNull InterfaceC20216Om interfaceC20216Om) {
        this.f145131a = context;
        this.f145132b = alarmManager;
        this.f145133c = interfaceC20216Om;
    }

    /* JADX INFO: renamed from: a */
    static PendingIntent m130238a(C19975F6 c19975f6, Context context) {
        c19975f6.getClass();
        try {
            return PendingIntent.getService(context, 7695435, new Intent(context, (Class<?>) ConfigurationService.class).setAction("com.yandex.metrica.configuration.ACTION_SCHEDULED_START"), C20345U2.m131417a(23) ? 201326592 : 134217728);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20025H6
    /* JADX INFO: renamed from: a */
    public void mo130157a() {
        AlarmManager alarmManager = this.f145132b;
        if (alarmManager != null) {
            try {
                PendingIntent pendingIntentM130238a = m130238a(this, this.f145131a);
                if (pendingIntentM130238a != null) {
                    alarmManager.cancel(pendingIntentM130238a);
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20025H6
    /* JADX INFO: renamed from: a */
    public void mo130158a(long j3, boolean z2) {
        AlarmManager alarmManager = this.f145132b;
        if (alarmManager != null) {
            try {
                PendingIntent pendingIntentM130238a = m130238a(this, this.f145131a);
                if (pendingIntentM130238a != null) {
                    alarmManager.set(3, this.f145133c.mo130851c() + j3, pendingIntentM130238a);
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC19950E6
    /* JADX INFO: renamed from: a */
    public void mo130159a(@NonNull Bundle bundle) {
        try {
            this.f145131a.startService(new Intent().setComponent(new ComponentName(this.f145131a.getPackageName(), ConfigurationService.class.getName())).setAction("com.yandex.metrica.configuration.ACTION_INIT").putExtras(bundle));
        } catch (Throwable unused) {
        }
    }
}
