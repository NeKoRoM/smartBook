package com.kursx.smartbook.settings;

import com.kursx.smartbook.auth.usecase.ConfirmEmailUseCase;
import com.kursx.smartbook.shared.routing.Router;
import dagger.Lazy;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes13.dex */
@DaggerGenerated
@QualifierMetadata
public final class BookSettingsActivity_MembersInjector implements MembersInjector<BookSettingsActivity> {
    /* JADX INFO: renamed from: a */
    public static void m106610a(BookSettingsActivity bookSettingsActivity, ConfirmEmailUseCase confirmEmailUseCase) {
        bookSettingsActivity.confirmEmailUseCase = confirmEmailUseCase;
    }

    /* JADX INFO: renamed from: b */
    public static void m106611b(BookSettingsActivity bookSettingsActivity, Lazy lazy) {
        bookSettingsActivity.defaultViewModelFactory = lazy;
    }

    /* JADX INFO: renamed from: c */
    public static void m106612c(BookSettingsActivity bookSettingsActivity, Router router) {
        bookSettingsActivity.router = router;
    }
}
