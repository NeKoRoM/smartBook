package com.yandex.metrica.impl.p356ob;

import android.content.ComponentName;
import android.content.Context;
import com.yandex.metrica.PreloadInfoContentProvider;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.g0 */
/* JADX INFO: loaded from: classes4.dex */
public final class C20658g0 {

    /* JADX INFO: renamed from: a */
    private static volatile CountDownLatch f147418a;

    /* JADX INFO: renamed from: b */
    private static volatile PreloadInfoContentProvider f147419b;

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final void m132136a() {
        CountDownLatch countDownLatch = f147418a;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final void m132137a(@NotNull Context context) throws InterruptedException {
        CountDownLatch countDownLatch = f147418a;
        if (countDownLatch != null) {
            countDownLatch.await(1L, TimeUnit.SECONDS);
            try {
                context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, (Class<?>) PreloadInfoContentProvider.class), 2, 1);
                PreloadInfoContentProvider preloadInfoContentProvider = f147419b;
                if (preloadInfoContentProvider != null) {
                    preloadInfoContentProvider.disable();
                }
            } catch (Throwable unused) {
            }
            f147418a = null;
        }
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final void m132138a(@NotNull PreloadInfoContentProvider preloadInfoContentProvider) {
        f147418a = new CountDownLatch(1);
        f147419b = preloadInfoContentProvider;
    }
}
