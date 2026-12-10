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
import ru.yoomoney.sdk.auth.api.account.phoneChange.PhoneChangeRepository;
import ru.yoomoney.sdk.auth.api.account.phoneChange.method.PhoneChangeSetPhoneErrorResponse;
import ru.yoomoney.sdk.auth.api.account.phoneChange.method.PhoneChangeSetPhoneRequest;
import ru.yoomoney.sdk.auth.api.account.phoneChange.method.PhoneChangeSetPhoneResponse;
import ru.yoomoney.sdk.auth.api.model.ErrorProcessingRequest;
import ru.yoomoney.sdk.auth.api.model.ProcessError;
import ru.yoomoney.sdk.auth.api.model.TechnicalFailure;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/enter/commands/PhoneChangeSetPhoneCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/phone/enter/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/phone/enter/commands/PhoneChangeSetPhoneCommand;", "phoneChangeRepository", "Lru/yoomoney/sdk/auth/api/account/phoneChange/PhoneChangeRepository;", "(Lru/yoomoney/sdk/auth/api/account/phoneChange/PhoneChangeRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/phone/enter/commands/PhoneChangeSetPhoneCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PhoneChangeSetPhoneCommandExecutor<ACTION> implements CommandExecutor<ACTION, PhoneChangeSetPhoneCommand<ACTION>> {

    @NotNull
    private final PhoneChangeRepository phoneChangeRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.enter.commands.PhoneChangeSetPhoneCommandExecutor$a */
    /* JADX INFO: loaded from: classes10.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.phone.enter.commands.PhoneChangeSetPhoneCommandExecutor", m151441f = "PhoneEnterCommands.kt", m151442l = {107, IronSourceConstants.FIRST_INSTANCE_RESULT}, m151443m = "execute")
    public static final class C26727a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public PhoneChangeSetPhoneCommandExecutor f189428a;

        /* JADX INFO: renamed from: b */
        public PhoneChangeSetPhoneCommand f189429b;

        /* JADX INFO: renamed from: c */
        public PhoneChangeSetPhoneRequest f189430c;

        /* JADX INFO: renamed from: d */
        public int f189431d;

        /* JADX INFO: renamed from: e */
        public /* synthetic */ Object f189432e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ PhoneChangeSetPhoneCommandExecutor<ACTION> f189433f;

        /* JADX INFO: renamed from: g */
        public int f189434g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26727a(PhoneChangeSetPhoneCommandExecutor<ACTION> phoneChangeSetPhoneCommandExecutor, Continuation<? super C26727a> continuation) {
            super(continuation);
            this.f189433f = phoneChangeSetPhoneCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189432e = obj;
            this.f189434g |= Integer.MIN_VALUE;
            return this.f189433f.execute((PhoneChangeSetPhoneCommand) null, (Continuation) this);
        }
    }

    public PhoneChangeSetPhoneCommandExecutor(@NotNull PhoneChangeRepository phoneChangeRepository) {
        Intrinsics.m151744j(phoneChangeRepository, "phoneChangeRepository");
        this.phoneChangeRepository = phoneChangeRepository;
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
    public Object execute(@NotNull PhoneChangeSetPhoneCommand<ACTION> phoneChangeSetPhoneCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26727a c26727a;
        PhoneChangeSetPhoneRequest phoneChangeSetPhoneRequest;
        PhoneChangeSetPhoneCommandExecutor<ACTION> phoneChangeSetPhoneCommandExecutor;
        int i3;
        Result fail;
        Function1<Result<? extends PhoneChangeSetPhoneResponse>, ACTION> transform;
        int i4;
        PhoneChangeSetPhoneCommandExecutor<ACTION> phoneChangeSetPhoneCommandExecutor2;
        PhoneChangeSetPhoneCommand<ACTION> phoneChangeSetPhoneCommand2;
        PhoneChangeSetPhoneRequest phoneChangeSetPhoneRequest2;
        Object objValue;
        PhoneChangeSetPhoneErrorResponse phoneChangeSetPhoneErrorResponse;
        ProcessError error;
        Object phone;
        if (continuation instanceof C26727a) {
            c26727a = (C26727a) continuation;
            int i5 = c26727a.f189434g;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c26727a.f189434g = i5 - Integer.MIN_VALUE;
            } else {
                c26727a = new C26727a(this, continuation);
            }
        } else {
            c26727a = new C26727a(this, continuation);
        }
        Object obj = c26727a.f189432e;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = c26727a.f189434g;
        if (i6 == 0) {
            ResultKt.m150695b(obj);
            phoneChangeSetPhoneRequest = new PhoneChangeSetPhoneRequest(phoneChangeSetPhoneCommand.getPhone(), phoneChangeSetPhoneCommand.getSelectedCountry().getCountryCode());
            phoneChangeSetPhoneCommandExecutor = this;
            i3 = 1;
            if (i3 < 6) {
                PhoneChangeRepository phoneChangeRepository = phoneChangeSetPhoneCommandExecutor.phoneChangeRepository;
                String processId = phoneChangeSetPhoneCommand.getProcessId();
                c26727a.f189428a = phoneChangeSetPhoneCommandExecutor;
                c26727a.f189429b = phoneChangeSetPhoneCommand;
                c26727a.f189430c = phoneChangeSetPhoneRequest;
                c26727a.f189431d = i3;
                c26727a.f189434g = 1;
                phone = phoneChangeRepository.setPhone(processId, phoneChangeSetPhoneRequest, c26727a);
                if (phone == objF) {
                    return objF;
                }
                PhoneChangeSetPhoneCommandExecutor<ACTION> phoneChangeSetPhoneCommandExecutor3 = phoneChangeSetPhoneCommandExecutor;
                phoneChangeSetPhoneCommand2 = phoneChangeSetPhoneCommand;
                i4 = i3;
                phoneChangeSetPhoneRequest2 = phoneChangeSetPhoneRequest;
                obj = phone;
                phoneChangeSetPhoneCommandExecutor2 = phoneChangeSetPhoneCommandExecutor3;
                fail = (Result) obj;
                objValue = fail.value();
                if (objValue instanceof PhoneChangeSetPhoneErrorResponse) {
                    phoneChangeSetPhoneErrorResponse = (PhoneChangeSetPhoneErrorResponse) objValue;
                } else {
                    phoneChangeSetPhoneErrorResponse = null;
                }
                if (phoneChangeSetPhoneErrorResponse != null) {
                    error = phoneChangeSetPhoneErrorResponse.getError();
                } else {
                    error = null;
                }
                if (error instanceof ErrorProcessingRequest) {
                }
                transform = phoneChangeSetPhoneCommand2.getTransform();
            } else {
                transform = phoneChangeSetPhoneCommand.getTransform();
                fail = new Result.Fail(new TechnicalFailure(null, 1, null));
            }
            return transform.invoke(fail);
        }
        if (i6 == 1) {
            i4 = c26727a.f189431d;
            phoneChangeSetPhoneRequest2 = c26727a.f189430c;
            phoneChangeSetPhoneCommand2 = c26727a.f189429b;
            phoneChangeSetPhoneCommandExecutor2 = c26727a.f189428a;
            ResultKt.m150695b(obj);
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof PhoneChangeSetPhoneErrorResponse) {
                phoneChangeSetPhoneErrorResponse = (PhoneChangeSetPhoneErrorResponse) objValue;
            } else {
                phoneChangeSetPhoneErrorResponse = null;
            }
            if (phoneChangeSetPhoneErrorResponse != null) {
                error = phoneChangeSetPhoneErrorResponse.getError();
            } else {
                error = null;
            }
            if ((error instanceof ErrorProcessingRequest) || i4 >= 5) {
                transform = phoneChangeSetPhoneCommand2.getTransform();
            } else {
                Integer retryAfter = ((ErrorProcessingRequest) error).getRetryAfter();
                int iIntValue = retryAfter != null ? retryAfter.intValue() : 0;
                c26727a.f189428a = phoneChangeSetPhoneCommandExecutor2;
                c26727a.f189429b = phoneChangeSetPhoneCommand2;
                c26727a.f189430c = phoneChangeSetPhoneRequest2;
                c26727a.f189431d = i4;
                c26727a.f189434g = 2;
                if (DelayKt.m158438b(iIntValue, c26727a) == objF) {
                    return objF;
                }
            }
            return transform.invoke(fail);
        }
        if (i6 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i4 = c26727a.f189431d;
        phoneChangeSetPhoneRequest2 = c26727a.f189430c;
        phoneChangeSetPhoneCommand2 = c26727a.f189429b;
        phoneChangeSetPhoneCommandExecutor2 = c26727a.f189428a;
        ResultKt.m150695b(obj);
        phoneChangeSetPhoneRequest = phoneChangeSetPhoneRequest2;
        i3 = i4 + 1;
        phoneChangeSetPhoneCommand = phoneChangeSetPhoneCommand2;
        phoneChangeSetPhoneCommandExecutor = phoneChangeSetPhoneCommandExecutor2;
        if (i3 < 6) {
            PhoneChangeRepository phoneChangeRepository2 = phoneChangeSetPhoneCommandExecutor.phoneChangeRepository;
            String processId2 = phoneChangeSetPhoneCommand.getProcessId();
            c26727a.f189428a = phoneChangeSetPhoneCommandExecutor;
            c26727a.f189429b = phoneChangeSetPhoneCommand;
            c26727a.f189430c = phoneChangeSetPhoneRequest;
            c26727a.f189431d = i3;
            c26727a.f189434g = 1;
            phone = phoneChangeRepository2.setPhone(processId2, phoneChangeSetPhoneRequest, c26727a);
            if (phone == objF) {
                return objF;
            }
            PhoneChangeSetPhoneCommandExecutor<ACTION> phoneChangeSetPhoneCommandExecutor4 = phoneChangeSetPhoneCommandExecutor;
            phoneChangeSetPhoneCommand2 = phoneChangeSetPhoneCommand;
            i4 = i3;
            phoneChangeSetPhoneRequest2 = phoneChangeSetPhoneRequest;
            obj = phone;
            phoneChangeSetPhoneCommandExecutor2 = phoneChangeSetPhoneCommandExecutor4;
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof PhoneChangeSetPhoneErrorResponse) {
                phoneChangeSetPhoneErrorResponse = (PhoneChangeSetPhoneErrorResponse) objValue;
            } else {
                phoneChangeSetPhoneErrorResponse = null;
            }
            if (phoneChangeSetPhoneErrorResponse != null) {
                error = phoneChangeSetPhoneErrorResponse.getError();
            } else {
                error = null;
            }
            if (error instanceof ErrorProcessingRequest) {
            }
            transform = phoneChangeSetPhoneCommand2.getTransform();
        } else {
            transform = phoneChangeSetPhoneCommand.getTransform();
            fail = new Result.Fail(new TechnicalFailure(null, 1, null));
        }
        return transform.invoke(fail);
    }
}
