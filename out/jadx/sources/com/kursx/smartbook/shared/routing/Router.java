package com.kursx.smartbook.shared.routing;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.json.C13474fc;
import com.json.C14170v8;
import com.kursx.smartbook.shared.DestinationActivity;
import com.kursx.smartbook.shared.dto.DictionaryOrderAndFiltersDto;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.auth.net.HttpHeaders;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001:\u0002,-J#\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\bJC\u0010\u0010\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014H&¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014H&¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\n2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u001dH&¢\u0006\u0004\b\u001f\u0010 JC\u0010&\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010#\u001a\u00020\n2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$H&¢\u0006\u0004\b&\u0010'J!\u0010*\u001a\u00020\u00062\u0006\u0010)\u001a\u00020(2\b\b\u0002\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b*\u0010+¨\u0006."}, m150671d2 = {"Lcom/kursx/smartbook/shared/routing/Router;", "", "", "url", "", "requestCode", "", "a", "(Ljava/lang/String;Ljava/lang/Integer;)V", C13474fc.c.f100190b, "", "finishSelf", "reader", "", "path", "bookmarkPosition", "c", "(Ljava/lang/String;ZZLjava/util/List;Ljava/lang/Integer;)V", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet;", "type", "Landroid/os/Bundle;", "arguments", "g", "(Lcom/kursx/smartbook/shared/routing/Router$BottomSheet;Landroid/os/Bundle;)V", "Lcom/kursx/smartbook/shared/routing/Router$DestinationFragment;", "fragment", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/kursx/smartbook/shared/routing/Router$DestinationFragment;Landroid/os/Bundle;)V", "new", "Lkotlin/Function1;", "callback", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ZLkotlin/jvm/functions/Function1;)V", "Lcom/kursx/smartbook/shared/DestinationActivity;", "destination", "clearTop", "Landroid/net/Uri;", "data", "f", "(Lcom/kursx/smartbook/shared/DestinationActivity;Landroid/os/Bundle;ZZLandroid/net/Uri;)V", "Landroid/content/Intent;", "intent", "e", "(Landroid/content/Intent;Z)V", "BottomSheet", "DestinationFragment", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface Router {

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0018\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0018\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./0123¨\u00064"}, m150671d2 = {"Lcom/kursx/smartbook/shared/routing/Router$BottomSheet;", "", "<init>", "()V", "TranslationLimit", "QuickSettings", "EmailConfirmation", "BookStatistics", "LanguagePicker", "Pronunciation", "Reword", "News", "DictionarySettings", "CreateChapter", "Report", "Offline", HttpHeaders.AUTHORIZATION, "WordStatistics", "KnownWords", "AdsOffer", "ColorPicker", "Search", "Trial", "FAQ", "Sharing", "StoreVideo", "Export", "WordsExport", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$AdsOffer;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$Authorization;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$BookStatistics;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$ColorPicker;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$CreateChapter;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$DictionarySettings;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$EmailConfirmation;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$Export;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$FAQ;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$KnownWords;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$LanguagePicker;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$News;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$Offline;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$Pronunciation;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$QuickSettings;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$Report;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$Reword;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$Search;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$Sharing;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$StoreVideo;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$TranslationLimit;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$Trial;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$WordStatistics;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$WordsExport;", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static abstract class BottomSheet {

        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$AdsOffer;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet;", "<init>", "()V", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class AdsOffer extends BottomSheet {

            /* JADX INFO: renamed from: a */
            public static final AdsOffer f118289a = new AdsOffer();

            private AdsOffer() {
                super(null);
            }
        }

        /* JADX INFO: loaded from: classes14.dex */
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$Authorization;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet;", "", "requirement", "<init>", "(Z)V", "a", "Z", "()Z", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class Authorization extends BottomSheet {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final boolean requirement;

            public Authorization(boolean z2) {
                super(null);
                this.requirement = z2;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final boolean getRequirement() {
                return this.requirement;
            }
        }

        /* JADX INFO: loaded from: classes14.dex */
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\b\u001a\u0004\b\n\u0010\t¨\u0006\u000b"}, m150671d2 = {"Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$BookStatistics;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet;", "", C13474fc.c.f100190b, "nameId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class BookStatistics extends BottomSheet {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final String fileName;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private final String nameId;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public BookStatistics(String fileName, String nameId) {
                super(null);
                Intrinsics.m151744j(fileName, "fileName");
                Intrinsics.m151744j(nameId, "nameId");
                this.fileName = fileName;
                this.nameId = nameId;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getFileName() {
                return this.fileName;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getNameId() {
                return this.nameId;
            }
        }

        /* JADX INFO: loaded from: classes14.dex */
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$ColorPicker;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet;", "", C14170v8.h.f104159W, "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class ColorPicker extends BottomSheet {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final String key;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ColorPicker(String key) {
                super(null);
                Intrinsics.m151744j(key, "key");
                this.key = key;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getKey() {
                return this.key;
            }
        }

        /* JADX INFO: loaded from: classes4.dex */
        @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$CreateChapter;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet;", "<init>", "()V", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class CreateChapter extends BottomSheet {

            /* JADX INFO: renamed from: a */
            public static final CreateChapter f118294a = new CreateChapter();

            private CreateChapter() {
                super(null);
            }
        }

        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$DictionarySettings;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet;", "<init>", "()V", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class DictionarySettings extends BottomSheet {

            /* JADX INFO: renamed from: a */
            public static final DictionarySettings f118295a = new DictionarySettings();

            private DictionarySettings() {
                super(null);
            }
        }

        /* JADX INFO: loaded from: classes11.dex */
        @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$EmailConfirmation;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet;", "<init>", "()V", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class EmailConfirmation extends BottomSheet {

            /* JADX INFO: renamed from: a */
            public static final EmailConfirmation f118296a = new EmailConfirmation();

            private EmailConfirmation() {
                super(null);
            }
        }

        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$Export;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet;", "Lcom/kursx/smartbook/shared/dto/DictionaryOrderAndFiltersDto;", "settings", "<init>", "(Lcom/kursx/smartbook/shared/dto/DictionaryOrderAndFiltersDto;)V", "a", "Lcom/kursx/smartbook/shared/dto/DictionaryOrderAndFiltersDto;", "()Lcom/kursx/smartbook/shared/dto/DictionaryOrderAndFiltersDto;", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class Export extends BottomSheet {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final DictionaryOrderAndFiltersDto settings;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Export(DictionaryOrderAndFiltersDto settings) {
                super(null);
                Intrinsics.m151744j(settings, "settings");
                this.settings = settings;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final DictionaryOrderAndFiltersDto getSettings() {
                return this.settings;
            }
        }

        /* JADX INFO: loaded from: classes6.dex */
        @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$FAQ;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet;", "<init>", "()V", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class FAQ extends BottomSheet {

            /* JADX INFO: renamed from: a */
            public static final FAQ f118298a = new FAQ();

            private FAQ() {
                super(null);
            }
        }

        /* JADX INFO: loaded from: classes14.dex */
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$KnownWords;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet;", "", "language", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class KnownWords extends BottomSheet {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final String language;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public KnownWords(String language) {
                super(null);
                Intrinsics.m151744j(language, "language");
                this.language = language;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getLanguage() {
                return this.language;
            }
        }

        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$LanguagePicker;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet;", "<init>", "()V", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class LanguagePicker extends BottomSheet {

            /* JADX INFO: renamed from: a */
            public static final LanguagePicker f118300a = new LanguagePicker();

            private LanguagePicker() {
                super(null);
            }
        }

        /* JADX INFO: loaded from: classes4.dex */
        @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$News;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet;", "<init>", "()V", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class News extends BottomSheet {

            /* JADX INFO: renamed from: a */
            public static final News f118301a = new News();

            private News() {
                super(null);
            }
        }

        /* JADX INFO: loaded from: classes14.dex */
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$Offline;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet;", "", C13474fc.c.f100190b, "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class Offline extends BottomSheet {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final String fileName;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Offline(String fileName) {
                super(null);
                Intrinsics.m151744j(fileName, "fileName");
                this.fileName = fileName;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getFileName() {
                return this.fileName;
            }
        }

        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$Pronunciation;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet;", "<init>", "()V", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class Pronunciation extends BottomSheet {

            /* JADX INFO: renamed from: a */
            public static final Pronunciation f118303a = new Pronunciation();

            private Pronunciation() {
                super(null);
            }
        }

        /* JADX INFO: loaded from: classes11.dex */
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$QuickSettings;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet;", "", C13474fc.c.f100190b, "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class QuickSettings extends BottomSheet {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final String fileName;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public QuickSettings(String fileName) {
                super(null);
                Intrinsics.m151744j(fileName, "fileName");
                this.fileName = fileName;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getFileName() {
                return this.fileName;
            }
        }

        @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$Report;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet;", "<init>", "()V", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class Report extends BottomSheet {

            /* JADX INFO: renamed from: a */
            public static final Report f118305a = new Report();

            private Report() {
                super(null);
            }
        }

        /* JADX INFO: loaded from: classes6.dex */
        @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$Reword;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet;", "<init>", "()V", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class Reword extends BottomSheet {

            /* JADX INFO: renamed from: a */
            public static final Reword f118306a = new Reword();

            private Reword() {
                super(null);
            }
        }

        /* JADX INFO: loaded from: classes14.dex */
        @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$Search;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet;", "<init>", "()V", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class Search extends BottomSheet {

            /* JADX INFO: renamed from: a */
            public static final Search f118307a = new Search();

            private Search() {
                super(null);
            }
        }

        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$Sharing;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet;", "<init>", "()V", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class Sharing extends BottomSheet {

            /* JADX INFO: renamed from: a */
            public static final Sharing f118308a = new Sharing();

            private Sharing() {
                super(null);
            }
        }

        /* JADX INFO: loaded from: classes14.dex */
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\t\u001a\u0004\b\b\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\f\u0010\u000b¨\u0006\r"}, m150671d2 = {"Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$StoreVideo;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet;", "", "title", "description", "video", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "c", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class StoreVideo extends BottomSheet {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final String title;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private final String description;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            private final String video;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public StoreVideo(String title, String description, String video) {
                super(null);
                Intrinsics.m151744j(title, "title");
                Intrinsics.m151744j(description, "description");
                Intrinsics.m151744j(video, "video");
                this.title = title;
                this.description = description;
                this.video = video;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getDescription() {
                return this.description;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final String getVideo() {
                return this.video;
            }
        }

        /* JADX INFO: loaded from: classes4.dex */
        @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$TranslationLimit;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet;", "<init>", "()V", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class TranslationLimit extends BottomSheet {

            /* JADX INFO: renamed from: a */
            public static final TranslationLimit f118312a = new TranslationLimit();

            private TranslationLimit() {
                super(null);
            }
        }

        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$Trial;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet;", "<init>", "()V", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class Trial extends BottomSheet {

            /* JADX INFO: renamed from: a */
            public static final Trial f118313a = new Trial();

            private Trial() {
                super(null);
            }
        }

        /* JADX INFO: loaded from: classes11.dex */
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\b\u001a\u0004\b\n\u0010\t¨\u0006\u000b"}, m150671d2 = {"Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$WordStatistics;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet;", "", C13474fc.c.f100190b, "word", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class WordStatistics extends BottomSheet {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final String fileName;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private final String word;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public WordStatistics(String fileName, String str) {
                super(null);
                Intrinsics.m151744j(fileName, "fileName");
                this.fileName = fileName;
                this.word = str;
            }

            public /* synthetic */ WordStatistics(String str, String str2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i3 & 2) != 0 ? null : str2);
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getFileName() {
                return this.fileName;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getWord() {
                return this.word;
            }
        }

        @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lcom/kursx/smartbook/shared/routing/Router$BottomSheet$WordsExport;", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet;", "", "type", "Lcom/kursx/smartbook/shared/dto/DictionaryOrderAndFiltersDto;", "settings", "<init>", "(Ljava/lang/String;Lcom/kursx/smartbook/shared/dto/DictionaryOrderAndFiltersDto;)V", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "Lcom/kursx/smartbook/shared/dto/DictionaryOrderAndFiltersDto;", "()Lcom/kursx/smartbook/shared/dto/DictionaryOrderAndFiltersDto;", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class WordsExport extends BottomSheet {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final String type;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private final DictionaryOrderAndFiltersDto settings;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public WordsExport(String type, DictionaryOrderAndFiltersDto settings) {
                super(null);
                Intrinsics.m151744j(type, "type");
                Intrinsics.m151744j(settings, "settings");
                this.type = type;
                this.settings = settings;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final DictionaryOrderAndFiltersDto getSettings() {
                return this.settings;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getType() {
                return this.type;
            }
        }

        private BottomSheet() {
        }

        public /* synthetic */ BottomSheet(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class DefaultImpls {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m108932a(Router router, String str, boolean z2, boolean z3, List list, Integer num, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openBook");
            }
            boolean z4 = (i3 & 2) != 0 ? false : z2;
            if ((i3 & 16) != 0) {
                num = null;
            }
            router.mo104098c(str, z4, z3, list, num);
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m108933b(Router router, String str, Integer num, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openBrowser");
            }
            if ((i3 & 2) != 0) {
                num = null;
            }
            router.mo104096a(str, num);
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ void m108934c(Router router, DestinationActivity destinationActivity, Bundle bundle, boolean z2, boolean z3, Uri uri, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showActivity");
            }
            router.mo104101f(destinationActivity, (i3 & 2) != 0 ? null : bundle, (i3 & 4) != 0 ? false : z2, (i3 & 8) != 0 ? false : z3, (i3 & 16) != 0 ? null : uri);
        }

        /* JADX INFO: renamed from: d */
        public static /* synthetic */ void m108935d(Router router, BottomSheet bottomSheet, Bundle bundle, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showBottomSheetFragment");
            }
            if ((i3 & 2) != 0) {
                bundle = null;
            }
            router.mo104102g(bottomSheet, bundle);
        }

        /* JADX INFO: renamed from: e */
        public static /* synthetic */ void m108936e(Router router, DestinationFragment destinationFragment, Bundle bundle, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showFragment");
            }
            if ((i3 & 2) != 0) {
                bundle = null;
            }
            router.mo104099d(destinationFragment, bundle);
        }

        /* JADX INFO: renamed from: f */
        public static /* synthetic */ void m108937f(Router router, Intent intent, boolean z2, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startNextActivity");
            }
            if ((i3 & 2) != 0) {
                z2 = false;
            }
            router.mo104100e(intent, z2);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m150671d2 = {"Lcom/kursx/smartbook/shared/routing/Router$DestinationFragment;", "", "<init>", "(Ljava/lang/String;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public enum DestinationFragment {
        Onboarding,
        MainHost;


        /* JADX INFO: renamed from: f */
        private static final /* synthetic */ EnumEntries f118321f = EnumEntriesKt.m151454a(m108938a());
    }

    /* JADX INFO: renamed from: a */
    void mo104096a(String url, Integer requestCode);

    /* JADX INFO: renamed from: b */
    void mo104097b(boolean z2, Function1 callback);

    /* JADX INFO: renamed from: c */
    void mo104098c(String fileName, boolean finishSelf, boolean reader, List path, Integer bookmarkPosition);

    /* JADX INFO: renamed from: d */
    void mo104099d(DestinationFragment fragment, Bundle arguments);

    /* JADX INFO: renamed from: e */
    void mo104100e(Intent intent, boolean finishSelf);

    /* JADX INFO: renamed from: f */
    void mo104101f(DestinationActivity destination, Bundle arguments, boolean finishSelf, boolean clearTop, Uri data);

    /* JADX INFO: renamed from: g */
    void mo104102g(BottomSheet type, Bundle arguments);
}
