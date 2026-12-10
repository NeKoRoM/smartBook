package com.kursx.smartbook.known.words.add;

import androidx.compose.animation.AbstractC0536a;
import androidx.compose.runtime.internal.StabilityInferred;
import com.arkivanov.mvikotlin.core.store.Store;
import com.kursx.smartbook.entities.Direction;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.newreward.player.view.hybrid.util.MRAIDCommunicatorUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001:\u0004\u0005\u0006\u0007\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore;", "Lcom/arkivanov/mvikotlin/core/store/Store;", "Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$Intent;", "Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$State;", "Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$Label;", "Intent", "State", "Message", "Label", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface AddKnownWordsStore extends Store<Intent, State, Label> {

    /* JADX INFO: loaded from: classes13.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$Intent;", "", "<init>", "()V", "SaveWords", "Import", "ParseBigText", "Loading", "Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$Intent$Import;", "Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$Intent$Loading;", "Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$Intent$ParseBigText;", "Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$Intent$SaveWords;", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static abstract class Intent {

        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$Intent$Import;", "Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$Intent;", "", "text", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class Import extends Intent {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final String text;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Import(String text) {
                super(null);
                Intrinsics.m151744j(text, "text");
                this.text = text;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getText() {
                return this.text;
            }
        }

        /* JADX INFO: loaded from: classes2.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$Intent$Loading;", "Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$Intent;", "", MRAIDCommunicatorUtil.STATES_LOADING, "<init>", "(Z)V", "a", "Z", "()Z", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class Loading extends Intent {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final boolean loading;

            public Loading(boolean z2) {
                super(null);
                this.loading = z2;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final boolean getLoading() {
                return this.loading;
            }
        }

        /* JADX INFO: loaded from: classes3.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\b\u001a\u0004\b\n\u0010\t¨\u0006\u000b"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$Intent$ParseBigText;", "Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$Intent;", "", "language", "text", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class ParseBigText extends Intent {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final String language;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private final String text;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ParseBigText(String language, String text) {
                super(null);
                Intrinsics.m151744j(language, "language");
                Intrinsics.m151744j(text, "text");
                this.language = language;
                this.text = text;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getLanguage() {
                return this.language;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getText() {
                return this.text;
            }
        }

        /* JADX INFO: loaded from: classes2.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\b\u001a\u0004\b\n\u0010\t¨\u0006\u000b"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$Intent$SaveWords;", "Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$Intent;", "", "language", "text", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class SaveWords extends Intent {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final String language;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private final String text;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SaveWords(String language, String text) {
                super(null);
                Intrinsics.m151744j(language, "language");
                Intrinsics.m151744j(text, "text");
                this.language = language;
                this.text = text;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getLanguage() {
                return this.language;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getText() {
                return this.text;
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
    @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$Label;", "", "<init>", "()V", "RefreshWords", "Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$Label$RefreshWords;", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static abstract class Label {

        /* JADX INFO: loaded from: classes.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$Label$RefreshWords;", "Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$Label;", "Lcom/kursx/smartbook/entities/Direction;", "direction", "<init>", "(Lcom/kursx/smartbook/entities/Direction;)V", "a", "Lcom/kursx/smartbook/entities/Direction;", "()Lcom/kursx/smartbook/entities/Direction;", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class RefreshWords extends Label {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final Direction direction;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RefreshWords(Direction direction) {
                super(null);
                Intrinsics.m151744j(direction, "direction");
                this.direction = direction;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final Direction getDirection() {
                return this.direction;
            }
        }

        private Label() {
        }

        public /* synthetic */ Label(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$Message;", "", "<init>", "()V", "ShowText", "Loading", "Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$Message$Loading;", "Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$Message$ShowText;", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static abstract class Message {

        /* JADX INFO: loaded from: classes8.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$Message$Loading;", "Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$Message;", "", MRAIDCommunicatorUtil.STATES_LOADING, "<init>", "(Z)V", "a", "Z", "()Z", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class Loading extends Message {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final boolean loading;

            public Loading(boolean z2) {
                super(null);
                this.loading = z2;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final boolean getLoading() {
                return this.loading;
            }
        }

        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$Message$ShowText;", "Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$Message;", "", "text", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class ShowText extends Message {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final String text;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowText(String text) {
                super(null);
                Intrinsics.m151744j(text, "text");
                this.text = text;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getText() {
                return this.text;
            }
        }

        private Message() {
        }

        public /* synthetic */ Message(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ.\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$State;", "", "", "language", "text", "", MRAIDCommunicatorUtil.STATES_LOADING, "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "a", "(Ljava/lang/String;Ljava/lang/String;Z)Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$State;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "e", "Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Z", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final /* data */ class State {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final String language;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final String text;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final boolean loading;

        public State(String language, String text, boolean z2) {
            Intrinsics.m151744j(language, "language");
            Intrinsics.m151744j(text, "text");
            this.language = language;
            this.text = text;
            this.loading = z2;
        }

        public /* synthetic */ State(String str, String str2, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i3 & 4) != 0 ? false : z2);
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ State m103752b(State state, String str, String str2, boolean z2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = state.language;
            }
            if ((i3 & 2) != 0) {
                str2 = state.text;
            }
            if ((i3 & 4) != 0) {
                z2 = state.loading;
            }
            return state.m103753a(str, str2, z2);
        }

        /* JADX INFO: renamed from: a */
        public final State m103753a(String language, String text, boolean loading) {
            Intrinsics.m151744j(language, "language");
            Intrinsics.m151744j(text, "text");
            return new State(language, text, loading);
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getLoading() {
            return this.loading;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof State)) {
                return false;
            }
            State state = (State) other;
            return Intrinsics.m151739e(this.language, state.language) && Intrinsics.m151739e(this.text, state.text) && this.loading == state.loading;
        }

        public int hashCode() {
            return (((this.language.hashCode() * 31) + this.text.hashCode()) * 31) + AbstractC0536a.m3176a(this.loading);
        }

        public String toString() {
            return "State(language=" + this.language + ", text=" + this.text + ", loading=" + this.loading + ")";
        }
    }
}
