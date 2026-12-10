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
import ru.yoomoney.sdk.auth.api.account.phoneChange.PhoneChangeRepository;
import ru.yoomoney.sdk.auth.api.account.phoneChange.method.PhoneChangeConfirmPhoneErrorResponse;
import ru.yoomoney.sdk.auth.api.account.phoneChange.method.PhoneChangeConfirmPhoneRequest;
import ru.yoomoney.sdk.auth.api.account.phoneChange.method.PhoneChangeConfirmPhoneResponse;
import ru.yoomoney.sdk.auth.api.model.ErrorProcessingRequest;
import ru.yoomoney.sdk.auth.api.model.ProcessError;
import ru.yoomoney.sdk.auth.api.model.TechnicalFailure;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/confirm/commands/ChangePhoneConfirmPhoneCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/phone/confirm/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/phone/confirm/commands/ChangePhoneConfirmPhoneCommand;", "phoneChangeRepository", "Lru/yoomoney/sdk/auth/api/account/phoneChange/PhoneChangeRepository;", "(Lru/yoomoney/sdk/auth/api/account/phoneChange/PhoneChangeRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/phone/confirm/commands/ChangePhoneConfirmPhoneCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ChangePhoneConfirmPhoneCommandExecutor<ACTION> implements CommandExecutor<ACTION, ChangePhoneConfirmPhoneCommand<ACTION>> {

    @NotNull
    private final PhoneChangeRepository phoneChangeRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.confirm.commands.ChangePhoneConfirmPhoneCommandExecutor$a */
    /* JADX INFO: loaded from: classes4.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.phone.confirm.commands.ChangePhoneConfirmPhoneCommandExecutor", m151441f = "PhoneConfirmCommands.kt", m151442l = {277, 284}, m151443m = "execute")
    public static final class C26670a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public ChangePhoneConfirmPhoneCommandExecutor f189313a;

        /* JADX INFO: renamed from: b */
        public ChangePhoneConfirmPhoneCommand f189314b;

        /* JADX INFO: renamed from: c */
        public int f189315c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f189316d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ChangePhoneConfirmPhoneCommandExecutor<ACTION> f189317e;

        /* JADX INFO: renamed from: f */
        public int f189318f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26670a(ChangePhoneConfirmPhoneCommandExecutor<ACTION> changePhoneConfirmPhoneCommandExecutor, Continuation<? super C26670a> continuation) {
            super(continuation);
            this.f189317e = changePhoneConfirmPhoneCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189316d = obj;
            this.f189318f |= Integer.MIN_VALUE;
            return this.f189317e.execute((ChangePhoneConfirmPhoneCommand) null, (Continuation) this);
        }
    }

    public ChangePhoneConfirmPhoneCommandExecutor(@NotNull PhoneChangeRepository phoneChangeRepository) {
        Intrinsics.m151744j(phoneChangeRepository, "phoneChangeRepository");
        this.phoneChangeRepository = phoneChangeRepository;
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
    public Object execute(@NotNull ChangePhoneConfirmPhoneCommand<ACTION> changePhoneConfirmPhoneCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26670a c26670a;
        ChangePhoneConfirmPhoneCommandExecutor<ACTION> changePhoneConfirmPhoneCommandExecutor;
        int i3;
        Result fail;
        Function1<Result<? extends PhoneChangeConfirmPhoneResponse>, ACTION> transform;
        int i4;
        ChangePhoneConfirmPhoneCommandExecutor<ACTION> changePhoneConfirmPhoneCommandExecutor2;
        ChangePhoneConfirmPhoneCommand<ACTION> changePhoneConfirmPhoneCommand2;
        Object objValue;
        PhoneChangeConfirmPhoneErrorResponse phoneChangeConfirmPhoneErrorResponse;
        ProcessError error;
        Object objConfirmPhone;
        if (continuation instanceof C26670a) {
            c26670a = (C26670a) continuation;
            int i5 = c26670a.f189318f;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c26670a.f189318f = i5 - Integer.MIN_VALUE;
            } else {
                c26670a = new C26670a(this, continuation);
            }
        } else {
            c26670a = new C26670a(this, continuation);
        }
        Object obj = c26670a.f189316d;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = c26670a.f189318f;
        if (i6 == 0) {
            ResultKt.m150695b(obj);
            changePhoneConfirmPhoneCommandExecutor = this;
            i3 = 1;
            if (i3 < 6) {
                PhoneChangeRepository phoneChangeRepository = changePhoneConfirmPhoneCommandExecutor.phoneChangeRepository;
                String processId = changePhoneConfirmPhoneCommand.getProcessId();
                PhoneChangeConfirmPhoneRequest phoneChangeConfirmPhoneRequest = new PhoneChangeConfirmPhoneRequest(changePhoneConfirmPhoneCommand.getCode());
                c26670a.f189313a = changePhoneConfirmPhoneCommandExecutor;
                c26670a.f189314b = changePhoneConfirmPhoneCommand;
                c26670a.f189315c = i3;
                c26670a.f189318f = 1;
                objConfirmPhone = phoneChangeRepository.confirmPhone(processId, phoneChangeConfirmPhoneRequest, c26670a);
                if (objConfirmPhone == objF) {
                    return objF;
                }
                ChangePhoneConfirmPhoneCommandExecutor<ACTION> changePhoneConfirmPhoneCommandExecutor3 = changePhoneConfirmPhoneCommandExecutor;
                changePhoneConfirmPhoneCommand2 = changePhoneConfirmPhoneCommand;
                i4 = i3;
                obj = objConfirmPhone;
                changePhoneConfirmPhoneCommandExecutor2 = changePhoneConfirmPhoneCommandExecutor3;
                fail = (Result) obj;
                objValue = fail.value();
                if (objValue instanceof PhoneChangeConfirmPhoneErrorResponse) {
                    phoneChangeConfirmPhoneErrorResponse = (PhoneChangeConfirmPhoneErrorResponse) objValue;
                } else {
                    phoneChangeConfirmPhoneErrorResponse = null;
                }
                if (phoneChangeConfirmPhoneErrorResponse != null) {
                    error = phoneChangeConfirmPhoneErrorResponse.getError();
                } else {
                    error = null;
                }
                if (error instanceof ErrorProcessingRequest) {
                }
                transform = changePhoneConfirmPhoneCommand2.getTransform();
            } else {
                transform = changePhoneConfirmPhoneCommand.getTransform();
                fail = new Result.Fail(new TechnicalFailure(null, 1, null));
            }
            return transform.invoke(fail);
        }
        if (i6 == 1) {
            i4 = c26670a.f189315c;
            changePhoneConfirmPhoneCommand2 = c26670a.f189314b;
            changePhoneConfirmPhoneCommandExecutor2 = c26670a.f189313a;
            ResultKt.m150695b(obj);
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof PhoneChangeConfirmPhoneErrorResponse) {
                phoneChangeConfirmPhoneErrorResponse = (PhoneChangeConfirmPhoneErrorResponse) objValue;
            } else {
                phoneChangeConfirmPhoneErrorResponse = null;
            }
            if (phoneChangeConfirmPhoneErrorResponse != null) {
                error = phoneChangeConfirmPhoneErrorResponse.getError();
            } else {
                error = null;
            }
            if ((error instanceof ErrorProcessingRequest) || i4 >= 5) {
                transform = changePhoneConfirmPhoneCommand2.getTransform();
            } else {
                Integer retryAfter = ((ErrorProcessingRequest) error).getRetryAfter();
                int iIntValue = retryAfter != null ? retryAfter.intValue() : 0;
                c26670a.f189313a = changePhoneConfirmPhoneCommandExecutor2;
                c26670a.f189314b = changePhoneConfirmPhoneCommand2;
                c26670a.f189315c = i4;
                c26670a.f189318f = 2;
                if (DelayKt.m158438b(iIntValue, c26670a) == objF) {
                    return objF;
                }
            }
            return transform.invoke(fail);
        }
        if (i6 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i4 = c26670a.f189315c;
        changePhoneConfirmPhoneCommand2 = c26670a.f189314b;
        changePhoneConfirmPhoneCommandExecutor2 = c26670a.f189313a;
        ResultKt.m150695b(obj);
        i3 = i4 + 1;
        changePhoneConfirmPhoneCommand = changePhoneConfirmPhoneCommand2;
        changePhoneConfirmPhoneCommandExecutor = changePhoneConfirmPhoneCommandExecutor2;
        if (i3 < 6) {
            PhoneChangeRepository phoneChangeRepository2 = changePhoneConfirmPhoneCommandExecutor.phoneChangeRepository;
            String processId2 = changePhoneConfirmPhoneCommand.getProcessId();
            PhoneChangeConfirmPhoneRequest phoneChangeConfirmPhoneRequest2 = new PhoneChangeConfirmPhoneRequest(changePhoneConfirmPhoneCommand.getCode());
            c26670a.f189313a = changePhoneConfirmPhoneCommandExecutor;
            c26670a.f189314b = changePhoneConfirmPhoneCommand;
            c26670a.f189315c = i3;
            c26670a.f189318f = 1;
            objConfirmPhone = phoneChangeRepository2.confirmPhone(processId2, phoneChangeConfirmPhoneRequest2, c26670a);
            if (objConfirmPhone == objF) {
                return objF;
            }
            ChangePhoneConfirmPhoneCommandExecutor<ACTION> changePhoneConfirmPhoneCommandExecutor4 = changePhoneConfirmPhoneCommandExecutor;
            changePhoneConfirmPhoneCommand2 = changePhoneConfirmPhoneCommand;
            i4 = i3;
            obj = objConfirmPhone;
            changePhoneConfirmPhoneCommandExecutor2 = changePhoneConfirmPhoneCommandExecutor4;
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof PhoneChangeConfirmPhoneErrorResponse) {
                phoneChangeConfirmPhoneErrorResponse = (PhoneChangeConfirmPhoneErrorResponse) objValue;
            } else {
                phoneChangeConfirmPhoneErrorResponse = null;
            }
            if (phoneChangeConfirmPhoneErrorResponse != null) {
                error = phoneChangeConfirmPhoneErrorResponse.getError();
            } else {
                error = null;
            }
            if (error instanceof ErrorProcessingRequest) {
            }
            transform = changePhoneConfirmPhoneCommand2.getTransform();
        } else {
            transform = changePhoneConfirmPhoneCommand.getTransform();
            fail = new Result.Fail(new TechnicalFailure(null, 1, null));
        }
        return transform.invoke(fail);
    }
}
