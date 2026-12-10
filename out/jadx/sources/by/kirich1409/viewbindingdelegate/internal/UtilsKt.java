package by.kirich1409.viewbindingdelegate.internal;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.DialogFragment;
import androidx.viewbinding.ViewBinding;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\b\u001a\u00020\u0002*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\t\u001a%\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r0\f\"\b\b\u0000\u0010\u000b*\u00020\nH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\"&\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0013"}, m150671d2 = {"Landroid/app/Activity;", "activity", "Landroid/view/View;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/app/Activity;)Landroid/view/View;", "Landroidx/fragment/app/DialogFragment;", "", "viewBindingRootId", "c", "(Landroidx/fragment/app/DialogFragment;I)Landroid/view/View;", "Landroidx/viewbinding/ViewBinding;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/Function1;", "", "a", "()Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function1;", "getEMPTY_VB_CALLBACK", "EMPTY_VB_CALLBACK", "com.github.kirich1409.ViewBindingPropertyDelegate.core"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@RestrictTo
@SourceDebugExtension
public final class UtilsKt {

    /* JADX INFO: renamed from: a */
    private static final Function1 f49730a = new Function1<ViewBinding, Unit>() { // from class: by.kirich1409.viewbindingdelegate.internal.UtilsKt$EMPTY_VB_CALLBACK$1
        /* JADX INFO: renamed from: b */
        public final void m42741b(ViewBinding viewBinding) {
            Intrinsics.m151744j(viewBinding, "<anonymous parameter 0>");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m42741b((ViewBinding) obj);
            return Unit.f175455a;
        }
    };

    /* JADX INFO: renamed from: a */
    public static final Function1 m42738a() {
        return f49730a;
    }

    /* JADX INFO: renamed from: b */
    public static final View m42739b(Activity activity) {
        Intrinsics.m151744j(activity, "activity");
        ViewGroup viewGroup = (ViewGroup) activity.findViewById(R.id.content);
        if (viewGroup == null) {
            throw new IllegalStateException("Activity has no content view");
        }
        int childCount = viewGroup.getChildCount();
        if (childCount == 0) {
            throw new IllegalStateException("Content view has no children. Provide a root view explicitly");
        }
        if (childCount != 1) {
            throw new IllegalStateException("More than one child view found in the Activity content view");
        }
        View childAt = viewGroup.getChildAt(0);
        Intrinsics.m151743i(childAt, "contentView.getChildAt(0)");
        return childAt;
    }

    /* JADX INFO: renamed from: c */
    public static final View m42740c(DialogFragment dialogFragment, int i3) {
        Intrinsics.m151744j(dialogFragment, "<this>");
        Dialog dialog = dialogFragment.getDialog();
        if (dialog == null) {
            throw new IllegalStateException("DialogFragment doesn't have a dialog. Use viewBinding delegate after onCreateDialog");
        }
        Intrinsics.m151743i(dialog, "checkNotNull(dialog) {\n …ter onCreateDialog\"\n    }");
        Window window = dialog.getWindow();
        if (window == null) {
            throw new IllegalStateException("Fragment's Dialog has no window");
        }
        Intrinsics.m151743i(window, "checkNotNull(dialog.wind…s Dialog has no window\" }");
        View getRootView$lambda$3 = window.getDecorView();
        if (i3 != 0) {
            Intrinsics.m151743i(getRootView$lambda$3, "getRootView$lambda$3");
            getRootView$lambda$3 = ViewCompat.m27952t0(getRootView$lambda$3, i3);
            Intrinsics.m151743i(getRootView$lambda$3, "requireViewById(this, id)");
        } else {
            Intrinsics.m151743i(getRootView$lambda$3, "this");
        }
        Intrinsics.m151743i(getRootView$lambda$3, "with(window.decorView) {…indingRootId) else this }");
        return getRootView$lambda$3;
    }
}
