package io.appmetrica.analytics.coreapi.internal.servicecomponents;

import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&¨\u0006\n"}, m150671d2 = {"Lio/appmetrica/analytics/coreapi/internal/servicecomponents/FirstExecutionConditionService;", "", "createDelayedTask", "Lio/appmetrica/analytics/coreapi/internal/servicecomponents/FirstExecutionDelayedTask;", "tag", "", "executor", "Lio/appmetrica/analytics/coreapi/internal/executors/ICommonExecutor;", "runnable", "Ljava/lang/Runnable;", "core-api_release"}, m150672k = 1, m150673mv = {1, 6, 0}, m150675xi = 48)
public interface FirstExecutionConditionService {
    @NotNull
    FirstExecutionDelayedTask createDelayedTask(@NotNull String tag, @NotNull ICommonExecutor executor, @NotNull Runnable runnable);
}
