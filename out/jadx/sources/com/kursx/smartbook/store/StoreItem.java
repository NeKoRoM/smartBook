package com.kursx.smartbook.store;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\f\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, m150671d2 = {"Lcom/kursx/smartbook/store/StoreItem;", "", "<init>", "()V", "PageItem", "ProductItem", "Translator", "SubTitle", "TextTranslators", "Divider", "SubscriptionType", "RestrictedAccessType", "Lcom/kursx/smartbook/store/StoreItem$Divider;", "Lcom/kursx/smartbook/store/StoreItem$ProductItem;", "Lcom/kursx/smartbook/store/StoreItem$RestrictedAccessType;", "Lcom/kursx/smartbook/store/StoreItem$SubTitle;", "Lcom/kursx/smartbook/store/StoreItem$SubscriptionType;", "Lcom/kursx/smartbook/store/StoreItem$TextTranslators;", "Lcom/kursx/smartbook/store/StoreItem$Translator;", "store_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public abstract class StoreItem {

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/store/StoreItem$Divider;", "Lcom/kursx/smartbook/store/StoreItem;", "<init>", "()V", "store_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Divider extends StoreItem {

        /* JADX INFO: renamed from: a */
        public static final Divider f119241a = new Divider();

        private Divider() {
            super(null);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\bf\u0018\u00002\u00020\u0001R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\bR\u0014\u0010\u0011\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\f¨\u0006\u0012"}, m150671d2 = {"Lcom/kursx/smartbook/store/StoreItem$PageItem;", "", "Ljava/io/File;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/io/File;", "video", "", "a", "()Ljava/lang/String;", "videoLink", "", "getTitle", "()I", "title", "getDescription", "description", "getBackgroundColor", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "store_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public interface PageItem {
        /* JADX INFO: renamed from: a */
        String getVideoLink();

        /* JADX INFO: renamed from: b */
        File getVideo();

        int getBackgroundColor();

        String getDescription();

        int getTitle();
    }

    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002BK\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0017\u0010\u0012R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0013\u0010\u001bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0014\u001a\u0004\b\u000f\u0010\u0016R\u001a\u0010\f\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0010\u001a\u0004\b\u001e\u0010\u0012¨\u0006\u001f"}, m150671d2 = {"Lcom/kursx/smartbook/store/StoreItem$ProductItem;", "Lcom/kursx/smartbook/store/StoreItem;", "Lcom/kursx/smartbook/store/StoreItem$PageItem;", "", "title", "", "shortDescription", "description", "image", "Ljava/io/File;", "video", "videoLink", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "<init>", "(ILjava/lang/String;Ljava/lang/String;ILjava/io/File;Ljava/lang/String;I)V", "a", "I", "getTitle", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/String;", "c", "getDescription", "e", "Ljava/io/File;", "()Ljava/io/File;", "f", "g", "getBackgroundColor", "store_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class ProductItem extends StoreItem implements PageItem {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int title;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String shortDescription;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String description;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final int image;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final File video;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final String videoLink;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final int backgroundColor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProductItem(int i3, String shortDescription, String description, int i4, File file, String str, int i5) {
            super(null);
            Intrinsics.m151744j(shortDescription, "shortDescription");
            Intrinsics.m151744j(description, "description");
            this.title = i3;
            this.shortDescription = shortDescription;
            this.description = description;
            this.image = i4;
            this.video = file;
            this.videoLink = str;
            this.backgroundColor = i5;
        }

        public /* synthetic */ ProductItem(int i3, String str, String str2, int i4, File file, String str3, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
            this(i3, str, str2, i4, (i6 & 16) != 0 ? null : file, (i6 & 32) != 0 ? null : str3, i5);
        }

        @Override // com.kursx.smartbook.store.StoreItem.PageItem
        /* JADX INFO: renamed from: a, reason: from getter */
        public String getVideoLink() {
            return this.videoLink;
        }

        @Override // com.kursx.smartbook.store.StoreItem.PageItem
        /* JADX INFO: renamed from: b, reason: from getter */
        public File getVideo() {
            return this.video;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getImage() {
            return this.image;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getShortDescription() {
            return this.shortDescription;
        }

        @Override // com.kursx.smartbook.store.StoreItem.PageItem
        public int getBackgroundColor() {
            return this.backgroundColor;
        }

        @Override // com.kursx.smartbook.store.StoreItem.PageItem
        public String getDescription() {
            return this.description;
        }

        @Override // com.kursx.smartbook.store.StoreItem.PageItem
        public int getTitle() {
            return this.title;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/store/StoreItem$RestrictedAccessType;", "Lcom/kursx/smartbook/store/StoreItem;", "<init>", "()V", "store_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class RestrictedAccessType extends StoreItem {

        /* JADX INFO: renamed from: a */
        public static final RestrictedAccessType f119249a = new RestrictedAccessType();

        private RestrictedAccessType() {
            super(null);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\n¨\u0006\r"}, m150671d2 = {"Lcom/kursx/smartbook/store/StoreItem$SubTitle;", "Lcom/kursx/smartbook/store/StoreItem;", "", "title", "colorRes", "<init>", "(II)V", "a", "I", "getTitle", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "store_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class SubTitle extends StoreItem {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int title;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final int colorRes;

        public SubTitle(int i3, int i4) {
            super(null);
            this.title = i3;
            this.colorRes = i4;
        }

        public /* synthetic */ SubTitle(int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this(i3, (i5 & 2) != 0 ? com.kursx.smartbook.res.R.color.f114208t : i4);
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getColorRes() {
            return this.colorRes;
        }

        public final int getTitle() {
            return this.title;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/store/StoreItem$SubscriptionType;", "Lcom/kursx/smartbook/store/StoreItem;", "<init>", "()V", "store_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class SubscriptionType extends StoreItem {

        /* JADX INFO: renamed from: a */
        public static final SubscriptionType f119252a = new SubscriptionType();

        private SubscriptionType() {
            super(null);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u00020\u00012\u00020\u0002B9\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0011\u0010\u0017R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\r\u0010\u0014R\u001a\u0010\n\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u000e\u001a\u0004\b\u001a\u0010\u0010¨\u0006\u001b"}, m150671d2 = {"Lcom/kursx/smartbook/store/StoreItem$TextTranslators;", "Lcom/kursx/smartbook/store/StoreItem;", "Lcom/kursx/smartbook/store/StoreItem$PageItem;", "", "title", "", "description", "Ljava/io/File;", "video", "videoLink", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "<init>", "(ILjava/lang/String;Ljava/io/File;Ljava/lang/String;I)V", "a", "I", "getTitle", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getDescription", "()Ljava/lang/String;", "c", "Ljava/io/File;", "()Ljava/io/File;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "getBackgroundColor", "store_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class TextTranslators extends StoreItem implements PageItem {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int title;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String description;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final File video;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final String videoLink;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final int backgroundColor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TextTranslators(int i3, String description, File file, String str, int i4) {
            super(null);
            Intrinsics.m151744j(description, "description");
            this.title = i3;
            this.description = description;
            this.video = file;
            this.videoLink = str;
            this.backgroundColor = i4;
        }

        @Override // com.kursx.smartbook.store.StoreItem.PageItem
        /* JADX INFO: renamed from: a, reason: from getter */
        public String getVideoLink() {
            return this.videoLink;
        }

        @Override // com.kursx.smartbook.store.StoreItem.PageItem
        /* JADX INFO: renamed from: b, reason: from getter */
        public File getVideo() {
            return this.video;
        }

        @Override // com.kursx.smartbook.store.StoreItem.PageItem
        public int getBackgroundColor() {
            return this.backgroundColor;
        }

        @Override // com.kursx.smartbook.store.StoreItem.PageItem
        public String getDescription() {
            return this.description;
        }

        @Override // com.kursx.smartbook.store.StoreItem.PageItem
        public int getTitle() {
            return this.title;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u00020\u00012\u00020\u0002BC\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u000f\u001a\u0004\b\u0016\u0010\u0011R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0012\u0010\u0019R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0013\u001a\u0004\b\u000e\u0010\u0015R\u001a\u0010\u000b\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u000f\u001a\u0004\b\u001c\u0010\u0011¨\u0006\u001d"}, m150671d2 = {"Lcom/kursx/smartbook/store/StoreItem$Translator;", "Lcom/kursx/smartbook/store/StoreItem;", "Lcom/kursx/smartbook/store/StoreItem$PageItem;", "", "title", "", "description", "image", "Ljava/io/File;", "video", "videoLink", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "<init>", "(ILjava/lang/String;ILjava/io/File;Ljava/lang/String;I)V", "a", "I", "getTitle", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getDescription", "()Ljava/lang/String;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/io/File;", "()Ljava/io/File;", "e", "f", "getBackgroundColor", "store_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Translator extends StoreItem implements PageItem {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int title;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String description;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final int image;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final File video;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final String videoLink;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final int backgroundColor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Translator(int i3, String description, int i4, File file, String str, int i5) {
            super(null);
            Intrinsics.m151744j(description, "description");
            this.title = i3;
            this.description = description;
            this.image = i4;
            this.video = file;
            this.videoLink = str;
            this.backgroundColor = i5;
        }

        @Override // com.kursx.smartbook.store.StoreItem.PageItem
        /* JADX INFO: renamed from: a, reason: from getter */
        public String getVideoLink() {
            return this.videoLink;
        }

        @Override // com.kursx.smartbook.store.StoreItem.PageItem
        /* JADX INFO: renamed from: b, reason: from getter */
        public File getVideo() {
            return this.video;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getImage() {
            return this.image;
        }

        @Override // com.kursx.smartbook.store.StoreItem.PageItem
        public int getBackgroundColor() {
            return this.backgroundColor;
        }

        @Override // com.kursx.smartbook.store.StoreItem.PageItem
        public String getDescription() {
            return this.description;
        }

        @Override // com.kursx.smartbook.store.StoreItem.PageItem
        public int getTitle() {
            return this.title;
        }
    }

    private StoreItem() {
    }

    public /* synthetic */ StoreItem(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
