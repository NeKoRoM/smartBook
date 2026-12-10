package com.kursx.smartbook.known.words.store;

import androidx.compose.animation.AbstractC0536a;
import androidx.compose.runtime.internal.StabilityInferred;
import com.arkivanov.mvikotlin.core.store.Store;
import com.kursx.smartbook.entities.Language;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.newreward.player.view.hybrid.util.MRAIDCommunicatorUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0004\bf\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001:\u0003\u0005\u0006\u0007¨\u0006\b"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/store/KnownWordsStore;", "Lcom/arkivanov/mvikotlin/core/store/Store;", "Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Intent;", "Lcom/kursx/smartbook/known/words/store/KnownWordsStore$State;", "", "Intent", "Message", "State", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface KnownWordsStore extends Store {

    /* JADX INFO: loaded from: classes14.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Intent;", "", "<init>", "()V", "ChangeHighlightSetting", "ShowWords", "Loading", "Remove", "RemoveAll", "InitData", "Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Intent$ChangeHighlightSetting;", "Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Intent$InitData;", "Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Intent$Loading;", "Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Intent$Remove;", "Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Intent$RemoveAll;", "Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Intent$ShowWords;", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static abstract class Intent {

        /* JADX INFO: loaded from: classes2.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Intent$ChangeHighlightSetting;", "Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Intent;", "", "setting", "<init>", "(Z)V", "a", "Z", "()Z", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class ChangeHighlightSetting extends Intent {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final boolean setting;

            public ChangeHighlightSetting(boolean z2) {
                super(null);
                this.setting = z2;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final boolean getSetting() {
                return this.setting;
            }
        }

        /* JADX INFO: loaded from: classes8.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Intent$InitData;", "Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Intent;", "Lcom/kursx/smartbook/entities/Language;", "language", "<init>", "(Lcom/kursx/smartbook/entities/Language;)V", "a", "Lcom/kursx/smartbook/entities/Language;", "()Lcom/kursx/smartbook/entities/Language;", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class InitData extends Intent {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final Language language;

            public InitData(Language language) {
                super(null);
                this.language = language;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final Language getLanguage() {
                return this.language;
            }
        }

        /* JADX INFO: loaded from: classes.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Intent$Loading;", "Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Intent;", "", MRAIDCommunicatorUtil.STATES_LOADING, "<init>", "(Z)V", "a", "Z", "()Z", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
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

        /* JADX INFO: loaded from: classes13.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\b\u001a\u0004\b\n\u0010\t¨\u0006\u000b"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Intent$Remove;", "Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Intent;", "", "language", "word", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class Remove extends Intent {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final String language;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private final String word;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Remove(String language, String word) {
                super(null);
                Intrinsics.m151744j(language, "language");
                Intrinsics.m151744j(word, "word");
                this.language = language;
                this.word = word;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getLanguage() {
                return this.language;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getWord() {
                return this.word;
            }
        }

        /* JADX INFO: loaded from: classes3.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\u0007"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Intent$RemoveAll;", "Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Intent;", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "language", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class RemoveAll extends Intent {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final String language;

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getLanguage() {
                return this.language;
            }
        }

        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Intent$ShowWords;", "Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Intent;", "", "language", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class ShowWords extends Intent {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final String language;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowWords(String language) {
                super(null);
                Intrinsics.m151744j(language, "language");
                this.language = language;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getLanguage() {
                return this.language;
            }
        }

        private Intent() {
        }

        public /* synthetic */ Intent(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Message;", "", "<init>", "()V", "InitLanguages", "ShowWords", "Remove", "ShowLanguage", "ChangeHighlightSetting", "Loading", "RemoveAll", "Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Message$ChangeHighlightSetting;", "Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Message$InitLanguages;", "Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Message$Loading;", "Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Message$Remove;", "Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Message$RemoveAll;", "Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Message$ShowLanguage;", "Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Message$ShowWords;", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static abstract class Message {

        /* JADX INFO: loaded from: classes3.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Message$ChangeHighlightSetting;", "Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Message;", "", "setting", "<init>", "(Z)V", "a", "Z", "()Z", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class ChangeHighlightSetting extends Message {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final boolean setting;

            public ChangeHighlightSetting(boolean z2) {
                super(null);
                this.setting = z2;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final boolean getSetting() {
                return this.setting;
            }
        }

        /* JADX INFO: loaded from: classes8.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Message$InitLanguages;", "Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Message;", "", "Lcom/kursx/smartbook/entities/Direction;", "directions", "<init>", "(Ljava/util/List;)V", "a", "Ljava/util/List;", "()Ljava/util/List;", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class InitLanguages extends Message {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final List directions;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public InitLanguages(List directions) {
                super(null);
                Intrinsics.m151744j(directions, "directions");
                this.directions = directions;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final List getDirections() {
                return this.directions;
            }
        }

        /* JADX INFO: loaded from: classes.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Message$Loading;", "Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Message;", "", MRAIDCommunicatorUtil.STATES_LOADING, "<init>", "(Z)V", "a", "Z", "()Z", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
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

        /* JADX INFO: loaded from: classes14.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Message$Remove;", "Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Message;", "", "word", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class Remove extends Message {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final String word;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Remove(String word) {
                super(null);
                Intrinsics.m151744j(word, "word");
                this.word = word;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getWord() {
                return this.word;
            }
        }

        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Message$RemoveAll;", "Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Message;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final /* data */ class RemoveAll extends Message {

            /* JADX INFO: renamed from: a */
            public static final RemoveAll f110843a = new RemoveAll();

            private RemoveAll() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof RemoveAll);
            }

            public int hashCode() {
                return 1110939260;
            }

            public String toString() {
                return "RemoveAll";
            }
        }

        /* JADX INFO: loaded from: classes11.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Message$ShowLanguage;", "Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Message;", "", "language", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class ShowLanguage extends Message {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final String language;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowLanguage(String language) {
                super(null);
                Intrinsics.m151744j(language, "language");
                this.language = language;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getLanguage() {
                return this.language;
            }
        }

        /* JADX INFO: loaded from: classes13.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Message$ShowWords;", "Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Message;", "", "", "words", "<init>", "(Ljava/util/List;)V", "a", "Ljava/util/List;", "()Ljava/util/List;", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class ShowWords extends Message {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final List words;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowWords(List words) {
                super(null);
                Intrinsics.m151744j(words, "words");
                this.words = words;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final List getWords() {
                return this.words;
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
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJZ\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010 \u001a\u0004\b#\u0010\"R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u0018\u001a\u0004\b\u001f\u0010\u001aR\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u0018\u001a\u0004\b$\u0010\u001a¨\u0006%"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/store/KnownWordsStore$State;", "", "", "isPremium", "Lcom/kursx/smartbook/entities/Language;", "language", "", "", "words", "languages", "highlightSetting", MRAIDCommunicatorUtil.STATES_LOADING, "<init>", "(ZLcom/kursx/smartbook/entities/Language;Ljava/util/List;Ljava/util/List;ZZ)V", "a", "(ZLcom/kursx/smartbook/entities/Language;Ljava/util/List;Ljava/util/List;ZZ)Lcom/kursx/smartbook/known/words/store/KnownWordsStore$State;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "h", "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/entities/Language;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/kursx/smartbook/entities/Language;", "c", "Ljava/util/List;", "g", "()Ljava/util/List;", "e", "f", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final /* data */ class State {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final boolean isPremium;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final Language language;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final List words;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        private final List languages;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        private final boolean highlightSetting;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        private final boolean loading;

        public State(boolean z2, Language language, List words, List languages, boolean z3, boolean z4) {
            Intrinsics.m151744j(words, "words");
            Intrinsics.m151744j(languages, "languages");
            this.isPremium = z2;
            this.language = language;
            this.words = words;
            this.languages = languages;
            this.highlightSetting = z3;
            this.loading = z4;
        }

        public /* synthetic */ State(boolean z2, Language language, List list, List list2, boolean z3, boolean z4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(z2, language, (i3 & 4) != 0 ? CollectionsKt.m151042n() : list, (i3 & 8) != 0 ? CollectionsKt.m151042n() : list2, (i3 & 16) != 0 ? false : z3, (i3 & 32) != 0 ? false : z4);
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ State m103841b(State state, boolean z2, Language language, List list, List list2, boolean z3, boolean z4, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                z2 = state.isPremium;
            }
            if ((i3 & 2) != 0) {
                language = state.language;
            }
            Language language2 = language;
            if ((i3 & 4) != 0) {
                list = state.words;
            }
            List list3 = list;
            if ((i3 & 8) != 0) {
                list2 = state.languages;
            }
            List list4 = list2;
            if ((i3 & 16) != 0) {
                z3 = state.highlightSetting;
            }
            boolean z5 = z3;
            if ((i3 & 32) != 0) {
                z4 = state.loading;
            }
            return state.m103842a(z2, language2, list3, list4, z5, z4);
        }

        /* JADX INFO: renamed from: a */
        public final State m103842a(boolean isPremium, Language language, List words, List languages, boolean highlightSetting, boolean loading) {
            Intrinsics.m151744j(words, "words");
            Intrinsics.m151744j(languages, "languages");
            return new State(isPremium, language, words, languages, highlightSetting, loading);
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getHighlightSetting() {
            return this.highlightSetting;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final Language getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final List getLanguages() {
            return this.languages;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof State)) {
                return false;
            }
            State state = (State) other;
            return this.isPremium == state.isPremium && Intrinsics.m151739e(this.language, state.language) && Intrinsics.m151739e(this.words, state.words) && Intrinsics.m151739e(this.languages, state.languages) && this.highlightSetting == state.highlightSetting && this.loading == state.loading;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getLoading() {
            return this.loading;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final List getWords() {
            return this.words;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final boolean getIsPremium() {
            return this.isPremium;
        }

        public int hashCode() {
            int iM3176a = AbstractC0536a.m3176a(this.isPremium) * 31;
            Language language = this.language;
            return ((((((((iM3176a + (language == null ? 0 : language.hashCode())) * 31) + this.words.hashCode()) * 31) + this.languages.hashCode()) * 31) + AbstractC0536a.m3176a(this.highlightSetting)) * 31) + AbstractC0536a.m3176a(this.loading);
        }

        public String toString() {
            return "State(isPremium=" + this.isPremium + ", language=" + this.language + ", words=" + this.words + ", languages=" + this.languages + ", highlightSetting=" + this.highlightSetting + ", loading=" + this.loading + ")";
        }
    }
}
