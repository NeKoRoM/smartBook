package io.appmetrica.analytics.networktasks.internal;

import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u000f\u0012\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\u0004\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\t"}, m150671d2 = {"Lio/appmetrica/analytics/networktasks/internal/FinalConfigProvider;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lio/appmetrica/analytics/networktasks/internal/ConfigProvider;", "getConfig", "()Ljava/lang/Object;", "cachedConfig", "<init>", "(Ljava/lang/Object;)V", "network-tasks_release"}, m150672k = 1, m150673mv = {1, 6, 0})
public final class FinalConfigProvider<T> implements ConfigProvider<T> {

    /* JADX INFO: renamed from: a */
    private final Object f166256a;

    public FinalConfigProvider(@NotNull T t2) {
        this.f166256a = t2;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.ConfigProvider
    @NotNull
    public T getConfig() {
        return (T) this.f166256a;
    }
}
