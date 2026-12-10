package com.kursx.smartbook.server.exception;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0003\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0001\u0003\n\u000b\f¨\u0006\r"}, m150671d2 = {"Lcom/kursx/smartbook/server/exception/TranslationException;", "Ljava/lang/IllegalArgumentException;", "Lkotlin/IllegalArgumentException;", PglCryptUtils.KEY_MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "AppUpdateNeeded", "TooLongText", "SameLanguage", "Lcom/kursx/smartbook/server/exception/TranslationException$AppUpdateNeeded;", "Lcom/kursx/smartbook/server/exception/TranslationException$SameLanguage;", "Lcom/kursx/smartbook/server/exception/TranslationException$TooLongText;", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public abstract class TranslationException extends IllegalArgumentException {

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/server/exception/TranslationException$AppUpdateNeeded;", "Lcom/kursx/smartbook/server/exception/TranslationException;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final /* data */ class AppUpdateNeeded extends TranslationException {

        /* JADX INFO: renamed from: b */
        public static final AppUpdateNeeded f114763b = new AppUpdateNeeded();

        private AppUpdateNeeded() {
            super("u p d a t e", null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof AppUpdateNeeded);
        }

        public int hashCode() {
            return 390197487;
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "AppUpdateNeeded";
        }
    }

    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"Lcom/kursx/smartbook/server/exception/TranslationException$SameLanguage;", "Lcom/kursx/smartbook/server/exception/TranslationException;", "", "language", "<init>", "(Ljava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class SameLanguage extends TranslationException {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SameLanguage(String language) {
            super("The translation language is the same as the source language", null);
            Intrinsics.m151744j(language, "language");
            this.language = language;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/server/exception/TranslationException$TooLongText;", "Lcom/kursx/smartbook/server/exception/TranslationException;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final /* data */ class TooLongText extends TranslationException {

        /* JADX INFO: renamed from: b */
        public static final TooLongText f114765b = new TooLongText();

        private TooLongText() {
            super("Text to translate is too long", null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof TooLongText);
        }

        public int hashCode() {
            return 1483273613;
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "TooLongText";
        }
    }

    private TranslationException(String str) {
        super(str);
    }

    public /* synthetic */ TranslationException(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }
}
