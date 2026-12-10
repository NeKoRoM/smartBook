package com.kursx.smartbook.faq;

import androidx.compose.runtime.internal.StabilityInferred;
import com.arkivanov.mvikotlin.core.store.Store;
import com.kursx.smartbook.common.InstalledFrom;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001:\u0004\u0005\u0006\u0007\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/faq/FaqStore;", "Lcom/arkivanov/mvikotlin/core/store/Store;", "Lcom/kursx/smartbook/faq/FaqStore$Intent;", "Lcom/kursx/smartbook/faq/FaqStore$State;", "Lcom/kursx/smartbook/faq/FaqStore$Effect;", "Intent", "Message", "Effect", "State", "faq_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface FaqStore extends Store<Intent, State, Effect> {

    /* JADX INFO: loaded from: classes14.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, m150671d2 = {"Lcom/kursx/smartbook/faq/FaqStore$Effect;", "", "<init>", "()V", "ShowAbout", "ShowSupport", "OpenMail", "OpenTelegram", "OpenUri", "Close", "Lcom/kursx/smartbook/faq/FaqStore$Effect$Close;", "Lcom/kursx/smartbook/faq/FaqStore$Effect$OpenMail;", "Lcom/kursx/smartbook/faq/FaqStore$Effect$OpenTelegram;", "Lcom/kursx/smartbook/faq/FaqStore$Effect$OpenUri;", "Lcom/kursx/smartbook/faq/FaqStore$Effect$ShowAbout;", "Lcom/kursx/smartbook/faq/FaqStore$Effect$ShowSupport;", "faq_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static abstract class Effect {

        /* JADX INFO: loaded from: classes7.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/faq/FaqStore$Effect$Close;", "Lcom/kursx/smartbook/faq/FaqStore$Effect;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "faq_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final /* data */ class Close extends Effect {

            /* JADX INFO: renamed from: a */
            public static final Close f109437a = new Close();

            private Close() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Close);
            }

            public int hashCode() {
                return -347947940;
            }

            public String toString() {
                return "Close";
            }
        }

        /* JADX INFO: loaded from: classes13.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/faq/FaqStore$Effect$OpenMail;", "Lcom/kursx/smartbook/faq/FaqStore$Effect;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "faq_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final /* data */ class OpenMail extends Effect {

            /* JADX INFO: renamed from: a */
            public static final OpenMail f109438a = new OpenMail();

            private OpenMail() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OpenMail);
            }

            public int hashCode() {
                return 736379453;
            }

            public String toString() {
                return "OpenMail";
            }
        }

        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/faq/FaqStore$Effect$OpenTelegram;", "Lcom/kursx/smartbook/faq/FaqStore$Effect;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "faq_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final /* data */ class OpenTelegram extends Effect {

            /* JADX INFO: renamed from: a */
            public static final OpenTelegram f109439a = new OpenTelegram();

            private OpenTelegram() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OpenTelegram);
            }

            public int hashCode() {
                return -285445497;
            }

            public String toString() {
                return "OpenTelegram";
            }
        }

        /* JADX INFO: loaded from: classes5.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/faq/FaqStore$Effect$OpenUri;", "Lcom/kursx/smartbook/faq/FaqStore$Effect;", "", "url", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "faq_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class OpenUri extends Effect {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final String url;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OpenUri(String url) {
                super(null);
                Intrinsics.m151744j(url, "url");
                this.url = url;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getUrl() {
                return this.url;
            }
        }

        /* JADX INFO: loaded from: classes9.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/faq/FaqStore$Effect$ShowAbout;", "Lcom/kursx/smartbook/faq/FaqStore$Effect;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "faq_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final /* data */ class ShowAbout extends Effect {

            /* JADX INFO: renamed from: a */
            public static final ShowAbout f109441a = new ShowAbout();

            private ShowAbout() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof ShowAbout);
            }

            public int hashCode() {
                return -2107786508;
            }

            public String toString() {
                return "ShowAbout";
            }
        }

        /* JADX INFO: loaded from: classes8.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/faq/FaqStore$Effect$ShowSupport;", "Lcom/kursx/smartbook/faq/FaqStore$Effect;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "faq_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final /* data */ class ShowSupport extends Effect {

            /* JADX INFO: renamed from: a */
            public static final ShowSupport f109442a = new ShowSupport();

            private ShowSupport() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof ShowSupport);
            }

            public int hashCode() {
                return 981653878;
            }

            public String toString() {
                return "ShowSupport";
            }
        }

        private Effect() {
        }

        public /* synthetic */ Effect(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\n\u0004\u0005\u0006\u0007\b\t\n\u000b\f\rB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\n\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017¨\u0006\u0018"}, m150671d2 = {"Lcom/kursx/smartbook/faq/FaqStore$Intent;", "", "<init>", "()V", "ShowAbout", "ShowSupport", "ShowPolicy", "ShowFeedback", "OpenMail", "OpenReddit", "OpenGooglePlay", "OpenTelegram", "OpenX", "OpenUrl", "Lcom/kursx/smartbook/faq/FaqStore$Intent$OpenGooglePlay;", "Lcom/kursx/smartbook/faq/FaqStore$Intent$OpenMail;", "Lcom/kursx/smartbook/faq/FaqStore$Intent$OpenReddit;", "Lcom/kursx/smartbook/faq/FaqStore$Intent$OpenTelegram;", "Lcom/kursx/smartbook/faq/FaqStore$Intent$OpenUrl;", "Lcom/kursx/smartbook/faq/FaqStore$Intent$OpenX;", "Lcom/kursx/smartbook/faq/FaqStore$Intent$ShowAbout;", "Lcom/kursx/smartbook/faq/FaqStore$Intent$ShowFeedback;", "Lcom/kursx/smartbook/faq/FaqStore$Intent$ShowPolicy;", "Lcom/kursx/smartbook/faq/FaqStore$Intent$ShowSupport;", "faq_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static abstract class Intent {

        /* JADX INFO: loaded from: classes5.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/faq/FaqStore$Intent$OpenGooglePlay;", "Lcom/kursx/smartbook/faq/FaqStore$Intent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "faq_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final /* data */ class OpenGooglePlay extends Intent {

            /* JADX INFO: renamed from: a */
            public static final OpenGooglePlay f109443a = new OpenGooglePlay();

            private OpenGooglePlay() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OpenGooglePlay);
            }

            public int hashCode() {
                return 1407534248;
            }

            public String toString() {
                return "OpenGooglePlay";
            }
        }

        /* JADX INFO: loaded from: classes7.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/faq/FaqStore$Intent$OpenMail;", "Lcom/kursx/smartbook/faq/FaqStore$Intent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "faq_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final /* data */ class OpenMail extends Intent {

            /* JADX INFO: renamed from: a */
            public static final OpenMail f109444a = new OpenMail();

            private OpenMail() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OpenMail);
            }

            public int hashCode() {
                return 322847122;
            }

            public String toString() {
                return "OpenMail";
            }
        }

        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/faq/FaqStore$Intent$OpenReddit;", "Lcom/kursx/smartbook/faq/FaqStore$Intent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "faq_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final /* data */ class OpenReddit extends Intent {

            /* JADX INFO: renamed from: a */
            public static final OpenReddit f109445a = new OpenReddit();

            private OpenReddit() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OpenReddit);
            }

            public int hashCode() {
                return 1165125497;
            }

            public String toString() {
                return "OpenReddit";
            }
        }

        /* JADX INFO: loaded from: classes13.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/faq/FaqStore$Intent$OpenTelegram;", "Lcom/kursx/smartbook/faq/FaqStore$Intent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "faq_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final /* data */ class OpenTelegram extends Intent {

            /* JADX INFO: renamed from: a */
            public static final OpenTelegram f109446a = new OpenTelegram();

            private OpenTelegram() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OpenTelegram);
            }

            public int hashCode() {
                return -1880309924;
            }

            public String toString() {
                return "OpenTelegram";
            }
        }

        /* JADX INFO: loaded from: classes2.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/faq/FaqStore$Intent$OpenUrl;", "Lcom/kursx/smartbook/faq/FaqStore$Intent;", "", "url", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "faq_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class OpenUrl extends Intent {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final String url;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OpenUrl(String url) {
                super(null);
                Intrinsics.m151744j(url, "url");
                this.url = url;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getUrl() {
                return this.url;
            }
        }

        /* JADX INFO: loaded from: classes6.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/faq/FaqStore$Intent$OpenX;", "Lcom/kursx/smartbook/faq/FaqStore$Intent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "faq_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final /* data */ class OpenX extends Intent {

            /* JADX INFO: renamed from: a */
            public static final OpenX f109448a = new OpenX();

            private OpenX() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OpenX);
            }

            public int hashCode() {
                return -2071278979;
            }

            public String toString() {
                return "OpenX";
            }
        }

        /* JADX INFO: loaded from: classes14.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/faq/FaqStore$Intent$ShowAbout;", "Lcom/kursx/smartbook/faq/FaqStore$Intent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "faq_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final /* data */ class ShowAbout extends Intent {

            /* JADX INFO: renamed from: a */
            public static final ShowAbout f109449a = new ShowAbout();

            private ShowAbout() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof ShowAbout);
            }

            public int hashCode() {
                return -2042386881;
            }

            public String toString() {
                return "ShowAbout";
            }
        }

        /* JADX INFO: loaded from: classes9.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/faq/FaqStore$Intent$ShowFeedback;", "Lcom/kursx/smartbook/faq/FaqStore$Intent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "faq_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final /* data */ class ShowFeedback extends Intent {

            /* JADX INFO: renamed from: a */
            public static final ShowFeedback f109450a = new ShowFeedback();

            private ShowFeedback() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof ShowFeedback);
            }

            public int hashCode() {
                return 243340179;
            }

            public String toString() {
                return "ShowFeedback";
            }
        }

        /* JADX INFO: loaded from: classes8.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/faq/FaqStore$Intent$ShowPolicy;", "Lcom/kursx/smartbook/faq/FaqStore$Intent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "faq_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final /* data */ class ShowPolicy extends Intent {

            /* JADX INFO: renamed from: a */
            public static final ShowPolicy f109451a = new ShowPolicy();

            private ShowPolicy() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof ShowPolicy);
            }

            public int hashCode() {
                return 1551857856;
            }

            public String toString() {
                return "ShowPolicy";
            }
        }

        /* JADX INFO: loaded from: classes2.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/faq/FaqStore$Intent$ShowSupport;", "Lcom/kursx/smartbook/faq/FaqStore$Intent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "faq_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final /* data */ class ShowSupport extends Intent {

            /* JADX INFO: renamed from: a */
            public static final ShowSupport f109452a = new ShowSupport();

            private ShowSupport() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof ShowSupport);
            }

            public int hashCode() {
                return -593814015;
            }

            public String toString() {
                return "ShowSupport";
            }
        }

        private Intent() {
        }

        public /* synthetic */ Intent(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, m150671d2 = {"Lcom/kursx/smartbook/faq/FaqStore$Message;", "", "<init>", "()V", "ShowAbout", "Lcom/kursx/smartbook/faq/FaqStore$Message$ShowAbout;", "faq_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static abstract class Message {

        /* JADX INFO: loaded from: classes5.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/faq/FaqStore$Message$ShowAbout;", "Lcom/kursx/smartbook/faq/FaqStore$Message;", "<init>", "()V", "faq_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class ShowAbout extends Message {

            /* JADX INFO: renamed from: a */
            public static final ShowAbout f109453a = new ShowAbout();

            private ShowAbout() {
                super(null);
            }
        }

        private Message() {
        }

        public /* synthetic */ Message(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m150671d2 = {"Lcom/kursx/smartbook/faq/FaqStore$State;", "", "<init>", "()V", "Faq", "About", "Support", "Lcom/kursx/smartbook/faq/FaqStore$State$About;", "Lcom/kursx/smartbook/faq/FaqStore$State$Faq;", "Lcom/kursx/smartbook/faq/FaqStore$State$Support;", "faq_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static abstract class State {

        /* JADX INFO: loaded from: classes11.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/faq/FaqStore$State$About;", "Lcom/kursx/smartbook/faq/FaqStore$State;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "faq_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final /* data */ class About extends State {

            /* JADX INFO: renamed from: a */
            public static final About f109454a = new About();

            private About() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof About);
            }

            public int hashCode() {
                return 2061431439;
            }

            public String toString() {
                return "About";
            }
        }

        /* JADX INFO: loaded from: classes13.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u0004¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR)\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0011"}, m150671d2 = {"Lcom/kursx/smartbook/faq/FaqStore$State$Faq;", "Lcom/kursx/smartbook/faq/FaqStore$State;", "Lcom/kursx/smartbook/common/InstalledFrom$Store;", "installedFrom", "", "Lkotlin/Pair;", "Lcom/kursx/smartbook/strings/StringRes;", "", "questions", "<init>", "(Lcom/kursx/smartbook/common/InstalledFrom$Store;Ljava/util/List;)V", "a", "Lcom/kursx/smartbook/common/InstalledFrom$Store;", "()Lcom/kursx/smartbook/common/InstalledFrom$Store;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "()Ljava/util/List;", "faq_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class Faq extends State {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final InstalledFrom.Store installedFrom;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private final List questions;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Faq(InstalledFrom.Store installedFrom, List questions) {
                super(null);
                Intrinsics.m151744j(installedFrom, "installedFrom");
                Intrinsics.m151744j(questions, "questions");
                this.installedFrom = installedFrom;
                this.questions = questions;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final InstalledFrom.Store getInstalledFrom() {
                return this.installedFrom;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final List getQuestions() {
                return this.questions;
            }
        }

        /* JADX INFO: loaded from: classes4.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/faq/FaqStore$State$Support;", "Lcom/kursx/smartbook/faq/FaqStore$State;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "faq_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final /* data */ class Support extends State {

            /* JADX INFO: renamed from: a */
            public static final Support f109457a = new Support();

            private Support() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Support);
            }

            public int hashCode() {
                return 395613777;
            }

            public String toString() {
                return "Support";
            }
        }

        private State() {
        }

        public /* synthetic */ State(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
