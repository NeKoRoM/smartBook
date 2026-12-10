package com.yandex.div.internal.widget;

import android.view.ViewTreeObserver;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\bJ\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\"\u0010\u0010\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m150671d2 = {"Lcom/yandex/div/internal/widget/AutoEllipsizeHelper;", "", "Lcom/yandex/div/internal/widget/EllipsizedTextView;", "textView", "<init>", "(Lcom/yandex/div/internal/widget/EllipsizedTextView;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "f", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "a", "Lcom/yandex/div/internal/widget/EllipsizedTextView;", "", "Z", "isEnabled", "()Z", "g", "(Z)V", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "c", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "preDrawListener", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class AutoEllipsizeHelper {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final EllipsizedTextView textView;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private boolean isEnabled;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private ViewTreeObserver.OnPreDrawListener preDrawListener;

    public AutoEllipsizeHelper(EllipsizedTextView textView) {
        Intrinsics.m151744j(textView, "textView");
        this.textView = textView;
    }

    /* JADX INFO: renamed from: b */
    private final void m123686b() {
        if (this.preDrawListener != null) {
            return;
        }
        this.preDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: com.yandex.div.internal.widget.a
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                return AutoEllipsizeHelper.m123687c(this.f135943b);
            }
        };
        this.textView.getViewTreeObserver().addOnPreDrawListener(this.preDrawListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final boolean m123687c(AutoEllipsizeHelper this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        if (!this$0.isEnabled) {
            return true;
        }
        EllipsizedTextView ellipsizedTextView = this$0.textView;
        int height = (ellipsizedTextView.getHeight() - ellipsizedTextView.getCompoundPaddingTop()) - ellipsizedTextView.getCompoundPaddingBottom();
        int iM123775e = TextViewsKt.m123775e(ellipsizedTextView, height);
        int i3 = iM123775e + 1;
        if (height >= TextViewsKt.m123776f(ellipsizedTextView, i3)) {
            iM123775e = i3;
        }
        if (iM123775e < this$0.textView.getLineCount()) {
            this$0.textView.setMaxLines(iM123775e);
            return false;
        }
        this$0.m123688f();
        return true;
    }

    /* JADX INFO: renamed from: f */
    private final void m123688f() {
        if (this.preDrawListener != null) {
            this.textView.getViewTreeObserver().removeOnPreDrawListener(this.preDrawListener);
            this.preDrawListener = null;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m123689d() {
        if (this.isEnabled) {
            m123686b();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m123690e() {
        m123688f();
    }

    /* JADX INFO: renamed from: g */
    public final void m123691g(boolean z2) {
        this.isEnabled = z2;
    }
}
