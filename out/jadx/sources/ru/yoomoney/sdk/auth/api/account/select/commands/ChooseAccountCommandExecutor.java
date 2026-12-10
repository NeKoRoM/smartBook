package ru.yoomoney.sdk.auth.api.account.select.commands;

import com.google.protobuf.DescriptorProtos;
import com.json.sdk.controller.InterfaceC14040f;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.login.LoginRepository;
import ru.yoomoney.sdk.auth.api.login.method.LoginChooseAccountErrorResponse;
import ru.yoomoney.sdk.auth.api.login.method.LoginChooseAccountRequest;
import ru.yoomoney.sdk.auth.api.login.method.LoginChooseAccountResponse;
import ru.yoomoney.sdk.auth.api.model.ErrorProcessingRequest;
import ru.yoomoney.sdk.auth.api.model.ProcessError;
import ru.yoomoney.sdk.auth.api.model.TechnicalFailure;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/account/select/commands/ChooseAccountCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/api/account/select/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/api/account/select/commands/ChooseAccountCommand;", "loginApiRepository", "Lru/yoomoney/sdk/auth/api/login/LoginRepository;", "(Lru/yoomoney/sdk/auth/api/login/LoginRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/api/account/select/commands/ChooseAccountCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ChooseAccountCommandExecutor<ACTION> implements CommandExecutor<ACTION, ChooseAccountCommand<ACTION>> {

    @NotNull
    private final LoginRepository loginApiRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.select.commands.ChooseAccountCommandExecutor$a */
    /* JADX INFO: loaded from: classes10.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.account.select.commands.ChooseAccountCommandExecutor", m151441f = "SelectAccountCommands.kt", m151442l = {DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER, 46}, m151443m = "execute")
    public static final class C26176a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public ChooseAccountCommandExecutor f188308a;

        /* JADX INFO: renamed from: b */
        public ChooseAccountCommand f188309b;

        /* JADX INFO: renamed from: c */
        public int f188310c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f188311d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ChooseAccountCommandExecutor<ACTION> f188312e;

        /* JADX INFO: renamed from: f */
        public int f188313f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26176a(ChooseAccountCommandExecutor<ACTION> chooseAccountCommandExecutor, Continuation<? super C26176a> continuation) {
            super(continuation);
            this.f188312e = chooseAccountCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f188311d = obj;
            this.f188313f |= Integer.MIN_VALUE;
            return this.f188312e.execute((ChooseAccountCommand) null, (Continuation) this);
        }
    }

    public ChooseAccountCommandExecutor(@NotNull LoginRepository loginApiRepository) {
        Intrinsics.m151744j(loginApiRepository, "loginApiRepository");
        this.loginApiRepository = loginApiRepository;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004e  */
    /* JADX WARN: Code duplicated, block: B:21:0x006b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x006c  */
    /* JADX WARN: Code duplicated, block: B:25:0x007b  */
    /* JADX WARN: Code duplicated, block: B:26:0x007e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0081  */
    /* JADX WARN: Code duplicated, block: B:29:0x0086  */
    /* JADX WARN: Code duplicated, block: B:32:0x008b  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00a9 -> B:41:0x00ac). Please report as a decompilation issue!!! */
    @Override // ru.yoomoney.sdk.auth.api.account.select.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull ChooseAccountCommand<ACTION> chooseAccountCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26176a c26176a;
        ChooseAccountCommandExecutor<ACTION> chooseAccountCommandExecutor;
        int i3;
        Result fail;
        Function1<Result<? extends LoginChooseAccountResponse>, ACTION> transform;
        int i4;
        ChooseAccountCommandExecutor<ACTION> chooseAccountCommandExecutor2;
        ChooseAccountCommand<ACTION> chooseAccountCommand2;
        Object objValue;
        LoginChooseAccountErrorResponse loginChooseAccountErrorResponse;
        ProcessError error;
        Object objChooseAccount;
        if (continuation instanceof C26176a) {
            c26176a = (C26176a) continuation;
            int i5 = c26176a.f188313f;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c26176a.f188313f = i5 - Integer.MIN_VALUE;
            } else {
                c26176a = new C26176a(this, continuation);
            }
        } else {
            c26176a = new C26176a(this, continuation);
        }
        Object obj = c26176a.f188311d;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = c26176a.f188313f;
        if (i6 == 0) {
            ResultKt.m150695b(obj);
            chooseAccountCommandExecutor = this;
            i3 = 1;
            if (i3 < 6) {
                LoginRepository loginRepository = chooseAccountCommandExecutor.loginApiRepository;
                String processId = chooseAccountCommand.getProcessId();
                LoginChooseAccountRequest loginChooseAccountRequest = new LoginChooseAccountRequest(chooseAccountCommand.getUid());
                c26176a.f188308a = chooseAccountCommandExecutor;
                c26176a.f188309b = chooseAccountCommand;
                c26176a.f188310c = i3;
                c26176a.f188313f = 1;
                objChooseAccount = loginRepository.chooseAccount(processId, loginChooseAccountRequest, c26176a);
                if (objChooseAccount == objF) {
                    return objF;
                }
                ChooseAccountCommandExecutor<ACTION> chooseAccountCommandExecutor3 = chooseAccountCommandExecutor;
                chooseAccountCommand2 = chooseAccountCommand;
                i4 = i3;
                obj = objChooseAccount;
                chooseAccountCommandExecutor2 = chooseAccountCommandExecutor3;
                fail = (Result) obj;
                objValue = fail.value();
                if (objValue instanceof LoginChooseAccountErrorResponse) {
                    loginChooseAccountErrorResponse = (LoginChooseAccountErrorResponse) objValue;
                } else {
                    loginChooseAccountErrorResponse = null;
                }
                if (loginChooseAccountErrorResponse != null) {
                    error = loginChooseAccountErrorResponse.getError();
                } else {
                    error = null;
                }
                if (error instanceof ErrorProcessingRequest) {
                }
                transform = chooseAccountCommand2.getTransform();
            } else {
                transform = chooseAccountCommand.getTransform();
                fail = new Result.Fail(new TechnicalFailure(null, 1, null));
            }
            return transform.invoke(fail);
        }
        if (i6 == 1) {
            i4 = c26176a.f188310c;
            chooseAccountCommand2 = c26176a.f188309b;
            chooseAccountCommandExecutor2 = c26176a.f188308a;
            ResultKt.m150695b(obj);
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof LoginChooseAccountErrorResponse) {
                loginChooseAccountErrorResponse = (LoginChooseAccountErrorResponse) objValue;
            } else {
                loginChooseAccountErrorResponse = null;
            }
            if (loginChooseAccountErrorResponse != null) {
                error = loginChooseAccountErrorResponse.getError();
            } else {
                error = null;
            }
            if ((error instanceof ErrorProcessingRequest) || i4 >= 5) {
                transform = chooseAccountCommand2.getTransform();
            } else {
                Integer retryAfter = ((ErrorProcessingRequest) error).getRetryAfter();
                int iIntValue = retryAfter != null ? retryAfter.intValue() : 0;
                c26176a.f188308a = chooseAccountCommandExecutor2;
                c26176a.f188309b = chooseAccountCommand2;
                c26176a.f188310c = i4;
                c26176a.f188313f = 2;
                if (DelayKt.m158438b(iIntValue, c26176a) == objF) {
                    return objF;
                }
            }
            return transform.invoke(fail);
        }
        if (i6 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i4 = c26176a.f188310c;
        chooseAccountCommand2 = c26176a.f188309b;
        chooseAccountCommandExecutor2 = c26176a.f188308a;
        ResultKt.m150695b(obj);
        i3 = i4 + 1;
        chooseAccountCommand = chooseAccountCommand2;
        chooseAccountCommandExecutor = chooseAccountCommandExecutor2;
        if (i3 < 6) {
            LoginRepository loginRepository2 = chooseAccountCommandExecutor.loginApiRepository;
            String processId2 = chooseAccountCommand.getProcessId();
            LoginChooseAccountRequest loginChooseAccountRequest2 = new LoginChooseAccountRequest(chooseAccountCommand.getUid());
            c26176a.f188308a = chooseAccountCommandExecutor;
            c26176a.f188309b = chooseAccountCommand;
            c26176a.f188310c = i3;
            c26176a.f188313f = 1;
            objChooseAccount = loginRepository2.chooseAccount(processId2, loginChooseAccountRequest2, c26176a);
            if (objChooseAccount == objF) {
                return objF;
            }
            ChooseAccountCommandExecutor<ACTION> chooseAccountCommandExecutor4 = chooseAccountCommandExecutor;
            chooseAccountCommand2 = chooseAccountCommand;
            i4 = i3;
            obj = objChooseAccount;
            chooseAccountCommandExecutor2 = chooseAccountCommandExecutor4;
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof LoginChooseAccountErrorResponse) {
                loginChooseAccountErrorResponse = (LoginChooseAccountErrorResponse) objValue;
            } else {
                loginChooseAccountErrorResponse = null;
            }
            if (loginChooseAccountErrorResponse != null) {
                error = loginChooseAccountErrorResponse.getError();
            } else {
                error = null;
            }
            if (error instanceof ErrorProcessingRequest) {
            }
            transform = chooseAccountCommand2.getTransform();
        } else {
            transform = chooseAccountCommand.getTransform();
            fail = new Result.Fail(new TechnicalFailure(null, 1, null));
        }
        return transform.invoke(fail);
    }
}
