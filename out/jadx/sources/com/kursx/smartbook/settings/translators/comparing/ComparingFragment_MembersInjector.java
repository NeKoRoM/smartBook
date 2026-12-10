package com.kursx.smartbook.settings.translators.comparing;

import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.LanguageStorage;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes3.dex */
@DaggerGenerated
@QualifierMetadata
public final class ComparingFragment_MembersInjector implements MembersInjector<ComparingFragment> {
    /* JADX INFO: renamed from: a */
    public static void m107824a(ComparingFragment comparingFragment, AnalyticsImpl analyticsImpl) {
        comparingFragment.analytics = analyticsImpl;
    }

    /* JADX INFO: renamed from: b */
    public static void m107825b(ComparingFragment comparingFragment, ComparingViewModel.Factory factory) {
        comparingFragment.factory = factory;
    }

    /* JADX INFO: renamed from: c */
    public static void m107826c(ComparingFragment comparingFragment, LanguageStorage languageStorage) {
        comparingFragment.languageStorage = languageStorage;
    }
}
