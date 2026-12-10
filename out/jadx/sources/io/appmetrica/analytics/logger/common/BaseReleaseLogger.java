package io.appmetrica.analytics.logger.common;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.json.C14170v8;
import io.appmetrica.analytics.logger.common.impl.C24669a;
import io.appmetrica.analytics.logger.common.impl.C24670b;
import io.appmetrica.analytics.logger.common.impl.C24671c;
import io.appmetrica.analytics.logger.common.impl.C24672d;

/* JADX INFO: loaded from: classes8.dex */
public abstract class BaseReleaseLogger {

    /* JADX INFO: renamed from: d */
    private static volatile String f166162d = "";

    /* JADX INFO: renamed from: a */
    private final String f166163a;

    /* JADX INFO: renamed from: b */
    private volatile boolean f166164b = false;

    /* JADX INFO: renamed from: c */
    private final C24671c f166165c;

    public BaseReleaseLogger(@NonNull String str, @NonNull String str2) {
        this.f166165c = new C24671c(new C24672d(str), new C24669a(), new C24670b());
        this.f166163a = str2;
    }

    public static void init(@NonNull Context context) {
        f166162d = C14170v8.i.f104246d + context.getPackageName() + "] : ";
    }

    public void error(@Nullable String str, @Nullable Object... objArr) {
        if (this.f166164b) {
            C24671c c24671c = this.f166165c;
            String prefix = getPrefix();
            c24671c.f166168b.getClass();
            for (String str2 : c24671c.f166169c.m146041a(C24669a.m146040a(prefix, str, objArr))) {
                String str3 = c24671c.f166167a.f166170a;
                if (str2 == null) {
                    str2 = "";
                }
                Log.println(6, str3, str2);
            }
        }
    }

    public void error(@Nullable Throwable th, @Nullable String str, @Nullable Object... objArr) {
        if (this.f166164b) {
            C24671c c24671c = this.f166165c;
            String prefix = getPrefix();
            c24671c.f166168b.getClass();
            StringBuilder sb = new StringBuilder();
            if (str == null) {
                str = "";
            }
            sb.append(str);
            sb.append("\n");
            sb.append(Log.getStackTraceString(th));
            for (String str2 : c24671c.f166169c.m146041a(C24669a.m146040a(prefix, sb.toString(), objArr))) {
                String str3 = c24671c.f166167a.f166170a;
                if (str2 == null) {
                    str2 = "";
                }
                Log.println(6, str3, str2);
            }
        }
    }

    @NonNull
    public String getPrefix() {
        return f166162d + this.f166163a;
    }

    public void info(@Nullable String str, @Nullable Object... objArr) {
        if (this.f166164b) {
            C24671c c24671c = this.f166165c;
            String prefix = getPrefix();
            c24671c.f166168b.getClass();
            for (String str2 : c24671c.f166169c.m146041a(C24669a.m146040a(prefix, str, objArr))) {
                String str3 = c24671c.f166167a.f166170a;
                if (str2 == null) {
                    str2 = "";
                }
                Log.println(4, str3, str2);
            }
        }
    }

    public void setEnabled(boolean z2) {
        this.f166164b = z2;
    }

    public void warning(@Nullable String str, @Nullable Object... objArr) {
        if (this.f166164b) {
            C24671c c24671c = this.f166165c;
            String prefix = getPrefix();
            c24671c.f166168b.getClass();
            for (String str2 : c24671c.f166169c.m146041a(C24669a.m146040a(prefix, str, objArr))) {
                String str3 = c24671c.f166167a.f166170a;
                if (str2 == null) {
                    str2 = "";
                }
                Log.println(5, str3, str2);
            }
        }
    }
}
