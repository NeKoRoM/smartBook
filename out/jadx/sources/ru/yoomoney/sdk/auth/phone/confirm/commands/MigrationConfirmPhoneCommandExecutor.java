package ru.yoomoney.sdk.auth.phone.confirm.commands;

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
import ru.yoomoney.sdk.auth.api.migration.MigrationRepository;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationConfirmPhoneErrorResponse;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationConfirmPhoneRequest;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationConfirmPhoneResponse;
import ru.yoomoney.sdk.auth.api.model.ErrorProcessingRequest;
import ru.yoomoney.sdk.auth.api.model.ProcessError;
import ru.yoomoney.sdk.auth.api.model.TechnicalFailure;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/confirm/commands/MigrationConfirmPhoneCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/phone/confirm/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/phone/confirm/commands/MigrationConfirmPhoneCommand;", "migrationRepository", "Lru/yoomoney/sdk/auth/api/migration/MigrationRepository;", "(Lru/yoomoney/sdk/auth/api/migration/MigrationRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/phone/confirm/commands/MigrationConfirmPhoneCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class MigrationConfirmPhoneCommandExecutor<ACTION> implements CommandExecutor<ACTION, MigrationConfirmPhoneCommand<ACTION>> {

    @NotNull
    private final MigrationRepository migrationRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.confirm.commands.MigrationConfirmPhoneCommandExecutor$a */
    /* JADX INFO: loaded from: classes6.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.phone.confirm.commands.MigrationConfirmPhoneCommandExecutor", m151441f = "PhoneConfirmCommands.kt", m151442l = {156, 163}, m151443m = "execute")
    public static final class C26677a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public MigrationConfirmPhoneCommandExecutor f189351a;

        /* JADX INFO: renamed from: b */
        public MigrationConfirmPhoneCommand f189352b;

        /* JADX INFO: renamed from: c */
        public int f189353c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f189354d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ MigrationConfirmPhoneCommandExecutor<ACTION> f189355e;

        /* JADX INFO: renamed from: f */
        public int f189356f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26677a(MigrationConfirmPhoneCommandExecutor<ACTION> migrationConfirmPhoneCommandExecutor, Continuation<? super C26677a> continuation) {
            super(continuation);
            this.f189355e = migrationConfirmPhoneCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189354d = obj;
            this.f189356f |= Integer.MIN_VALUE;
            return this.f189355e.execute((MigrationConfirmPhoneCommand) null, (Continuation) this);
        }
    }

    public MigrationConfirmPhoneCommandExecutor(@NotNull MigrationRepository migrationRepository) {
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
    @Override // ru.yoomoney.sdk.auth.phone.confirm.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull MigrationConfirmPhoneCommand<ACTION> migrationConfirmPhoneCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26677a c26677a;
        MigrationConfirmPhoneCommandExecutor<ACTION> migrationConfirmPhoneCommandExecutor;
        int i3;
        Result fail;
        Function1<Result<? extends MigrationConfirmPhoneResponse>, ACTION> transform;
        int i4;
        MigrationConfirmPhoneCommandExecutor<ACTION> migrationConfirmPhoneCommandExecutor2;
        MigrationConfirmPhoneCommand<ACTION> migrationConfirmPhoneCommand2;
        Object objValue;
        MigrationConfirmPhoneErrorResponse migrationConfirmPhoneErrorResponse;
        ProcessError error;
        Object objConfirmPhone;
        if (continuation instanceof C26677a) {
            c26677a = (C26677a) continuation;
            int i5 = c26677a.f189356f;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c26677a.f189356f = i5 - Integer.MIN_VALUE;
            } else {
                c26677a = new C26677a(this, continuation);
            }
        } else {
            c26677a = new C26677a(this, continuation);
        }
        Object obj = c26677a.f189354d;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = c26677a.f189356f;
        if (i6 == 0) {
            ResultKt.m150695b(obj);
            migrationConfirmPhoneCommandExecutor = this;
            i3 = 1;
            if (i3 < 6) {
                MigrationRepository migrationRepository = migrationConfirmPhoneCommandExecutor.migrationRepository;
                String processId = migrationConfirmPhoneCommand.getProcessId();
                MigrationConfirmPhoneRequest migrationConfirmPhoneRequest = new MigrationConfirmPhoneRequest(migrationConfirmPhoneCommand.getCode());
                c26677a.f189351a = migrationConfirmPhoneCommandExecutor;
                c26677a.f189352b = migrationConfirmPhoneCommand;
                c26677a.f189353c = i3;
                c26677a.f189356f = 1;
                objConfirmPhone = migrationRepository.confirmPhone(processId, migrationConfirmPhoneRequest, c26677a);
                if (objConfirmPhone == objF) {
                    return objF;
                }
                MigrationConfirmPhoneCommandExecutor<ACTION> migrationConfirmPhoneCommandExecutor3 = migrationConfirmPhoneCommandExecutor;
                migrationConfirmPhoneCommand2 = migrationConfirmPhoneCommand;
                i4 = i3;
                obj = objConfirmPhone;
                migrationConfirmPhoneCommandExecutor2 = migrationConfirmPhoneCommandExecutor3;
                fail = (Result) obj;
                objValue = fail.value();
                if (objValue instanceof MigrationConfirmPhoneErrorResponse) {
                    migrationConfirmPhoneErrorResponse = (MigrationConfirmPhoneErrorResponse) objValue;
                } else {
                    migrationConfirmPhoneErrorResponse = null;
                }
                if (migrationConfirmPhoneErrorResponse != null) {
                    error = migrationConfirmPhoneErrorResponse.getError();
                } else {
                    error = null;
                }
                if (error instanceof ErrorProcessingRequest) {
                }
                transform = migrationConfirmPhoneCommand2.getTransform();
            } else {
                transform = migrationConfirmPhoneCommand.getTransform();
                fail = new Result.Fail(new TechnicalFailure(null, 1, null));
            }
            return transform.invoke(fail);
        }
        if (i6 == 1) {
            i4 = c26677a.f189353c;
            migrationConfirmPhoneCommand2 = c26677a.f189352b;
            migrationConfirmPhoneCommandExecutor2 = c26677a.f189351a;
            ResultKt.m150695b(obj);
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof MigrationConfirmPhoneErrorResponse) {
                migrationConfirmPhoneErrorResponse = (MigrationConfirmPhoneErrorResponse) objValue;
            } else {
                migrationConfirmPhoneErrorResponse = null;
            }
            if (migrationConfirmPhoneErrorResponse != null) {
                error = migrationConfirmPhoneErrorResponse.getError();
            } else {
                error = null;
            }
            if ((error instanceof ErrorProcessingRequest) || i4 >= 5) {
                transform = migrationConfirmPhoneCommand2.getTransform();
            } else {
                Integer retryAfter = ((ErrorProcessingRequest) error).getRetryAfter();
                int iIntValue = retryAfter != null ? retryAfter.intValue() : 0;
                c26677a.f189351a = migrationConfirmPhoneCommandExecutor2;
                c26677a.f189352b = migrationConfirmPhoneCommand2;
                c26677a.f189353c = i4;
                c26677a.f189356f = 2;
                if (DelayKt.m158438b(iIntValue, c26677a) == objF) {
                    return objF;
                }
            }
            return transform.invoke(fail);
        }
        if (i6 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i4 = c26677a.f189353c;
        migrationConfirmPhoneCommand2 = c26677a.f189352b;
        migrationConfirmPhoneCommandExecutor2 = c26677a.f189351a;
        ResultKt.m150695b(obj);
        i3 = i4 + 1;
        migrationConfirmPhoneCommand = migrationConfirmPhoneCommand2;
        migrationConfirmPhoneCommandExecutor = migrationConfirmPhoneCommandExecutor2;
        if (i3 < 6) {
            MigrationRepository migrationRepository2 = migrationConfirmPhoneCommandExecutor.migrationRepository;
            String processId2 = migrationConfirmPhoneCommand.getProcessId();
            MigrationConfirmPhoneRequest migrationConfirmPhoneRequest2 = new MigrationConfirmPhoneRequest(migrationConfirmPhoneCommand.getCode());
            c26677a.f189351a = migrationConfirmPhoneCommandExecutor;
            c26677a.f189352b = migrationConfirmPhoneCommand;
            c26677a.f189353c = i3;
            c26677a.f189356f = 1;
            objConfirmPhone = migrationRepository2.confirmPhone(processId2, migrationConfirmPhoneRequest2, c26677a);
            if (objConfirmPhone == objF) {
                return objF;
            }
            MigrationConfirmPhoneCommandExecutor<ACTION> migrationConfirmPhoneCommandExecutor4 = migrationConfirmPhoneCommandExecutor;
            migrationConfirmPhoneCommand2 = migrationConfirmPhoneCommand;
            i4 = i3;
            obj = objConfirmPhone;
            migrationConfirmPhoneCommandExecutor2 = migrationConfirmPhoneCommandExecutor4;
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof MigrationConfirmPhoneErrorResponse) {
                migrationConfirmPhoneErrorResponse = (MigrationConfirmPhoneErrorResponse) objValue;
            } else {
                migrationConfirmPhoneErrorResponse = null;
            }
            if (migrationConfirmPhoneErrorResponse != null) {
                error = migrationConfirmPhoneErrorResponse.getError();
            } else {
                error = null;
            }
            if (error instanceof ErrorProcessingRequest) {
            }
            transform = migrationConfirmPhoneCommand2.getTransform();
        } else {
            transform = migrationConfirmPhoneCommand.getTransform();
            fail = new Result.Fail(new TechnicalFailure(null, 1, null));
        }
        return transform.invoke(fail);
    }
}
