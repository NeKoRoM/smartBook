package io.appmetrica.analytics.modulesapi.internal.service;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"}, m150671d2 = {"Lio/appmetrica/analytics/modulesapi/internal/service/ModuleServiceLifecycleObserver;", "", "onAllClientsDisconnected", "", "onFirstClientConnected", "modules-api_release"}, m150672k = 1, m150673mv = {1, 6, 0}, m150675xi = 48)
public interface ModuleServiceLifecycleObserver {
    void onAllClientsDisconnected();

    void onFirstClientConnected();
}
