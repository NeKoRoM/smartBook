package com.json;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.iu */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u001cJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0006\u001a\u00020\u0002J\u0006\u0010\b\u001a\u00020\u0007R\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\nR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\fR\u0016\u0010\u000e\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, m150671d2 = {"Lcom/ironsource/iu;", "", "", "a", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "c", "Lcom/ironsource/jn;", "Lcom/ironsource/jn;", "onVisibilityChangeListener", "Landroid/view/View;", "Z", "wasVisible", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "onGlobalLayoutListener", "Landroid/view/ViewTreeObserver$OnWindowFocusChangeListener;", "e", "Landroid/view/ViewTreeObserver$OnWindowFocusChangeListener;", "onWindowFocusChangeListener", "Landroid/graphics/Rect;", "f", "Landroid/graphics/Rect;", "rect", "<init>", "(Lcom/ironsource/jn;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13602iu {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13632jn onVisibilityChangeListener;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private View view;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean wasVisible;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final ViewTreeObserver.OnWindowFocusChangeListener onWindowFocusChangeListener;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final Rect rect;

    public C13602iu(@NotNull InterfaceC13632jn onVisibilityChangeListener) {
        Intrinsics.m151744j(onVisibilityChangeListener, "onVisibilityChangeListener");
        this.onVisibilityChangeListener = onVisibilityChangeListener;
        this.onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.ironsource.xw
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                C13602iu.m95412a(this.f104620b);
            }
        };
        this.onWindowFocusChangeListener = new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: com.ironsource.yw
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public final void onWindowFocusChanged(boolean z2) {
                C13602iu.m95413a(this.f104790a, z2);
            }
        };
        this.rect = new Rect();
    }

    /* JADX INFO: renamed from: a */
    private final void m95411a() {
        boolean zM95418c = m95418c();
        if (this.wasVisible != zM95418c) {
            this.wasVisible = zM95418c;
            this.onVisibilityChangeListener.mo94952a(zM95418c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m95412a(C13602iu this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.m95411a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m95413a(C13602iu this$0, boolean z2) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.m95411a();
    }

    /* JADX INFO: renamed from: a */
    public final void m95416a(@NotNull View view) {
        Intrinsics.m151744j(view, "view");
        this.view = view;
        view.getViewTreeObserver().addOnGlobalLayoutListener(this.onGlobalLayoutListener);
        view.getViewTreeObserver().addOnWindowFocusChangeListener(this.onWindowFocusChangeListener);
    }

    /* JADX INFO: renamed from: b */
    public final void m95417b() {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        View view = this.view;
        if (view != null && (viewTreeObserver2 = view.getViewTreeObserver()) != null) {
            viewTreeObserver2.removeOnGlobalLayoutListener(this.onGlobalLayoutListener);
        }
        View view2 = this.view;
        if (view2 != null && (viewTreeObserver = view2.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnWindowFocusChangeListener(this.onWindowFocusChangeListener);
        }
        this.view = null;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m95418c() {
        View view;
        View view2;
        View view3 = this.view;
        return view3 != null && view3.isShown() && (view = this.view) != null && view.hasWindowFocus() && (view2 = this.view) != null && view2.getGlobalVisibleRect(this.rect);
    }
}
