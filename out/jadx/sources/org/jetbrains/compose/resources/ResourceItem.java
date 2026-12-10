package org.jetbrains.compose.resources;

import androidx.compose.runtime.Immutable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes6.dex */
@Immutable
@InternalResourceApi
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\rR\u001a\u0010\b\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b\u0015\u0010\u001cR\u001a\u0010\t\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001d\u0010\u001c¨\u0006\u001e"}, m150671d2 = {"Lorg/jetbrains/compose/resources/ResourceItem;", "", "", "Lorg/jetbrains/compose/resources/Qualifier;", "qualifiers", "", "path", "", "offset", "size", "<init>", "(Ljava/util/Set;Ljava/lang/String;JJ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Set;", "c", "()Ljava/util/Set;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "J", "()J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "library_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final /* data */ class ResourceItem {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final Set qualifiers;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String path;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final long offset;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final long size;

    public ResourceItem(Set qualifiers, String path, long j3, long j4) {
        Intrinsics.m151744j(qualifiers, "qualifiers");
        Intrinsics.m151744j(path, "path");
        this.qualifiers = qualifiers;
        this.path = path;
        this.offset = j3;
        this.size = j4;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getOffset() {
        return this.offset;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Set getQualifiers() {
        return this.qualifiers;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResourceItem)) {
            return false;
        }
        ResourceItem resourceItem = (ResourceItem) other;
        return Intrinsics.m151739e(this.qualifiers, resourceItem.qualifiers) && Intrinsics.m151739e(this.path, resourceItem.path) && this.offset == resourceItem.offset && this.size == resourceItem.size;
    }

    public int hashCode() {
        return (((((this.qualifiers.hashCode() * 31) + this.path.hashCode()) * 31) + AbstractC3742q.m42684a(this.offset)) * 31) + AbstractC3742q.m42684a(this.size);
    }

    public String toString() {
        return "ResourceItem(qualifiers=" + this.qualifiers + ", path=" + this.path + ", offset=" + this.offset + ", size=" + this.size + ")";
    }
}
