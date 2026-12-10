package com.yandex.div.storage;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u0000 \r2\u00020\u0001:\u0001\u001eB#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u00020\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\u0004\b\u000b\u0010\fJ0\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001d\u0010\u001c¨\u0006\u001f"}, m150671d2 = {"Lcom/yandex/div/storage/RawJsonRepositoryResult;", "", "", "Lcom/yandex/div/storage/rawjson/RawJson;", "resultData", "Lcom/yandex/div/storage/RawJsonRepositoryException;", "errors", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "", "data", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/Collection;)Lcom/yandex/div/storage/RawJsonRepositoryResult;", "c", "(Ljava/util/List;Ljava/util/List;)Lcom/yandex/div/storage/RawJsonRepositoryResult;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "f", "()Ljava/util/List;", "e", "Companion", "div-storage_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final /* data */ class RawJsonRepositoryResult {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d */
    private static final RawJsonRepositoryResult f136519d = new RawJsonRepositoryResult(CollectionsKt.m151042n(), CollectionsKt.m151042n());

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final List resultData;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final List errors;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/yandex/div/storage/RawJsonRepositoryResult$Companion;", "", "<init>", "()V", "Lcom/yandex/div/storage/RawJsonRepositoryResult;", "EMPTY", "Lcom/yandex/div/storage/RawJsonRepositoryResult;", "a", "()Lcom/yandex/div/storage/RawJsonRepositoryResult;", "div-storage_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final RawJsonRepositoryResult m124339a() {
            return RawJsonRepositoryResult.f136519d;
        }
    }

    public RawJsonRepositoryResult(List resultData, List errors) {
        Intrinsics.m151744j(resultData, "resultData");
        Intrinsics.m151744j(errors, "errors");
        this.resultData = resultData;
        this.errors = errors;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ RawJsonRepositoryResult m124334d(RawJsonRepositoryResult rawJsonRepositoryResult, List list, List list2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = rawJsonRepositoryResult.resultData;
        }
        if ((i3 & 2) != 0) {
            list2 = rawJsonRepositoryResult.errors;
        }
        return rawJsonRepositoryResult.m124336c(list, list2);
    }

    /* JADX INFO: renamed from: b */
    public final RawJsonRepositoryResult m124335b(Collection data) {
        Intrinsics.m151744j(data, "data");
        return m124334d(this, CollectionsKt.m151106T0(this.resultData, data), null, 2, null);
    }

    /* JADX INFO: renamed from: c */
    public final RawJsonRepositoryResult m124336c(List resultData, List errors) {
        Intrinsics.m151744j(resultData, "resultData");
        Intrinsics.m151744j(errors, "errors");
        return new RawJsonRepositoryResult(resultData, errors);
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final List getErrors() {
        return this.errors;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RawJsonRepositoryResult)) {
            return false;
        }
        RawJsonRepositoryResult rawJsonRepositoryResult = (RawJsonRepositoryResult) other;
        return Intrinsics.m151739e(this.resultData, rawJsonRepositoryResult.resultData) && Intrinsics.m151739e(this.errors, rawJsonRepositoryResult.errors);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final List getResultData() {
        return this.resultData;
    }

    public int hashCode() {
        return (this.resultData.hashCode() * 31) + this.errors.hashCode();
    }

    public String toString() {
        return "RawJsonRepositoryResult(resultData=" + this.resultData + ", errors=" + this.errors + ')';
    }
}
