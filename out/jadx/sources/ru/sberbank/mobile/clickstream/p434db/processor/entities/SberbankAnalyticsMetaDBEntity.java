package ru.sberbank.mobile.clickstream.p434db.processor.entities;

import androidx.room.Entity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.SortedMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Entity
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0016\b\u0003\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0097\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0015R0\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0016\u001a\u0004\b\u0011\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m150671d2 = {"Lru/sberbank/mobile/clickstream/db/processor/entities/SberbankAnalyticsMetaDBEntity;", "", "", "ownId", "Ljava/util/SortedMap;", "", "metaMap", "<init>", "(ILjava/util/SortedMap;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "setOwnId", "(I)V", "Ljava/util/SortedMap;", "()Ljava/util/SortedMap;", "c", "(Ljava/util/SortedMap;)V", "ClickstreamCoreLib_release"}, m150672k = 1, m150673mv = {1, 4, 0})
public final /* data */ class SberbankAnalyticsMetaDBEntity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private int ownId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private SortedMap metaMap;

    /* JADX WARN: Multi-variable type inference failed */
    public SberbankAnalyticsMetaDBEntity() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    public SberbankAnalyticsMetaDBEntity(int i3, SortedMap sortedMap) {
        this.ownId = i3;
        this.metaMap = sortedMap;
    }

    public /* synthetic */ SberbankAnalyticsMetaDBEntity(int i3, SortedMap sortedMap, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i3, (i4 & 2) != 0 ? null : sortedMap);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final SortedMap getMetaMap() {
        return this.metaMap;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getOwnId() {
        return this.ownId;
    }

    /* JADX INFO: renamed from: c */
    public final void m165742c(SortedMap sortedMap) {
        this.metaMap = sortedMap;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.m151739e(SberbankAnalyticsMetaDBEntity.class, other != null ? other.getClass() : null)) {
            return false;
        }
        if (other != null) {
            return Intrinsics.m151739e(this.metaMap, ((SberbankAnalyticsMetaDBEntity) other).metaMap);
        }
        throw new NullPointerException("null cannot be cast to non-null type ru.sberbank.mobile.clickstream.db.processor.entities.SberbankAnalyticsMetaDBEntity");
    }

    public int hashCode() {
        SortedMap sortedMap = this.metaMap;
        if (sortedMap != null) {
            return sortedMap.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "SberbankAnalyticsMetaDBEntity(ownId=" + this.ownId + ", metaMap=" + this.metaMap + ")";
    }
}
