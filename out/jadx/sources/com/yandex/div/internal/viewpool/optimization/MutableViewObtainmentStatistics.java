package com.yandex.div.internal.viewpool.optimization;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0010\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\fR$\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0011\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m150671d2 = {"Lcom/yandex/div/internal/viewpool/optimization/MutableViewObtainmentStatistics;", "Lcom/yandex/div/internal/viewpool/optimization/PerformanceDependentSession$ViewObtainmentStatistics;", "<init>", "()V", "", "availableViews", "", "isObtainedWithBlock", "", "c", "(IZ)V", "a", "I", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)V", "maxSuccessiveBlocked", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "currentSuccessiveBlocked", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "e", "(Ljava/lang/Integer;)V", "minUnused", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
final class MutableViewObtainmentStatistics extends PerformanceDependentSession.ViewObtainmentStatistics {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private int maxSuccessiveBlocked;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int currentSuccessiveBlocked;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Integer minUnused;

    public MutableViewObtainmentStatistics() {
        super(null);
    }

    @Override // com.yandex.div.internal.viewpool.optimization.PerformanceDependentSession.ViewObtainmentStatistics
    /* JADX INFO: renamed from: a, reason: from getter */
    public int getMaxSuccessiveBlocked() {
        return this.maxSuccessiveBlocked;
    }

    @Override // com.yandex.div.internal.viewpool.optimization.PerformanceDependentSession.ViewObtainmentStatistics
    /* JADX INFO: renamed from: b, reason: from getter */
    public Integer getMinUnused() {
        return this.minUnused;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002d A[Catch: all -> 0x0015, TryCatch #0 {all -> 0x0015, blocks: (B:4:0x0003, B:6:0x000f, B:14:0x0034, B:9:0x0017, B:11:0x0020, B:13:0x002d), top: B:19:0x0001 }] */
    /* JADX INFO: renamed from: c */
    public final void m123649c(int availableViews, boolean isObtainedWithBlock) {
        synchronized (this) {
            try {
                if (isObtainedWithBlock) {
                    int i3 = this.currentSuccessiveBlocked + 1;
                    this.currentSuccessiveBlocked = i3;
                    if (i3 > getMaxSuccessiveBlocked()) {
                        m123650d(this.currentSuccessiveBlocked);
                    }
                } else {
                    this.currentSuccessiveBlocked = 0;
                    if (getMinUnused() != null) {
                        Integer minUnused = getMinUnused();
                        Intrinsics.m151741g(minUnused);
                        if (availableViews < minUnused.intValue()) {
                            m123651e(Integer.valueOf(availableViews));
                        }
                    } else {
                        m123651e(Integer.valueOf(availableViews));
                    }
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m123650d(int i3) {
        this.maxSuccessiveBlocked = i3;
    }

    /* JADX INFO: renamed from: e */
    public void m123651e(Integer num) {
        this.minUnused = num;
    }
}
