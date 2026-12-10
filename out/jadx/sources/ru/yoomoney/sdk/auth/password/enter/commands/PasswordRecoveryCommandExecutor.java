package ru.yoomoney.sdk.auth.password.enter.commands;

import com.json.sdk.controller.InterfaceC14040f;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.Origin;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryRepository;
import ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoveryIdentifierRequest;
import ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoveryResponse;
import ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoverySuccessResponse;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;
import ru.yoomoney.sdk.yooprofiler.ProfileEventType;
import ru.yoomoney.sdk.yooprofiler.YooProfiler;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B%\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u001f\u0010\u000e\u001a\u00028\u00002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/password/enter/commands/PasswordRecoveryCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/password/enter/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/password/enter/commands/PasswordRecoveryCommand;", "origin", "Lru/yoomoney/sdk/auth/api/Origin;", "passwordRecoveryRepository", "Lru/yoomoney/sdk/auth/api/passwordRecovery/PasswordRecoveryRepository;", "serverTimeRepository", "Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;", "profiler", "Lru/yoomoney/sdk/yooprofiler/YooProfiler;", "(Lru/yoomoney/sdk/auth/api/Origin;Lru/yoomoney/sdk/auth/api/passwordRecovery/PasswordRecoveryRepository;Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;Lru/yoomoney/sdk/yooprofiler/YooProfiler;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/password/enter/commands/PasswordRecoveryCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PasswordRecoveryCommandExecutor<ACTION> implements CommandExecutor<ACTION, PasswordRecoveryCommand<ACTION>> {

    @NotNull
    private final Origin origin;

    @NotNull
    private final PasswordRecoveryRepository passwordRecoveryRepository;

    @NotNull
    private final YooProfiler profiler;

    @NotNull
    private final ServerTimeRepository serverTimeRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.password.enter.commands.PasswordRecoveryCommandExecutor$a */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.password.enter.commands.PasswordRecoveryCommandExecutor", m151441f = "PasswordEnterCommands.kt", m151442l = {104, 106}, m151443m = "execute")
    public static final class C26629a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public PasswordRecoveryCommandExecutor f189250a;

        /* JADX INFO: renamed from: b */
        public PasswordRecoveryCommand f189251b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f189252c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ PasswordRecoveryCommandExecutor<ACTION> f189253d;

        /* JADX INFO: renamed from: e */
        public int f189254e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26629a(PasswordRecoveryCommandExecutor<ACTION> passwordRecoveryCommandExecutor, Continuation<? super C26629a> continuation) {
            super(continuation);
            this.f189253d = passwordRecoveryCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189252c = obj;
            this.f189254e |= Integer.MIN_VALUE;
            return this.f189253d.execute((PasswordRecoveryCommand) null, (Continuation) this);
        }
    }

    public PasswordRecoveryCommandExecutor(@NotNull Origin origin, @NotNull PasswordRecoveryRepository passwordRecoveryRepository, @NotNull ServerTimeRepository serverTimeRepository, @NotNull YooProfiler profiler) {
        Intrinsics.m151744j(origin, "origin");
        Intrinsics.m151744j(passwordRecoveryRepository, "passwordRecoveryRepository");
        Intrinsics.m151744j(serverTimeRepository, "serverTimeRepository");
        Intrinsics.m151744j(profiler, "profiler");
        this.origin = origin;
        this.passwordRecoveryRepository = passwordRecoveryRepository;
        this.serverTimeRepository = serverTimeRepository;
        this.profiler = profiler;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0070  */
    /* JADX WARN: Code duplicated, block: B:28:0x007b  */
    /* JADX WARN: Code duplicated, block: B:30:0x008c  */
    /* JADX WARN: Code duplicated, block: B:32:0x009e  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.auth.password.enter.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull PasswordRecoveryCommand<ACTION> passwordRecoveryCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26629a c26629a;
        PasswordRecoveryCommandExecutor<ACTION> passwordRecoveryCommandExecutor;
        PasswordRecoveryCommandExecutor<ACTION> passwordRecoveryCommandExecutor2;
        Object objCopy;
        Function1<Result<? extends PasswordRecoveryResponse>, ACTION> transform;
        Result.Success success;
        String tmxSessionId;
        YooProfiler.Result resultProfileWithSessionId$default;
        if (continuation instanceof C26629a) {
            c26629a = (C26629a) continuation;
            int i3 = c26629a.f189254e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c26629a.f189254e = i3 - Integer.MIN_VALUE;
            } else {
                c26629a = new C26629a(this, continuation);
            }
        } else {
            c26629a = new C26629a(this, continuation);
        }
        Object objPasswordRecovery = c26629a.f189252c;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c26629a.f189254e;
        if (i4 != 0) {
            if (i4 == 1) {
                passwordRecoveryCommand = c26629a.f189251b;
                passwordRecoveryCommandExecutor = c26629a.f189250a;
                ResultKt.m150695b(objPasswordRecovery);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                passwordRecoveryCommand = c26629a.f189251b;
                passwordRecoveryCommandExecutor2 = c26629a.f189250a;
                ResultKt.m150695b(objPasswordRecovery);
            }
            objCopy = (Result) objPasswordRecovery;
            if (objCopy instanceof Result.Success) {
                success = (Result.Success) objCopy;
                if (success.getValue() instanceof PasswordRecoverySuccessResponse) {
                    Object value = success.getValue();
                    Intrinsics.m151742h(value, "null cannot be cast to non-null type ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoverySuccessResponse");
                    tmxSessionId = ((PasswordRecoverySuccessResponse) value).getTmxSessionId();
                    if (tmxSessionId != null) {
                        resultProfileWithSessionId$default = YooProfiler.DefaultImpls.profileWithSessionId$default(passwordRecoveryCommandExecutor2.profiler, tmxSessionId, ProfileEventType.PASSWORD_RESET, null, null, 12, null);
                        if (resultProfileWithSessionId$default instanceof YooProfiler.Result.Success) {
                            tmxSessionId = ((YooProfiler.Result.Success) resultProfileWithSessionId$default).getSessionId();
                        } else if (!(resultProfileWithSessionId$default instanceof YooProfiler.Result.Fail)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        transform = passwordRecoveryCommand.getTransform();
                        Object value2 = success.getValue();
                        Intrinsics.m151742h(value2, "null cannot be cast to non-null type ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoverySuccessResponse");
                        objCopy = success.copy(PasswordRecoverySuccessResponse.copy$default((PasswordRecoverySuccessResponse) value2, null, tmxSessionId, 1, null));
                    } else {
                        transform = passwordRecoveryCommand.getTransform();
                    }
                } else {
                    transform = passwordRecoveryCommand.getTransform();
                }
            } else {
                transform = passwordRecoveryCommand.getTransform();
            }
            return transform.invoke(objCopy);
        }
        ResultKt.m150695b(objPasswordRecovery);
        ServerTimeRepository serverTimeRepository = this.serverTimeRepository;
        c26629a.f189250a = this;
        c26629a.f189251b = passwordRecoveryCommand;
        c26629a.f189254e = 1;
        if (serverTimeRepository.init(c26629a) == objF) {
            return objF;
        }
        passwordRecoveryCommandExecutor = this;
        PasswordRecoveryRepository passwordRecoveryRepository = passwordRecoveryCommandExecutor.passwordRecoveryRepository;
        PasswordRecoveryIdentifierRequest passwordRecoveryIdentifierRequest = new PasswordRecoveryIdentifierRequest(passwordRecoveryCommandExecutor.origin);
        c26629a.f189250a = passwordRecoveryCommandExecutor;
        c26629a.f189251b = passwordRecoveryCommand;
        c26629a.f189254e = 2;
        objPasswordRecovery = passwordRecoveryRepository.passwordRecovery(passwordRecoveryIdentifierRequest, c26629a);
        if (objPasswordRecovery == objF) {
            return objF;
        }
        passwordRecoveryCommandExecutor2 = passwordRecoveryCommandExecutor;
        objCopy = (Result) objPasswordRecovery;
        if (objCopy instanceof Result.Success) {
            success = (Result.Success) objCopy;
            if (success.getValue() instanceof PasswordRecoverySuccessResponse) {
                Object value3 = success.getValue();
                Intrinsics.m151742h(value3, "null cannot be cast to non-null type ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoverySuccessResponse");
                tmxSessionId = ((PasswordRecoverySuccessResponse) value3).getTmxSessionId();
                if (tmxSessionId != null) {
                    resultProfileWithSessionId$default = YooProfiler.DefaultImpls.profileWithSessionId$default(passwordRecoveryCommandExecutor2.profiler, tmxSessionId, ProfileEventType.PASSWORD_RESET, null, null, 12, null);
                    if (resultProfileWithSessionId$default instanceof YooProfiler.Result.Success) {
                        tmxSessionId = ((YooProfiler.Result.Success) resultProfileWithSessionId$default).getSessionId();
                    } else if (!(resultProfileWithSessionId$default instanceof YooProfiler.Result.Fail)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    transform = passwordRecoveryCommand.getTransform();
                    Object value4 = success.getValue();
                    Intrinsics.m151742h(value4, "null cannot be cast to non-null type ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoverySuccessResponse");
                    objCopy = success.copy(PasswordRecoverySuccessResponse.copy$default((PasswordRecoverySuccessResponse) value4, null, tmxSessionId, 1, null));
                } else {
                    transform = passwordRecoveryCommand.getTransform();
                }
            } else {
                transform = passwordRecoveryCommand.getTransform();
            }
        } else {
            transform = passwordRecoveryCommand.getTransform();
        }
        return transform.invoke(objCopy);
    }
}
