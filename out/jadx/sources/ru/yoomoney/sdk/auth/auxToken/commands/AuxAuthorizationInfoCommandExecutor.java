package ru.yoomoney.sdk.auth.auxToken.commands;

import com.google.api.Service;
import com.json.sdk.controller.InterfaceC14040f;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.YooMoneyAuth;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.account.AccountRepository;
import ru.yoomoney.sdk.auth.api.account.model.UserAccount;
import ru.yoomoney.sdk.auth.api.auxAuthorization.AuxAuthorizationRepository;
import ru.yoomoney.sdk.auth.api.model.ApplicationInfo;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ6\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f0\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bH\u0002J\u001f\u0010\u0011\u001a\u00028\u00002\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0014"}, m150671d2 = {"Lru/yoomoney/sdk/auth/auxToken/commands/AuxAuthorizationInfoCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/auxToken/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/auxToken/commands/AuxAuthorizationInfoCommand;", "auxAuthorizationRepository", "Lru/yoomoney/sdk/auth/api/auxAuthorization/AuxAuthorizationRepository;", "accountRepository", "Lru/yoomoney/sdk/auth/api/account/AccountRepository;", "(Lru/yoomoney/sdk/auth/api/auxAuthorization/AuxAuthorizationRepository;Lru/yoomoney/sdk/auth/api/account/AccountRepository;)V", "createResult", "Lru/yoomoney/sdk/auth/api/Result;", "Lkotlin/Pair;", "Lru/yoomoney/sdk/auth/api/account/model/UserAccount;", "Lru/yoomoney/sdk/auth/api/model/ApplicationInfo;", YooMoneyAuth.KEY_USER_ACCOUNT, "applicationInfo", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/auxToken/commands/AuxAuthorizationInfoCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AuxAuthorizationInfoCommandExecutor<ACTION> implements CommandExecutor<ACTION, AuxAuthorizationInfoCommand<ACTION>> {

    @NotNull
    private final AccountRepository accountRepository;

    @NotNull
    private final AuxAuthorizationRepository auxAuthorizationRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.auxToken.commands.AuxAuthorizationInfoCommandExecutor$a */
    /* JADX INFO: loaded from: classes5.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.auxToken.commands.AuxAuthorizationInfoCommandExecutor", m151441f = "AuxAuthorizationInfoCommand.kt", m151442l = {Service.MONITORING_FIELD_NUMBER}, m151443m = "execute")
    public static final class C26314a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public AuxAuthorizationInfoCommandExecutor f188766a;

        /* JADX INFO: renamed from: b */
        public AuxAuthorizationInfoCommand f188767b;

        /* JADX INFO: renamed from: c */
        public Result f188768c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f188769d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AuxAuthorizationInfoCommandExecutor<ACTION> f188770e;

        /* JADX INFO: renamed from: f */
        public int f188771f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26314a(AuxAuthorizationInfoCommandExecutor<ACTION> auxAuthorizationInfoCommandExecutor, Continuation<? super C26314a> continuation) {
            super(continuation);
            this.f188770e = auxAuthorizationInfoCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f188769d = obj;
            this.f188771f |= Integer.MIN_VALUE;
            return this.f188770e.execute((AuxAuthorizationInfoCommand) null, (Continuation) this);
        }
    }

    public AuxAuthorizationInfoCommandExecutor(@NotNull AuxAuthorizationRepository auxAuthorizationRepository, @NotNull AccountRepository accountRepository) {
        Intrinsics.m151744j(auxAuthorizationRepository, "auxAuthorizationRepository");
        Intrinsics.m151744j(accountRepository, "accountRepository");
        this.auxAuthorizationRepository = auxAuthorizationRepository;
        this.accountRepository = accountRepository;
    }

    private final Result<Pair<UserAccount, ApplicationInfo>> createResult(Result<UserAccount> userAccount, Result<ApplicationInfo> applicationInfo) {
        if (userAccount instanceof Result.Fail) {
            return new Result.Fail(((Result.Fail) userAccount).getValue());
        }
        if (applicationInfo instanceof Result.Fail) {
            return new Result.Fail(((Result.Fail) applicationInfo).getValue());
        }
        Intrinsics.m151742h(userAccount, "null cannot be cast to non-null type ru.yoomoney.sdk.auth.api.Result.Success<ru.yoomoney.sdk.auth.api.account.model.UserAccount>");
        Object value = ((Result.Success) userAccount).getValue();
        Intrinsics.m151742h(applicationInfo, "null cannot be cast to non-null type ru.yoomoney.sdk.auth.api.Result.Success<ru.yoomoney.sdk.auth.api.model.ApplicationInfo>");
        return new Result.Success(TuplesKt.m150704a(value, ((Result.Success) applicationInfo).getValue()));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.auth.auxToken.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull AuxAuthorizationInfoCommand<ACTION> auxAuthorizationInfoCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26314a c26314a;
        Result<ApplicationInfo> resultAuxAuthorizationInfo;
        Object objAccount;
        AuxAuthorizationInfoCommandExecutor<ACTION> auxAuthorizationInfoCommandExecutor;
        if (continuation instanceof C26314a) {
            c26314a = (C26314a) continuation;
            int i3 = c26314a.f188771f;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c26314a.f188771f = i3 - Integer.MIN_VALUE;
            } else {
                c26314a = new C26314a(this, continuation);
            }
        } else {
            c26314a = new C26314a(this, continuation);
        }
        Object obj = c26314a.f188769d;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c26314a.f188771f;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            resultAuxAuthorizationInfo = this.auxAuthorizationRepository.auxAuthorizationInfo(auxAuthorizationInfoCommand.getToken(), auxAuthorizationInfoCommand.getScopes(), auxAuthorizationInfoCommand.getAuthCenterClientId());
            AccountRepository accountRepository = this.accountRepository;
            String token = auxAuthorizationInfoCommand.getToken();
            c26314a.f188766a = this;
            c26314a.f188767b = auxAuthorizationInfoCommand;
            c26314a.f188768c = resultAuxAuthorizationInfo;
            c26314a.f188771f = 1;
            objAccount = accountRepository.account(token, c26314a);
            if (objAccount == objF) {
                return objF;
            }
            auxAuthorizationInfoCommandExecutor = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Result<ApplicationInfo> result = c26314a.f188768c;
            AuxAuthorizationInfoCommand<ACTION> auxAuthorizationInfoCommand2 = c26314a.f188767b;
            AuxAuthorizationInfoCommandExecutor<ACTION> auxAuthorizationInfoCommandExecutor2 = c26314a.f188766a;
            ResultKt.m150695b(obj);
            resultAuxAuthorizationInfo = result;
            auxAuthorizationInfoCommand = auxAuthorizationInfoCommand2;
            auxAuthorizationInfoCommandExecutor = auxAuthorizationInfoCommandExecutor2;
            objAccount = obj;
        }
        return auxAuthorizationInfoCommand.getTransform().invoke(auxAuthorizationInfoCommandExecutor.createResult((Result) objAccount, resultAuxAuthorizationInfo));
    }
}
