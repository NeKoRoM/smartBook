package ru.yoomoney.sdk.auth.yandexAcquire.enrollment.impl;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentResponse;
import ru.yoomoney.sdk.auth.yandexAcquire.enrollment.YandexAcquireEnrollment;
import ru.yoomoney.sdk.auth.yandexAcquire.enrollment.commands.EnrollmentCommand;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J9\u0010\u0003\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00042\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0007H\u0096\u0002¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/yandexAcquire/enrollment/impl/YandexAcquireEnrollmentBusinessLogic;", "Lru/yoomoney/sdk/auth/yandexAcquire/enrollment/YandexAcquireEnrollment$BusinessLogic;", "()V", "invoke", "Lkotlin/Triple;", "Lru/yoomoney/sdk/auth/yandexAcquire/enrollment/YandexAcquireEnrollment$State;", "Lru/yoomoney/sdk/march/Command;", "Lru/yoomoney/sdk/auth/yandexAcquire/enrollment/YandexAcquireEnrollment$Action;", "Lru/yoomoney/sdk/auth/yandexAcquire/enrollment/YandexAcquireEnrollment$Effect;", "state", "action", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class YandexAcquireEnrollmentBusinessLogic implements YandexAcquireEnrollment.BusinessLogic {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.yandexAcquire.enrollment.impl.YandexAcquireEnrollmentBusinessLogic$a */
    /* JADX INFO: loaded from: classes4.dex */
    public /* synthetic */ class C26896a extends FunctionReferenceImpl implements Function1<Result<? extends EnrollmentResponse>, YandexAcquireEnrollment.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26896a f189623a = new C26896a();

        public C26896a() {
            super(1, YandexAcquireEnrollmentBusinessLogicKt.class, "transformEnrollment", "transformEnrollment(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/yandexAcquire/enrollment/YandexAcquireEnrollment$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return YandexAcquireEnrollmentBusinessLogicKt.transformEnrollment(p2);
        }
    }

    @Override // ru.yoomoney.sdk.auth.yandexAcquire.enrollment.YandexAcquireEnrollment.BusinessLogic, kotlin.jvm.functions.Function2
    @NotNull
    public Triple<YandexAcquireEnrollment.State, Command<?, YandexAcquireEnrollment.Action>, YandexAcquireEnrollment.Effect> invoke(@NotNull YandexAcquireEnrollment.State state, @NotNull YandexAcquireEnrollment.Action action) {
        Object showFailure;
        Object obj;
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(action, "action");
        YandexAcquireEnrollment.State.Content content = YandexAcquireEnrollment.State.Content.INSTANCE;
        if (!Intrinsics.m151739e(state, content)) {
            if (!Intrinsics.m151739e(state, YandexAcquireEnrollment.State.Progress.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            if (action instanceof YandexAcquireEnrollment.Action.EnrollmentSuccess) {
                showFailure = new YandexAcquireEnrollment.Effect.ShowNextStep(((YandexAcquireEnrollment.Action.EnrollmentSuccess) action).getProcess());
            } else if (action instanceof YandexAcquireEnrollment.Action.Fail) {
                showFailure = new YandexAcquireEnrollment.Effect.ShowFailure(((YandexAcquireEnrollment.Action.Fail) action).getFailure());
            }
            return TripleBuildersKt.m167277b(content, showFailure);
        }
        if (action instanceof YandexAcquireEnrollment.Action.Confirm) {
            return TripleBuildersKt.m167278c(YandexAcquireEnrollment.State.Progress.INSTANCE, new EnrollmentCommand(C26896a.f189623a));
        }
        if (Intrinsics.m151739e(action, YandexAcquireEnrollment.Action.OpenContacts.INSTANCE)) {
            obj = YandexAcquireEnrollment.Effect.ShowContactsDialog.INSTANCE;
        } else if (Intrinsics.m151739e(action, YandexAcquireEnrollment.Action.OpenFaq.INSTANCE)) {
            obj = YandexAcquireEnrollment.Effect.ShowFAQ.INSTANCE;
        } else if (Intrinsics.m151739e(action, YandexAcquireEnrollment.Action.OpenPhone.INSTANCE)) {
            obj = YandexAcquireEnrollment.Effect.CallPhone.INSTANCE;
        } else if (Intrinsics.m151739e(action, YandexAcquireEnrollment.Action.OpenEmail.INSTANCE)) {
            obj = YandexAcquireEnrollment.Effect.SendEmail.INSTANCE;
        }
        return TripleBuildersKt.m167277b(state, obj);
        return TripleBuildersKt.m167276a(state);
    }
}
