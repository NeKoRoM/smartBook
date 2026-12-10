package com.yandex.div.storage.templates;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, m150671d2 = {"Lcom/yandex/div/storage/templates/TemplateHashIds;", "", "Collection", "Single", "Lcom/yandex/div/storage/templates/TemplateHashIds$Collection;", "Lcom/yandex/div/storage/templates/TemplateHashIds$Single;", "div-storage_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
interface TemplateHashIds {

    @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u00002\u00020\u0001B\u0018\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\u0088\u0001\u0004\u0092\u0001\b\u0012\u0004\u0012\u00020\u00030\u0002ø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, m150671d2 = {"Lcom/yandex/div/storage/templates/TemplateHashIds$Collection;", "Lcom/yandex/div/storage/templates/TemplateHashIds;", "", "", "ids", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/List;)Ljava/util/List;", "e", "(Ljava/util/List;)Ljava/lang/String;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/util/List;)I", "", "other", "", "c", "(Ljava/util/List;Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "getIds", "()Ljava/util/List;", "div-storage_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @JvmInline
    public static final class Collection implements TemplateHashIds {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final List ids;

        private /* synthetic */ Collection(List list) {
            this.ids = list;
        }

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ Collection m124419a(List list) {
            return new Collection(list);
        }

        /* JADX INFO: renamed from: b */
        public static List m124420b(List ids) {
            Intrinsics.m151744j(ids, "ids");
            return ids;
        }

        /* JADX INFO: renamed from: c */
        public static boolean m124421c(List list, Object obj) {
            return (obj instanceof Collection) && Intrinsics.m151739e(list, ((Collection) obj).getIds());
        }

        /* JADX INFO: renamed from: d */
        public static int m124422d(List list) {
            return list.hashCode();
        }

        /* JADX INFO: renamed from: e */
        public static String m124423e(List list) {
            return "Collection(ids=" + list + ')';
        }

        public boolean equals(Object obj) {
            return m124421c(this.ids, obj);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final /* synthetic */ List getIds() {
            return this.ids;
        }

        public int hashCode() {
            return m124422d(this.ids);
        }

        public String toString() {
            return m124423e(this.ids);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u00002\u00020\u0001B\u0012\u0012\u0006\u0010\u0003\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0005J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\u0088\u0001\u0003\u0092\u0001\u00020\u0002ø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, m150671d2 = {"Lcom/yandex/div/storage/templates/TemplateHashIds$Single;", "Lcom/yandex/div/storage/templates/TemplateHashIds;", "", "id", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Ljava/lang/String;", "e", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;)I", "", "other", "", "c", "(Ljava/lang/String;Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "div-storage_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @JvmInline
    public static final class Single implements TemplateHashIds {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String id;

        private /* synthetic */ Single(String str) {
            this.id = str;
        }

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ Single m124425a(String str) {
            return new Single(str);
        }

        /* JADX INFO: renamed from: b */
        public static String m124426b(String id) {
            Intrinsics.m151744j(id, "id");
            return id;
        }

        /* JADX INFO: renamed from: c */
        public static boolean m124427c(String str, Object obj) {
            return (obj instanceof Single) && Intrinsics.m151739e(str, ((Single) obj).getId());
        }

        /* JADX INFO: renamed from: d */
        public static int m124428d(String str) {
            return str.hashCode();
        }

        /* JADX INFO: renamed from: e */
        public static String m124429e(String str) {
            return "Single(id=" + str + ')';
        }

        public boolean equals(Object obj) {
            return m124427c(this.id, obj);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final /* synthetic */ String getId() {
            return this.id;
        }

        public int hashCode() {
            return m124428d(this.id);
        }

        public String toString() {
            return m124429e(this.id);
        }
    }
}
