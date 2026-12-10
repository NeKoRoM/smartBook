package com.kursx.smartbook.statistics;

import com.kursx.smartbook.statistics.usecase.ReceiveTopData;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: renamed from: com.kursx.smartbook.statistics.StatisticsViewModel_Factory, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes11.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C28460StatisticsViewModel_Factory {

    /* JADX INFO: renamed from: a */
    private final Provider f118721a;

    /* JADX INFO: renamed from: b */
    public static StatisticsViewModel m109217b(ReceiveTopData receiveTopData) {
        return new StatisticsViewModel(receiveTopData);
    }

    /* JADX INFO: renamed from: a */
    public StatisticsViewModel m109218a() {
        return m109217b((ReceiveTopData) this.f118721a.get());
    }
}
