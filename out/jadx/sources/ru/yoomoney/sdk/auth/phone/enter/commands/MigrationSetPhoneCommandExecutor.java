package ru.yoomoney.sdk.auth.phone.enter.commands;

import com.json.mediationsdk.utils.IronSourceConstants;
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
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSetPhoneErrorResponse;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSetPhoneRawRequest;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSetPhoneResponse;
import ru.yoomoney.sdk.auth.api.model.ErrorProcessingRequest;
import ru.yoomoney.sdk.auth.api.model.ProcessError;
import ru.yoomoney.sdk.auth.api.model.TechnicalFailure;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/enter/commands/MigrationSetPhoneCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/phone/enter/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/phone/enter/commands/MigrationSetPhoneCommand;", "migrationRepository", "Lru/yoomoney/sdk/auth/api/migration/MigrationRepository;", "(Lru/yoomoney/sdk/auth/api/migration/MigrationRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/phone/enter/commands/MigrationSetPhoneCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class MigrationSetPhoneCommandExecutor<ACTION> implements CommandExecutor<ACTION, MigrationSetPhoneCommand<ACTION>> {

    @NotNull
    private final MigrationRepository migrationRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.enter.commands.MigrationSetPhoneCommandExecutor$a */
    /* JADX INFO: loaded from: classes13.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.phone.enter.commands.MigrationSetPhoneCommandExecutor", m151441f = "PhoneEnterCommands.kt", m151442l = {76, IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT}, m151443m = "execute")
    public static final class C26725a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public MigrationSetPhoneCommandExecutor f189414a;

        /* JADX INFO: renamed from: b */
        public MigrationSetPhoneCommand f189415b;

        /* JADX INFO: renamed from: c */
        public MigrationSetPhoneRawRequest f189416c;

        /* JADX INFO: renamed from: d */
        public int f189417d;

        /* JADX INFO: renamed from: e */
        public /* synthetic */ Object f189418e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ MigrationSetPhoneCommandExecutor<ACTION> f189419f;

        /* JADX INFO: renamed from: g */
        public int f189420g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26725a(MigrationSetPhoneCommandExecutor<ACTION> migrationSetPhoneCommandExecutor, Continuation<? super C26725a> continuation) {
            super(continuation);
            this.f189419f = migrationSetPhoneCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189418e = obj;
            this.f189420g |= Integer.MIN_VALUE;
            return this.f189419f.execute((MigrationSetPhoneCommand) null, (Continuation) this);
        }
    }

    public MigrationSetPhoneCommandExecutor(@NotNull MigrationRepository migrationRepository) {
        Intrinsics.m151744j(migrationRepository, "migrationRepository");
        this.migrationRepository = migrationRepository;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0064  */
    /* JADX WARN: Code duplicated, block: B:22:0x007a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x007b  */
    /* JADX WARN: Code duplicated, block: B:26:0x008b  */
    /* JADX WARN: Code duplicated, block: B:27:0x008e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0091  */
    /* JADX WARN: Code duplicated, block: B:30:0x0096  */
    /* JADX WARN: Code duplicated, block: B:33:0x009b  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00bb -> B:13:0x0034). Please report as a decompilation issue!!! */
    @Override // ru.yoomoney.sdk.auth.phone.enter.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull MigrationSetPhoneCommand<ACTION> migrationSetPhoneCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26725a c26725a;
        MigrationSetPhoneRawRequest migrationSetPhoneRawRequest;
        MigrationSetPhoneCommandExecutor<ACTION> migrationSetPhoneCommandExecutor;
        int i3;
        Result fail;
        Function1<Result<? extends MigrationSetPhoneResponse>, ACTION> transform;
        int i4;
        MigrationSetPhoneCommandExecutor<ACTION> migrationSetPhoneCommandExecutor2;
        MigrationSetPhoneCommand<ACTION> migrationSetPhoneCommand2;
        MigrationSetPhoneRawRequest migrationSetPhoneRawRequest2;
        Object objValue;
        MigrationSetPhoneErrorResponse migrationSetPhoneErrorResponse;
        ProcessError error;
        Object phone;
        if (continuation instanceof C26725a) {
            c26725a = (C26725a) continuation;
            int i5 = c26725a.f189420g;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c26725a.f189420g = i5 - Integer.MIN_VALUE;
            } else {
                c26725a = new C26725a(this, continuation);
            }
        } else {
            c26725a = new C26725a(this, continuation);
        }
        Object obj = c26725a.f189418e;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = c26725a.f189420g;
        if (i6 == 0) {
            ResultKt.m150695b(obj);
            migrationSetPhoneRawRequest = new MigrationSetPhoneRawRequest(migrationSetPhoneCommand.getPhone(), migrationSetPhoneCommand.getSelectedCountry().getCountryCode());
            migrationSetPhoneCommandExecutor = this;
            i3 = 1;
            if (i3 < 6) {
                MigrationRepository migrationRepository = migrationSetPhoneCommandExecutor.migrationRepository;
                String processId = migrationSetPhoneCommand.getProcessId();
                c26725a.f189414a = migrationSetPhoneCommandExecutor;
                c26725a.f189415b = migrationSetPhoneCommand;
                c26725a.f189416c = migrationSetPhoneRawRequest;
                c26725a.f189417d = i3;
                c26725a.f189420g = 1;
                phone = migrationRepository.setPhone(processId, migrationSetPhoneRawRequest, c26725a);
                if (phone == objF) {
                    return objF;
                }
                MigrationSetPhoneCommandExecutor<ACTION> migrationSetPhoneCommandExecutor3 = migrationSetPhoneCommandExecutor;
                migrationSetPhoneCommand2 = migrationSetPhoneCommand;
                i4 = i3;
                migrationSetPhoneRawRequest2 = migrationSetPhoneRawRequest;
                obj = phone;
                migrationSetPhoneCommandExecutor2 = migrationSetPhoneCommandExecutor3;
                fail = (Result) obj;
                objValue = fail.value();
                if (objValue instanceof MigrationSetPhoneErrorResponse) {
                    migrationSetPhoneErrorResponse = (MigrationSetPhoneErrorResponse) objValue;
                } else {
                    migrationSetPhoneErrorResponse = null;
                }
                if (migrationSetPhoneErrorResponse != null) {
                    error = migrationSetPhoneErrorResponse.getError();
                } else {
                    error = null;
                }
                if (error instanceof ErrorProcessingRequest) {
                }
                transform = migrationSetPhoneCommand2.getTransform();
            } else {
                transform = migrationSetPhoneCommand.getTransform();
                fail = new Result.Fail(new TechnicalFailure(null, 1, null));
            }
            return transform.invoke(fail);
        }
        if (i6 == 1) {
            i4 = c26725a.f189417d;
            migrationSetPhoneRawRequest2 = c26725a.f189416c;
            migrationSetPhoneCommand2 = c26725a.f189415b;
            migrationSetPhoneCommandExecutor2 = c26725a.f189414a;
            ResultKt.m150695b(obj);
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof MigrationSetPhoneErrorResponse) {
                migrationSetPhoneErrorResponse = (MigrationSetPhoneErrorResponse) objValue;
            } else {
                migrationSetPhoneErrorResponse = null;
            }
            if (migrationSetPhoneErrorResponse != null) {
                error = migrationSetPhoneErrorResponse.getError();
            } else {
                error = null;
            }
            if ((error instanceof ErrorProcessingRequest) || i4 >= 5) {
                transform = migrationSetPhoneCommand2.getTransform();
            } else {
                Integer retryAfter = ((ErrorProcessingRequest) error).getRetryAfter();
                int iIntValue = retryAfter != null ? retryAfter.intValue() : 0;
                c26725a.f189414a = migrationSetPhoneCommandExecutor2;
                c26725a.f189415b = migrationSetPhoneCommand2;
                c26725a.f189416c = migrationSetPhoneRawRequest2;
                c26725a.f189417d = i4;
                c26725a.f189420g = 2;
                if (DelayKt.m158438b(iIntValue, c26725a) == objF) {
                    return objF;
                }
            }
            return transform.invoke(fail);
        }
        if (i6 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i4 = c26725a.f189417d;
        migrationSetPhoneRawRequest2 = c26725a.f189416c;
        migrationSetPhoneCommand2 = c26725a.f189415b;
        migrationSetPhoneCommandExecutor2 = c26725a.f189414a;
        ResultKt.m150695b(obj);
        migrationSetPhoneRawRequest = migrationSetPhoneRawRequest2;
        i3 = i4 + 1;
        migrationSetPhoneCommand = migrationSetPhoneCommand2;
        migrationSetPhoneCommandExecutor = migrationSetPhoneCommandExecutor2;
        if (i3 < 6) {
            MigrationRepository migrationRepository2 = migrationSetPhoneCommandExecutor.migrationRepository;
            String processId2 = migrationSetPhoneCommand.getProcessId();
            c26725a.f189414a = migrationSetPhoneCommandExecutor;
            c26725a.f189415b = migrationSetPhoneCommand;
            c26725a.f189416c = migrationSetPhoneRawRequest;
            c26725a.f189417d = i3;
            c26725a.f189420g = 1;
            phone = migrationRepository2.setPhone(processId2, migrationSetPhoneRawRequest, c26725a);
            if (phone == objF) {
                return objF;
            }
            MigrationSetPhoneCommandExecutor<ACTION> migrationSetPhoneCommandExecutor4 = migrationSetPhoneCommandExecutor;
            migrationSetPhoneCommand2 = migrationSetPhoneCommand;
            i4 = i3;
            migrationSetPhoneRawRequest2 = migrationSetPhoneRawRequest;
            obj = phone;
            migrationSetPhoneCommandExecutor2 = migrationSetPhoneCommandExecutor4;
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof MigrationSetPhoneErrorResponse) {
                migrationSetPhoneErrorResponse = (MigrationSetPhoneErrorResponse) objValue;
            } else {
                migrationSetPhoneErrorResponse = null;
            }
            if (migrationSetPhoneErrorResponse != null) {
                error = migrationSetPhoneErrorResponse.getError();
            } else {
                error = null;
            }
            if (error instanceof ErrorProcessingRequest) {
            }
            transform = migrationSetPhoneCommand2.getTransform();
        } else {
            transform = migrationSetPhoneCommand.getTransform();
            fail = new Result.Fail(new TechnicalFailure(null, 1, null));
        }
        return transform.invoke(fail);
    }
}
