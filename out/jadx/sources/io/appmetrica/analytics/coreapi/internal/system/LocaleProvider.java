package io.appmetrica.analytics.coreapi.internal.system;

import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Lio/appmetrica/analytics/coreapi/internal/system/LocaleProvider;", "", "locales", "", "", "getLocales", "()Ljava/util/List;", "core-api_release"}, m150672k = 1, m150673mv = {1, 6, 0}, m150675xi = 48)
public interface LocaleProvider {
    @NotNull
    List<String> getLocales();
}
