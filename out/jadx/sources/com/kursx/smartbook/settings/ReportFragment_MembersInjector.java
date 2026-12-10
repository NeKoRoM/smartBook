package com.kursx.smartbook.settings;

import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.Profile;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes7.dex */
@DaggerGenerated
@QualifierMetadata
public final class ReportFragment_MembersInjector implements MembersInjector<ReportFragment> {
    /* JADX INFO: renamed from: a */
    public static void m106706a(ReportFragment reportFragment, SendFeedbackUseCase sendFeedbackUseCase) {
        reportFragment.feedbackUseCase = sendFeedbackUseCase;
    }

    /* JADX INFO: renamed from: b */
    public static void m106707b(ReportFragment reportFragment, Preferences preferences) {
        reportFragment.prefs = preferences;
    }

    /* JADX INFO: renamed from: c */
    public static void m106708c(ReportFragment reportFragment, Profile profile) {
        reportFragment.profile = profile;
    }

    /* JADX INFO: renamed from: d */
    public static void m106709d(ReportFragment reportFragment, CoroutineScope coroutineScope) {
        reportFragment.scope = coroutineScope;
    }
}
