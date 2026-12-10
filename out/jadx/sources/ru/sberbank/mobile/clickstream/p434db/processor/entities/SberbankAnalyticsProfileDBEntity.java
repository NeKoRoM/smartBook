package ru.sberbank.mobile.clickstream.p434db.processor.entities;

import androidx.room.Entity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.SortedMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Entity
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0016\b\u0003\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0097\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0013\u0010\u0014R0\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m150671d2 = {"Lru/sberbank/mobile/clickstream/db/processor/entities/SberbankAnalyticsProfileDBEntity;", "", "", "ownId", "Ljava/util/SortedMap;", "", "profileMap", "<init>", "(ILjava/util/SortedMap;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "I", "setOwnId", "(I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/SortedMap;", "()Ljava/util/SortedMap;", "c", "(Ljava/util/SortedMap;)V", "ClickstreamCoreLib_release"}, m150672k = 1, m150673mv = {1, 4, 0})
public final /* data */ class SberbankAnalyticsProfileDBEntity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private int ownId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private SortedMap profileMap;

    /* JADX WARN: Multi-variable type inference failed */
    public SberbankAnalyticsProfileDBEntity() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    public SberbankAnalyticsProfileDBEntity(int i3, SortedMap sortedMap) {
        this.ownId = i3;
        this.profileMap = sortedMap;
    }

    public /* synthetic */ SberbankAnalyticsProfileDBEntity(int i3, SortedMap sortedMap, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i3, (i4 & 2) != 0 ? null : sortedMap);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getOwnId() {
        return this.ownId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final SortedMap getProfileMap() {
        return this.profileMap;
    }

    /* JADX INFO: renamed from: c */
    public final void m165745c(SortedMap sortedMap) {
        this.profileMap = sortedMap;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.m151739e(SberbankAnalyticsProfileDBEntity.class, other != null ? other.getClass() : null)) {
            return false;
        }
        if (other != null) {
            return Intrinsics.m151739e(this.profileMap, ((SberbankAnalyticsProfileDBEntity) other).profileMap);
        }
        throw new NullPointerException("null cannot be cast to non-null type ru.sberbank.mobile.clickstream.db.processor.entities.SberbankAnalyticsProfileDBEntity");
    }

    public int hashCode() {
        SortedMap sortedMap = this.profileMap;
        if (sortedMap != null) {
            return sortedMap.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "SberbankAnalyticsProfileDBEntity(ownId=" + this.ownId + ", profileMap=" + this.profileMap + ")";
    }
}
