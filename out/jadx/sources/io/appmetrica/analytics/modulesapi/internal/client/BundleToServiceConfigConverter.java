package io.appmetrica.analytics.modulesapi.internal.client;

import android.os.Bundle;
import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0015\u0010\u0003\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u0005H&¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Lio/appmetrica/analytics/modulesapi/internal/client/BundleToServiceConfigConverter;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "fromBundle", "bundle", "Landroid/os/Bundle;", "(Landroid/os/Bundle;)Ljava/lang/Object;", "modules-api_release"}, m150672k = 1, m150673mv = {1, 6, 0}, m150675xi = 48)
public interface BundleToServiceConfigConverter<T> {
    T fromBundle(@NotNull Bundle bundle);
}
