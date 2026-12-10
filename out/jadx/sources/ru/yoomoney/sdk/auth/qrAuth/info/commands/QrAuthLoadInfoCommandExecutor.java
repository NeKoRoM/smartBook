package ru.yoomoney.sdk.auth.qrAuth.info.commands;

import com.json.sdk.controller.InterfaceC14040f;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.signIn.SignInRepository;
import ru.yoomoney.sdk.auth.api.signIn.model.SigninQrCheckResponse;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/qrAuth/info/commands/QrAuthLoadInfoCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/qrAuth/info/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/qrAuth/info/commands/QrAuthLoadInfoCommand;", "signInRepository", "Lru/yoomoney/sdk/auth/api/signIn/SignInRepository;", "(Lru/yoomoney/sdk/auth/api/signIn/SignInRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/qrAuth/info/commands/QrAuthLoadInfoCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class QrAuthLoadInfoCommandExecutor<ACTION> implements CommandExecutor<ACTION, QrAuthLoadInfoCommand<ACTION>> {

    @NotNull
    private final SignInRepository signInRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.info.commands.QrAuthLoadInfoCommandExecutor$a */
    /* JADX INFO: loaded from: classes13.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.qrAuth.info.commands.QrAuthLoadInfoCommandExecutor", m151441f = "QrAuthCommand.kt", m151442l = {21}, m151443m = "execute")
    public static final class C26791a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public Function1 f189504a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f189505b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ QrAuthLoadInfoCommandExecutor<ACTION> f189506c;

        /* JADX INFO: renamed from: d */
        public int f189507d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26791a(QrAuthLoadInfoCommandExecutor<ACTION> qrAuthLoadInfoCommandExecutor, Continuation<? super C26791a> continuation) {
            super(continuation);
            this.f189506c = qrAuthLoadInfoCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189505b = obj;
            this.f189507d |= Integer.MIN_VALUE;
            return this.f189506c.execute((QrAuthLoadInfoCommand) null, (Continuation) this);
        }
    }

    public QrAuthLoadInfoCommandExecutor(@NotNull SignInRepository signInRepository) {
        Intrinsics.m151744j(signInRepository, "signInRepository");
        this.signInRepository = signInRepository;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.auth.qrAuth.info.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull QrAuthLoadInfoCommand<ACTION> qrAuthLoadInfoCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26791a c26791a;
        Function1<Result<SigninQrCheckResponse>, ACTION> function1;
        if (continuation instanceof C26791a) {
            c26791a = (C26791a) continuation;
            int i3 = c26791a.f189507d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c26791a.f189507d = i3 - Integer.MIN_VALUE;
            } else {
                c26791a = new C26791a(this, continuation);
            }
        } else {
            c26791a = new C26791a(this, continuation);
        }
        Object obj = c26791a.f189505b;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c26791a.f189507d;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            Function1<Result<SigninQrCheckResponse>, ACTION> transform = qrAuthLoadInfoCommand.getTransform();
            SignInRepository signInRepository = this.signInRepository;
            String processId = qrAuthLoadInfoCommand.getProcessId();
            c26791a.f189504a = transform;
            c26791a.f189507d = 1;
            Object objCheck = signInRepository.check(processId, c26791a);
            if (objCheck == objF) {
                return objF;
            }
            obj = objCheck;
            function1 = transform;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            function1 = c26791a.f189504a;
            ResultKt.m150695b(obj);
        }
        return function1.invoke(obj);
    }
}
