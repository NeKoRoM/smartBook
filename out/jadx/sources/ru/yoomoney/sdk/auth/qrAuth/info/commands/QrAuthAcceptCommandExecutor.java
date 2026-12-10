package ru.yoomoney.sdk.auth.qrAuth.info.commands;

import com.google.protobuf.DescriptorProtos;
import com.json.sdk.controller.InterfaceC14040f;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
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

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/qrAuth/info/commands/QrAuthAcceptCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/qrAuth/info/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/qrAuth/info/commands/QrAuthAcceptCommand;", "signInRepository", "Lru/yoomoney/sdk/auth/api/signIn/SignInRepository;", "(Lru/yoomoney/sdk/auth/api/signIn/SignInRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/qrAuth/info/commands/QrAuthAcceptCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class QrAuthAcceptCommandExecutor<ACTION> implements CommandExecutor<ACTION, QrAuthAcceptCommand<ACTION>> {

    @NotNull
    private final SignInRepository signInRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.info.commands.QrAuthAcceptCommandExecutor$a */
    /* JADX INFO: loaded from: classes9.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.qrAuth.info.commands.QrAuthAcceptCommandExecutor", m151441f = "QrAuthCommand.kt", m151442l = {DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER}, m151443m = "execute")
    public static final class C26790a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public Function1 f189500a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f189501b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ QrAuthAcceptCommandExecutor<ACTION> f189502c;

        /* JADX INFO: renamed from: d */
        public int f189503d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26790a(QrAuthAcceptCommandExecutor<ACTION> qrAuthAcceptCommandExecutor, Continuation<? super C26790a> continuation) {
            super(continuation);
            this.f189502c = qrAuthAcceptCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189501b = obj;
            this.f189503d |= Integer.MIN_VALUE;
            return this.f189502c.execute((QrAuthAcceptCommand) null, (Continuation) this);
        }
    }

    public QrAuthAcceptCommandExecutor(@NotNull SignInRepository signInRepository) {
        Intrinsics.m151744j(signInRepository, "signInRepository");
        this.signInRepository = signInRepository;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.auth.qrAuth.info.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull QrAuthAcceptCommand<ACTION> qrAuthAcceptCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26790a c26790a;
        Function1<Result<Unit>, ACTION> function1;
        if (continuation instanceof C26790a) {
            c26790a = (C26790a) continuation;
            int i3 = c26790a.f189503d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c26790a.f189503d = i3 - Integer.MIN_VALUE;
            } else {
                c26790a = new C26790a(this, continuation);
            }
        } else {
            c26790a = new C26790a(this, continuation);
        }
        Object obj = c26790a.f189501b;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c26790a.f189503d;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            Function1<Result<Unit>, ACTION> transform = qrAuthAcceptCommand.getTransform();
            SignInRepository signInRepository = this.signInRepository;
            String processId = qrAuthAcceptCommand.getProcessId();
            c26790a.f189500a = transform;
            c26790a.f189503d = 1;
            Object objAccept = signInRepository.accept(processId, c26790a);
            if (objAccept == objF) {
                return objF;
            }
            obj = objAccept;
            function1 = transform;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            function1 = c26790a.f189500a;
            ResultKt.m150695b(obj);
        }
        return function1.invoke(obj);
    }
}
