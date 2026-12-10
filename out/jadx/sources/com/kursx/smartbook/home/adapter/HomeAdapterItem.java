package com.kursx.smartbook.home.adapter;

import androidx.core.app.NotificationCompat;
import com.json.C14170v8;
import com.json.C14332zm;
import com.kursx.smartbook.home.p216vm.HomeViewModelEvent;
import com.kursx.smartbook.home.raffle.RaffleDto;
import com.kursx.smartbook.p211db.table.Bookmark;
import com.kursx.smartbook.p211db.table.NotificationEntity;
import com.kursx.smartbook.shared.model.C15665SB;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u000f\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u000f\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&¨\u0006'"}, m150671d2 = {"Lcom/kursx/smartbook/home/adapter/HomeAdapterItem;", "", "", "id", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "Import", "BookmarkItem", "Header", "BookExample", "Innovation", "Notification", "App", "AppUpdate", "Raffle", "Button", "PushPermission", "Stars", "Expand", "Site", "FirstDayTrial", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$App;", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$AppUpdate;", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$BookExample;", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$BookmarkItem;", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$Button;", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$Expand;", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$FirstDayTrial;", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$Header;", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$Import;", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$Innovation;", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$Notification;", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$PushPermission;", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$Raffle;", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$Site;", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$Stars;", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public abstract class HomeAdapterItem {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String id;

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u000b\u0010\u000eR#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0014"}, m150671d2 = {"Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$App;", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem;", "", HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, C14170v8.h.f104159W, "Lkotlin/Function1;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "", "onEvent", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/String;", "c", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "e", "Companion", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class App extends HomeAdapterItem {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String packageName;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String key;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final Function1 onEvent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public App(String packageName, String key, Function1 onEvent) {
            super("6" + packageName, null);
            Intrinsics.m151744j(packageName, "packageName");
            Intrinsics.m151744j(key, "key");
            Intrinsics.m151744j(onEvent, "onEvent");
            this.packageName = packageName;
            this.key = key;
            this.onEvent = onEvent;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Function1 getOnEvent() {
            return this.onEvent;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }
    }

    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\n\u0010\u000f¨\u0006\u0012"}, m150671d2 = {"Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$AppUpdate;", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem;", "", "text", "Lkotlin/Function1;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "", "onEvent", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "c", "()Ljava/lang/String;", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Companion", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class AppUpdate extends HomeAdapterItem {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String text;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final Function1 onEvent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AppUpdate(String text, Function1 onEvent) {
            super(C14332zm.f104889e, null);
            Intrinsics.m151744j(text, "text");
            Intrinsics.m151744j(onEvent, "onEvent");
            this.text = text;
            this.onEvent = onEvent;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Function1 getOnEvent() {
            return this.onEvent;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getText() {
            return this.text;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\n\u0010\u000f¨\u0006\u0012"}, m150671d2 = {"Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$BookExample;", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem;", "Lcom/kursx/smartbook/shared/model/SB;", "sb", "Lkotlin/Function1;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "", "onEvent", "<init>", "(Lcom/kursx/smartbook/shared/model/SB;Lkotlin/jvm/functions/Function1;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/shared/model/SB;", "c", "()Lcom/kursx/smartbook/shared/model/SB;", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Companion", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class BookExample extends HomeAdapterItem {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final C15665SB sb;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final Function1 onEvent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BookExample(C15665SB sb, Function1 onEvent) {
            super("3:" + sb.getFilename(), null);
            Intrinsics.m151744j(sb, "sb");
            Intrinsics.m151744j(onEvent, "onEvent");
            this.sb = sb;
            this.onEvent = onEvent;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Function1 getOnEvent() {
            return this.onEvent;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final C15665SB getSb() {
            return this.sb;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0019\u0018\u0000 &2\u00020\u0001:\u0001'B]\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u0013\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R#\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r8\u0006¢\u0006\f\n\u0004\b\u001d\u0010$\u001a\u0004\b\u001e\u0010%¨\u0006("}, m150671d2 = {"Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$BookmarkItem;", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem;", "Lcom/kursx/smartbook/db/table/Bookmark;", "bookmark", "", "name", "author", "language", "thumbnail", "hash", "", NotificationCompat.CATEGORY_PROGRESS, "filename", "Lkotlin/Function1;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "", "onEvent", "<init>", "(Lcom/kursx/smartbook/db/table/Bookmark;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/db/table/Bookmark;", "c", "()Lcom/kursx/smartbook/db/table/Bookmark;", "Ljava/lang/String;", "g", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "f", "j", "h", "Ljava/lang/Integer;", "i", "()Ljava/lang/Integer;", "setProgress", "(Ljava/lang/Integer;)V", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", CampaignEx.JSON_KEY_AD_K, "Companion", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class BookmarkItem extends HomeAdapterItem {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Bookmark bookmark;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String name;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final String author;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final String language;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final String thumbnail;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final String hash;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private Integer progress;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private final String filename;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        private final Function1 onEvent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BookmarkItem(Bookmark bookmark, String name, String author, String language, String thumbnail, String hash, Integer num, String filename, Function1 onEvent) {
            super("1:" + filename + StringUtils.COMMA + num, null);
            Intrinsics.m151744j(bookmark, "bookmark");
            Intrinsics.m151744j(name, "name");
            Intrinsics.m151744j(author, "author");
            Intrinsics.m151744j(language, "language");
            Intrinsics.m151744j(thumbnail, "thumbnail");
            Intrinsics.m151744j(hash, "hash");
            Intrinsics.m151744j(filename, "filename");
            Intrinsics.m151744j(onEvent, "onEvent");
            this.bookmark = bookmark;
            this.name = name;
            this.author = author;
            this.language = language;
            this.thumbnail = thumbnail;
            this.hash = hash;
            this.progress = num;
            this.filename = filename;
            this.onEvent = onEvent;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getAuthor() {
            return this.author;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Bookmark getBookmark() {
            return this.bookmark;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getFilename() {
            return this.filename;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getHash() {
            return this.hash;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final Function1 getOnEvent() {
            return this.onEvent;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final Integer getProgress() {
            return this.progress;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final String getThumbnail() {
            return this.thumbnail;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\u001f\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\t\u0010\u000e¨\u0006\u0011"}, m150671d2 = {"Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$Button;", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem;", "", "textRes", "Lkotlin/Function0;", "", "onEvent", "<init>", "(ILkotlin/jvm/functions/Function0;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "c", "()I", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Companion", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Button extends HomeAdapterItem {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final int textRes;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final Function0 onEvent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Button(int i3, Function0 onEvent) {
            super("10:" + i3, null);
            Intrinsics.m151744j(onEvent, "onEvent");
            this.textRes = i3;
            this.onEvent = onEvent;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Function0 getOnEvent() {
            return this.onEvent;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getTextRes() {
            return this.textRes;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\r"}, m150671d2 = {"Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$Expand;", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem;", "Lkotlin/Function1;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "", "onEvent", "<init>", "(Lkotlin/jvm/functions/Function1;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "c", "Companion", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Expand extends HomeAdapterItem {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Function1 onEvent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Expand(Function1 onEvent) {
            super("13", null);
            Intrinsics.m151744j(onEvent, "onEvent");
            this.onEvent = onEvent;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Function1 getOnEvent() {
            return this.onEvent;
        }
    }

    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0012"}, m150671d2 = {"Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$FirstDayTrial;", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem;", "", "description", "Lkotlin/Function1;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "", "onEvent", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "()Ljava/lang/String;", "c", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Companion", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class FirstDayTrial extends HomeAdapterItem {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String description;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final Function1 onEvent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FirstDayTrial(String description, Function1 onEvent) {
            super("15", null);
            Intrinsics.m151744j(description, "description");
            Intrinsics.m151744j(onEvent, "onEvent");
            this.description = description;
            this.onEvent = onEvent;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Function1 getOnEvent() {
            return this.onEvent;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\f\u0010\u000fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0010\u0010\u0013R#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0018"}, m150671d2 = {"Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$Header;", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem;", "", "title", "button", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", NotificationCompat.CATEGORY_EVENT, "Lkotlin/Function1;", "", "onEvent", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;Lkotlin/jvm/functions/Function1;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "e", "()Ljava/lang/String;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "()Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "f", "Companion", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Header extends HomeAdapterItem {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String title;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String button;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final HomeViewModelEvent event;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final Function1 onEvent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Header(String title, String button, HomeViewModelEvent homeViewModelEvent, Function1 onEvent) {
            super("2:" + title + StringUtils.COMMA + button, null);
            Intrinsics.m151744j(title, "title");
            Intrinsics.m151744j(button, "button");
            Intrinsics.m151744j(onEvent, "onEvent");
            this.title = title;
            this.button = button;
            this.event = homeViewModelEvent;
            this.onEvent = onEvent;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getButton() {
            return this.button;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final HomeViewModelEvent getEvent() {
            return this.event;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final Function1 getOnEvent() {
            return this.onEvent;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getTitle() {
            return this.title;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0012"}, m150671d2 = {"Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$Import;", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem;", "", "closable", "Lkotlin/Function1;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "", "onEvent", "<init>", "(ZLkotlin/jvm/functions/Function1;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "()Z", "c", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Companion", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Import extends HomeAdapterItem {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final boolean closable;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final Function1 onEvent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Import(boolean z2, Function1 onEvent) {
            super("0", null);
            Intrinsics.m151744j(onEvent, "onEvent");
            this.closable = z2;
            this.onEvent = onEvent;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getClosable() {
            return this.closable;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Function1 getOnEvent() {
            return this.onEvent;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000e\u001a\u0004\b\r\u0010\u0010R#\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0012\u0010\u0015¨\u0006\u0018"}, m150671d2 = {"Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$Innovation;", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem;", "", "text", C14170v8.h.f104159W, "url", "date", "Lkotlin/Function1;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "", "onEvent", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "e", "()Ljava/lang/String;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "g", "Companion", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Innovation extends HomeAdapterItem {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String text;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String key;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final String url;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final String date;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final Function1 onEvent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Innovation(String text, String key, String str, String date, Function1 onEvent) {
            super("4:" + text, null);
            Intrinsics.m151744j(text, "text");
            Intrinsics.m151744j(key, "key");
            Intrinsics.m151744j(date, "date");
            Intrinsics.m151744j(onEvent, "onEvent");
            this.text = text;
            this.key = key;
            this.url = str;
            this.date = date;
            this.onEvent = onEvent;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getDate() {
            return this.date;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final Function1 getOnEvent() {
            return this.onEvent;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getUrl() {
            return this.url;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0012"}, m150671d2 = {"Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$Notification;", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem;", "Lcom/kursx/smartbook/db/table/NotificationEntity;", "notification", "Lkotlin/Function1;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "", "onEvent", "<init>", "(Lcom/kursx/smartbook/db/table/NotificationEntity;Lkotlin/jvm/functions/Function1;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/db/table/NotificationEntity;", "()Lcom/kursx/smartbook/db/table/NotificationEntity;", "c", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Companion", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Notification extends HomeAdapterItem {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final NotificationEntity notification;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final Function1 onEvent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Notification(NotificationEntity notification, Function1 onEvent) {
            super("5:" + notification.getDescription(), null);
            Intrinsics.m151744j(notification, "notification");
            Intrinsics.m151744j(onEvent, "onEvent");
            this.notification = notification;
            this.onEvent = onEvent;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final NotificationEntity getNotification() {
            return this.notification;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Function1 getOnEvent() {
            return this.onEvent;
        }
    }

    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\r"}, m150671d2 = {"Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$PushPermission;", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem;", "Lkotlin/Function1;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "", "onEvent", "<init>", "(Lkotlin/jvm/functions/Function1;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "c", "Companion", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class PushPermission extends HomeAdapterItem {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Function1 onEvent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PushPermission(Function1 onEvent) {
            super("11", null);
            Intrinsics.m151744j(onEvent, "onEvent");
            this.onEvent = onEvent;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Function1 getOnEvent() {
            return this.onEvent;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0005\u0010\u0011\"\u0004\b\u0012\u0010\u0013R#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0014\u001a\u0004\b\u000f\u0010\u0015¨\u0006\u0018"}, m150671d2 = {"Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$Raffle;", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem;", "Lcom/kursx/smartbook/home/raffle/RaffleDto;", "dto", "", "isDeleted", "Lkotlin/Function1;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "", "onEvent", "<init>", "(Lcom/kursx/smartbook/home/raffle/RaffleDto;ZLkotlin/jvm/functions/Function1;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/home/raffle/RaffleDto;", "()Lcom/kursx/smartbook/home/raffle/RaffleDto;", "c", "Z", "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Z)V", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "e", "Companion", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Raffle extends HomeAdapterItem {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final RaffleDto dto;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private boolean isDeleted;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final Function1 onEvent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Raffle(RaffleDto dto, boolean z2, Function1 onEvent) {
            super("8:" + dto + StringUtils.COMMA + z2, null);
            Intrinsics.m151744j(dto, "dto");
            Intrinsics.m151744j(onEvent, "onEvent");
            this.dto = dto;
            this.isDeleted = z2;
            this.onEvent = onEvent;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final RaffleDto getDto() {
            return this.dto;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Function1 getOnEvent() {
            return this.onEvent;
        }

        /* JADX INFO: renamed from: d */
        public final void m103178d(boolean z2) {
            this.isDeleted = z2;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\r"}, m150671d2 = {"Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$Site;", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem;", "Lkotlin/Function1;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "", "onEvent", "<init>", "(Lkotlin/jvm/functions/Function1;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "c", "Companion", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Site extends HomeAdapterItem {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Function1 onEvent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Site(Function1 onEvent) {
            super("14", null);
            Intrinsics.m151744j(onEvent, "onEvent");
            this.onEvent = onEvent;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Function1 getOnEvent() {
            return this.onEvent;
        }
    }

    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\r"}, m150671d2 = {"Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$Stars;", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem;", "Lkotlin/Function1;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "", "onEvent", "<init>", "(Lkotlin/jvm/functions/Function1;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "c", "Companion", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Stars extends HomeAdapterItem {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Function1 onEvent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Stars(Function1 onEvent) {
            super("12", null);
            Intrinsics.m151744j(onEvent, "onEvent");
            this.onEvent = onEvent;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Function1 getOnEvent() {
            return this.onEvent;
        }
    }

    private HomeAdapterItem(String str) {
        this.id = str;
    }

    public /* synthetic */ HomeAdapterItem(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getId() {
        return this.id;
    }
}
