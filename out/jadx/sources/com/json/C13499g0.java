package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.g0 */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\u0010\u0010\u0003\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u0006\u0010\n\u001a\u00020\tR\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000f¨\u0006\u0013"}, m150671d2 = {"Lcom/ironsource/g0;", "", "", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "Lcom/ironsource/e0;", "auctionPerformanceItem", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "", "I", "sizeLimit", "", "Ljava/util/List;", "performanceSequence", "<init>", "(I)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C13499g0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int sizeLimit;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final List<AdInstancePerformance> performanceSequence = new CopyOnWriteArrayList();

    public C13499g0(int i3) {
        this.sizeLimit = i3;
    }

    /* JADX INFO: renamed from: a */
    private final boolean m94762a() {
        return m94764c() && this.performanceSequence.size() >= this.sizeLimit;
    }

    /* JADX INFO: renamed from: b */
    private final boolean m94763b() {
        return this.sizeLimit == 0;
    }

    /* JADX INFO: renamed from: c */
    private final boolean m94764c() {
        return this.sizeLimit != -1;
    }

    /* JADX INFO: renamed from: a */
    public final void m94765a(@Nullable AdInstancePerformance auctionPerformanceItem) {
        if (m94763b()) {
            return;
        }
        if (m94762a()) {
            CollectionsKt.m151070O(this.performanceSequence);
        }
        if (auctionPerformanceItem == null) {
            auctionPerformanceItem = new AdInstancePerformance(C13728m1.a.NotPartOfWaterfall);
        }
        this.performanceSequence.add(auctionPerformanceItem);
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final String m94766d() {
        List<AdInstancePerformance> list = this.performanceSequence;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((AdInstancePerformance) it.next()).m94350b().ordinal()));
        }
        return CollectionsKt.m151091E0(arrayList, StringUtils.COMMA, null, null, 0, null, null, 62, null);
    }
}
