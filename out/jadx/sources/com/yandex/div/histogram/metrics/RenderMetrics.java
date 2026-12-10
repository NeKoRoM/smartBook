package com.yandex.div.histogram.metrics;

import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0017\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\bJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\bJ\r\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u0003R$\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\f\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R$\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000b\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R$\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011R$\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0017\u0010\u0011R$\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0019\u0010\u000f\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\u001c\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0011¨\u0006\u001d"}, m150671d2 = {"Lcom/yandex/div/histogram/metrics/RenderMetrics;", "", "<init>", "()V", "", IronSourceConstants.EVENTS_DURATION, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(J)V", "i", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "a", "j", "<set-?>", "J", "getBindingMs", "()J", "bindingMs", "getRebindingMs", "rebindingMs", "g", "measureMs", "f", "layoutMs", "e", "drawMs", "h", "totalMs", "div-histogram_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class RenderMetrics {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private long bindingMs;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private long rebindingMs;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private long measureMs;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private long layoutMs;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private long drawMs;

    /* JADX INFO: renamed from: a */
    public final void m123197a(long duration) {
        this.drawMs += duration;
    }

    /* JADX INFO: renamed from: b */
    public final void m123198b(long duration) {
        this.layoutMs += duration;
    }

    /* JADX INFO: renamed from: c */
    public final void m123199c(long duration) {
        this.measureMs += duration;
    }

    /* JADX INFO: renamed from: d */
    public final void m123200d(long duration) {
        this.bindingMs = duration;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getDrawMs() {
        return this.drawMs;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getLayoutMs() {
        return this.layoutMs;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final long getMeasureMs() {
        return this.measureMs;
    }

    /* JADX INFO: renamed from: h */
    public final long m123204h() {
        return Math.max(this.bindingMs, this.rebindingMs) + this.measureMs + this.layoutMs + this.drawMs;
    }

    /* JADX INFO: renamed from: i */
    public final void m123205i(long duration) {
        this.rebindingMs = duration;
    }

    /* JADX INFO: renamed from: j */
    public final void m123206j() {
        this.measureMs = 0L;
        this.layoutMs = 0L;
        this.drawMs = 0L;
        this.bindingMs = 0L;
        this.rebindingMs = 0L;
    }
}
