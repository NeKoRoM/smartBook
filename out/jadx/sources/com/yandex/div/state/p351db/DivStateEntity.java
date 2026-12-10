package com.yandex.div.state.p351db;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\r\b\u0080\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0014\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u0019\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001a\u0010\rR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\u001d¨\u0006\u001e"}, m150671d2 = {"Lcom/yandex/div/state/db/DivStateEntity;", "", "", "id", "", "cardId", "path", "stateId", "", "modificationTime", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "J", "()J", "div-states_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final /* data */ class DivStateEntity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final int id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String cardId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final String path;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final String stateId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final long modificationTime;

    public DivStateEntity(int i3, String cardId, String path, String stateId, long j3) {
        Intrinsics.m151744j(cardId, "cardId");
        Intrinsics.m151744j(path, "path");
        Intrinsics.m151744j(stateId, "stateId");
        this.id = i3;
        this.cardId = cardId;
        this.path = path;
        this.stateId = stateId;
        this.modificationTime = j3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCardId() {
        return this.cardId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getModificationTime() {
        return this.modificationTime;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getStateId() {
        return this.stateId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DivStateEntity)) {
            return false;
        }
        DivStateEntity divStateEntity = (DivStateEntity) other;
        return this.id == divStateEntity.id && Intrinsics.m151739e(this.cardId, divStateEntity.cardId) && Intrinsics.m151739e(this.path, divStateEntity.path) && Intrinsics.m151739e(this.stateId, divStateEntity.stateId) && this.modificationTime == divStateEntity.modificationTime;
    }

    public int hashCode() {
        return (((((((this.id * 31) + this.cardId.hashCode()) * 31) + this.path.hashCode()) * 31) + this.stateId.hashCode()) * 31) + AbstractC3742q.m42684a(this.modificationTime);
    }

    public String toString() {
        return "DivStateEntity(id=" + this.id + ", cardId=" + this.cardId + ", path=" + this.path + ", stateId=" + this.stateId + ", modificationTime=" + this.modificationTime + ')';
    }
}
