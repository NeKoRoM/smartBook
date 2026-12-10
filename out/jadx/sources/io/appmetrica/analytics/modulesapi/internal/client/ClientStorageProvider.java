package io.appmetrica.analytics.modulesapi.internal.client;

import io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m150671d2 = {"Lio/appmetrica/analytics/modulesapi/internal/client/ClientStorageProvider;", "", "modulePreferences", "Lio/appmetrica/analytics/modulesapi/internal/common/ModulePreferences;", "moduleIdentifier", "", "modules-api_release"}, m150672k = 1, m150673mv = {1, 6, 0}, m150675xi = 48)
public interface ClientStorageProvider {
    @NotNull
    ModulePreferences modulePreferences(@NotNull String moduleIdentifier);
}
