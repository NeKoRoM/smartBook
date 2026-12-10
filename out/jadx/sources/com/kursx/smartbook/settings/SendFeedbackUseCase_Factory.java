package com.kursx.smartbook.settings;

import android.content.Context;
import com.kursx.smartbook.server.api.Api;
import com.kursx.smartbook.shared.AnalyticsImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class SendFeedbackUseCase_Factory implements Factory<SendFeedbackUseCase> {

    /* JADX INFO: renamed from: a */
    private final Provider f115471a;

    /* JADX INFO: renamed from: b */
    private final Provider f115472b;

    /* JADX INFO: renamed from: c */
    private final Provider f115473c;

    /* JADX INFO: renamed from: b */
    public static SendFeedbackUseCase m106711b(Api api, AnalyticsImpl analyticsImpl, Context context) {
        return new SendFeedbackUseCase(api, analyticsImpl, context);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public SendFeedbackUseCase get() {
        return m106711b((Api) this.f115471a.get(), (AnalyticsImpl) this.f115472b.get(), (Context) this.f115473c.get());
    }
}
