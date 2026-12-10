package io.appmetrica.analytics.impl;

import android.content.ComponentName;
import android.content.Context;
import io.appmetrica.analytics.internal.PreloadInfoContentProvider;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.F3 */
/* JADX INFO: loaded from: classes11.dex */
public final class C23457F3 implements InterfaceC24621z6 {
    @Override // io.appmetrica.analytics.impl.InterfaceC24621z6
    /* JADX INFO: renamed from: a */
    public final void mo144148a(@NotNull Context context) throws InterruptedException {
        CountDownLatch countDownLatch = AbstractC23483G5.f163258a;
        if (countDownLatch != null) {
            countDownLatch.await(1L, TimeUnit.SECONDS);
            try {
                context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, (Class<?>) PreloadInfoContentProvider.class), 2, 1);
                PreloadInfoContentProvider preloadInfoContentProvider = AbstractC23483G5.f163259b;
                if (preloadInfoContentProvider != null) {
                    preloadInfoContentProvider.disable();
                }
            } catch (Throwable unused) {
            }
            AbstractC23483G5.f163258a = null;
        }
    }
}
