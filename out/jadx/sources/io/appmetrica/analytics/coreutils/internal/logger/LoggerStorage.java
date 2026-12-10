package io.appmetrica.analytics.coreutils.internal.logger;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.coreutils.internal.ApiKeyUtils;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class LoggerStorage {

    /* JADX INFO: renamed from: a */
    private static HashMap f162817a = new HashMap();

    /* JADX INFO: renamed from: b */
    private static final Object f162818b = new Object();

    /* JADX INFO: renamed from: c */
    private static volatile PublicLogger f162819c = PublicLogger.getAnonymousInstance();

    @NonNull
    public static PublicLogger getMainPublicOrAnonymousLogger() {
        return f162819c;
    }

    @NonNull
    public static PublicLogger getOrCreateMainPublicLogger(@NonNull String str) {
        f162819c = getOrCreatePublicLogger(str);
        return f162819c;
    }

    @NonNull
    public static PublicLogger getOrCreatePublicLogger(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return PublicLogger.getAnonymousInstance();
        }
        PublicLogger publicLogger = (PublicLogger) f162817a.get(str);
        if (publicLogger == null) {
            synchronized (f162818b) {
                try {
                    publicLogger = (PublicLogger) f162817a.get(str);
                    if (publicLogger == null) {
                        publicLogger = new PublicLogger(ApiKeyUtils.createPartialApiKey(str));
                        f162817a.put(str, publicLogger);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return publicLogger;
    }

    @VisibleForTesting
    public static void unsetPublicLoggers() {
        f162817a = new HashMap();
        f162819c = PublicLogger.getAnonymousInstance();
    }
}
