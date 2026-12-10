package io.appmetrica.analytics.logger.common;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.logger.common.impl.C24669a;
import io.appmetrica.analytics.logger.common.impl.C24670b;
import io.appmetrica.analytics.logger.common.impl.C24671c;
import io.appmetrica.analytics.logger.common.impl.C24672d;

/* JADX INFO: loaded from: classes8.dex */
public abstract class BaseImportantLogger {

    /* JADX INFO: renamed from: a */
    private final C24671c f166161a;

    public BaseImportantLogger(@NonNull String str) {
        this.f166161a = new C24671c(new C24672d(str), new C24669a(), new C24670b());
    }

    public void info(@NonNull String str, @Nullable String str2, @Nullable Object... objArr) {
        C24671c c24671c = this.f166161a;
        c24671c.f166168b.getClass();
        for (String str3 : c24671c.f166169c.m146041a(C24669a.m146040a(str, str2, objArr))) {
            String str4 = c24671c.f166167a.f166170a;
            if (str3 == null) {
                str3 = "";
            }
            Log.println(4, str4, str3);
        }
    }
}
