package com.kursx.smartbook.trial;

import androidx.compose.runtime.internal.StabilityInferred;
import com.arkivanov.mvikotlin.core.store.Store;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001:\u0004\u0005\u0006\u0007\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/trial/TrialStore;", "Lcom/arkivanov/mvikotlin/core/store/Store;", "Lcom/kursx/smartbook/trial/TrialStore$Intent;", "Lcom/kursx/smartbook/trial/TrialStore$State;", "Lcom/kursx/smartbook/trial/TrialStore$Effect;", "Intent", "Message", "Effect", "State", "trial_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface TrialStore extends Store<Intent, State, Effect> {

    /* JADX INFO: loaded from: classes5.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m150671d2 = {"Lcom/kursx/smartbook/trial/TrialStore$Effect;", "", "<init>", "()V", "Close", "ShowStore", "ShowMessage", "Lcom/kursx/smartbook/trial/TrialStore$Effect$Close;", "Lcom/kursx/smartbook/trial/TrialStore$Effect$ShowMessage;", "Lcom/kursx/smartbook/trial/TrialStore$Effect$ShowStore;", "trial_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static abstract class Effect {

        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/trial/TrialStore$Effect$Close;", "Lcom/kursx/smartbook/trial/TrialStore$Effect;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "trial_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final /* data */ class Close extends Effect {

            /* JADX INFO: renamed from: a */
            public static final Close f121114a = new Close();

            private Close() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Close);
            }

            public int hashCode() {
                return 1191118684;
            }

            public String toString() {
                return "Close";
            }
        }

        /* JADX INFO: loaded from: classes14.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\u0007"}, m150671d2 = {"Lcom/kursx/smartbook/trial/TrialStore$Effect$ShowMessage;", "Lcom/kursx/smartbook/trial/TrialStore$Effect;", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", PglCryptUtils.KEY_MESSAGE, "trial_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class ShowMessage extends Effect {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final String message;

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getMessage() {
                return this.message;
            }
        }

        /* JADX INFO: loaded from: classes9.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/trial/TrialStore$Effect$ShowStore;", "Lcom/kursx/smartbook/trial/TrialStore$Effect;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "trial_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final /* data */ class ShowStore extends Effect {

            /* JADX INFO: renamed from: a */
            public static final ShowStore f121116a = new ShowStore();

            private ShowStore() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof ShowStore);
            }

            public int hashCode() {
                return -1040032952;
            }

            public String toString() {
                return "ShowStore";
            }
        }

        private Effect() {
        }

        public /* synthetic */ Effect(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m150671d2 = {"Lcom/kursx/smartbook/trial/TrialStore$Intent;", "", "<init>", "()V", "ShowStore", "Activate", "Close", "Lcom/kursx/smartbook/trial/TrialStore$Intent$Activate;", "Lcom/kursx/smartbook/trial/TrialStore$Intent$Close;", "Lcom/kursx/smartbook/trial/TrialStore$Intent$ShowStore;", "trial_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static abstract class Intent {

        /* JADX INFO: loaded from: classes14.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/trial/TrialStore$Intent$Activate;", "Lcom/kursx/smartbook/trial/TrialStore$Intent;", "<init>", "()V", "trial_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class Activate extends Intent {

            /* JADX INFO: renamed from: a */
            public static final Activate f121117a = new Activate();

            private Activate() {
                super(null);
            }
        }

        /* JADX INFO: loaded from: classes4.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/trial/TrialStore$Intent$Close;", "Lcom/kursx/smartbook/trial/TrialStore$Intent;", "<init>", "()V", "trial_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class Close extends Intent {

            /* JADX INFO: renamed from: a */
            public static final Close f121118a = new Close();

            private Close() {
                super(null);
            }
        }

        /* JADX INFO: loaded from: classes6.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/trial/TrialStore$Intent$ShowStore;", "Lcom/kursx/smartbook/trial/TrialStore$Intent;", "<init>", "()V", "trial_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class ShowStore extends Intent {

            /* JADX INFO: renamed from: a */
            public static final ShowStore f121119a = new ShowStore();

            private ShowStore() {
                super(null);
            }
        }

        private Intent() {
        }

        public /* synthetic */ Intent(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m150671d2 = {"Lcom/kursx/smartbook/trial/TrialStore$Message;", "", "<init>", "()V", "StartProgress", "ShowSuccess", "ShowError", "Lcom/kursx/smartbook/trial/TrialStore$Message$ShowError;", "Lcom/kursx/smartbook/trial/TrialStore$Message$ShowSuccess;", "Lcom/kursx/smartbook/trial/TrialStore$Message$StartProgress;", "trial_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static abstract class Message {

        /* JADX INFO: loaded from: classes11.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Lcom/kursx/smartbook/trial/TrialStore$Message$ShowError;", "Lcom/kursx/smartbook/trial/TrialStore$Message;", "", "error", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "getError", "()Ljava/lang/String;", "trial_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class ShowError extends Message {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final String error;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowError(String error) {
                super(null);
                Intrinsics.m151744j(error, "error");
                this.error = error;
            }
        }

        /* JADX INFO: loaded from: classes14.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/trial/TrialStore$Message$ShowSuccess;", "Lcom/kursx/smartbook/trial/TrialStore$Message;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "trial_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final /* data */ class ShowSuccess extends Message {

            /* JADX INFO: renamed from: a */
            public static final ShowSuccess f121121a = new ShowSuccess();

            private ShowSuccess() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof ShowSuccess);
            }

            public int hashCode() {
                return 1771456382;
            }

            public String toString() {
                return "ShowSuccess";
            }
        }

        /* JADX INFO: loaded from: classes3.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/trial/TrialStore$Message$StartProgress;", "Lcom/kursx/smartbook/trial/TrialStore$Message;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "trial_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final /* data */ class StartProgress extends Message {

            /* JADX INFO: renamed from: a */
            public static final StartProgress f121122a = new StartProgress();

            private StartProgress() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof StartProgress);
            }

            public int hashCode() {
                return 383724519;
            }

            public String toString() {
                return "StartProgress";
            }
        }

        private Message() {
        }

        public /* synthetic */ Message(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m150671d2 = {"Lcom/kursx/smartbook/trial/TrialStore$State;", "", "<init>", "()V", "Initial", "Loading", "Activated", "Lcom/kursx/smartbook/trial/TrialStore$State$Activated;", "Lcom/kursx/smartbook/trial/TrialStore$State$Initial;", "Lcom/kursx/smartbook/trial/TrialStore$State$Loading;", "trial_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static abstract class State {

        /* JADX INFO: loaded from: classes5.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/trial/TrialStore$State$Activated;", "Lcom/kursx/smartbook/trial/TrialStore$State;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "trial_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final /* data */ class Activated extends State {

            /* JADX INFO: renamed from: a */
            public static final Activated f121123a = new Activated();

            private Activated() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Activated);
            }

            public int hashCode() {
                return -285139757;
            }

            public String toString() {
                return "Activated";
            }
        }

        /* JADX INFO: loaded from: classes6.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/trial/TrialStore$State$Initial;", "Lcom/kursx/smartbook/trial/TrialStore$State;", "", "descriptionType", "<init>", "(I)V", "a", "I", "()I", "trial_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class Initial extends State {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final int descriptionType;

            public Initial(int i3) {
                super(null);
                this.descriptionType = i3;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final int getDescriptionType() {
                return this.descriptionType;
            }
        }

        /* JADX INFO: loaded from: classes9.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/trial/TrialStore$State$Loading;", "Lcom/kursx/smartbook/trial/TrialStore$State;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "trial_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final /* data */ class Loading extends State {

            /* JADX INFO: renamed from: a */
            public static final Loading f121125a = new Loading();

            private Loading() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Loading);
            }

            public int hashCode() {
                return -1241510722;
            }

            public String toString() {
                return "Loading";
            }
        }

        private State() {
        }

        public /* synthetic */ State(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
