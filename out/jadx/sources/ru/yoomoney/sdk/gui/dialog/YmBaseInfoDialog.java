package ru.yoomoney.sdk.gui.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.widget.button.PrimaryButtonView;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b&\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH'¢\u0006\u0004\b\u000e\u0010\u000fR0\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0010j\u0004\u0018\u0001`\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, m150671d2 = {"Lru/yoomoney/sdk/gui/dialog/YmBaseInfoDialog;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "Landroid/app/Dialog;", "dialog", "", "X", "(Landroid/app/Dialog;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "", "a0", "()I", "Lkotlin/Function0;", "Lru/yoomoney/sdk/gui/dialog/ClickListener;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function0;", "getActionClickListener", "()Lkotlin/jvm/functions/Function0;", "setActionClickListener", "(Lkotlin/jvm/functions/Function0;)V", "actionClickListener", "c", "Companion", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public abstract class YmBaseInfoDialog extends BottomSheetDialogFragment {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private Function0 actionClickListener;

    /* JADX INFO: renamed from: X */
    private final void m166179X(final Dialog dialog) {
        View viewFindViewById = dialog.findViewById(R.id.f189920s);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.gui.dialog.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    YmBaseInfoDialog.m166180Y(dialog, view);
                }
            });
        }
        TextView textView = (TextView) dialog.findViewById(R.id.f189904j0);
        Bundle arguments = getArguments();
        textView.setText(arguments != null ? arguments.getString("title") : null);
        TextView textView2 = (TextView) dialog.findViewById(R.id.f189872N);
        Bundle arguments2 = getArguments();
        textView2.setText(arguments2 != null ? arguments2.getString(PglCryptUtils.KEY_MESSAGE) : null);
        PrimaryButtonView primaryButtonView = (PrimaryButtonView) dialog.findViewById(R.id.f189885a);
        if (primaryButtonView != null) {
            Intrinsics.m151743i(primaryButtonView, "findViewById<PrimaryButtonView>(R.id.action)");
            Bundle arguments3 = getArguments();
            primaryButtonView.setText(arguments3 != null ? arguments3.getString("action") : null);
            primaryButtonView.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.gui.dialog.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    YmBaseInfoDialog.m166181Z(this.f189737b, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public static final void m166180Y(Dialog this_with, View view) {
        Intrinsics.m151744j(this_with, "$this_with");
        this_with.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z */
    public static final void m166181Z(YmBaseInfoDialog this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        Function0 function0 = this$0.actionClickListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX INFO: renamed from: a0 */
    public abstract int mo166182a0();

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext());
        bottomSheetDialog.setContentView(mo166182a0());
        View viewFindViewById = bottomSheetDialog.findViewById(R.id.f189925x);
        if (viewFindViewById != null) {
            viewFindViewById.setBackground(null);
        }
        bottomSheetDialog.setCanceledOnTouchOutside(false);
        m166179X(bottomSheetDialog);
        return bottomSheetDialog;
    }
}
