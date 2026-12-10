package ru.yoomoney.sdk.gui.dialog;

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.TextSwitcher;
import android.widget.ViewSwitcher;
import androidx.appcompat.content.res.AppCompatResources;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.gui.base.BaseNoTitleDialogFragment;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.gui.databinding.ProgressDialogBinding;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;
import ru.yoomoney.sdk.gui.widget.text.TextCaption1View;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 +2\u00020\u00012\u00020\u0002:\u0001,B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u0004R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010*\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006-"}, m150671d2 = {"Lru/yoomoney/sdk/gui/dialog/ProgressDialog;", "Lru/yoomoney/sdk/gui/base/BaseNoTitleDialogFragment;", "Landroid/widget/ViewSwitcher$ViewFactory;", "<init>", "()V", "", "U", "V", "W", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "onDestroyView", "makeView", "()Landroid/view/View;", "onDestroy", "Lru/yoomoney/sdk/gui/gui/databinding/ProgressDialogBinding;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lru/yoomoney/sdk/gui/gui/databinding/ProgressDialogBinding;", "viewBinding", "", "c", "Lkotlin/Lazy;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "()Z", "showWithoutDescription", "Landroid/animation/ValueAnimator;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroid/animation/ValueAnimator;", "animator", "S", "()Lru/yoomoney/sdk/gui/gui/databinding/ProgressDialogBinding;", "binding", "f", "Companion", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ProgressDialog extends BaseNoTitleDialogFragment implements ViewSwitcher.ViewFactory {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private ProgressDialogBinding viewBinding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Lazy showWithoutDescription = LazyKt.m150666b(new Function0<Boolean>() { // from class: ru.yoomoney.sdk.gui.dialog.ProgressDialog$showWithoutDescription$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Bundle arguments = this.f189697g.getArguments();
            return Boolean.valueOf(arguments != null ? arguments.getBoolean("withoutText") : false);
        }
    });

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private ValueAnimator animator;

    /* JADX INFO: renamed from: S */
    private final ProgressDialogBinding m166155S() {
        ProgressDialogBinding progressDialogBinding = this.viewBinding;
        if (progressDialogBinding != null) {
            return progressDialogBinding;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    /* JADX INFO: renamed from: T */
    private final boolean m166156T() {
        return ((Boolean) this.showWithoutDescription.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: U */
    private final void m166157U() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setBackgroundDrawable(AppCompatResources.m875b(requireContext(), R.drawable.f189843b));
    }

    /* JADX INFO: renamed from: V */
    private final void m166158V() {
        Window window;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.f189829h);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.f189828g);
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(dimensionPixelSize, dimensionPixelSize2);
    }

    /* JADX INFO: renamed from: W */
    private final void m166159W() {
        if (m166156T()) {
            return;
        }
        TextSwitcher textSwitcher = m166155S().f190222b;
        textSwitcher.setFactory(this);
        textSwitcher.setInAnimation(AnimationUtils.loadAnimation(requireContext(), R.anim.f189767a));
        textSwitcher.setOutAnimation(AnimationUtils.loadAnimation(requireContext(), R.anim.f189768b));
        Bundle arguments = getArguments();
        textSwitcher.setText(arguments != null ? arguments.getString("progressText") : null);
        Intrinsics.m151743i(textSwitcher, "");
        ViewExtensions.m166279i(textSwitcher);
    }

    @Override // android.widget.ViewSwitcher.ViewFactory
    public View makeView() {
        Context contextRequireContext = requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext()");
        TextCaption1View textCaption1View = new TextCaption1View(contextRequireContext, null, 0, 6, null);
        textCaption1View.setTextAlignment(4);
        textCaption1View.setGravity(1);
        return textCaption1View;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m151744j(inflater, "inflater");
        m166157U();
        setCancelable(false);
        this.viewBinding = ProgressDialogBinding.m166213c(inflater, container, false);
        LinearLayout root = m166155S().getRoot();
        Intrinsics.m151743i(root, "binding.root");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.viewBinding = null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        m166158V();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        super.onViewCreated(view, savedInstanceState);
        m166159W();
    }
}
