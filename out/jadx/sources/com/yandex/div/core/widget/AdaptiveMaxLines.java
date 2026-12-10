package com.yandex.div.core.widget;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001!B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\bJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006\""}, m150671d2 = {"Lcom/yandex/div/core/widget/AdaptiveMaxLines;", "", "Landroid/widget/TextView;", "textView", "<init>", "(Landroid/widget/TextView;)V", "", "g", "()V", "j", "h", CampaignEx.JSON_KEY_AD_K, "Lcom/yandex/div/core/widget/AdaptiveMaxLines$Params;", "params", "i", "(Lcom/yandex/div/core/widget/AdaptiveMaxLines$Params;)V", "l", "a", "Landroid/widget/TextView;", "Landroid/view/View$OnAttachStateChangeListener;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/view/View$OnAttachStateChangeListener;", "viewAttachListener", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "c", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "preDrawListener", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/div/core/widget/AdaptiveMaxLines$Params;", "", "e", "Z", "isAdaptLinesRequested", "Params", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class AdaptiveMaxLines {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final TextView textView;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private View.OnAttachStateChangeListener viewAttachListener;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private ViewTreeObserver.OnPreDrawListener preDrawListener;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Params params;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private boolean isAdaptLinesRequested;

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0013\u0010\u000bR\u0011\u0010\u0014\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000b¨\u0006\u0015"}, m150671d2 = {"Lcom/yandex/div/core/widget/AdaptiveMaxLines$Params;", "", "", "maxLines", "minHiddenLines", "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getMinHiddenLines", "totalVisibleLines", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final /* data */ class Params {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final int maxLines;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final int minHiddenLines;

        public Params(int i3, int i4) {
            this.maxLines = i3;
            this.minHiddenLines = i4;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getMaxLines() {
            return this.maxLines;
        }

        /* JADX INFO: renamed from: b */
        public final int m122574b() {
            return this.maxLines + this.minHiddenLines;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Params)) {
                return false;
            }
            Params params = (Params) other;
            return this.maxLines == params.maxLines && this.minHiddenLines == params.minHiddenLines;
        }

        public int hashCode() {
            return (this.maxLines * 31) + this.minHiddenLines;
        }

        public String toString() {
            return "Params(maxLines=" + this.maxLines + ", minHiddenLines=" + this.minHiddenLines + ')';
        }
    }

    public AdaptiveMaxLines(TextView textView) {
        Intrinsics.m151744j(textView, "textView");
        this.textView = textView;
    }

    /* JADX INFO: renamed from: g */
    private final void m122567g() {
        if (this.viewAttachListener != null) {
            return;
        }
        View.OnAttachStateChangeListener onAttachStateChangeListener = new View.OnAttachStateChangeListener() { // from class: com.yandex.div.core.widget.AdaptiveMaxLines$addAttachListener$1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View v2) {
                Intrinsics.m151744j(v2, "v");
                this.f134211b.m122568h();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View v2) {
                Intrinsics.m151744j(v2, "v");
                this.f134211b.m122570k();
            }
        };
        this.textView.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.viewAttachListener = onAttachStateChangeListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public final void m122568h() {
        if (this.preDrawListener != null) {
            return;
        }
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: com.yandex.div.core.widget.AdaptiveMaxLines$addPreDrawListener$1
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                AdaptiveMaxLines.Params params = this.f134212b.params;
                if (params == null || TextUtils.isEmpty(this.f134212b.textView.getText())) {
                    return true;
                }
                if (this.f134212b.isAdaptLinesRequested) {
                    this.f134212b.m122570k();
                    this.f134212b.isAdaptLinesRequested = false;
                    return true;
                }
                Integer num = this.f134212b.textView.getLineCount() > params.m122574b() ? null : Integer.MAX_VALUE;
                int iIntValue = num != null ? num.intValue() : params.getMaxLines();
                if (iIntValue == this.f134212b.textView.getMaxLines()) {
                    this.f134212b.m122570k();
                    return true;
                }
                this.f134212b.textView.setMaxLines(iIntValue);
                this.f134212b.isAdaptLinesRequested = true;
                return false;
            }
        };
        ViewTreeObserver viewTreeObserver = this.textView.getViewTreeObserver();
        Intrinsics.m151743i(viewTreeObserver, "textView.viewTreeObserver");
        viewTreeObserver.addOnPreDrawListener(onPreDrawListener);
        this.preDrawListener = onPreDrawListener;
    }

    /* JADX INFO: renamed from: j */
    private final void m122569j() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.viewAttachListener;
        if (onAttachStateChangeListener != null) {
            this.textView.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        }
        this.viewAttachListener = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public final void m122570k() {
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.preDrawListener;
        if (onPreDrawListener != null) {
            ViewTreeObserver viewTreeObserver = this.textView.getViewTreeObserver();
            Intrinsics.m151743i(viewTreeObserver, "textView.viewTreeObserver");
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
        }
        this.preDrawListener = null;
    }

    /* JADX INFO: renamed from: i */
    public final void m122571i(Params params) {
        Intrinsics.m151744j(params, "params");
        if (Intrinsics.m151739e(this.params, params)) {
            return;
        }
        this.params = params;
        if (ViewCompat.m27908Y(this.textView)) {
            m122568h();
        }
        m122567g();
    }

    /* JADX INFO: renamed from: l */
    public final void m122572l() {
        m122569j();
        m122570k();
    }
}
