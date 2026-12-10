package com.kursx.smartbook.auth.view;

import com.kursx.smartbook.auth.EmailClientLauncher;
import com.kursx.smartbook.auth.UserEmailProvider;
import com.kursx.smartbook.auth.usecase.SendEmailConfirmationUseCase;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes6.dex */
@DaggerGenerated
@QualifierMetadata
public final class ConfirmationFragment_MembersInjector implements MembersInjector<ConfirmationFragment> {
    /* JADX INFO: renamed from: a */
    public static void m100211a(ConfirmationFragment confirmationFragment, SendEmailConfirmationUseCase sendEmailConfirmationUseCase) {
        confirmationFragment.confirmEmail = sendEmailConfirmationUseCase;
    }

    /* JADX INFO: renamed from: b */
    public static void m100212b(ConfirmationFragment confirmationFragment, EmailClientLauncher emailClientLauncher) {
        confirmationFragment.emailClientLauncher = emailClientLauncher;
    }

    /* JADX INFO: renamed from: c */
    public static void m100213c(ConfirmationFragment confirmationFragment, UserEmailProvider userEmailProvider) {
        confirmationFragment.emailProvider = userEmailProvider;
    }
}
