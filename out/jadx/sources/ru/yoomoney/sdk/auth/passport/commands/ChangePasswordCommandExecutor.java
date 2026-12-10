package ru.yoomoney.sdk.auth.passport.commands;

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
import okhttp3.internal.p420ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeRepository;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordSuccessResponse;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;
import ru.yoomoney.sdk.yooprofiler.ProfileEventType;
import ru.yoomoney.sdk.yooprofiler.YooProfiler;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u001f\u0010\f\u001a\u00028\u00002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/commands/ChangePasswordCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/passport/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/passport/commands/ChangePasswordCommand;", "changePasswordRepository", "Lru/yoomoney/sdk/auth/api/account/passwordChange/PasswordChangeRepository;", "serverTimeRepository", "Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;", "profiler", "Lru/yoomoney/sdk/yooprofiler/YooProfiler;", "(Lru/yoomoney/sdk/auth/api/account/passwordChange/PasswordChangeRepository;Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;Lru/yoomoney/sdk/yooprofiler/YooProfiler;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/passport/commands/ChangePasswordCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ChangePasswordCommandExecutor<ACTION> implements CommandExecutor<ACTION, ChangePasswordCommand<ACTION>> {

    @NotNull
    private final PasswordChangeRepository changePasswordRepository;

    @NotNull
    private final YooProfiler profiler;

    @NotNull
    private final ServerTimeRepository serverTimeRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.passport.commands.ChangePasswordCommandExecutor$a */
    /* JADX INFO: loaded from: classes5.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.passport.commands.ChangePasswordCommandExecutor", m151441f = "PassportProfileCommands.kt", m151442l = {WebSocketProtocol.PAYLOAD_SHORT, 127}, m151443m = "execute")
    public static final class C26562a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public ChangePasswordCommandExecutor f189132a;

        /* JADX INFO: renamed from: b */
        public ChangePasswordCommand f189133b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f189134c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ChangePasswordCommandExecutor<ACTION> f189135d;

        /* JADX INFO: renamed from: e */
        public int f189136e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26562a(ChangePasswordCommandExecutor<ACTION> changePasswordCommandExecutor, Continuation<? super C26562a> continuation) {
            super(continuation);
            this.f189135d = changePasswordCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189134c = obj;
            this.f189136e |= Integer.MIN_VALUE;
            return this.f189135d.execute((ChangePasswordCommand) null, (Continuation) this);
        }
    }

    public ChangePasswordCommandExecutor(@NotNull PasswordChangeRepository changePasswordRepository, @NotNull ServerTimeRepository serverTimeRepository, @NotNull YooProfiler profiler) {
        Intrinsics.m151744j(changePasswordRepository, "changePasswordRepository");
        Intrinsics.m151744j(serverTimeRepository, "serverTimeRepository");
        Intrinsics.m151744j(profiler, "profiler");
        this.changePasswordRepository = changePasswordRepository;
        this.serverTimeRepository = serverTimeRepository;
        this.profiler = profiler;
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
    public Object execute(@NotNull ChangePasswordCommand<ACTION> changePasswordCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26562a c26562a;
        ChangePasswordCommandExecutor<ACTION> changePasswordCommandExecutor;
        ChangePasswordCommandExecutor<ACTION> changePasswordCommandExecutor2;
        Object objCopy;
        Function1<Result<PasswordSuccessResponse>, ACTION> transform;
        Result.Success success;
        String tmxSessionId;
        YooProfiler.Result resultProfileWithSessionId$default;
        if (continuation instanceof C26562a) {
            c26562a = (C26562a) continuation;
            int i3 = c26562a.f189136e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c26562a.f189136e = i3 - Integer.MIN_VALUE;
            } else {
                c26562a = new C26562a(this, continuation);
            }
        } else {
            c26562a = new C26562a(this, continuation);
        }
        Object objPassword = c26562a.f189134c;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c26562a.f189136e;
        if (i4 != 0) {
            if (i4 == 1) {
                changePasswordCommand = c26562a.f189133b;
                changePasswordCommandExecutor = c26562a.f189132a;
                ResultKt.m150695b(objPassword);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                changePasswordCommand = c26562a.f189133b;
                changePasswordCommandExecutor2 = c26562a.f189132a;
                ResultKt.m150695b(objPassword);
            }
            objCopy = (Result) objPassword;
            if (objCopy instanceof Result.Success) {
                success = (Result.Success) objCopy;
                tmxSessionId = ((PasswordSuccessResponse) success.getValue()).getTmxSessionId();
                if (tmxSessionId != null) {
                    resultProfileWithSessionId$default = YooProfiler.DefaultImpls.profileWithSessionId$default(changePasswordCommandExecutor2.profiler, tmxSessionId, ProfileEventType.DETAILS_CHANGE, null, null, 12, null);
                    if (resultProfileWithSessionId$default instanceof YooProfiler.Result.Success) {
                        tmxSessionId = ((YooProfiler.Result.Success) resultProfileWithSessionId$default).getSessionId();
                    } else if (!(resultProfileWithSessionId$default instanceof YooProfiler.Result.Fail)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    transform = changePasswordCommand.getTransform();
                    objCopy = success.copy(PasswordSuccessResponse.copy$default((PasswordSuccessResponse) success.getValue(), tmxSessionId, null, 2, null));
                } else {
                    transform = changePasswordCommand.getTransform();
                }
            } else {
                transform = changePasswordCommand.getTransform();
            }
            return transform.invoke(objCopy);
        }
        ResultKt.m150695b(objPassword);
        ServerTimeRepository serverTimeRepository = this.serverTimeRepository;
        c26562a.f189132a = this;
        c26562a.f189133b = changePasswordCommand;
        c26562a.f189136e = 1;
        if (serverTimeRepository.init(c26562a) == objF) {
            return objF;
        }
        changePasswordCommandExecutor = this;
        PasswordChangeRepository passwordChangeRepository = changePasswordCommandExecutor.changePasswordRepository;
        c26562a.f189132a = changePasswordCommandExecutor;
        c26562a.f189133b = changePasswordCommand;
        c26562a.f189136e = 2;
        objPassword = passwordChangeRepository.password(c26562a);
        if (objPassword == objF) {
            return objF;
        }
        changePasswordCommandExecutor2 = changePasswordCommandExecutor;
        objCopy = (Result) objPassword;
        if (objCopy instanceof Result.Success) {
            success = (Result.Success) objCopy;
            tmxSessionId = ((PasswordSuccessResponse) success.getValue()).getTmxSessionId();
            if (tmxSessionId != null) {
                resultProfileWithSessionId$default = YooProfiler.DefaultImpls.profileWithSessionId$default(changePasswordCommandExecutor2.profiler, tmxSessionId, ProfileEventType.DETAILS_CHANGE, null, null, 12, null);
                if (resultProfileWithSessionId$default instanceof YooProfiler.Result.Success) {
                    tmxSessionId = ((YooProfiler.Result.Success) resultProfileWithSessionId$default).getSessionId();
                } else if (!(resultProfileWithSessionId$default instanceof YooProfiler.Result.Fail)) {
                    throw new NoWhenBranchMatchedException();
                }
                transform = changePasswordCommand.getTransform();
                objCopy = success.copy(PasswordSuccessResponse.copy$default((PasswordSuccessResponse) success.getValue(), tmxSessionId, null, 2, null));
            } else {
                transform = changePasswordCommand.getTransform();
            }
        } else {
            transform = changePasswordCommand.getTransform();
        }
        return transform.invoke(objCopy);
    }
}
