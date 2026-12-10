package ru.yoomoney.sdk.auth.yandexAcquire.webView.commands;

import com.google.protobuf.DescriptorProtos;
import com.json.sdk.controller.InterfaceC14040f;
import io.appmetrica.analytics.impl.C24020c9;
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
import ru.yoomoney.sdk.auth.api.migration.MigrationRepository;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSetYandexTokenErrorResponse;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSetYandexTokenRequest;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSetYandexTokenResponse;
import ru.yoomoney.sdk.auth.api.model.ErrorProcessingRequest;
import ru.yoomoney.sdk.auth.api.model.ProcessError;
import ru.yoomoney.sdk.auth.api.model.TechnicalFailure;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/yandexAcquire/webView/commands/SetYandexTokenCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/yandexAcquire/login/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/yandexAcquire/webView/commands/SetYandexTokenCommand;", "migrationRepository", "Lru/yoomoney/sdk/auth/api/migration/MigrationRepository;", "(Lru/yoomoney/sdk/auth/api/migration/MigrationRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/yandexAcquire/webView/commands/SetYandexTokenCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class SetYandexTokenCommandExecutor<ACTION> implements ru.yoomoney.sdk.auth.yandexAcquire.login.commands.CommandExecutor<ACTION, SetYandexTokenCommand<ACTION>> {

    @NotNull
    private final MigrationRepository migrationRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.yandexAcquire.webView.commands.SetYandexTokenCommandExecutor$a */
    /* JADX INFO: loaded from: classes7.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.yandexAcquire.webView.commands.SetYandexTokenCommandExecutor", m151441f = "YandexAcquireWebViewCommands.kt", m151442l = {DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER, C24020c9.f164484K}, m151443m = "execute")
    public static final class C26922a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public SetYandexTokenCommandExecutor f189642a;

        /* JADX INFO: renamed from: b */
        public SetYandexTokenCommand f189643b;

        /* JADX INFO: renamed from: c */
        public int f189644c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f189645d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SetYandexTokenCommandExecutor<ACTION> f189646e;

        /* JADX INFO: renamed from: f */
        public int f189647f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26922a(SetYandexTokenCommandExecutor<ACTION> setYandexTokenCommandExecutor, Continuation<? super C26922a> continuation) {
            super(continuation);
            this.f189646e = setYandexTokenCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189645d = obj;
            this.f189647f |= Integer.MIN_VALUE;
            return this.f189646e.execute((SetYandexTokenCommand) null, (Continuation) this);
        }
    }

    public SetYandexTokenCommandExecutor(@NotNull MigrationRepository migrationRepository) {
        Intrinsics.m151744j(migrationRepository, "migrationRepository");
        this.migrationRepository = migrationRepository;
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
    @Override // ru.yoomoney.sdk.auth.yandexAcquire.login.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull SetYandexTokenCommand<ACTION> setYandexTokenCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26922a c26922a;
        SetYandexTokenCommandExecutor<ACTION> setYandexTokenCommandExecutor;
        int i3;
        Result fail;
        Function1<Result<? extends MigrationSetYandexTokenResponse>, ACTION> transform;
        int i4;
        SetYandexTokenCommandExecutor<ACTION> setYandexTokenCommandExecutor2;
        SetYandexTokenCommand<ACTION> setYandexTokenCommand2;
        Object objValue;
        MigrationSetYandexTokenErrorResponse migrationSetYandexTokenErrorResponse;
        ProcessError error;
        Object yandexToken;
        if (continuation instanceof C26922a) {
            c26922a = (C26922a) continuation;
            int i5 = c26922a.f189647f;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c26922a.f189647f = i5 - Integer.MIN_VALUE;
            } else {
                c26922a = new C26922a(this, continuation);
            }
        } else {
            c26922a = new C26922a(this, continuation);
        }
        Object obj = c26922a.f189645d;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = c26922a.f189647f;
        if (i6 == 0) {
            ResultKt.m150695b(obj);
            setYandexTokenCommandExecutor = this;
            i3 = 1;
            if (i3 < 6) {
                MigrationRepository migrationRepository = setYandexTokenCommandExecutor.migrationRepository;
                String processId = setYandexTokenCommand.getProcessId();
                MigrationSetYandexTokenRequest migrationSetYandexTokenRequest = new MigrationSetYandexTokenRequest(setYandexTokenCommand.getToken());
                c26922a.f189642a = setYandexTokenCommandExecutor;
                c26922a.f189643b = setYandexTokenCommand;
                c26922a.f189644c = i3;
                c26922a.f189647f = 1;
                yandexToken = migrationRepository.setYandexToken(processId, migrationSetYandexTokenRequest, c26922a);
                if (yandexToken == objF) {
                    return objF;
                }
                SetYandexTokenCommandExecutor<ACTION> setYandexTokenCommandExecutor3 = setYandexTokenCommandExecutor;
                setYandexTokenCommand2 = setYandexTokenCommand;
                i4 = i3;
                obj = yandexToken;
                setYandexTokenCommandExecutor2 = setYandexTokenCommandExecutor3;
                fail = (Result) obj;
                objValue = fail.value();
                if (objValue instanceof MigrationSetYandexTokenErrorResponse) {
                    migrationSetYandexTokenErrorResponse = (MigrationSetYandexTokenErrorResponse) objValue;
                } else {
                    migrationSetYandexTokenErrorResponse = null;
                }
                if (migrationSetYandexTokenErrorResponse != null) {
                    error = migrationSetYandexTokenErrorResponse.getError();
                } else {
                    error = null;
                }
                if (error instanceof ErrorProcessingRequest) {
                }
                transform = setYandexTokenCommand2.getTransform();
            } else {
                transform = setYandexTokenCommand.getTransform();
                fail = new Result.Fail(new TechnicalFailure(null, 1, null));
            }
            return transform.invoke(fail);
        }
        if (i6 == 1) {
            i4 = c26922a.f189644c;
            setYandexTokenCommand2 = c26922a.f189643b;
            setYandexTokenCommandExecutor2 = c26922a.f189642a;
            ResultKt.m150695b(obj);
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof MigrationSetYandexTokenErrorResponse) {
                migrationSetYandexTokenErrorResponse = (MigrationSetYandexTokenErrorResponse) objValue;
            } else {
                migrationSetYandexTokenErrorResponse = null;
            }
            if (migrationSetYandexTokenErrorResponse != null) {
                error = migrationSetYandexTokenErrorResponse.getError();
            } else {
                error = null;
            }
            if ((error instanceof ErrorProcessingRequest) || i4 >= 5) {
                transform = setYandexTokenCommand2.getTransform();
            } else {
                Integer retryAfter = ((ErrorProcessingRequest) error).getRetryAfter();
                int iIntValue = retryAfter != null ? retryAfter.intValue() : 0;
                c26922a.f189642a = setYandexTokenCommandExecutor2;
                c26922a.f189643b = setYandexTokenCommand2;
                c26922a.f189644c = i4;
                c26922a.f189647f = 2;
                if (DelayKt.m158438b(iIntValue, c26922a) == objF) {
                    return objF;
                }
            }
            return transform.invoke(fail);
        }
        if (i6 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i4 = c26922a.f189644c;
        setYandexTokenCommand2 = c26922a.f189643b;
        setYandexTokenCommandExecutor2 = c26922a.f189642a;
        ResultKt.m150695b(obj);
        i3 = i4 + 1;
        setYandexTokenCommand = setYandexTokenCommand2;
        setYandexTokenCommandExecutor = setYandexTokenCommandExecutor2;
        if (i3 < 6) {
            MigrationRepository migrationRepository2 = setYandexTokenCommandExecutor.migrationRepository;
            String processId2 = setYandexTokenCommand.getProcessId();
            MigrationSetYandexTokenRequest migrationSetYandexTokenRequest2 = new MigrationSetYandexTokenRequest(setYandexTokenCommand.getToken());
            c26922a.f189642a = setYandexTokenCommandExecutor;
            c26922a.f189643b = setYandexTokenCommand;
            c26922a.f189644c = i3;
            c26922a.f189647f = 1;
            yandexToken = migrationRepository2.setYandexToken(processId2, migrationSetYandexTokenRequest2, c26922a);
            if (yandexToken == objF) {
                return objF;
            }
            SetYandexTokenCommandExecutor<ACTION> setYandexTokenCommandExecutor4 = setYandexTokenCommandExecutor;
            setYandexTokenCommand2 = setYandexTokenCommand;
            i4 = i3;
            obj = yandexToken;
            setYandexTokenCommandExecutor2 = setYandexTokenCommandExecutor4;
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof MigrationSetYandexTokenErrorResponse) {
                migrationSetYandexTokenErrorResponse = (MigrationSetYandexTokenErrorResponse) objValue;
            } else {
                migrationSetYandexTokenErrorResponse = null;
            }
            if (migrationSetYandexTokenErrorResponse != null) {
                error = migrationSetYandexTokenErrorResponse.getError();
            } else {
                error = null;
            }
            if (error instanceof ErrorProcessingRequest) {
            }
            transform = setYandexTokenCommand2.getTransform();
        } else {
            transform = setYandexTokenCommand.getTransform();
            fail = new Result.Fail(new TechnicalFailure(null, 1, null));
        }
        return transform.invoke(fail);
    }
}
