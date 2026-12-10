package ru.yoomoney.sdk.auth.password.finish;

import android.content.Intent;
import com.json.sdk.controller.InterfaceC14040f;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.ProcessType;
import ru.yoomoney.sdk.march.Command;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u0001:\u0007\u0003\u0004\u0005\u0006\u0007\b\tB\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\n"}, m150671d2 = {"Lru/yoomoney/sdk/auth/password/finish/PasswordFinish;", "", "()V", "Action", "AnalyticsLogger", "BusinessLogic", "BusinessLogicEventsSender", "CommandProcessor", "Effect", "State", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PasswordFinish {

    @NotNull
    public static final PasswordFinish INSTANCE = new PasswordFinish();

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0004\u0007\b\t\n¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$Action;", "", "()V", "CancelLogin", "CloseWithResult", "Login", "SendAnalyticsForScreen", "Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$Action$CancelLogin;", "Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$Action$CloseWithResult;", "Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$Action$Login;", "Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$Action$SendAnalyticsForScreen;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static abstract class Action {

        /* JADX INFO: loaded from: classes7.dex */
        @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m150671d2 = {"Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$Action$CancelLogin;", "Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$Action;", "()V", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class CancelLogin extends Action {

            @NotNull
            public static final CancelLogin INSTANCE = new CancelLogin();

            private CancelLogin() {
                super(null);
            }

            @NotNull
            public String toString() {
                String simpleName = CancelLogin.class.getSimpleName();
                Intrinsics.m151743i(simpleName, "javaClass.simpleName");
                return simpleName;
            }
        }

        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$Action$CloseWithResult;", "Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$Action;", "data", "Landroid/content/Intent;", "(Landroid/content/Intent;)V", "getData", "()Landroid/content/Intent;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class CloseWithResult extends Action {

            @NotNull
            private final Intent data;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CloseWithResult(@NotNull Intent data) {
                super(null);
                Intrinsics.m151744j(data, "data");
                this.data = data;
            }

            public static /* synthetic */ CloseWithResult copy$default(CloseWithResult closeWithResult, Intent intent, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    intent = closeWithResult.data;
                }
                return closeWithResult.copy(intent);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Intent getData() {
                return this.data;
            }

            @NotNull
            public final CloseWithResult copy(@NotNull Intent data) {
                Intrinsics.m151744j(data, "data");
                return new CloseWithResult(data);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof CloseWithResult) && Intrinsics.m151739e(this.data, ((CloseWithResult) other).data);
            }

            @NotNull
            public final Intent getData() {
                return this.data;
            }

            public int hashCode() {
                return this.data.hashCode();
            }

            @NotNull
            public String toString() {
                return "CloseWithResult(data=" + this.data + ")";
            }
        }

        /* JADX INFO: loaded from: classes5.dex */
        @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m150671d2 = {"Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$Action$Login;", "Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$Action;", "()V", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class Login extends Action {

            @NotNull
            public static final Login INSTANCE = new Login();

            private Login() {
                super(null);
            }

            @NotNull
            public String toString() {
                String simpleName = Login.class.getSimpleName();
                Intrinsics.m151743i(simpleName, "javaClass.simpleName");
                return simpleName;
            }
        }

        /* JADX INFO: loaded from: classes13.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$Action$SendAnalyticsForScreen;", "Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$Action;", "processType", "Lru/yoomoney/sdk/auth/api/ProcessType;", "(Lru/yoomoney/sdk/auth/api/ProcessType;)V", "getProcessType", "()Lru/yoomoney/sdk/auth/api/ProcessType;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class SendAnalyticsForScreen extends Action {

            @NotNull
            private final ProcessType processType;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SendAnalyticsForScreen(@NotNull ProcessType processType) {
                super(null);
                Intrinsics.m151744j(processType, "processType");
                this.processType = processType;
            }

            public static /* synthetic */ SendAnalyticsForScreen copy$default(SendAnalyticsForScreen sendAnalyticsForScreen, ProcessType processType, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    processType = sendAnalyticsForScreen.processType;
                }
                return sendAnalyticsForScreen.copy(processType);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final ProcessType getProcessType() {
                return this.processType;
            }

            @NotNull
            public final SendAnalyticsForScreen copy(@NotNull ProcessType processType) {
                Intrinsics.m151744j(processType, "processType");
                return new SendAnalyticsForScreen(processType);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SendAnalyticsForScreen) && this.processType == ((SendAnalyticsForScreen) other).processType;
            }

            @NotNull
            public final ProcessType getProcessType() {
                return this.processType;
            }

            public int hashCode() {
                return this.processType.hashCode();
            }

            @NotNull
            public String toString() {
                return "SendAnalyticsForScreen(processType=" + this.processType + ")";
            }
        }

        private Action() {
        }

        public /* synthetic */ Action(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$AnalyticsLogger;", "", "invoke", "", "state", "Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$State;", "action", "Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$Action;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public interface AnalyticsLogger {
        void invoke(@NotNull State state, @NotNull Action action);
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u000024\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00040\u0001J9\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00042\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H¦\u0002¨\u0006\n"}, m150671d2 = {"Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$BusinessLogic;", "Lkotlin/Function2;", "Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$State;", "Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$Action;", "Lkotlin/Triple;", "Lru/yoomoney/sdk/march/Command;", "Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$Effect;", "invoke", "state", "action", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public interface BusinessLogic extends Function2<State, Action, Triple<? extends State, ? extends Command<?, ? extends Action>, ? extends Effect>> {
        @Override // kotlin.jvm.functions.Function2
        /* synthetic */ Object invoke(Object obj, Object obj2);

        @NotNull
        Triple<State, Command<?, Action>, Effect> invoke(@NotNull State state, @NotNull Action action);
    }

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, m150671d2 = {"Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$BusinessLogicEventsSender;", "", "send", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public interface BusinessLogicEventsSender {
        void send();
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J#\u0010\u0002\u001a\u00020\u00032\u0010\u0010\u0004\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u00030\u0005H¦Bø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, m150671d2 = {"Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$CommandProcessor;", "", "invoke", "Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$Action;", InterfaceC14040f.b.COMMAND, "Lru/yoomoney/sdk/march/Command;", "(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public interface CommandProcessor {
        @Nullable
        Object invoke(@NotNull Command<?, ? extends Action> command, @NotNull Continuation<? super Action> continuation);
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, m150671d2 = {"Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$Effect;", "", "()V", "FinishWithResult", "ShowLogin", "Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$Effect$FinishWithResult;", "Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$Effect$ShowLogin;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static abstract class Effect {

        /* JADX INFO: loaded from: classes9.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$Effect$FinishWithResult;", "Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$Effect;", "data", "Landroid/content/Intent;", "(Landroid/content/Intent;)V", "getData", "()Landroid/content/Intent;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class FinishWithResult extends Effect {

            @NotNull
            private final Intent data;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public FinishWithResult(@NotNull Intent data) {
                super(null);
                Intrinsics.m151744j(data, "data");
                this.data = data;
            }

            public static /* synthetic */ FinishWithResult copy$default(FinishWithResult finishWithResult, Intent intent, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    intent = finishWithResult.data;
                }
                return finishWithResult.copy(intent);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Intent getData() {
                return this.data;
            }

            @NotNull
            public final FinishWithResult copy(@NotNull Intent data) {
                Intrinsics.m151744j(data, "data");
                return new FinishWithResult(data);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof FinishWithResult) && Intrinsics.m151739e(this.data, ((FinishWithResult) other).data);
            }

            @NotNull
            public final Intent getData() {
                return this.data;
            }

            public int hashCode() {
                return this.data.hashCode();
            }

            @NotNull
            public String toString() {
                return "FinishWithResult(data=" + this.data + ")";
            }
        }

        /* JADX INFO: loaded from: classes11.dex */
        @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m150671d2 = {"Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$Effect$ShowLogin;", "Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$Effect;", "()V", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class ShowLogin extends Effect {

            @NotNull
            public static final ShowLogin INSTANCE = new ShowLogin();

            private ShowLogin() {
                super(null);
            }

            @NotNull
            public String toString() {
                String simpleName = ShowLogin.class.getSimpleName();
                Intrinsics.m151743i(simpleName, "javaClass.simpleName");
                return simpleName;
            }
        }

        private Effect() {
        }

        public /* synthetic */ Effect(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, m150671d2 = {"Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$State;", "", "()V", "Content", "Login", "Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$State$Content;", "Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$State$Login;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static abstract class State {

        /* JADX INFO: loaded from: classes4.dex */
        @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m150671d2 = {"Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$State$Content;", "Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$State;", "()V", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class Content extends State {

            @NotNull
            public static final Content INSTANCE = new Content();

            private Content() {
                super(null);
            }

            @NotNull
            public String toString() {
                String simpleName = Content.class.getSimpleName();
                Intrinsics.m151743i(simpleName, "javaClass.simpleName");
                return simpleName;
            }
        }

        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m150671d2 = {"Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$State$Login;", "Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$State;", "()V", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class Login extends State {

            @NotNull
            public static final Login INSTANCE = new Login();

            private Login() {
                super(null);
            }

            @NotNull
            public String toString() {
                String simpleName = Login.class.getSimpleName();
                Intrinsics.m151743i(simpleName, "javaClass.simpleName");
                return simpleName;
            }
        }

        private State() {
        }

        public /* synthetic */ State(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private PasswordFinish() {
    }
}
