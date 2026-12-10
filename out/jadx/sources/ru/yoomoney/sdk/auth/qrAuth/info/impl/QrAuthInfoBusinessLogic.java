package ru.yoomoney.sdk.auth.qrAuth.info.impl;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.signIn.model.SigninQrCheckResponse;
import ru.yoomoney.sdk.auth.qrAuth.info.QrAuthInfoContract;
import ru.yoomoney.sdk.auth.qrAuth.info.commands.QrAuthAcceptCommand;
import ru.yoomoney.sdk.auth.qrAuth.info.commands.QrAuthLoadInfoCommand;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J9\u0010\u0003\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00042\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0007H\u0096\u0002¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/qrAuth/info/impl/QrAuthInfoBusinessLogic;", "Lru/yoomoney/sdk/auth/qrAuth/info/QrAuthInfoContract$BusinessLogic;", "()V", "invoke", "Lkotlin/Triple;", "Lru/yoomoney/sdk/auth/qrAuth/info/QrAuthInfoContract$State;", "Lru/yoomoney/sdk/march/Command;", "Lru/yoomoney/sdk/auth/qrAuth/info/QrAuthInfoContract$Action;", "Lru/yoomoney/sdk/auth/qrAuth/info/QrAuthInfoContract$Effect;", "state", "action", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class QrAuthInfoBusinessLogic implements QrAuthInfoContract.BusinessLogic {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.info.impl.QrAuthInfoBusinessLogic$a */
    /* JADX INFO: loaded from: classes9.dex */
    public /* synthetic */ class C26794a extends FunctionReferenceImpl implements Function1<Result<? extends SigninQrCheckResponse>, QrAuthInfoContract.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26794a f189508a = new C26794a();

        public C26794a() {
            super(1, QrAuthInfoBusinessLogicKt.class, "transformLoadInfo", "transformLoadInfo(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/qrAuth/info/QrAuthInfoContract$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return QrAuthInfoBusinessLogicKt.transformLoadInfo(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.info.impl.QrAuthInfoBusinessLogic$b */
    /* JADX INFO: loaded from: classes11.dex */
    public /* synthetic */ class C26795b extends FunctionReferenceImpl implements Function1<Result<? extends Unit>, QrAuthInfoContract.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26795b f189509a = new C26795b();

        public C26795b() {
            super(1, QrAuthInfoBusinessLogicKt.class, "transformAccept", "transformAccept(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/qrAuth/info/QrAuthInfoContract$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return QrAuthInfoBusinessLogicKt.transformAccept(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.info.impl.QrAuthInfoBusinessLogic$c */
    /* JADX INFO: loaded from: classes13.dex */
    public /* synthetic */ class C26796c extends FunctionReferenceImpl implements Function1<Result<? extends SigninQrCheckResponse>, QrAuthInfoContract.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26796c f189510a = new C26796c();

        public C26796c() {
            super(1, QrAuthInfoBusinessLogicKt.class, "transformLoadInfo", "transformLoadInfo(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/qrAuth/info/QrAuthInfoContract$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return QrAuthInfoBusinessLogicKt.transformLoadInfo(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.info.impl.QrAuthInfoBusinessLogic$d */
    /* JADX INFO: loaded from: classes4.dex */
    public /* synthetic */ class C26797d extends FunctionReferenceImpl implements Function1<Result<? extends Unit>, QrAuthInfoContract.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26797d f189511a = new C26797d();

        public C26797d() {
            super(1, QrAuthInfoBusinessLogicKt.class, "transformAccept", "transformAccept(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/qrAuth/info/QrAuthInfoContract$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return QrAuthInfoBusinessLogicKt.transformAccept(p2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c7, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.m151739e(r4, ru.yoomoney.sdk.auth.qrAuth.info.QrAuthInfoContract.Action.Close.INSTANCE) != false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00e8, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.m151739e(r4, ru.yoomoney.sdk.auth.qrAuth.info.QrAuthInfoContract.Action.Close.INSTANCE) != false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x010a, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.m151739e(r4, ru.yoomoney.sdk.auth.qrAuth.info.QrAuthInfoContract.Action.Close.INSTANCE) != false) goto L58;
     */
    @Override // ru.yoomoney.sdk.auth.qrAuth.info.QrAuthInfoContract.BusinessLogic, kotlin.jvm.functions.Function2
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Triple<QrAuthInfoContract.State, Command<?, QrAuthInfoContract.Action>, QrAuthInfoContract.Effect> invoke(@NotNull QrAuthInfoContract.State state, @NotNull QrAuthInfoContract.Action action) {
        Command qrAuthAcceptCommand;
        Object showFailureScreen;
        QrAuthInfoContract.Effect.ShowFailureScreen showFailureScreen2;
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(action, "action");
        if (state instanceof QrAuthInfoContract.State.Loading) {
            if (!Intrinsics.m151739e(action, QrAuthInfoContract.Action.Close.INSTANCE)) {
                if (!(action instanceof QrAuthInfoContract.Action.AcceptError)) {
                    if (action instanceof QrAuthInfoContract.Action.AcceptFailure) {
                        showFailureScreen2 = new QrAuthInfoContract.Effect.ShowFailureScreen(((QrAuthInfoContract.Action.AcceptFailure) action).getFailure());
                    } else if (Intrinsics.m151739e(action, QrAuthInfoContract.Action.AcceptSuccess.INSTANCE)) {
                        showFailureScreen = QrAuthInfoContract.Effect.ShowSuccessScreen.INSTANCE;
                    } else {
                        if (action instanceof QrAuthInfoContract.Action.LoadInfo) {
                            qrAuthAcceptCommand = new QrAuthLoadInfoCommand(((QrAuthInfoContract.Action.LoadInfo) action).getProcessId(), C26794a.f189508a);
                            return TripleBuildersKt.m167278c(state, qrAuthAcceptCommand);
                        }
                        if (action instanceof QrAuthInfoContract.Action.LoadInfoError) {
                            state = new QrAuthInfoContract.State.ErrorInfo(((QrAuthInfoContract.Action.LoadInfoError) action).getFailure());
                        } else if (action instanceof QrAuthInfoContract.Action.LoadInfoFailure) {
                            showFailureScreen2 = new QrAuthInfoContract.Effect.ShowFailureScreen(((QrAuthInfoContract.Action.LoadInfoFailure) action).getFailure());
                        } else if (action instanceof QrAuthInfoContract.Action.LoadInfoSuccess) {
                            state = new QrAuthInfoContract.State.Content(((QrAuthInfoContract.Action.LoadInfoSuccess) action).getInfo());
                        }
                    }
                    return TripleBuildersKt.m167277b(state, showFailureScreen2);
                }
                state = new QrAuthInfoContract.State.ErrorAccept(((QrAuthInfoContract.Action.AcceptError) action).getFailure());
                return TripleBuildersKt.m167276a(state);
            }
            showFailureScreen = QrAuthInfoContract.Effect.CloseScreen.INSTANCE;
        } else if (state instanceof QrAuthInfoContract.State.Content) {
            if (action instanceof QrAuthInfoContract.Action.Accept) {
                state = QrAuthInfoContract.State.Loading.INSTANCE;
                qrAuthAcceptCommand = new QrAuthAcceptCommand(((QrAuthInfoContract.Action.Accept) action).getProcessId(), C26795b.f189509a);
                return TripleBuildersKt.m167278c(state, qrAuthAcceptCommand);
            }
            if (Intrinsics.m151739e(action, QrAuthInfoContract.Action.Deny.INSTANCE)) {
                showFailureScreen = new QrAuthInfoContract.Effect.ShowFailureScreen(null, 1, null);
            }
        } else if (state instanceof QrAuthInfoContract.State.ErrorInfo) {
            if (action instanceof QrAuthInfoContract.Action.LoadInfo) {
                state = QrAuthInfoContract.State.Loading.INSTANCE;
                qrAuthAcceptCommand = new QrAuthLoadInfoCommand(((QrAuthInfoContract.Action.LoadInfo) action).getProcessId(), C26796c.f189510a);
                return TripleBuildersKt.m167278c(state, qrAuthAcceptCommand);
            }
        } else {
            if (!(state instanceof QrAuthInfoContract.State.ErrorAccept)) {
                throw new NoWhenBranchMatchedException();
            }
            if (action instanceof QrAuthInfoContract.Action.Accept) {
                state = QrAuthInfoContract.State.Loading.INSTANCE;
                qrAuthAcceptCommand = new QrAuthAcceptCommand(((QrAuthInfoContract.Action.Accept) action).getProcessId(), C26797d.f189511a);
                return TripleBuildersKt.m167278c(state, qrAuthAcceptCommand);
            }
        }
        return TripleBuildersKt.m167277b(state, showFailureScreen);
    }
}
