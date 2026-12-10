package ru.yoomoney.sdk.auth.passport.commands;

import com.json.mediationsdk.utils.IronSourceConstants;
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
import ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeRepository;
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailSuccessResponse;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;
import ru.yoomoney.sdk.yooprofiler.ProfileEventType;
import ru.yoomoney.sdk.yooprofiler.YooProfiler;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B%\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u001f\u0010\u000e\u001a\u00028\u00002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/commands/ChangeEmailCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/passport/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/passport/commands/ChangeEmailCommand;", "emailChangeRepository", "Lru/yoomoney/sdk/auth/api/account/emailChange/EmailChangeRepository;", "serverTimeRepository", "Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;", "profiler", "Lru/yoomoney/sdk/yooprofiler/YooProfiler;", "origin", "Lru/yoomoney/sdk/auth/api/Origin;", "(Lru/yoomoney/sdk/auth/api/account/emailChange/EmailChangeRepository;Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;Lru/yoomoney/sdk/yooprofiler/YooProfiler;Lru/yoomoney/sdk/auth/api/Origin;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/passport/commands/ChangeEmailCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ChangeEmailCommandExecutor<ACTION> implements CommandExecutor<ACTION, ChangeEmailCommand<ACTION>> {

    @NotNull
    private final EmailChangeRepository emailChangeRepository;

    @NotNull
    private final Origin origin;

    @NotNull
    private final YooProfiler profiler;

    @NotNull
    private final ServerTimeRepository serverTimeRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.passport.commands.ChangeEmailCommandExecutor$a */
    /* JADX INFO: loaded from: classes11.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.passport.commands.ChangeEmailCommandExecutor", m151441f = "PassportProfileCommands.kt", m151442l = {IronSourceConstants.RETRY_LIMIT, 63}, m151443m = "execute")
    public static final class C26561a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public ChangeEmailCommandExecutor f189127a;

        /* JADX INFO: renamed from: b */
        public ChangeEmailCommand f189128b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f189129c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ChangeEmailCommandExecutor<ACTION> f189130d;

        /* JADX INFO: renamed from: e */
        public int f189131e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26561a(ChangeEmailCommandExecutor<ACTION> changeEmailCommandExecutor, Continuation<? super C26561a> continuation) {
            super(continuation);
            this.f189130d = changeEmailCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189129c = obj;
            this.f189131e |= Integer.MIN_VALUE;
            return this.f189130d.execute((ChangeEmailCommand) null, (Continuation) this);
        }
    }

    public ChangeEmailCommandExecutor(@NotNull EmailChangeRepository emailChangeRepository, @NotNull ServerTimeRepository serverTimeRepository, @NotNull YooProfiler profiler, @NotNull Origin origin) {
        Intrinsics.m151744j(emailChangeRepository, "emailChangeRepository");
        Intrinsics.m151744j(serverTimeRepository, "serverTimeRepository");
        Intrinsics.m151744j(profiler, "profiler");
        Intrinsics.m151744j(origin, "origin");
        this.emailChangeRepository = emailChangeRepository;
        this.serverTimeRepository = serverTimeRepository;
        this.profiler = profiler;
        this.origin = origin;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0069  */
    /* JADX WARN: Code duplicated, block: B:28:0x0078  */
    /* JADX WARN: Code duplicated, block: B:30:0x008a  */
    /* JADX WARN: Code duplicated, block: B:31:0x0091  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.auth.passport.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull ChangeEmailCommand<ACTION> changeEmailCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26561a c26561a;
        ChangeEmailCommandExecutor<ACTION> changeEmailCommandExecutor;
        ChangeEmailCommandExecutor<ACTION> changeEmailCommandExecutor2;
        Object objCopy;
        Function1<Result<EmailSuccessResponse>, ACTION> transform;
        Result.Success success;
        String tmxSessionId;
        YooProfiler.Result resultProfileWithSessionId$default;
        if (continuation instanceof C26561a) {
            c26561a = (C26561a) continuation;
            int i3 = c26561a.f189131e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c26561a.f189131e = i3 - Integer.MIN_VALUE;
            } else {
                c26561a = new C26561a(this, continuation);
            }
        } else {
            c26561a = new C26561a(this, continuation);
        }
        Object objEmail = c26561a.f189129c;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c26561a.f189131e;
        if (i4 != 0) {
            if (i4 == 1) {
                changeEmailCommand = c26561a.f189128b;
                changeEmailCommandExecutor = c26561a.f189127a;
                ResultKt.m150695b(objEmail);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                changeEmailCommand = c26561a.f189128b;
                changeEmailCommandExecutor2 = c26561a.f189127a;
                ResultKt.m150695b(objEmail);
            }
            objCopy = (Result) objEmail;
            if (objCopy instanceof Result.Success) {
                success = (Result.Success) objCopy;
                tmxSessionId = ((EmailSuccessResponse) success.getValue()).getTmxSessionId();
                if (tmxSessionId != null) {
                    resultProfileWithSessionId$default = YooProfiler.DefaultImpls.profileWithSessionId$default(changeEmailCommandExecutor2.profiler, tmxSessionId, ProfileEventType.DETAILS_CHANGE, null, null, 12, null);
                    if (resultProfileWithSessionId$default instanceof YooProfiler.Result.Success) {
                        tmxSessionId = ((YooProfiler.Result.Success) resultProfileWithSessionId$default).getSessionId();
                    } else if (!(resultProfileWithSessionId$default instanceof YooProfiler.Result.Fail)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    transform = changeEmailCommand.getTransform();
                    objCopy = success.copy(EmailSuccessResponse.copy$default((EmailSuccessResponse) success.getValue(), tmxSessionId, null, 2, null));
                } else {
                    transform = changeEmailCommand.getTransform();
                }
            } else {
                transform = changeEmailCommand.getTransform();
            }
            return transform.invoke(objCopy);
        }
        ResultKt.m150695b(objEmail);
        ServerTimeRepository serverTimeRepository = this.serverTimeRepository;
        c26561a.f189127a = this;
        c26561a.f189128b = changeEmailCommand;
        c26561a.f189131e = 1;
        if (serverTimeRepository.init(c26561a) == objF) {
            return objF;
        }
        changeEmailCommandExecutor = this;
        EmailChangeRepository emailChangeRepository = changeEmailCommandExecutor.emailChangeRepository;
        c26561a.f189127a = changeEmailCommandExecutor;
        c26561a.f189128b = changeEmailCommand;
        c26561a.f189131e = 2;
        objEmail = emailChangeRepository.email(c26561a);
        if (objEmail == objF) {
            return objF;
        }
        changeEmailCommandExecutor2 = changeEmailCommandExecutor;
        objCopy = (Result) objEmail;
        if (objCopy instanceof Result.Success) {
            success = (Result.Success) objCopy;
            tmxSessionId = ((EmailSuccessResponse) success.getValue()).getTmxSessionId();
            if (tmxSessionId != null) {
                resultProfileWithSessionId$default = YooProfiler.DefaultImpls.profileWithSessionId$default(changeEmailCommandExecutor2.profiler, tmxSessionId, ProfileEventType.DETAILS_CHANGE, null, null, 12, null);
                if (resultProfileWithSessionId$default instanceof YooProfiler.Result.Success) {
                    tmxSessionId = ((YooProfiler.Result.Success) resultProfileWithSessionId$default).getSessionId();
                } else if (!(resultProfileWithSessionId$default instanceof YooProfiler.Result.Fail)) {
                    throw new NoWhenBranchMatchedException();
                }
                transform = changeEmailCommand.getTransform();
                objCopy = success.copy(EmailSuccessResponse.copy$default((EmailSuccessResponse) success.getValue(), tmxSessionId, null, 2, null));
            } else {
                transform = changeEmailCommand.getTransform();
            }
        } else {
            transform = changeEmailCommand.getTransform();
        }
        return transform.invoke(objCopy);
    }
}
