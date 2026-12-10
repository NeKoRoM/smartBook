package ru.yoomoney.sdk.auth.socialAccounts.sberId;

import android.net.Uri;
import com.json.sdk.controller.InterfaceC14040f;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.march.Command;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001:\u0006\u0003\u0004\u0005\u0006\u0007\bB\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\t"}, m150671d2 = {"Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId;", "", "()V", "Action", "AnalyticsLogger", "BusinessLogic", "CommandProcessor", "Effect", "State", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class SberId {

    @NotNull
    public static final SberId INSTANCE = new SberId();

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0003\u0004\u0005\u0006\u0007B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0005\b\t\n\u000b\f¨\u0006\r"}, m150671d2 = {"Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$Action;", "", "()V", "Cancel", "DeeplinkReceived", "Open", "ShowDialog", "WaitForDeeplink", "Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$Action$Cancel;", "Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$Action$DeeplinkReceived;", "Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$Action$Open;", "Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$Action$ShowDialog;", "Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$Action$WaitForDeeplink;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static abstract class Action {

        /* JADX INFO: loaded from: classes13.dex */
        @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\u0016¨\u0006\u0006"}, m150671d2 = {"Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$Action$Cancel;", "Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$Action;", "()V", "toString", "", "kotlin.jvm.PlatformType", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class Cancel extends Action {

            @NotNull
            public static final Cancel INSTANCE = new Cancel();

            private Cancel() {
                super(null);
            }

            public String toString() {
                return Cancel.class.getSimpleName();
            }
        }

        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$Action$DeeplinkReceived;", "Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$Action;", "data", "Landroid/net/Uri;", "(Landroid/net/Uri;)V", "getData", "()Landroid/net/Uri;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class DeeplinkReceived extends Action {

            @NotNull
            private final Uri data;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DeeplinkReceived(@NotNull Uri data) {
                super(null);
                Intrinsics.m151744j(data, "data");
                this.data = data;
            }

            public static /* synthetic */ DeeplinkReceived copy$default(DeeplinkReceived deeplinkReceived, Uri uri, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    uri = deeplinkReceived.data;
                }
                return deeplinkReceived.copy(uri);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Uri getData() {
                return this.data;
            }

            @NotNull
            public final DeeplinkReceived copy(@NotNull Uri data) {
                Intrinsics.m151744j(data, "data");
                return new DeeplinkReceived(data);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof DeeplinkReceived) && Intrinsics.m151739e(this.data, ((DeeplinkReceived) other).data);
            }

            @NotNull
            public final Uri getData() {
                return this.data;
            }

            public int hashCode() {
                return this.data.hashCode();
            }

            @NotNull
            public String toString() {
                return "DeeplinkReceived(data=" + this.data + ")";
            }
        }

        /* JADX INFO: loaded from: classes11.dex */
        @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\u0016¨\u0006\u0006"}, m150671d2 = {"Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$Action$Open;", "Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$Action;", "()V", "toString", "", "kotlin.jvm.PlatformType", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class Open extends Action {

            @NotNull
            public static final Open INSTANCE = new Open();

            private Open() {
                super(null);
            }

            public String toString() {
                return Open.class.getSimpleName();
            }
        }

        /* JADX INFO: loaded from: classes6.dex */
        @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\u0016¨\u0006\u0006"}, m150671d2 = {"Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$Action$ShowDialog;", "Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$Action;", "()V", "toString", "", "kotlin.jvm.PlatformType", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class ShowDialog extends Action {

            @NotNull
            public static final ShowDialog INSTANCE = new ShowDialog();

            private ShowDialog() {
                super(null);
            }

            public String toString() {
                return ShowDialog.class.getSimpleName();
            }
        }

        /* JADX INFO: loaded from: classes12.dex */
        @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\u0016¨\u0006\u0006"}, m150671d2 = {"Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$Action$WaitForDeeplink;", "Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$Action;", "()V", "toString", "", "kotlin.jvm.PlatformType", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class WaitForDeeplink extends Action {

            @NotNull
            public static final WaitForDeeplink INSTANCE = new WaitForDeeplink();

            private WaitForDeeplink() {
                super(null);
            }

            public String toString() {
                return WaitForDeeplink.class.getSimpleName();
            }
        }

        private Action() {
        }

        public /* synthetic */ Action(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$AnalyticsLogger;", "", "invoke", "", "state", "Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$State;", "action", "Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$Action;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public interface AnalyticsLogger {
        void invoke(@NotNull State state, @NotNull Action action);
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u000024\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00040\u0001J9\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00042\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H¦\u0002¨\u0006\n"}, m150671d2 = {"Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$BusinessLogic;", "Lkotlin/Function2;", "Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$State;", "Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$Action;", "Lkotlin/Triple;", "Lru/yoomoney/sdk/march/Command;", "Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$Effect;", "invoke", "state", "action", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public interface BusinessLogic extends Function2<State, Action, Triple<? extends State, ? extends Command<?, ? extends Action>, ? extends Effect>> {
        @Override // kotlin.jvm.functions.Function2
        /* synthetic */ Object invoke(Object obj, Object obj2);

        @NotNull
        Triple<State, Command<?, Action>, Effect> invoke(@NotNull State state, @NotNull Action action);
    }

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J#\u0010\u0002\u001a\u00020\u00032\u0010\u0010\u0004\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u00030\u0005H¦Bø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, m150671d2 = {"Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$CommandProcessor;", "", "invoke", "Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$Action;", InterfaceC14040f.b.COMMAND, "Lru/yoomoney/sdk/march/Command;", "(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public interface CommandProcessor {
        @Nullable
        Object invoke(@NotNull Command<?, ? extends Action> command, @NotNull Continuation<? super Action> continuation);
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, m150671d2 = {"Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$Effect;", "", "()V", "Finish", "FinishWithData", "Open", "Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$Effect$Finish;", "Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$Effect$FinishWithData;", "Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$Effect$Open;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static abstract class Effect {

        /* JADX INFO: loaded from: classes13.dex */
        @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\u0016¨\u0006\u0006"}, m150671d2 = {"Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$Effect$Finish;", "Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$Effect;", "()V", "toString", "", "kotlin.jvm.PlatformType", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class Finish extends Effect {

            @NotNull
            public static final Finish INSTANCE = new Finish();

            private Finish() {
                super(null);
            }

            public String toString() {
                return Finish.class.getSimpleName();
            }
        }

        /* JADX INFO: loaded from: classes5.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$Effect$FinishWithData;", "Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$Effect;", "data", "Landroid/net/Uri;", "(Landroid/net/Uri;)V", "getData", "()Landroid/net/Uri;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class FinishWithData extends Effect {

            @NotNull
            private final Uri data;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public FinishWithData(@NotNull Uri data) {
                super(null);
                Intrinsics.m151744j(data, "data");
                this.data = data;
            }

            public static /* synthetic */ FinishWithData copy$default(FinishWithData finishWithData, Uri uri, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    uri = finishWithData.data;
                }
                return finishWithData.copy(uri);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Uri getData() {
                return this.data;
            }

            @NotNull
            public final FinishWithData copy(@NotNull Uri data) {
                Intrinsics.m151744j(data, "data");
                return new FinishWithData(data);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof FinishWithData) && Intrinsics.m151739e(this.data, ((FinishWithData) other).data);
            }

            @NotNull
            public final Uri getData() {
                return this.data;
            }

            public int hashCode() {
                return this.data.hashCode();
            }

            @NotNull
            public String toString() {
                return "FinishWithData(data=" + this.data + ")";
            }
        }

        /* JADX INFO: loaded from: classes6.dex */
        @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\u0016¨\u0006\u0006"}, m150671d2 = {"Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$Effect$Open;", "Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$Effect;", "()V", "toString", "", "kotlin.jvm.PlatformType", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class Open extends Effect {

            @NotNull
            public static final Open INSTANCE = new Open();

            private Open() {
                super(null);
            }

            public String toString() {
                return Open.class.getSimpleName();
            }
        }

        private Effect() {
        }

        public /* synthetic */ Effect(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, m150671d2 = {"Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$State;", "", "()V", "Empty", "OpenSberDialog", "Waiting", "Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$State$Empty;", "Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$State$OpenSberDialog;", "Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$State$Waiting;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static abstract class State {

        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\u0016¨\u0006\u0006"}, m150671d2 = {"Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$State$Empty;", "Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$State;", "()V", "toString", "", "kotlin.jvm.PlatformType", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class Empty extends State {

            @NotNull
            public static final Empty INSTANCE = new Empty();

            private Empty() {
                super(null);
            }

            public String toString() {
                return Empty.class.getSimpleName();
            }
        }

        /* JADX INFO: loaded from: classes11.dex */
        @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\u0016¨\u0006\u0006"}, m150671d2 = {"Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$State$OpenSberDialog;", "Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$State;", "()V", "toString", "", "kotlin.jvm.PlatformType", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class OpenSberDialog extends State {

            @NotNull
            public static final OpenSberDialog INSTANCE = new OpenSberDialog();

            private OpenSberDialog() {
                super(null);
            }

            public String toString() {
                return OpenSberDialog.class.getSimpleName();
            }
        }

        @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\u0016¨\u0006\u0006"}, m150671d2 = {"Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$State$Waiting;", "Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$State;", "()V", "toString", "", "kotlin.jvm.PlatformType", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class Waiting extends State {

            @NotNull
            public static final Waiting INSTANCE = new Waiting();

            private Waiting() {
                super(null);
            }

            public String toString() {
                return Waiting.class.getSimpleName();
            }
        }

        private State() {
        }

        public /* synthetic */ State(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private SberId() {
    }
}
