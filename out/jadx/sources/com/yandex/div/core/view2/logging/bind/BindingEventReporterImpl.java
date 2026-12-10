package com.yandex.div.core.view2.logging.bind;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.core.view2.animations.AbstractC18923a;
import com.yandex.div.core.view2.logging.EventMessageBuilder;
import com.yandex.div.core.view2.reuse.RebindTask;
import com.yandex.div2.DivData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u0000 \u00122\u00020\u00012\u00020\u0002:\u0001/B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0010J\u000f\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0010J\u000f\u0010\u0015\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0010J\u000f\u0010\u0016\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0010J\u000f\u0010\u0017\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0010J\u000f\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0010J\u000f\u0010\u0019\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u0010J\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001d\u0010\u0010J\u000f\u0010\u001e\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001e\u0010\u0010J\u000f\u0010\u001f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001f\u0010\u0010J\u000f\u0010 \u001a\u00020\fH\u0016¢\u0006\u0004\b \u0010\u0010J\u000f\u0010!\u001a\u00020\fH\u0016¢\u0006\u0004\b!\u0010\u0010J\u000f\u0010\"\u001a\u00020\fH\u0016¢\u0006\u0004\b\"\u0010\u0010J\u001b\u0010%\u001a\u00020\f2\n\u0010\u0013\u001a\u00060#j\u0002`$H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\fH\u0016¢\u0006\u0004\b'\u0010\u0010J\u000f\u0010(\u001a\u00020\fH\u0016¢\u0006\u0004\b(\u0010\u0010J\u000f\u0010)\u001a\u00020\fH\u0016¢\u0006\u0004\b)\u0010\u0010J\u000f\u0010*\u001a\u00020\fH\u0016¢\u0006\u0004\b*\u0010\u0010J\u000f\u0010+\u001a\u00020\fH\u0016¢\u0006\u0004\b+\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010.R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010.¨\u00060"}, m150671d2 = {"Lcom/yandex/div/core/view2/logging/bind/BindingEventReporterImpl;", "Lcom/yandex/div/core/view2/logging/EventMessageBuilder;", "Lcom/yandex/div/core/view2/logging/bind/BindingEventReporter;", "Lcom/yandex/div/core/view2/Div2View;", "div2View", "Lcom/yandex/div2/DivData;", "oldData", "newData", "<init>", "(Lcom/yandex/div/core/view2/Div2View;Lcom/yandex/div2/DivData;Lcom/yandex/div2/DivData;)V", "", "result", "", "A", "(Ljava/lang/String;)V", "i", "()V", CampaignEx.JSON_KEY_AD_K, "f", "e", "v", "s", TtmlNode.TAG_P, "t", "a", "l", "Lcom/yandex/div/core/view2/reuse/RebindTask$UnsupportedElementException;", "r", "(Lcom/yandex/div/core/view2/reuse/RebindTask$UnsupportedElementException;)V", "w", CampaignEx.JSON_KEY_AD_Q, "u", C13832nb.f102296q, "j", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/Exception;", "Lkotlin/Exception;", "m", "(Ljava/lang/Exception;)V", "o", "h", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "x", "g", "c", "Lcom/yandex/div/core/view2/Div2View;", "Lcom/yandex/div2/DivData;", "Companion", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class BindingEventReporterImpl extends EventMessageBuilder implements BindingEventReporter {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Div2View div2View;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final DivData oldData;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final DivData newData;

    public BindingEventReporterImpl(Div2View div2View, DivData divData, DivData divData2) {
        Intrinsics.m151744j(div2View, "div2View");
        this.div2View = div2View;
        this.oldData = divData;
        this.newData = divData2;
    }

    /* JADX INFO: renamed from: A */
    private final void m122500A(String result) {
        this.div2View.getDiv2Component().mo120174g().mo119947c(this.div2View, this.oldData, this.newData, result, m122483z());
    }

    @Override // com.yandex.div.core.view2.reuse.ComplexRebindReporter
    /* JADX INFO: renamed from: a */
    public void mo122487a() {
        m122500A("Performed complex rebind");
    }

    @Override // com.yandex.div.core.view2.logging.bind.ForceRebindReporter
    /* JADX INFO: renamed from: b */
    public void mo122488b() {
        m122500A("DivData bound for the first time");
    }

    @Override // com.yandex.div.core.view2.animations.DivComparatorReporter
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void mo121221c() {
        AbstractC18923a.m121304i(this);
    }

    @Override // com.yandex.div.core.view2.logging.bind.SimpleRebindReporter
    /* JADX INFO: renamed from: d */
    public void mo122489d() {
        m122500A("Div has no state to bind");
    }

    @Override // com.yandex.div.core.view2.animations.DivComparatorReporter
    /* JADX INFO: renamed from: e */
    public void mo121222e() {
        m122482y("Div comparison failed", "Some element has changed its `id` while has transitions");
    }

    @Override // com.yandex.div.core.view2.animations.DivComparatorReporter
    /* JADX INFO: renamed from: f */
    public void mo121223f() {
        m122482y("Div comparison failed", "For some element its old and new java classes are not equal");
    }

    @Override // com.yandex.div.core.view2.logging.bind.BindingEventReporter
    /* JADX INFO: renamed from: g */
    public void mo122484g() {
        m122500A("No actions performed. Old and new DivData are the same");
    }

    @Override // com.yandex.div.core.view2.logging.bind.ForceRebindReporter
    /* JADX INFO: renamed from: h */
    public void mo122490h() {
        m122500A("Div has no state to bind");
    }

    @Override // com.yandex.div.core.view2.animations.DivComparatorReporter
    /* JADX INFO: renamed from: i */
    public void mo121224i() {
        m122482y("Div comparison failed", "No old `DivData` to compare with");
    }

    @Override // com.yandex.div.core.view2.logging.bind.SimpleRebindReporter
    /* JADX INFO: renamed from: j */
    public void mo122491j() {
        m122482y("Simple rebind failed", "Div2View has no child to rebind");
    }

    @Override // com.yandex.div.core.view2.animations.DivComparatorReporter
    /* JADX INFO: renamed from: k */
    public void mo121225k() {
        m122482y("Div comparison failed", "Cannot find required state of `DivData`");
    }

    @Override // com.yandex.div.core.view2.reuse.ComplexRebindReporter
    /* JADX INFO: renamed from: l */
    public void mo122492l() {
        m122482y("Complex rebind failed", "Cannot find any difference to bind");
    }

    @Override // com.yandex.div.core.view2.logging.bind.SimpleRebindReporter
    /* JADX INFO: renamed from: m */
    public void mo122493m(Exception e3) {
        Intrinsics.m151744j(e3, "e");
        m122482y("Simple rebind failed with exception", Reflection.m151767b(e3.getClass()) + " (" + e3.getMessage() + ')');
    }

    @Override // com.yandex.div.core.view2.logging.bind.SimpleRebindReporter
    /* JADX INFO: renamed from: n */
    public void mo122494n() {
        m122500A("Performed simple rebind");
    }

    @Override // com.yandex.div.core.view2.logging.bind.ForceRebindReporter
    /* JADX INFO: renamed from: o */
    public void mo122495o() {
        m122500A("Performed unoptimized rebind. Old data was cleaned up");
    }

    @Override // com.yandex.div.core.view2.animations.DivComparatorReporter
    /* JADX INFO: renamed from: p */
    public void mo121226p() {
        m122482y("Div comparison failed", "Some element has changed its `layoutMode` from/to 'wrap'");
    }

    @Override // com.yandex.div.core.view2.reuse.ComplexRebindReporter
    /* JADX INFO: renamed from: q */
    public void mo122496q() {
        m122482y("Complex rebind failed", "Cannot find div inside state to bind");
    }

    @Override // com.yandex.div.core.view2.reuse.ComplexRebindReporter
    /* JADX INFO: renamed from: r */
    public void mo122497r(RebindTask.UnsupportedElementException e3) {
        Intrinsics.m151744j(e3, "e");
        m122482y("Complex rebind failed with exception", Reflection.m151767b(e3.getClass()) + " (" + e3.getMessage() + ')');
    }

    @Override // com.yandex.div.core.view2.animations.DivComparatorReporter
    /* JADX INFO: renamed from: s */
    public void mo121227s() {
        m122482y("Div comparison failed", "Some element has changed its `orientation` from/to 'overlap'");
    }

    @Override // com.yandex.div.core.view2.animations.DivComparatorReporter
    /* JADX INFO: renamed from: t */
    public void mo121228t() {
        m122482y("Div comparison failed", "Some element changed its child count");
    }

    @Override // com.yandex.div.core.view2.reuse.ComplexRebindReporter
    /* JADX INFO: renamed from: u */
    public void mo122498u() {
        m122482y("Complex rebind failed", "Cannot find any existing view to start binding");
    }

    @Override // com.yandex.div.core.view2.animations.DivComparatorReporter
    /* JADX INFO: renamed from: v */
    public void mo121229v() {
        m122482y("Div comparison failed", "Some `DivCustom` element has different `customType`");
    }

    @Override // com.yandex.div.core.view2.reuse.ComplexRebindReporter
    /* JADX INFO: renamed from: w */
    public void mo122499w() {
        m122500A("Div has no state to bind");
    }

    @Override // com.yandex.div.core.view2.logging.bind.BindingEventReporter
    /* JADX INFO: renamed from: x */
    public void mo122485x() {
        m122500A("Binding failed. New DivData not provided");
    }
}
