package ru.yoomoney.sdk.auth.email.select.commands;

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
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSetEmailErrorResponse;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSetEmailResponse;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSetEmailSuggestionRequest;
import ru.yoomoney.sdk.auth.api.model.ErrorProcessingRequest;
import ru.yoomoney.sdk.auth.api.model.ProcessError;
import ru.yoomoney.sdk.auth.api.model.TechnicalFailure;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/email/select/commands/MigrationEmailSelectCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/email/select/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/email/select/commands/MigrationEmailSelectCommand;", "migrationRepository", "Lru/yoomoney/sdk/auth/api/migration/MigrationRepository;", "(Lru/yoomoney/sdk/auth/api/migration/MigrationRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/email/select/commands/MigrationEmailSelectCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class MigrationEmailSelectCommandExecutor<ACTION> implements CommandExecutor<ACTION, MigrationEmailSelectCommand<ACTION>> {

    @NotNull
    private final MigrationRepository migrationRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.select.commands.MigrationEmailSelectCommandExecutor$a */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.email.select.commands.MigrationEmailSelectCommandExecutor", m151441f = "EmailSelectCommands.kt", m151442l = {DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER, C24020c9.f164484K}, m151443m = "execute")
    public static final class C26420a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public MigrationEmailSelectCommandExecutor f188938a;

        /* JADX INFO: renamed from: b */
        public MigrationEmailSelectCommand f188939b;

        /* JADX INFO: renamed from: c */
        public int f188940c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f188941d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ MigrationEmailSelectCommandExecutor<ACTION> f188942e;

        /* JADX INFO: renamed from: f */
        public int f188943f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26420a(MigrationEmailSelectCommandExecutor<ACTION> migrationEmailSelectCommandExecutor, Continuation<? super C26420a> continuation) {
            super(continuation);
            this.f188942e = migrationEmailSelectCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f188941d = obj;
            this.f188943f |= Integer.MIN_VALUE;
            return this.f188942e.execute((MigrationEmailSelectCommand) null, (Continuation) this);
        }
    }

    public MigrationEmailSelectCommandExecutor(@NotNull MigrationRepository migrationRepository) {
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
    @Override // ru.yoomoney.sdk.auth.email.select.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull MigrationEmailSelectCommand<ACTION> migrationEmailSelectCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26420a c26420a;
        MigrationEmailSelectCommandExecutor<ACTION> migrationEmailSelectCommandExecutor;
        int i3;
        Result fail;
        Function1<Result<? extends MigrationSetEmailResponse>, ACTION> transform;
        int i4;
        MigrationEmailSelectCommandExecutor<ACTION> migrationEmailSelectCommandExecutor2;
        MigrationEmailSelectCommand<ACTION> migrationEmailSelectCommand2;
        Object objValue;
        MigrationSetEmailErrorResponse migrationSetEmailErrorResponse;
        ProcessError error;
        Object email;
        if (continuation instanceof C26420a) {
            c26420a = (C26420a) continuation;
            int i5 = c26420a.f188943f;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c26420a.f188943f = i5 - Integer.MIN_VALUE;
            } else {
                c26420a = new C26420a(this, continuation);
            }
        } else {
            c26420a = new C26420a(this, continuation);
        }
        Object obj = c26420a.f188941d;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = c26420a.f188943f;
        if (i6 == 0) {
            ResultKt.m150695b(obj);
            migrationEmailSelectCommandExecutor = this;
            i3 = 1;
            if (i3 < 6) {
                MigrationRepository migrationRepository = migrationEmailSelectCommandExecutor.migrationRepository;
                String processId = migrationEmailSelectCommand.getProcessId();
                MigrationSetEmailSuggestionRequest migrationSetEmailSuggestionRequest = new MigrationSetEmailSuggestionRequest(migrationEmailSelectCommand.getId());
                c26420a.f188938a = migrationEmailSelectCommandExecutor;
                c26420a.f188939b = migrationEmailSelectCommand;
                c26420a.f188940c = i3;
                c26420a.f188943f = 1;
                email = migrationRepository.setEmail(processId, migrationSetEmailSuggestionRequest, c26420a);
                if (email == objF) {
                    return objF;
                }
                MigrationEmailSelectCommandExecutor<ACTION> migrationEmailSelectCommandExecutor3 = migrationEmailSelectCommandExecutor;
                migrationEmailSelectCommand2 = migrationEmailSelectCommand;
                i4 = i3;
                obj = email;
                migrationEmailSelectCommandExecutor2 = migrationEmailSelectCommandExecutor3;
                fail = (Result) obj;
                objValue = fail.value();
                if (objValue instanceof MigrationSetEmailErrorResponse) {
                    migrationSetEmailErrorResponse = (MigrationSetEmailErrorResponse) objValue;
                } else {
                    migrationSetEmailErrorResponse = null;
                }
                if (migrationSetEmailErrorResponse != null) {
                    error = migrationSetEmailErrorResponse.getError();
                } else {
                    error = null;
                }
                if (error instanceof ErrorProcessingRequest) {
                }
                transform = migrationEmailSelectCommand2.getTransform();
            } else {
                transform = migrationEmailSelectCommand.getTransform();
                fail = new Result.Fail(new TechnicalFailure(null, 1, null));
            }
            return transform.invoke(fail);
        }
        if (i6 == 1) {
            i4 = c26420a.f188940c;
            migrationEmailSelectCommand2 = c26420a.f188939b;
            migrationEmailSelectCommandExecutor2 = c26420a.f188938a;
            ResultKt.m150695b(obj);
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof MigrationSetEmailErrorResponse) {
                migrationSetEmailErrorResponse = (MigrationSetEmailErrorResponse) objValue;
            } else {
                migrationSetEmailErrorResponse = null;
            }
            if (migrationSetEmailErrorResponse != null) {
                error = migrationSetEmailErrorResponse.getError();
            } else {
                error = null;
            }
            if ((error instanceof ErrorProcessingRequest) || i4 >= 5) {
                transform = migrationEmailSelectCommand2.getTransform();
            } else {
                Integer retryAfter = ((ErrorProcessingRequest) error).getRetryAfter();
                int iIntValue = retryAfter != null ? retryAfter.intValue() : 0;
                c26420a.f188938a = migrationEmailSelectCommandExecutor2;
                c26420a.f188939b = migrationEmailSelectCommand2;
                c26420a.f188940c = i4;
                c26420a.f188943f = 2;
                if (DelayKt.m158438b(iIntValue, c26420a) == objF) {
                    return objF;
                }
            }
            return transform.invoke(fail);
        }
        if (i6 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i4 = c26420a.f188940c;
        migrationEmailSelectCommand2 = c26420a.f188939b;
        migrationEmailSelectCommandExecutor2 = c26420a.f188938a;
        ResultKt.m150695b(obj);
        i3 = i4 + 1;
        migrationEmailSelectCommand = migrationEmailSelectCommand2;
        migrationEmailSelectCommandExecutor = migrationEmailSelectCommandExecutor2;
        if (i3 < 6) {
            MigrationRepository migrationRepository2 = migrationEmailSelectCommandExecutor.migrationRepository;
            String processId2 = migrationEmailSelectCommand.getProcessId();
            MigrationSetEmailSuggestionRequest migrationSetEmailSuggestionRequest2 = new MigrationSetEmailSuggestionRequest(migrationEmailSelectCommand.getId());
            c26420a.f188938a = migrationEmailSelectCommandExecutor;
            c26420a.f188939b = migrationEmailSelectCommand;
            c26420a.f188940c = i3;
            c26420a.f188943f = 1;
            email = migrationRepository2.setEmail(processId2, migrationSetEmailSuggestionRequest2, c26420a);
            if (email == objF) {
                return objF;
            }
            MigrationEmailSelectCommandExecutor<ACTION> migrationEmailSelectCommandExecutor4 = migrationEmailSelectCommandExecutor;
            migrationEmailSelectCommand2 = migrationEmailSelectCommand;
            i4 = i3;
            obj = email;
            migrationEmailSelectCommandExecutor2 = migrationEmailSelectCommandExecutor4;
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof MigrationSetEmailErrorResponse) {
                migrationSetEmailErrorResponse = (MigrationSetEmailErrorResponse) objValue;
            } else {
                migrationSetEmailErrorResponse = null;
            }
            if (migrationSetEmailErrorResponse != null) {
                error = migrationSetEmailErrorResponse.getError();
            } else {
                error = null;
            }
            if (error instanceof ErrorProcessingRequest) {
            }
            transform = migrationEmailSelectCommand2.getTransform();
        } else {
            transform = migrationEmailSelectCommand.getTransform();
            fail = new Result.Fail(new TechnicalFailure(null, 1, null));
        }
        return transform.invoke(fail);
    }
}
