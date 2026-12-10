package ru.yoomoney.sdk.auth.email.confirm.commands;

import com.json.sdk.controller.InterfaceC14040f;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepository;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/email/confirm/commands/EnrollmentConfirmEmailResendCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/email/confirm/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/email/confirm/commands/EnrollmentConfirmEmailResendCommand;", "enrollmentRepository", "Lru/yoomoney/sdk/auth/api/enrollment/EnrollmentRepository;", "(Lru/yoomoney/sdk/auth/api/enrollment/EnrollmentRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/email/confirm/commands/EnrollmentConfirmEmailResendCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class EnrollmentConfirmEmailResendCommandExecutor<ACTION> implements CommandExecutor<ACTION, EnrollmentConfirmEmailResendCommand<ACTION>> {

    @NotNull
    private final EnrollmentRepository enrollmentRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.confirm.commands.EnrollmentConfirmEmailResendCommandExecutor$a */
    /* JADX INFO: loaded from: classes11.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.email.confirm.commands.EnrollmentConfirmEmailResendCommandExecutor", m151441f = "EmailConfirmCommands.kt", m151442l = {221}, m151443m = "execute")
    public static final class C26361a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public EnrollmentConfirmEmailResendCommand f188848a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f188849b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ EnrollmentConfirmEmailResendCommandExecutor<ACTION> f188850c;

        /* JADX INFO: renamed from: d */
        public int f188851d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26361a(EnrollmentConfirmEmailResendCommandExecutor<ACTION> enrollmentConfirmEmailResendCommandExecutor, Continuation<? super C26361a> continuation) {
            super(continuation);
            this.f188850c = enrollmentConfirmEmailResendCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f188849b = obj;
            this.f188851d |= Integer.MIN_VALUE;
            return this.f188850c.execute((EnrollmentConfirmEmailResendCommand) null, (Continuation) this);
        }
    }

    public EnrollmentConfirmEmailResendCommandExecutor(@NotNull EnrollmentRepository enrollmentRepository) {
        Intrinsics.m151744j(enrollmentRepository, "enrollmentRepository");
        this.enrollmentRepository = enrollmentRepository;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.auth.email.confirm.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull EnrollmentConfirmEmailResendCommand<ACTION> enrollmentConfirmEmailResendCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26361a c26361a;
        if (continuation instanceof C26361a) {
            c26361a = (C26361a) continuation;
            int i3 = c26361a.f188851d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c26361a.f188851d = i3 - Integer.MIN_VALUE;
            } else {
                c26361a = new C26361a(this, continuation);
            }
        } else {
            c26361a = new C26361a(this, continuation);
        }
        Object objConfirmEmailResend = c26361a.f188849b;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c26361a.f188851d;
        if (i4 == 0) {
            ResultKt.m150695b(objConfirmEmailResend);
            EnrollmentRepository enrollmentRepository = this.enrollmentRepository;
            String processId = enrollmentConfirmEmailResendCommand.getProcessId();
            c26361a.f188848a = enrollmentConfirmEmailResendCommand;
            c26361a.f188851d = 1;
            objConfirmEmailResend = enrollmentRepository.confirmEmailResend(processId, c26361a);
            if (objConfirmEmailResend == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            enrollmentConfirmEmailResendCommand = c26361a.f188848a;
            ResultKt.m150695b(objConfirmEmailResend);
        }
        return enrollmentConfirmEmailResendCommand.getTransform().invoke((Result) objConfirmEmailResend);
    }
}
