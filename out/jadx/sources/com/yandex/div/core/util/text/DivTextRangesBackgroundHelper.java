package com.yandex.div.core.util.text;

import android.graphics.Canvas;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.view.View;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.json.expressions.ExpressionResolver;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010 \u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010%\u001a\u0004\b&\u0010'R&\u0010,\u001a\u0012\u0012\u0004\u0012\u00020\u000b0(j\b\u0012\u0004\u0012\u00020\u000b`)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u001b\u00101\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010.\u001a\u0004\b/\u00100R\u001b\u00102\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010.\u001a\u0004\b*\u00100¨\u00063"}, m150671d2 = {"Lcom/yandex/div/core/util/text/DivTextRangesBackgroundHelper;", "", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "<init>", "(Landroid/view/View;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "", "i", "()V", "Lcom/yandex/div/core/util/text/DivBackgroundSpan;", TtmlNode.TAG_SPAN, "", "a", "(Lcom/yandex/div/core/util/text/DivBackgroundSpan;)Z", "g", "()Z", "Landroid/text/SpannableStringBuilder;", "spannable", "backgroundSpan", "", "start", TtmlNode.END, "h", "(Landroid/text/SpannableStringBuilder;Lcom/yandex/div/core/util/text/DivBackgroundSpan;II)Z", "Landroid/graphics/Canvas;", "canvas", "Landroid/text/Spanned;", "text", "Landroid/text/Layout;", TtmlNode.TAG_LAYOUT, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/graphics/Canvas;Landroid/text/Spanned;Landroid/text/Layout;)V", "Landroid/view/View;", "f", "()Landroid/view/View;", "Lcom/yandex/div/json/expressions/ExpressionResolver;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/yandex/div/json/expressions/ExpressionResolver;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "c", "Ljava/util/ArrayList;", "spans", "Lcom/yandex/div/core/util/text/DivTextRangesBackgroundRenderer;", "Lkotlin/Lazy;", "e", "()Lcom/yandex/div/core/util/text/DivTextRangesBackgroundRenderer;", "singleLineRenderer", "multiLineRenderer", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class DivTextRangesBackgroundHelper {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final View view;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ExpressionResolver resolver;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private ArrayList spans;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Lazy singleLineRenderer;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Lazy multiLineRenderer;

    public DivTextRangesBackgroundHelper(View view, ExpressionResolver resolver) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(resolver, "resolver");
        this.view = view;
        this.resolver = resolver;
        this.spans = new ArrayList();
        this.singleLineRenderer = LazyKt.m150666b(new Function0<SingleLineRenderer>() { // from class: com.yandex.div.core.util.text.DivTextRangesBackgroundHelper$singleLineRenderer$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SingleLineRenderer invoke() {
                return new SingleLineRenderer(this.f132456g.getView(), this.f132456g.getResolver());
            }
        });
        this.multiLineRenderer = LazyKt.m150666b(new Function0<MultiLineRenderer>() { // from class: com.yandex.div.core.util.text.DivTextRangesBackgroundHelper$multiLineRenderer$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final MultiLineRenderer invoke() {
                return new MultiLineRenderer(this.f132455g.getView(), this.f132455g.getResolver());
            }
        });
    }

    /* JADX INFO: renamed from: c */
    private final DivTextRangesBackgroundRenderer m120890c() {
        return (DivTextRangesBackgroundRenderer) this.multiLineRenderer.getValue();
    }

    /* JADX INFO: renamed from: e */
    private final DivTextRangesBackgroundRenderer m120891e() {
        return (DivTextRangesBackgroundRenderer) this.singleLineRenderer.getValue();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m120892a(DivBackgroundSpan span) {
        Intrinsics.m151744j(span, "span");
        return this.spans.add(span);
    }

    /* JADX INFO: renamed from: b */
    public final void m120893b(Canvas canvas, Spanned text, Layout layout) {
        Intrinsics.m151744j(canvas, "canvas");
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(layout, "layout");
        for (DivBackgroundSpan divBackgroundSpan : this.spans) {
            int spanStart = text.getSpanStart(divBackgroundSpan);
            int spanEnd = text.getSpanEnd(divBackgroundSpan);
            int lineForOffset = layout.getLineForOffset(spanStart);
            int lineForOffset2 = layout.getLineForOffset(spanEnd);
            int primaryHorizontal = (int) layout.getPrimaryHorizontal(spanStart);
            int primaryHorizontal2 = (int) layout.getPrimaryHorizontal(spanEnd);
            (lineForOffset == lineForOffset2 ? m120891e() : m120890c()).mo120903a(canvas, layout, lineForOffset, lineForOffset2, primaryHorizontal, primaryHorizontal2, divBackgroundSpan.getBorder(), divBackgroundSpan.getIo.appmetrica.analytics.impl.G2.g java.lang.String());
        }
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final ExpressionResolver getResolver() {
        return this.resolver;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final View getView() {
        return this.view;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m120896g() {
        return !this.spans.isEmpty();
    }

    /* JADX INFO: renamed from: h */
    public final boolean m120897h(SpannableStringBuilder spannable, DivBackgroundSpan backgroundSpan, int start, int end) {
        Intrinsics.m151744j(spannable, "spannable");
        Intrinsics.m151744j(backgroundSpan, "backgroundSpan");
        ArrayList<DivBackgroundSpan> arrayList = this.spans;
        if ((arrayList instanceof Collection) && arrayList.isEmpty()) {
            return false;
        }
        for (DivBackgroundSpan divBackgroundSpan : arrayList) {
            if (Intrinsics.m151739e(divBackgroundSpan.getBorder(), backgroundSpan.getBorder()) && Intrinsics.m151739e(divBackgroundSpan.getIo.appmetrica.analytics.impl.G2.g java.lang.String(), backgroundSpan.getIo.appmetrica.analytics.impl.G2.g java.lang.String()) && end == spannable.getSpanEnd(divBackgroundSpan) && start == spannable.getSpanStart(divBackgroundSpan)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public final void m120898i() {
        this.spans.clear();
    }
}
