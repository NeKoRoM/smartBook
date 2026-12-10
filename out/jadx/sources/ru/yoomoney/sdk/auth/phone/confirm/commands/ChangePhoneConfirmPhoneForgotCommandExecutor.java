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
import ru.yoomoney.sdk.auth.api.account.phoneChange.method.PhoneChangeConfirmPhoneForgotErrorResponse;
import ru.yoomoney.sdk.auth.api.account.phoneChange.method.PhoneChangeConfirmPhoneForgotResponse;
import ru.yoomoney.sdk.auth.api.model.ErrorProcessingRequest;
import ru.yoomoney.sdk.auth.api.model.ProcessError;
import ru.yoomoney.sdk.auth.api.model.TechnicalFailure;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/confirm/commands/ChangePhoneConfirmPhoneForgotCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/phone/confirm/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/phone/confirm/commands/ChangePhoneConfirmPhoneForgotCommand;", "phoneChangeRepository", "Lru/yoomoney/sdk/auth/api/account/phoneChange/PhoneChangeRepository;", "(Lru/yoomoney/sdk/auth/api/account/phoneChange/PhoneChangeRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/phone/confirm/commands/ChangePhoneConfirmPhoneForgotCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ChangePhoneConfirmPhoneForgotCommandExecutor<ACTION> implements CommandExecutor<ACTION, ChangePhoneConfirmPhoneForgotCommand<ACTION>> {

    @NotNull
    private final PhoneChangeRepository phoneChangeRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.confirm.commands.ChangePhoneConfirmPhoneForgotCommandExecutor$a */
    /* JADX INFO: loaded from: classes5.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.phone.confirm.commands.ChangePhoneConfirmPhoneForgotCommandExecutor", m151441f = "PhoneConfirmCommands.kt", m151442l = {328, 333}, m151443m = "execute")
    public static final class C26671a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public ChangePhoneConfirmPhoneForgotCommandExecutor f189319a;

        /* JADX INFO: renamed from: b */
        public ChangePhoneConfirmPhoneForgotCommand f189320b;

        /* JADX INFO: renamed from: c */
        public int f189321c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f189322d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ChangePhoneConfirmPhoneForgotCommandExecutor<ACTION> f189323e;

        /* JADX INFO: renamed from: f */
        public int f189324f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26671a(ChangePhoneConfirmPhoneForgotCommandExecutor<ACTION> changePhoneConfirmPhoneForgotCommandExecutor, Continuation<? super C26671a> continuation) {
            super(continuation);
            this.f189323e = changePhoneConfirmPhoneForgotCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189322d = obj;
            this.f189324f |= Integer.MIN_VALUE;
            return this.f189323e.execute((ChangePhoneConfirmPhoneForgotCommand) null, (Continuation) this);
        }
    }

    public ChangePhoneConfirmPhoneForgotCommandExecutor(@NotNull PhoneChangeRepository phoneChangeRepository) {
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
    public Object execute(@NotNull ChangePhoneConfirmPhoneForgotCommand<ACTION> changePhoneConfirmPhoneForgotCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26671a c26671a;
        ChangePhoneConfirmPhoneForgotCommandExecutor<ACTION> changePhoneConfirmPhoneForgotCommandExecutor;
        int i3;
        Result fail;
        Function1<Result<? extends PhoneChangeConfirmPhoneForgotResponse>, ACTION> transform;
        int i4;
        ChangePhoneConfirmPhoneForgotCommandExecutor<ACTION> changePhoneConfirmPhoneForgotCommandExecutor2;
        ChangePhoneConfirmPhoneForgotCommand<ACTION> changePhoneConfirmPhoneForgotCommand2;
        Object objValue;
        PhoneChangeConfirmPhoneForgotErrorResponse phoneChangeConfirmPhoneForgotErrorResponse;
        ProcessError error;
        Object objConfirmPhoneForgot;
        if (continuation instanceof C26671a) {
            c26671a = (C26671a) continuation;
            int i5 = c26671a.f189324f;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c26671a.f189324f = i5 - Integer.MIN_VALUE;
            } else {
                c26671a = new C26671a(this, continuation);
            }
        } else {
            c26671a = new C26671a(this, continuation);
        }
        Object obj = c26671a.f189322d;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = c26671a.f189324f;
        if (i6 == 0) {
            ResultKt.m150695b(obj);
            changePhoneConfirmPhoneForgotCommandExecutor = this;
            i3 = 1;
            if (i3 < 6) {
                PhoneChangeRepository phoneChangeRepository = changePhoneConfirmPhoneForgotCommandExecutor.phoneChangeRepository;
                String processId = changePhoneConfirmPhoneForgotCommand.getProcessId();
                c26671a.f189319a = changePhoneConfirmPhoneForgotCommandExecutor;
                c26671a.f189320b = changePhoneConfirmPhoneForgotCommand;
                c26671a.f189321c = i3;
                c26671a.f189324f = 1;
                objConfirmPhoneForgot = phoneChangeRepository.confirmPhoneForgot(processId, c26671a);
                if (objConfirmPhoneForgot == objF) {
                    return objF;
                }
                ChangePhoneConfirmPhoneForgotCommandExecutor<ACTION> changePhoneConfirmPhoneForgotCommandExecutor3 = changePhoneConfirmPhoneForgotCommandExecutor;
                changePhoneConfirmPhoneForgotCommand2 = changePhoneConfirmPhoneForgotCommand;
                i4 = i3;
                obj = objConfirmPhoneForgot;
                changePhoneConfirmPhoneForgotCommandExecutor2 = changePhoneConfirmPhoneForgotCommandExecutor3;
                fail = (Result) obj;
                objValue = fail.value();
                if (objValue instanceof PhoneChangeConfirmPhoneForgotErrorResponse) {
                    phoneChangeConfirmPhoneForgotErrorResponse = (PhoneChangeConfirmPhoneForgotErrorResponse) objValue;
                } else {
                    phoneChangeConfirmPhoneForgotErrorResponse = null;
                }
                if (phoneChangeConfirmPhoneForgotErrorResponse != null) {
                    error = phoneChangeConfirmPhoneForgotErrorResponse.getError();
                } else {
                    error = null;
                }
                if (error instanceof ErrorProcessingRequest) {
                }
                transform = changePhoneConfirmPhoneForgotCommand2.getTransform();
            } else {
                transform = changePhoneConfirmPhoneForgotCommand.getTransform();
                fail = new Result.Fail(new TechnicalFailure(null, 1, null));
            }
            return transform.invoke(fail);
        }
        if (i6 == 1) {
            i4 = c26671a.f189321c;
            changePhoneConfirmPhoneForgotCommand2 = c26671a.f189320b;
            changePhoneConfirmPhoneForgotCommandExecutor2 = c26671a.f189319a;
            ResultKt.m150695b(obj);
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof PhoneChangeConfirmPhoneForgotErrorResponse) {
                phoneChangeConfirmPhoneForgotErrorResponse = (PhoneChangeConfirmPhoneForgotErrorResponse) objValue;
            } else {
                phoneChangeConfirmPhoneForgotErrorResponse = null;
            }
            if (phoneChangeConfirmPhoneForgotErrorResponse != null) {
                error = phoneChangeConfirmPhoneForgotErrorResponse.getError();
            } else {
                error = null;
            }
            if ((error instanceof ErrorProcessingRequest) || i4 >= 5) {
                transform = changePhoneConfirmPhoneForgotCommand2.getTransform();
            } else {
                Integer retryAfter = ((ErrorProcessingRequest) error).getRetryAfter();
                int iIntValue = retryAfter != null ? retryAfter.intValue() : 0;
                c26671a.f189319a = changePhoneConfirmPhoneForgotCommandExecutor2;
                c26671a.f189320b = changePhoneConfirmPhoneForgotCommand2;
                c26671a.f189321c = i4;
                c26671a.f189324f = 2;
                if (DelayKt.m158438b(iIntValue, c26671a) == objF) {
                    return objF;
                }
            }
            return transform.invoke(fail);
        }
        if (i6 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i4 = c26671a.f189321c;
        changePhoneConfirmPhoneForgotCommand2 = c26671a.f189320b;
        changePhoneConfirmPhoneForgotCommandExecutor2 = c26671a.f189319a;
        ResultKt.m150695b(obj);
        i3 = i4 + 1;
        changePhoneConfirmPhoneForgotCommand = changePhoneConfirmPhoneForgotCommand2;
        changePhoneConfirmPhoneForgotCommandExecutor = changePhoneConfirmPhoneForgotCommandExecutor2;
        if (i3 < 6) {
            PhoneChangeRepository phoneChangeRepository2 = changePhoneConfirmPhoneForgotCommandExecutor.phoneChangeRepository;
            String processId2 = changePhoneConfirmPhoneForgotCommand.getProcessId();
            c26671a.f189319a = changePhoneConfirmPhoneForgotCommandExecutor;
            c26671a.f189320b = changePhoneConfirmPhoneForgotCommand;
            c26671a.f189321c = i3;
            c26671a.f189324f = 1;
            objConfirmPhoneForgot = phoneChangeRepository2.confirmPhoneForgot(processId2, c26671a);
            if (objConfirmPhoneForgot == objF) {
                return objF;
            }
            ChangePhoneConfirmPhoneForgotCommandExecutor<ACTION> changePhoneConfirmPhoneForgotCommandExecutor4 = changePhoneConfirmPhoneForgotCommandExecutor;
            changePhoneConfirmPhoneForgotCommand2 = changePhoneConfirmPhoneForgotCommand;
            i4 = i3;
            obj = objConfirmPhoneForgot;
            changePhoneConfirmPhoneForgotCommandExecutor2 = changePhoneConfirmPhoneForgotCommandExecutor4;
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof PhoneChangeConfirmPhoneForgotErrorResponse) {
                phoneChangeConfirmPhoneForgotErrorResponse = (PhoneChangeConfirmPhoneForgotErrorResponse) objValue;
            } else {
                phoneChangeConfirmPhoneForgotErrorResponse = null;
            }
            if (phoneChangeConfirmPhoneForgotErrorResponse != null) {
                error = phoneChangeConfirmPhoneForgotErrorResponse.getError();
            } else {
                error = null;
            }
            if (error instanceof ErrorProcessingRequest) {
            }
            transform = changePhoneConfirmPhoneForgotCommand2.getTransform();
        } else {
            transform = changePhoneConfirmPhoneForgotCommand.getTransform();
            fail = new Result.Fail(new TechnicalFailure(null, 1, null));
        }
        return transform.invoke(fail);
    }
}
