package ru.yoomoney.sdk.auth.phone.select.impl;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSetPhoneResponse;
import ru.yoomoney.sdk.auth.api.model.Suggestion;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;
import ru.yoomoney.sdk.auth.phone.select.PhoneSelect;
import ru.yoomoney.sdk.auth.phone.select.commands.SetPhoneCommand;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J9\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\b2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000bH\u0096\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/select/impl/PhoneSelectBusinessLogic;", "Lru/yoomoney/sdk/auth/phone/select/PhoneSelect$BusinessLogic;", "serverTimeRepository", "Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;", "analyticsLogger", "Lru/yoomoney/sdk/auth/phone/select/PhoneSelect$AnalyticsLogger;", "(Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;Lru/yoomoney/sdk/auth/phone/select/PhoneSelect$AnalyticsLogger;)V", "invoke", "Lkotlin/Triple;", "Lru/yoomoney/sdk/auth/phone/select/PhoneSelect$State;", "Lru/yoomoney/sdk/march/Command;", "Lru/yoomoney/sdk/auth/phone/select/PhoneSelect$Action;", "Lru/yoomoney/sdk/auth/phone/select/PhoneSelect$Effect;", "state", "action", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PhoneSelectBusinessLogic implements PhoneSelect.BusinessLogic {

    @Nullable
    private final PhoneSelect.AnalyticsLogger analyticsLogger;

    @NotNull
    private final ServerTimeRepository serverTimeRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.select.impl.PhoneSelectBusinessLogic$a */
    /* JADX INFO: loaded from: classes11.dex */
    public /* synthetic */ class C26749a extends FunctionReferenceImpl implements Function1<Result<? extends MigrationSetPhoneResponse>, PhoneSelect.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26749a f189452a = new C26749a();

        public C26749a() {
            super(1, PhoneSelectBusinessLogicKt.class, "transformSetPhone", "transformSetPhone(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/phone/select/PhoneSelect$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return PhoneSelectBusinessLogicKt.transformSetPhone(p2);
        }
    }

    public PhoneSelectBusinessLogic(@NotNull ServerTimeRepository serverTimeRepository, @Nullable PhoneSelect.AnalyticsLogger analyticsLogger) {
        Intrinsics.m151744j(serverTimeRepository, "serverTimeRepository");
        this.serverTimeRepository = serverTimeRepository;
        this.analyticsLogger = analyticsLogger;
    }

    @Override // ru.yoomoney.sdk.auth.phone.select.PhoneSelect.BusinessLogic, kotlin.jvm.functions.Function2
    @NotNull
    public Triple<PhoneSelect.State, Command<?, PhoneSelect.Action>, PhoneSelect.Effect> invoke(@NotNull PhoneSelect.State state, @NotNull PhoneSelect.Action action) {
        Object content;
        PhoneSelect.State.Content content2;
        Object showFailure;
        Object obj;
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(action, "action");
        PhoneSelect.AnalyticsLogger analyticsLogger = this.analyticsLogger;
        if (analyticsLogger != null) {
            analyticsLogger.invoke(state, action);
        }
        if (state instanceof PhoneSelect.State.Initial) {
            if (action instanceof PhoneSelect.Action.InitData) {
                PhoneSelect.Action.InitData initData = (PhoneSelect.Action.InitData) action;
                state = new PhoneSelect.State.Content(initData.getSuggestions(), (Suggestion) CollectionsKt.m151148u0(initData.getSuggestions()), null, 4, null);
            }
        } else {
            if (state instanceof PhoneSelect.State.Content) {
                if (action instanceof PhoneSelect.Action.OpenSuggestions) {
                    PhoneSelect.State.Content content3 = (PhoneSelect.State.Content) state;
                    content = new PhoneSelect.State.Suggestions(content3.getSuggestions(), content3.getSelected());
                    return TripleBuildersKt.m167276a(content);
                }
                if (action instanceof PhoneSelect.Action.Submit) {
                    PhoneSelect.Action.Submit submit = (PhoneSelect.Action.Submit) action;
                    if (submit.getExpireAt().isAfter(this.serverTimeRepository.getCurrentDateTime())) {
                        PhoneSelect.State.Content content4 = (PhoneSelect.State.Content) state;
                        return TripleBuildersKt.m167278c(new PhoneSelect.State.Progress(content4.getSuggestions(), content4.getSelected()), new SetPhoneCommand(submit.getProcessId(), content4.getSelected().getId(), C26749a.f189452a));
                    }
                    obj = PhoneSelect.Effect.ShowExpireDialog.INSTANCE;
                } else if (action instanceof PhoneSelect.Action.RestartProcess) {
                    obj = PhoneSelect.Effect.ResetProcess.INSTANCE;
                }
                return TripleBuildersKt.m167277b(state, obj);
            }
            if (state instanceof PhoneSelect.State.Progress) {
                if (action instanceof PhoneSelect.Action.SetPhoneSuccess) {
                    PhoneSelect.State.Progress progress = (PhoneSelect.State.Progress) state;
                    content2 = new PhoneSelect.State.Content(progress.getSuggestions(), progress.getSelected(), null, 4, null);
                    showFailure = new PhoneSelect.Effect.ShowNextStep(((PhoneSelect.Action.SetPhoneSuccess) action).getProcess());
                } else if (action instanceof PhoneSelect.Action.ShowFailure) {
                    PhoneSelect.State.Progress progress2 = (PhoneSelect.State.Progress) state;
                    content2 = new PhoneSelect.State.Content(progress2.getSuggestions(), progress2.getSelected(), null, 4, null);
                    showFailure = new PhoneSelect.Effect.ShowFailure(((PhoneSelect.Action.ShowFailure) action).getFailure());
                }
                return TripleBuildersKt.m167277b(content2, showFailure);
            }
            if (!(state instanceof PhoneSelect.State.Suggestions)) {
                throw new NoWhenBranchMatchedException();
            }
            if (action instanceof PhoneSelect.Action.SelectPhone) {
                return TripleBuildersKt.m167276a(new PhoneSelect.State.Content(((PhoneSelect.State.Suggestions) state).getSuggestions(), ((PhoneSelect.Action.SelectPhone) action).getSuggestion(), null, 4, null));
            }
            if (action instanceof PhoneSelect.Action.DialogClosed) {
                PhoneSelect.State.Suggestions suggestions = (PhoneSelect.State.Suggestions) state;
                content = new PhoneSelect.State.Content(suggestions.getSuggestions(), suggestions.getSelected(), null, 4, null);
                return TripleBuildersKt.m167276a(content);
            }
        }
        return TripleBuildersKt.m167276a(state);
    }
}
