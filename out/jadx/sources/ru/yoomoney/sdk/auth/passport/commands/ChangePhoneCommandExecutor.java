package ru.yoomoney.sdk.auth.passport.commands;

import com.json.sdk.controller.InterfaceC14040f;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import ru.yoomoney.sdk.auth.api.account.phoneChange.PhoneChangeRepository;
import ru.yoomoney.sdk.auth.api.account.phoneChange.method.PhoneSuccessResponse;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;
import ru.yoomoney.sdk.yooprofiler.ProfileEventType;
import ru.yoomoney.sdk.yooprofiler.YooProfiler;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u001f\u0010\f\u001a\u00028\u00002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/commands/ChangePhoneCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/passport/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/passport/commands/ChangePhoneCommand;", "phoneChangeRepository", "Lru/yoomoney/sdk/auth/api/account/phoneChange/PhoneChangeRepository;", "serverTimeRepository", "Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;", "profiler", "Lru/yoomoney/sdk/yooprofiler/YooProfiler;", "(Lru/yoomoney/sdk/auth/api/account/phoneChange/PhoneChangeRepository;Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;Lru/yoomoney/sdk/yooprofiler/YooProfiler;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/passport/commands/ChangePhoneCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ChangePhoneCommandExecutor<ACTION> implements CommandExecutor<ACTION, ChangePhoneCommand<ACTION>> {

    @NotNull
    private final PhoneChangeRepository phoneChangeRepository;

    @NotNull
    private final YooProfiler profiler;

    @NotNull
    private final ServerTimeRepository serverTimeRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.passport.commands.ChangePhoneCommandExecutor$a */
    /* JADX INFO: loaded from: classes13.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.passport.commands.ChangePhoneCommandExecutor", m151441f = "PassportProfileCommands.kt", m151442l = {95, 96}, m151443m = "execute")
    public static final class C26563a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public ChangePhoneCommandExecutor f189137a;

        /* JADX INFO: renamed from: b */
        public ChangePhoneCommand f189138b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f189139c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ChangePhoneCommandExecutor<ACTION> f189140d;

        /* JADX INFO: renamed from: e */
        public int f189141e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26563a(ChangePhoneCommandExecutor<ACTION> changePhoneCommandExecutor, Continuation<? super C26563a> continuation) {
            super(continuation);
            this.f189140d = changePhoneCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189139c = obj;
            this.f189141e |= Integer.MIN_VALUE;
            return this.f189140d.execute((ChangePhoneCommand) null, (Continuation) this);
        }
    }

    public ChangePhoneCommandExecutor(@NotNull PhoneChangeRepository phoneChangeRepository, @NotNull ServerTimeRepository serverTimeRepository, @NotNull YooProfiler profiler) {
        Intrinsics.m151744j(phoneChangeRepository, "phoneChangeRepository");
        Intrinsics.m151744j(serverTimeRepository, "serverTimeRepository");
        Intrinsics.m151744j(profiler, "profiler");
        this.phoneChangeRepository = phoneChangeRepository;
        this.serverTimeRepository = serverTimeRepository;
        this.profiler = profiler;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0069  */
    /* JADX WARN: Code duplicated, block: B:28:0x0087  */
    /* JADX WARN: Code duplicated, block: B:29:0x008e  */
    /* JADX WARN: Code duplicated, block: B:34:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.auth.passport.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull ChangePhoneCommand<ACTION> changePhoneCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26563a c26563a;
        ChangePhoneCommandExecutor<ACTION> changePhoneCommandExecutor;
        ChangePhoneCommandExecutor<ACTION> changePhoneCommandExecutor2;
        Object objCopy;
        Function1<Result<PhoneSuccessResponse>, ACTION> transform;
        String tmxSessionId;
        YooProfiler.Result resultProfileWithSessionId$default;
        if (continuation instanceof C26563a) {
            c26563a = (C26563a) continuation;
            int i3 = c26563a.f189141e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c26563a.f189141e = i3 - Integer.MIN_VALUE;
            } else {
                c26563a = new C26563a(this, continuation);
            }
        } else {
            c26563a = new C26563a(this, continuation);
        }
        Object objPhone = c26563a.f189139c;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c26563a.f189141e;
        if (i4 != 0) {
            if (i4 == 1) {
                changePhoneCommand = c26563a.f189138b;
                changePhoneCommandExecutor = c26563a.f189137a;
                ResultKt.m150695b(objPhone);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                changePhoneCommand = c26563a.f189138b;
                changePhoneCommandExecutor2 = c26563a.f189137a;
                ResultKt.m150695b(objPhone);
            }
            objCopy = (Result) objPhone;
            if (objCopy instanceof Result.Success) {
                Result.Success success = (Result.Success) objCopy;
                tmxSessionId = ((PhoneSuccessResponse) success.getValue()).getTmxSessionId();
                resultProfileWithSessionId$default = YooProfiler.DefaultImpls.profileWithSessionId$default(changePhoneCommandExecutor2.profiler, tmxSessionId, ProfileEventType.DETAILS_CHANGE, null, null, 12, null);
                if (resultProfileWithSessionId$default instanceof YooProfiler.Result.Success) {
                    tmxSessionId = ((YooProfiler.Result.Success) resultProfileWithSessionId$default).getSessionId();
                } else if (!(resultProfileWithSessionId$default instanceof YooProfiler.Result.Fail)) {
                    throw new NoWhenBranchMatchedException();
                }
                transform = changePhoneCommand.getTransform();
                objCopy = success.copy(PhoneSuccessResponse.copy$default((PhoneSuccessResponse) success.getValue(), null, tmxSessionId, 1, null));
            } else {
                transform = changePhoneCommand.getTransform();
            }
            return transform.invoke(objCopy);
        }
        ResultKt.m150695b(objPhone);
        ServerTimeRepository serverTimeRepository = this.serverTimeRepository;
        c26563a.f189137a = this;
        c26563a.f189138b = changePhoneCommand;
        c26563a.f189141e = 1;
        if (serverTimeRepository.init(c26563a) == objF) {
            return objF;
        }
        changePhoneCommandExecutor = this;
        PhoneChangeRepository phoneChangeRepository = changePhoneCommandExecutor.phoneChangeRepository;
        c26563a.f189137a = changePhoneCommandExecutor;
        c26563a.f189138b = changePhoneCommand;
        c26563a.f189141e = 2;
        objPhone = phoneChangeRepository.phone(c26563a);
        if (objPhone == objF) {
            return objF;
        }
        changePhoneCommandExecutor2 = changePhoneCommandExecutor;
        objCopy = (Result) objPhone;
        if (objCopy instanceof Result.Success) {
            Result.Success success2 = (Result.Success) objCopy;
            tmxSessionId = ((PhoneSuccessResponse) success2.getValue()).getTmxSessionId();
            resultProfileWithSessionId$default = YooProfiler.DefaultImpls.profileWithSessionId$default(changePhoneCommandExecutor2.profiler, tmxSessionId, ProfileEventType.DETAILS_CHANGE, null, null, 12, null);
            if (resultProfileWithSessionId$default instanceof YooProfiler.Result.Success) {
                tmxSessionId = ((YooProfiler.Result.Success) resultProfileWithSessionId$default).getSessionId();
            } else if (!(resultProfileWithSessionId$default instanceof YooProfiler.Result.Fail)) {
                throw new NoWhenBranchMatchedException();
            }
            transform = changePhoneCommand.getTransform();
            objCopy = success2.copy(PhoneSuccessResponse.copy$default((PhoneSuccessResponse) success2.getValue(), null, tmxSessionId, 1, null));
        } else {
            transform = changePhoneCommand.getTransform();
        }
        return transform.invoke(objCopy);
    }
}
