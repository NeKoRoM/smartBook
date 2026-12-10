package com.kursx.smartbook.statistics.usecase;

import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class SendTimeStatisticsToGooglePlayUseCase_Factory implements Factory<SendTimeStatisticsToGooglePlayUseCase> {

    /* JADX INFO: renamed from: a */
    private final Provider f118780a;

    /* JADX INFO: renamed from: b */
    public static SendTimeStatisticsToGooglePlayUseCase m109239b(ReadingTimeRepository readingTimeRepository) {
        return new SendTimeStatisticsToGooglePlayUseCase(readingTimeRepository);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public SendTimeStatisticsToGooglePlayUseCase get() {
        return m109239b((ReadingTimeRepository) this.f118780a.get());
    }
}
