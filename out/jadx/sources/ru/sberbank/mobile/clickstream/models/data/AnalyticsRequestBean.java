package ru.sberbank.mobile.clickstream.models.data;

import com.google.android.gms.common.Scopes;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R#\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\u0017R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0007¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m150671d2 = {"Lru/sberbank/mobile/clickstream/models/data/AnalyticsRequestBean;", "Ljava/io/Serializable;", "", "", "meta", Scopes.PROFILE, "", "Lru/sberbank/mobile/clickstream/models/data/AnalyticsData;", "data", "<init>", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/Map;", "()Ljava/util/Map;", "c", "getProfile", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/List;", "a", "()Ljava/util/List;", "ClickstreamCoreLib_release"}, m150672k = 1, m150673mv = {1, 4, 0})
public final /* data */ class AnalyticsRequestBean implements Serializable {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final Map meta;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final Map profile;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final List data;

    public AnalyticsRequestBean(Map meta, Map profile, List data) {
        Intrinsics.m151744j(meta, "meta");
        Intrinsics.m151744j(profile, "profile");
        Intrinsics.m151744j(data, "data");
        this.meta = meta;
        this.profile = profile;
        this.data = data;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Map getMeta() {
        return this.meta;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnalyticsRequestBean)) {
            return false;
        }
        AnalyticsRequestBean analyticsRequestBean = (AnalyticsRequestBean) other;
        return Intrinsics.m151739e(this.meta, analyticsRequestBean.meta) && Intrinsics.m151739e(this.profile, analyticsRequestBean.profile) && Intrinsics.m151739e(this.data, analyticsRequestBean.data);
    }

    public int hashCode() {
        Map map = this.meta;
        int iHashCode = (map != null ? map.hashCode() : 0) * 31;
        Map map2 = this.profile;
        int iHashCode2 = (iHashCode + (map2 != null ? map2.hashCode() : 0)) * 31;
        List list = this.data;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "AnalyticsRequestBean(meta=" + this.meta + ", profile=" + this.profile + ", data=" + this.data + ")";
    }
}
