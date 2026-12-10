package androidx.privacysandbox.ads.adservices.topics;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0011¨\u0006\u0018"}, m150671d2 = {"Landroidx/privacysandbox/ads/adservices/topics/Topic;", "", "", "taxonomyVersion", "modelVersion", "", "topicId", "<init>", "(JJI)V", "", "toString", "()Ljava/lang/String;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()J", "c", "I", "ads-adservices_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class Topic {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final long TaxonomyVersion;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final long ModelVersion;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final int TopicCode;

    public Topic(long j3, long j4, int i3) {
        this.TaxonomyVersion = j3;
        this.ModelVersion = j4;
        this.TopicCode = i3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getModelVersion() {
        return this.ModelVersion;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getTaxonomyVersion() {
        return this.TaxonomyVersion;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getTopicCode() {
        return this.TopicCode;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Topic)) {
            return false;
        }
        Topic topic = (Topic) other;
        return this.TaxonomyVersion == topic.TaxonomyVersion && this.ModelVersion == topic.ModelVersion && this.TopicCode == topic.TopicCode;
    }

    public int hashCode() {
        return (((AbstractC3742q.m42684a(this.TaxonomyVersion) * 31) + AbstractC3742q.m42684a(this.ModelVersion)) * 31) + this.TopicCode;
    }

    public String toString() {
        return "Topic { " + ("TaxonomyVersion=" + this.TaxonomyVersion + ", ModelVersion=" + this.ModelVersion + ", TopicCode=" + this.TopicCode + " }");
    }
}
