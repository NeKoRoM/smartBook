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
import ru.yoomoney.sdk.auth.api.account.phoneChange.method.PhoneChangeConfirmPhoneResendErrorResponse;
import ru.yoomoney.sdk.auth.api.account.phoneChange.method.PhoneChangeConfirmPhoneResendResponse;
import ru.yoomoney.sdk.auth.api.model.ErrorProcessingRequest;
import ru.yoomoney.sdk.auth.api.model.ProcessError;
import ru.yoomoney.sdk.auth.api.model.TechnicalFailure;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/confirm/commands/ChangePhoneConfirmPhoneResendCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/phone/confirm/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/phone/confirm/commands/ChangePhoneConfirmPhoneResendCommand;", "phoneChangeRepository", "Lru/yoomoney/sdk/auth/api/account/phoneChange/PhoneChangeRepository;", "(Lru/yoomoney/sdk/auth/api/account/phoneChange/PhoneChangeRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/phone/confirm/commands/ChangePhoneConfirmPhoneResendCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ChangePhoneConfirmPhoneResendCommandExecutor<ACTION> implements CommandExecutor<ACTION, ChangePhoneConfirmPhoneResendCommand<ACTION>> {

    @NotNull
    private final PhoneChangeRepository phoneChangeRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.confirm.commands.ChangePhoneConfirmPhoneResendCommandExecutor$a */
    /* JADX INFO: loaded from: classes11.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.phone.confirm.commands.ChangePhoneConfirmPhoneResendCommandExecutor", m151441f = "PhoneConfirmCommands.kt", m151442l = {304, 308}, m151443m = "execute")
    public static final class C26672a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public ChangePhoneConfirmPhoneResendCommandExecutor f189325a;

        /* JADX INFO: renamed from: b */
        public ChangePhoneConfirmPhoneResendCommand f189326b;

        /* JADX INFO: renamed from: c */
        public int f189327c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f189328d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ChangePhoneConfirmPhoneResendCommandExecutor<ACTION> f189329e;

        /* JADX INFO: renamed from: f */
        public int f189330f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26672a(ChangePhoneConfirmPhoneResendCommandExecutor<ACTION> changePhoneConfirmPhoneResendCommandExecutor, Continuation<? super C26672a> continuation) {
            super(continuation);
            this.f189329e = changePhoneConfirmPhoneResendCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189328d = obj;
            this.f189330f |= Integer.MIN_VALUE;
            return this.f189329e.execute((ChangePhoneConfirmPhoneResendCommand) null, (Continuation) this);
        }
    }

    public ChangePhoneConfirmPhoneResendCommandExecutor(@NotNull PhoneChangeRepository phoneChangeRepository) {
        Intrinsics.m151744j(phoneChangeRepository, "phoneChangeRepository");
        this.phoneChangeRepository = phoneChangeRepository;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004e  */
    /* JADX WARN: Code duplicated, block: B:21:0x0062 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0063  */
    /* JADX WARN: Code duplicated, block: B:25:0x0072  */
    /* JADX WARN: Code duplicated, block: B:26:0x0075  */
    /* JADX WARN: Code duplicated, block: B:28:0x0078  */
    /* JADX WARN: Code duplicated, block: B:29:0x007d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0082  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00a0 -> B:41:0x00a3). Please report as a decompilation issue!!! */
    @Override // ru.yoomoney.sdk.auth.phone.confirm.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull ChangePhoneConfirmPhoneResendCommand<ACTION> changePhoneConfirmPhoneResendCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26672a c26672a;
        ChangePhoneConfirmPhoneResendCommandExecutor<ACTION> changePhoneConfirmPhoneResendCommandExecutor;
        int i3;
        Result fail;
        Function1<Result<? extends PhoneChangeConfirmPhoneResendResponse>, ACTION> transform;
        int i4;
        ChangePhoneConfirmPhoneResendCommandExecutor<ACTION> changePhoneConfirmPhoneResendCommandExecutor2;
        ChangePhoneConfirmPhoneResendCommand<ACTION> changePhoneConfirmPhoneResendCommand2;
        Object objValue;
        PhoneChangeConfirmPhoneResendErrorResponse phoneChangeConfirmPhoneResendErrorResponse;
        ProcessError error;
        Object objConfirmPhoneResend;
        if (continuation instanceof C26672a) {
            c26672a = (C26672a) continuation;
            int i5 = c26672a.f189330f;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c26672a.f189330f = i5 - Integer.MIN_VALUE;
            } else {
                c26672a = new C26672a(this, continuation);
            }
        } else {
            c26672a = new C26672a(this, continuation);
        }
        Object obj = c26672a.f189328d;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = c26672a.f189330f;
        if (i6 == 0) {
            ResultKt.m150695b(obj);
            changePhoneConfirmPhoneResendCommandExecutor = this;
            i3 = 1;
            if (i3 < 6) {
                PhoneChangeRepository phoneChangeRepository = changePhoneConfirmPhoneResendCommandExecutor.phoneChangeRepository;
                String processId = changePhoneConfirmPhoneResendCommand.getProcessId();
                c26672a.f189325a = changePhoneConfirmPhoneResendCommandExecutor;
                c26672a.f189326b = changePhoneConfirmPhoneResendCommand;
                c26672a.f189327c = i3;
                c26672a.f189330f = 1;
                objConfirmPhoneResend = phoneChangeRepository.confirmPhoneResend(processId, c26672a);
                if (objConfirmPhoneResend == objF) {
                    return objF;
                }
                ChangePhoneConfirmPhoneResendCommandExecutor<ACTION> changePhoneConfirmPhoneResendCommandExecutor3 = changePhoneConfirmPhoneResendCommandExecutor;
                changePhoneConfirmPhoneResendCommand2 = changePhoneConfirmPhoneResendCommand;
                i4 = i3;
                obj = objConfirmPhoneResend;
                changePhoneConfirmPhoneResendCommandExecutor2 = changePhoneConfirmPhoneResendCommandExecutor3;
                fail = (Result) obj;
                objValue = fail.value();
                if (objValue instanceof PhoneChangeConfirmPhoneResendErrorResponse) {
                    phoneChangeConfirmPhoneResendErrorResponse = (PhoneChangeConfirmPhoneResendErrorResponse) objValue;
                } else {
                    phoneChangeConfirmPhoneResendErrorResponse = null;
                }
                if (phoneChangeConfirmPhoneResendErrorResponse != null) {
                    error = phoneChangeConfirmPhoneResendErrorResponse.getError();
                } else {
                    error = null;
                }
                if (error instanceof ErrorProcessingRequest) {
                }
                transform = changePhoneConfirmPhoneResendCommand2.getTransform();
            } else {
                transform = changePhoneConfirmPhoneResendCommand.getTransform();
                fail = new Result.Fail(new TechnicalFailure(null, 1, null));
            }
            return transform.invoke(fail);
        }
        if (i6 == 1) {
            i4 = c26672a.f189327c;
            changePhoneConfirmPhoneResendCommand2 = c26672a.f189326b;
            changePhoneConfirmPhoneResendCommandExecutor2 = c26672a.f189325a;
            ResultKt.m150695b(obj);
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof PhoneChangeConfirmPhoneResendErrorResponse) {
                phoneChangeConfirmPhoneResendErrorResponse = (PhoneChangeConfirmPhoneResendErrorResponse) objValue;
            } else {
                phoneChangeConfirmPhoneResendErrorResponse = null;
            }
            if (phoneChangeConfirmPhoneResendErrorResponse != null) {
                error = phoneChangeConfirmPhoneResendErrorResponse.getError();
            } else {
                error = null;
            }
            if ((error instanceof ErrorProcessingRequest) || i4 >= 5) {
                transform = changePhoneConfirmPhoneResendCommand2.getTransform();
            } else {
                Integer retryAfter = ((ErrorProcessingRequest) error).getRetryAfter();
                int iIntValue = retryAfter != null ? retryAfter.intValue() : 0;
                c26672a.f189325a = changePhoneConfirmPhoneResendCommandExecutor2;
                c26672a.f189326b = changePhoneConfirmPhoneResendCommand2;
                c26672a.f189327c = i4;
                c26672a.f189330f = 2;
                if (DelayKt.m158438b(iIntValue, c26672a) == objF) {
                    return objF;
                }
            }
            return transform.invoke(fail);
        }
        if (i6 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i4 = c26672a.f189327c;
        changePhoneConfirmPhoneResendCommand2 = c26672a.f189326b;
        changePhoneConfirmPhoneResendCommandExecutor2 = c26672a.f189325a;
        ResultKt.m150695b(obj);
        i3 = i4 + 1;
        changePhoneConfirmPhoneResendCommand = changePhoneConfirmPhoneResendCommand2;
        changePhoneConfirmPhoneResendCommandExecutor = changePhoneConfirmPhoneResendCommandExecutor2;
        if (i3 < 6) {
            PhoneChangeRepository phoneChangeRepository2 = changePhoneConfirmPhoneResendCommandExecutor.phoneChangeRepository;
            String processId2 = changePhoneConfirmPhoneResendCommand.getProcessId();
            c26672a.f189325a = changePhoneConfirmPhoneResendCommandExecutor;
            c26672a.f189326b = changePhoneConfirmPhoneResendCommand;
            c26672a.f189327c = i3;
            c26672a.f189330f = 1;
            objConfirmPhoneResend = phoneChangeRepository2.confirmPhoneResend(processId2, c26672a);
            if (objConfirmPhoneResend == objF) {
                return objF;
            }
            ChangePhoneConfirmPhoneResendCommandExecutor<ACTION> changePhoneConfirmPhoneResendCommandExecutor4 = changePhoneConfirmPhoneResendCommandExecutor;
            changePhoneConfirmPhoneResendCommand2 = changePhoneConfirmPhoneResendCommand;
            i4 = i3;
            obj = objConfirmPhoneResend;
            changePhoneConfirmPhoneResendCommandExecutor2 = changePhoneConfirmPhoneResendCommandExecutor4;
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof PhoneChangeConfirmPhoneResendErrorResponse) {
                phoneChangeConfirmPhoneResendErrorResponse = (PhoneChangeConfirmPhoneResendErrorResponse) objValue;
            } else {
                phoneChangeConfirmPhoneResendErrorResponse = null;
            }
            if (phoneChangeConfirmPhoneResendErrorResponse != null) {
                error = phoneChangeConfirmPhoneResendErrorResponse.getError();
            } else {
                error = null;
            }
            if (error instanceof ErrorProcessingRequest) {
            }
            transform = changePhoneConfirmPhoneResendCommand2.getTransform();
        } else {
            transform = changePhoneConfirmPhoneResendCommand.getTransform();
            fail = new Result.Fail(new TechnicalFailure(null, 1, null));
        }
        return transform.invoke(fail);
    }
}
