package ru.yoomoney.sdk.gui.view;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.gui.base.BaseNoTitleDialogFragment;
import ru.yoomoney.sdk.gui.gui.R;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u0000 \"2\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0003R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\u00128TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u0019¨\u0006$"}, m150671d2 = {"Lru/yoomoney/sdk/gui/view/ProgressFragment;", "Lru/yoomoney/sdk/gui/base/BaseNoTitleDialogFragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onStart", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "defaultLayoutId", "c", "Lkotlin/Lazy;", "U", "()I", "layoutId", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, RequestConfiguration.MAX_AD_CONTENT_RATING_T, "()Z", "dimBehind", "getThemeId", "themeId", "f", "Companion", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ProgressFragment extends BaseNoTitleDialogFragment {

    /* JADX INFO: renamed from: g */
    private static final String f190294g = ProgressFragment.class.getName();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int defaultLayoutId = R.layout.f189929b;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Lazy layoutId = LazyKt.m150666b(new Function0<Integer>() { // from class: ru.yoomoney.sdk.gui.view.ProgressFragment$layoutId$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            Bundle arguments = this.f190301g.getArguments();
            Integer numValueOf = arguments != null ? Integer.valueOf(arguments.getInt("layoutId", 0)) : null;
            Integer num = (numValueOf == null || numValueOf.intValue() != 0) ? numValueOf : null;
            return Integer.valueOf(num != null ? num.intValue() : this.f190301g.defaultLayoutId);
        }
    });

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Lazy dimBehind = LazyKt.m150666b(new Function0<Boolean>() { // from class: ru.yoomoney.sdk.gui.view.ProgressFragment$dimBehind$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Bundle arguments = this.f190300g.getArguments();
            return Boolean.valueOf(arguments != null ? arguments.getBoolean("dimBehind") : false);
        }
    });

    public ProgressFragment() {
        setCancelable(false);
    }

    /* JADX INFO: renamed from: T */
    private final boolean m166287T() {
        return ((Boolean) this.dimBehind.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: U */
    private final int m166288U() {
        return ((Number) this.layoutId.getValue()).intValue();
    }

    @Override // ru.yoomoney.sdk.gui.base.BaseNoTitleDialogFragment
    protected int getThemeId() {
        Bundle arguments = getArguments();
        return arguments != null ? arguments.getInt("themeId") : super.getThemeId();
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.m151743i(dialogOnCreateDialog, "super.onCreateDialog(savedInstanceState)");
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            if (m166288U() == this.defaultLayoutId) {
                window.setBackgroundDrawableResource(R.color.f189814f);
            } else {
                window.setBackgroundDrawableResource(android.R.color.transparent);
            }
            if (m166287T()) {
                window.setDimAmount(0.4f);
                window.addFlags(2);
            } else {
                window.clearFlags(2);
            }
        }
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m151744j(inflater, "inflater");
        View viewInflate = inflater.inflate(m166288U(), container, false);
        Intrinsics.m151743i(viewInflate, "inflater.inflate(layoutId, container, false)");
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            Intrinsics.m151741g(window);
            window.setLayout(-1, -1);
        }
    }
}
