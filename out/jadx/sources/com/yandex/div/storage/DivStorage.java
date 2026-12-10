package com.yandex.div.storage;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.storage.database.ExecutionResult;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b`\u0018\u00002\u00020\u0001:\u0004\u001d\u001e\u001f J%\u0010\b\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005H'¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH'¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00110\u0010H'¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000bH&¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u000bH&¢\u0006\u0004\b\u001b\u0010\u001cø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006!À\u0006\u0001"}, m150671d2 = {"Lcom/yandex/div/storage/DivStorage;", "", "", "Lcom/yandex/div/storage/rawjson/RawJson;", "rawJsons", "Lcom/yandex/div/storage/DivDataRepository$ActionOnError;", "actionOnError", "Lcom/yandex/div/storage/database/ExecutionResult;", "e", "(Ljava/util/List;Lcom/yandex/div/storage/DivDataRepository$ActionOnError;)Lcom/yandex/div/storage/database/ExecutionResult;", "", "", "rawJsonIds", "Lcom/yandex/div/storage/DivStorage$LoadDataResult;", "a", "(Ljava/util/Set;)Lcom/yandex/div/storage/DivStorage$LoadDataResult;", "Lkotlin/Function1;", "", "predicate", "Lcom/yandex/div/storage/DivStorage$RemoveResult;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/jvm/functions/Function1;)Lcom/yandex/div/storage/DivStorage$RemoveResult;", "id", "groupId", "c", "(Ljava/lang/String;Ljava/lang/String;)Z", "templateHash", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Z", "LoadDataResult", "RemoveResult", "RestoredRawData", "TemplateReference", "div-storage_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public interface DivStorage {

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0096\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0018\u0010\n¨\u0006\u0019"}, m150671d2 = {"Lcom/yandex/div/storage/DivStorage$LoadDataResult;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "", "restoredData", "Lcom/yandex/div/storage/database/StorageException;", "errors", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "a", "()Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "c", "div-storage_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static /* data */ class LoadDataResult<T> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final List restoredData;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final List errors;

        public LoadDataResult(List restoredData, List errors) {
            Intrinsics.m151744j(restoredData, "restoredData");
            Intrinsics.m151744j(errors, "errors");
            this.restoredData = restoredData;
            this.errors = errors;
        }

        /* JADX INFO: renamed from: a */
        public final List m124263a() {
            return getRestoredData();
        }

        /* JADX INFO: renamed from: b */
        public final List m124264b() {
            return getErrors();
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public List getErrors() {
            return this.errors;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public List getRestoredData() {
            return this.restoredData;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LoadDataResult)) {
                return false;
            }
            LoadDataResult loadDataResult = (LoadDataResult) other;
            return Intrinsics.m151739e(getRestoredData(), loadDataResult.getRestoredData()) && Intrinsics.m151739e(getErrors(), loadDataResult.getErrors());
        }

        public int hashCode() {
            return (getRestoredData().hashCode() * 31) + getErrors().hashCode();
        }

        public String toString() {
            return "LoadDataResult(restoredData=" + getRestoredData() + ", errors=" + getErrors() + ')';
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u000bR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\u0019\u001a\u0004\b\u001a\u0010\r¨\u0006\u001b"}, m150671d2 = {"Lcom/yandex/div/storage/DivStorage$RemoveResult;", "", "", "", "ids", "", "Lcom/yandex/div/storage/database/StorageException;", "errors", "<init>", "(Ljava/util/Set;Ljava/util/List;)V", "a", "()Ljava/util/Set;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/util/List;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/Set;", "getIds", "Ljava/util/List;", "getErrors", "div-storage_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final /* data */ class RemoveResult {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final Set ids;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final List errors;

        public RemoveResult(Set ids, List errors) {
            Intrinsics.m151744j(ids, "ids");
            Intrinsics.m151744j(errors, "errors");
            this.ids = ids;
            this.errors = errors;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Set getIds() {
            return this.ids;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final List getErrors() {
            return this.errors;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RemoveResult)) {
                return false;
            }
            RemoveResult removeResult = (RemoveResult) other;
            return Intrinsics.m151739e(this.ids, removeResult.ids) && Intrinsics.m151739e(this.errors, removeResult.errors);
        }

        public int hashCode() {
            return (this.ids.hashCode() * 31) + this.errors.hashCode();
        }

        public String toString() {
            return "RemoveResult(ids=" + this.ids + ", errors=" + this.errors + ')';
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\u0014R\u001a\u0010\u001b\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\r\u001a\u0004\b\u001a\u0010\u0004¨\u0006\u001c"}, m150671d2 = {"Lcom/yandex/div/storage/DivStorage$RestoredRawData;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getId", "id", "Lorg/json/JSONObject;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lorg/json/JSONObject;", "getDivData", "()Lorg/json/JSONObject;", "divData", "c", "getMetadata", TtmlNode.TAG_METADATA, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getGroupId$div_storage_release", "groupId", "div-storage_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final /* data */ class RestoredRawData {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final String id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final JSONObject divData;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final JSONObject metadata;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        private final String groupId;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RestoredRawData)) {
                return false;
            }
            RestoredRawData restoredRawData = (RestoredRawData) other;
            return Intrinsics.m151739e(this.id, restoredRawData.id) && Intrinsics.m151739e(this.divData, restoredRawData.divData) && Intrinsics.m151739e(this.metadata, restoredRawData.metadata) && Intrinsics.m151739e(this.groupId, restoredRawData.groupId);
        }

        public int hashCode() {
            int iHashCode = ((this.id.hashCode() * 31) + this.divData.hashCode()) * 31;
            JSONObject jSONObject = this.metadata;
            return ((iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31) + this.groupId.hashCode();
        }

        public String toString() {
            return "RestoredRawData(id=" + this.id + ", divData=" + this.divData + ", metadata=" + this.metadata + ", groupId=" + this.groupId + ')';
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u0004R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004¨\u0006\u0016"}, m150671d2 = {"Lcom/yandex/div/storage/DivStorage$TemplateReference;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getGroupId", "groupId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getTemplateId", "templateId", "c", "getTemplateHash", "templateHash", "div-storage_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final /* data */ class TemplateReference {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final String groupId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final String templateId;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final String templateHash;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TemplateReference)) {
                return false;
            }
            TemplateReference templateReference = (TemplateReference) other;
            return Intrinsics.m151739e(this.groupId, templateReference.groupId) && Intrinsics.m151739e(this.templateId, templateReference.templateId) && Intrinsics.m151739e(this.templateHash, templateReference.templateHash);
        }

        public int hashCode() {
            return (((this.groupId.hashCode() * 31) + this.templateId.hashCode()) * 31) + this.templateHash.hashCode();
        }

        public String toString() {
            return "TemplateReference(groupId=" + this.groupId + ", templateId=" + this.templateId + ", templateHash=" + this.templateHash + ')';
        }
    }

    /* JADX INFO: renamed from: a */
    LoadDataResult mo124258a(Set rawJsonIds);

    /* JADX INFO: renamed from: b */
    boolean mo124259b(String templateHash);

    /* JADX INFO: renamed from: c */
    boolean mo124260c(String id, String groupId);

    /* JADX INFO: renamed from: d */
    RemoveResult mo124261d(Function1 predicate);

    /* JADX INFO: renamed from: e */
    ExecutionResult mo124262e(List rawJsons, DivDataRepository.ActionOnError actionOnError);
}
