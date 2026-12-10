package com.kursx.smartbook.translation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.json.C13832nb;
import com.kursx.smartbook.shared.DisplayManager;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\b\u0001\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0016R\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, m150671d2 = {"Lcom/kursx/smartbook/translation/FloatingButtonBehavior;", "Landroidx/coordinatorlayout/widget/CoordinatorLayout$Behavior;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/kursx/smartbook/translation/BottomTranslationLayout;", "bottomTranslationLayout", "", "pagerId", "", "K", "(Lcom/kursx/smartbook/translation/BottomTranslationLayout;I)V", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "parent", "child", "dependency", "", CampaignEx.JSON_KEY_AD_K, "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;)Z", C13832nb.f102296q, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/translation/BottomTranslationLayout;", "c", "I", "getPagerId", "()I", "setPagerId", "(I)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "F", "margin", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class FloatingButtonBehavior extends CoordinatorLayout.Behavior<View> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private BottomTranslationLayout bottomTranslationLayout;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int pagerId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final float margin;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingButtonBehavior(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.m151744j(context, "context");
        this.margin = DisplayManager.f117298a.m108240b(16);
    }

    /* JADX INFO: renamed from: K */
    public final void m110038K(BottomTranslationLayout bottomTranslationLayout, int pagerId) {
        Intrinsics.m151744j(bottomTranslationLayout, "bottomTranslationLayout");
        this.bottomTranslationLayout = bottomTranslationLayout;
        this.pagerId = pagerId;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: k */
    public boolean mo26280k(CoordinatorLayout parent, View child, View dependency) {
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(child, "child");
        Intrinsics.m151744j(dependency, "dependency");
        return dependency.getId() == this.pagerId;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: n */
    public boolean mo26283n(CoordinatorLayout parent, View child, View dependency) {
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(child, "child");
        Intrinsics.m151744j(dependency, "dependency");
        BottomTranslationLayout bottomTranslationLayout = this.bottomTranslationLayout;
        if (bottomTranslationLayout == null) {
            return true;
        }
        child.setY((bottomTranslationLayout.getBottomTranslationContainer().getTop() - child.getHeight()) - this.margin);
        return true;
    }
}
