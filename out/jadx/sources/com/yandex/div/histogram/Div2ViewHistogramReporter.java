package com.yandex.div.histogram;

import android.os.SystemClock;
import androidx.annotation.MainThread;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.histogram.metrics.RenderMetrics;
import com.yandex.div.histogram.reporter.HistogramReporter;
import com.yandex.div.internal.Assert;
import com.yandex.div.internal.KAssert;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u000fJ\r\u0010\u0014\u001a\u00020\u000b¢\u0006\u0004\b\u0014\u0010\u000fJ\r\u0010\u0015\u001a\u00020\u000b¢\u0006\u0004\b\u0015\u0010\u000fJ\r\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0016\u0010\u000fJ\r\u0010\u0017\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u000fJ\r\u0010\u0018\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\u000fJ\r\u0010\u0019\u001a\u00020\u000b¢\u0006\u0004\b\u0019\u0010\u000fJ\r\u0010\u001a\u001a\u00020\u000b¢\u0006\u0004\b\u001a\u0010\u000fJ\r\u0010\u001b\u001a\u00020\u000b¢\u0006\u0004\b\u001b\u0010\u000fJ\r\u0010\u001c\u001a\u00020\u000b¢\u0006\u0004\b\u001c\u0010\u000fJ\r\u0010\u001d\u001a\u00020\u000b¢\u0006\u0004\b\u001d\u0010\u000fJ\r\u0010\u001e\u001a\u00020\u000b¢\u0006\u0004\b\u001e\u0010\u000fJ\r\u0010\u001f\u001a\u00020\u000b¢\u0006\u0004\b\u001f\u0010\u000fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010!R$\u0010)\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&\"\u0004\b'\u0010(R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00100\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00101\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010/R\u0018\u00102\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010/R\u0018\u00103\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010/R\u0018\u00104\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010/R\u0018\u00105\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010/R\u0018\u00106\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010/R\u001b\u0010\n\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u00107\u001a\u0004\b.\u00108R\u0014\u0010:\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u00109¨\u0006;"}, m150671d2 = {"Lcom/yandex/div/histogram/Div2ViewHistogramReporter;", "", "Lkotlin/Function0;", "Lcom/yandex/div/histogram/reporter/HistogramReporter;", "histogramReporter", "Lcom/yandex/div/histogram/RenderConfiguration;", "renderConfig", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Lcom/yandex/div/histogram/metrics/RenderMetrics;", "renderMetrics", "", "s", "(Lcom/yandex/div/histogram/metrics/RenderMetrics;)V", "t", "()V", "", "v", "(J)J", "r", "i", "g", "h", "f", CampaignEx.JSON_KEY_AD_Q, TtmlNode.TAG_P, "o", C13832nb.f102296q, "m", "l", CampaignEx.JSON_KEY_AD_K, "j", "a", "Lkotlin/jvm/functions/Function0;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "c", "Ljava/lang/String;", "()Ljava/lang/String;", "u", "(Ljava/lang/String;)V", "component", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "renderStarted", "e", "Ljava/lang/Long;", "bindingStartedTime", "bindingPausedTime", "bindingResumedTime", "rebindingStartedTime", "measureStartedTime", "layoutStartedTime", "drawStartedTime", "Lkotlin/Lazy;", "()Lcom/yandex/div/histogram/metrics/RenderMetrics;", "()J", "currentUptime", "div-histogram_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@MainThread
@SourceDebugExtension
public final class Div2ViewHistogramReporter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Function0 histogramReporter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function0 renderConfig;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private String component;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean renderStarted;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private Long bindingStartedTime;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private Long bindingPausedTime;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private Long bindingResumedTime;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private Long rebindingStartedTime;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private Long measureStartedTime;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private Long layoutStartedTime;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private Long drawStartedTime;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Lazy renderMetrics;

    public Div2ViewHistogramReporter(Function0 histogramReporter, Function0 renderConfig) {
        Intrinsics.m151744j(histogramReporter, "histogramReporter");
        Intrinsics.m151744j(renderConfig, "renderConfig");
        this.histogramReporter = histogramReporter;
        this.renderConfig = renderConfig;
        this.renderMetrics = LazyKt.m150665a(LazyThreadSafetyMode.NONE, Div2ViewHistogramReporter$renderMetrics$2.f135404b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public final long m123140d() {
        return SystemClock.uptimeMillis();
    }

    /* JADX INFO: renamed from: e */
    private final RenderMetrics m123141e() {
        return (RenderMetrics) this.renderMetrics.getValue();
    }

    /* JADX INFO: renamed from: s */
    private final void m123142s(RenderMetrics renderMetrics) {
        HistogramReporter histogramReporter = (HistogramReporter) this.histogramReporter.invoke();
        RenderConfiguration renderConfiguration = (RenderConfiguration) this.renderConfig.invoke();
        HistogramReporter.m123207b(histogramReporter, "Div.Render.Total", renderMetrics.m123204h(), this.component, null, renderConfiguration.getTotalFilter(), 8, null);
        HistogramReporter.m123207b(histogramReporter, "Div.Render.Measure", renderMetrics.getMeasureMs(), this.component, null, renderConfiguration.getMeasureFilter(), 8, null);
        HistogramReporter.m123207b(histogramReporter, "Div.Render.Layout", renderMetrics.getLayoutMs(), this.component, null, renderConfiguration.getLayoutFilter(), 8, null);
        HistogramReporter.m123207b(histogramReporter, "Div.Render.Draw", renderMetrics.getDrawMs(), this.component, null, renderConfiguration.getDrawFilter(), 8, null);
    }

    /* JADX INFO: renamed from: t */
    private final void m123143t() {
        this.renderStarted = false;
        this.layoutStartedTime = null;
        this.measureStartedTime = null;
        this.drawStartedTime = null;
        m123141e().m123206j();
    }

    /* JADX INFO: renamed from: v */
    private final long m123144v(long j3) {
        return m123140d() - j3;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getComponent() {
        return this.component;
    }

    /* JADX INFO: renamed from: f */
    public final void m123146f() {
        String str;
        long jM123140d;
        Long l2 = this.bindingStartedTime;
        Long l3 = this.bindingPausedTime;
        Long l4 = this.bindingResumedTime;
        RenderMetrics renderMetricsM123141e = m123141e();
        if (l2 == null) {
            KAssert kAssert = KAssert.f135472a;
            if (Assert.m123228q()) {
                str = "start time of Div.Binding is null";
                Assert.m123222k(str);
            }
        } else {
            if (l3 != null && l4 != null) {
                jM123140d = ((m123140d() - l4.longValue()) + l3.longValue()) - l2.longValue();
            } else if (l3 == null && l4 == null) {
                jM123140d = m123140d() - l2.longValue();
            } else {
                KAssert kAssert2 = KAssert.f135472a;
                if (Assert.m123228q()) {
                    str = "when Div.Binding has paused time it should have resumed time and otherwise";
                    Assert.m123222k(str);
                }
            }
            renderMetricsM123141e.m123200d(jM123140d);
            HistogramReporter.m123207b((HistogramReporter) this.histogramReporter.invoke(), "Div.Binding", jM123140d, getComponent(), null, null, 24, null);
        }
        this.bindingStartedTime = null;
        this.bindingPausedTime = null;
        this.bindingResumedTime = null;
    }

    /* JADX INFO: renamed from: g */
    public final void m123147g() {
        this.bindingPausedTime = Long.valueOf(m123140d());
    }

    /* JADX INFO: renamed from: h */
    public final void m123148h() {
        this.bindingResumedTime = Long.valueOf(m123140d());
    }

    /* JADX INFO: renamed from: i */
    public final void m123149i() {
        this.bindingStartedTime = Long.valueOf(m123140d());
    }

    /* JADX INFO: renamed from: j */
    public final void m123150j() {
        Long l2 = this.drawStartedTime;
        if (l2 != null) {
            m123141e().m123197a(m123144v(l2.longValue()));
        }
        if (this.renderStarted) {
            m123142s(m123141e());
        }
        m123143t();
    }

    /* JADX INFO: renamed from: k */
    public final void m123151k() {
        this.drawStartedTime = Long.valueOf(m123140d());
    }

    /* JADX INFO: renamed from: l */
    public final void m123152l() {
        Long l2 = this.layoutStartedTime;
        if (l2 != null) {
            m123141e().m123198b(m123144v(l2.longValue()));
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m123153m() {
        this.layoutStartedTime = Long.valueOf(m123140d());
    }

    /* JADX INFO: renamed from: n */
    public final void m123154n() {
        Long l2 = this.measureStartedTime;
        if (l2 != null) {
            m123141e().m123199c(m123144v(l2.longValue()));
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m123155o() {
        this.measureStartedTime = Long.valueOf(m123140d());
    }

    /* JADX INFO: renamed from: p */
    public final void m123156p() {
        Long l2 = this.rebindingStartedTime;
        RenderMetrics renderMetricsM123141e = m123141e();
        if (l2 == null) {
            KAssert kAssert = KAssert.f135472a;
            if (Assert.m123228q()) {
                Assert.m123222k("start time of Div.Rebinding is null");
            }
        } else {
            long jM123140d = m123140d() - l2.longValue();
            renderMetricsM123141e.m123205i(jM123140d);
            HistogramReporter.m123207b((HistogramReporter) this.histogramReporter.invoke(), "Div.Rebinding", jM123140d, getComponent(), null, null, 24, null);
        }
        this.rebindingStartedTime = null;
    }

    /* JADX INFO: renamed from: q */
    public final void m123157q() {
        this.rebindingStartedTime = Long.valueOf(m123140d());
    }

    /* JADX INFO: renamed from: r */
    public final void m123158r() {
        this.renderStarted = true;
    }

    /* JADX INFO: renamed from: u */
    public final void m123159u(String str) {
        this.component = str;
    }
}
