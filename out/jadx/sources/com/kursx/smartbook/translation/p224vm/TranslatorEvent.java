package com.kursx.smartbook.translation.p224vm;

import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.entities.WordTranslator;
import com.kursx.smartbook.shared.UiEvent;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, m150671d2 = {"Lcom/kursx/smartbook/translation/vm/TranslatorEvent;", "Lcom/kursx/smartbook/shared/UiEvent;", "<init>", "()V", "ReceiveSynonyms", "ReceiveExplanation", "ReceiveInitialForm", "ReceiveExamples", "ReceiveDefinitions", "ReceiveTranscription", "ReceiveGramma", "ReceiveEtymology", "Lcom/kursx/smartbook/translation/vm/TranslatorEvent$ReceiveDefinitions;", "Lcom/kursx/smartbook/translation/vm/TranslatorEvent$ReceiveEtymology;", "Lcom/kursx/smartbook/translation/vm/TranslatorEvent$ReceiveExamples;", "Lcom/kursx/smartbook/translation/vm/TranslatorEvent$ReceiveExplanation;", "Lcom/kursx/smartbook/translation/vm/TranslatorEvent$ReceiveGramma;", "Lcom/kursx/smartbook/translation/vm/TranslatorEvent$ReceiveInitialForm;", "Lcom/kursx/smartbook/translation/vm/TranslatorEvent$ReceiveSynonyms;", "Lcom/kursx/smartbook/translation/vm/TranslatorEvent$ReceiveTranscription;", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public abstract class TranslatorEvent implements UiEvent {

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000f\u001a\u0004\b\n\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u000f\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, m150671d2 = {"Lcom/kursx/smartbook/translation/vm/TranslatorEvent$ReceiveDefinitions;", "Lcom/kursx/smartbook/translation/vm/TranslatorEvent;", "Lcom/kursx/smartbook/entities/WordTranslator;", "translator", "", "text", "from", "to", "<init>", "(Lcom/kursx/smartbook/entities/WordTranslator;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "a", "Lcom/kursx/smartbook/entities/WordTranslator;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/kursx/smartbook/entities/WordTranslator;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "()Ljava/lang/String;", "c", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class ReceiveDefinitions extends TranslatorEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final WordTranslator translator;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String text;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String from;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final String to;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReceiveDefinitions(WordTranslator translator, String text, String from, String to) {
            super(null);
            Intrinsics.m151744j(translator, "translator");
            Intrinsics.m151744j(text, "text");
            Intrinsics.m151744j(from, "from");
            Intrinsics.m151744j(to, "to");
            this.translator = translator;
            this.text = text;
            this.from = from;
            this.to = to;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getFrom() {
            return this.from;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getTo() {
            return this.to;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final WordTranslator getTranslator() {
            return this.translator;
        }
    }

    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000f\u001a\u0004\b\n\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u000f\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, m150671d2 = {"Lcom/kursx/smartbook/translation/vm/TranslatorEvent$ReceiveEtymology;", "Lcom/kursx/smartbook/translation/vm/TranslatorEvent;", "Lcom/kursx/smartbook/entities/WordTranslator;", "translator", "", "text", "from", "to", "<init>", "(Lcom/kursx/smartbook/entities/WordTranslator;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "a", "Lcom/kursx/smartbook/entities/WordTranslator;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/kursx/smartbook/entities/WordTranslator;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "()Ljava/lang/String;", "c", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class ReceiveEtymology extends TranslatorEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final WordTranslator translator;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String text;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String from;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final String to;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReceiveEtymology(WordTranslator translator, String text, String from, String to) {
            super(null);
            Intrinsics.m151744j(translator, "translator");
            Intrinsics.m151744j(text, "text");
            Intrinsics.m151744j(from, "from");
            Intrinsics.m151744j(to, "to");
            this.translator = translator;
            this.text = text;
            this.from = from;
            this.to = to;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getFrom() {
            return this.from;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getTo() {
            return this.to;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final WordTranslator getTranslator() {
            return this.translator;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u000e\u001a\u0004\b\t\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Lcom/kursx/smartbook/translation/vm/TranslatorEvent$ReceiveExamples;", "Lcom/kursx/smartbook/translation/vm/TranslatorEvent;", "Lcom/kursx/smartbook/entities/WordTranslator;", "translator", "", "text", "language", "<init>", "(Lcom/kursx/smartbook/entities/WordTranslator;Ljava/lang/String;Ljava/lang/String;)V", "a", "Lcom/kursx/smartbook/entities/WordTranslator;", "c", "()Lcom/kursx/smartbook/entities/WordTranslator;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "()Ljava/lang/String;", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class ReceiveExamples extends TranslatorEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final WordTranslator translator;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String text;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReceiveExamples(WordTranslator translator, String text, String language) {
            super(null);
            Intrinsics.m151744j(translator, "translator");
            Intrinsics.m151744j(text, "text");
            Intrinsics.m151744j(language, "language");
            this.translator = translator;
            this.text = text;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final WordTranslator getTranslator() {
            return this.translator;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u000e\u001a\u0004\b\t\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Lcom/kursx/smartbook/translation/vm/TranslatorEvent$ReceiveExplanation;", "Lcom/kursx/smartbook/translation/vm/TranslatorEvent;", "Lcom/kursx/smartbook/entities/WordTranslator;", "translator", "", "text", "context", "<init>", "(Lcom/kursx/smartbook/entities/WordTranslator;Ljava/lang/String;Ljava/lang/String;)V", "a", "Lcom/kursx/smartbook/entities/WordTranslator;", "c", "()Lcom/kursx/smartbook/entities/WordTranslator;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "()Ljava/lang/String;", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class ReceiveExplanation extends TranslatorEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final WordTranslator translator;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String text;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReceiveExplanation(WordTranslator translator, String text, String context) {
            super(null);
            Intrinsics.m151744j(translator, "translator");
            Intrinsics.m151744j(text, "text");
            Intrinsics.m151744j(context, "context");
            this.translator = translator;
            this.text = text;
            this.context = context;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getContext() {
            return this.context;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final WordTranslator getTranslator() {
            return this.translator;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u000e\u001a\u0004\b\t\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Lcom/kursx/smartbook/translation/vm/TranslatorEvent$ReceiveGramma;", "Lcom/kursx/smartbook/translation/vm/TranslatorEvent;", "Lcom/kursx/smartbook/entities/Translator;", "translator", "", "text", "language", "<init>", "(Lcom/kursx/smartbook/entities/Translator;Ljava/lang/String;Ljava/lang/String;)V", "a", "Lcom/kursx/smartbook/entities/Translator;", "c", "()Lcom/kursx/smartbook/entities/Translator;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "()Ljava/lang/String;", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class ReceiveGramma extends TranslatorEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Translator translator;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String text;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReceiveGramma(Translator translator, String text, String language) {
            super(null);
            Intrinsics.m151744j(translator, "translator");
            Intrinsics.m151744j(text, "text");
            Intrinsics.m151744j(language, "language");
            this.translator = translator;
            this.text = text;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Translator getTranslator() {
            return this.translator;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u000e\u001a\u0004\b\t\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Lcom/kursx/smartbook/translation/vm/TranslatorEvent$ReceiveInitialForm;", "Lcom/kursx/smartbook/translation/vm/TranslatorEvent;", "Lcom/kursx/smartbook/entities/WordTranslator;", "translator", "", "text", "language", "<init>", "(Lcom/kursx/smartbook/entities/WordTranslator;Ljava/lang/String;Ljava/lang/String;)V", "a", "Lcom/kursx/smartbook/entities/WordTranslator;", "c", "()Lcom/kursx/smartbook/entities/WordTranslator;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "()Ljava/lang/String;", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class ReceiveInitialForm extends TranslatorEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final WordTranslator translator;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String text;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReceiveInitialForm(WordTranslator translator, String text, String language) {
            super(null);
            Intrinsics.m151744j(translator, "translator");
            Intrinsics.m151744j(text, "text");
            Intrinsics.m151744j(language, "language");
            this.translator = translator;
            this.text = text;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final WordTranslator getTranslator() {
            return this.translator;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u000e\u001a\u0004\b\t\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Lcom/kursx/smartbook/translation/vm/TranslatorEvent$ReceiveSynonyms;", "Lcom/kursx/smartbook/translation/vm/TranslatorEvent;", "Lcom/kursx/smartbook/entities/WordTranslator;", "translator", "", "text", "language", "<init>", "(Lcom/kursx/smartbook/entities/WordTranslator;Ljava/lang/String;Ljava/lang/String;)V", "a", "Lcom/kursx/smartbook/entities/WordTranslator;", "c", "()Lcom/kursx/smartbook/entities/WordTranslator;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "()Ljava/lang/String;", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class ReceiveSynonyms extends TranslatorEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final WordTranslator translator;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String text;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReceiveSynonyms(WordTranslator translator, String text, String language) {
            super(null);
            Intrinsics.m151744j(translator, "translator");
            Intrinsics.m151744j(text, "text");
            Intrinsics.m151744j(language, "language");
            this.translator = translator;
            this.text = text;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final WordTranslator getTranslator() {
            return this.translator;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u000e\u001a\u0004\b\t\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Lcom/kursx/smartbook/translation/vm/TranslatorEvent$ReceiveTranscription;", "Lcom/kursx/smartbook/translation/vm/TranslatorEvent;", "Lcom/kursx/smartbook/entities/WordTranslator;", "translator", "", "text", "language", "<init>", "(Lcom/kursx/smartbook/entities/WordTranslator;Ljava/lang/String;Ljava/lang/String;)V", "a", "Lcom/kursx/smartbook/entities/WordTranslator;", "c", "()Lcom/kursx/smartbook/entities/WordTranslator;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "()Ljava/lang/String;", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class ReceiveTranscription extends TranslatorEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final WordTranslator translator;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String text;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReceiveTranscription(WordTranslator translator, String text, String language) {
            super(null);
            Intrinsics.m151744j(translator, "translator");
            Intrinsics.m151744j(text, "text");
            Intrinsics.m151744j(language, "language");
            this.translator = translator;
            this.text = text;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final WordTranslator getTranslator() {
            return this.translator;
        }
    }

    private TranslatorEvent() {
    }

    public /* synthetic */ TranslatorEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
