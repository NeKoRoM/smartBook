package ru.yoomoney.sdk.gui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.gui.base.BaseNoTitleDialogFragment;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;
import ru.yoomoney.sdk.gui.widget.button.FlatButtonDisableView;
import ru.yoomoney.sdk.gui.widget.button.PrimaryButtonView;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\n\u0018\u0000 *2\u00020\u0001:\u0002+,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J+\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0003J!\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R(\u0010)\u001a\u0004\u0018\u00010#2\b\u0010$\u001a\u0004\u0018\u00010#8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006-"}, m150671d2 = {"Lru/yoomoney/sdk/gui/dialog/PopupDialogFragment;", "Lru/yoomoney/sdk/gui/base/BaseNoTitleDialogFragment;", "<init>", "()V", "", "V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onStart", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "dialog", "onCancel", "(Landroid/content/DialogInterface;)V", "Lru/yoomoney/sdk/gui/dialog/PopupDialogFragment$DialogListener;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lru/yoomoney/sdk/gui/dialog/PopupDialogFragment$DialogListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lru/yoomoney/sdk/gui/dialog/PopupContent;", "c", "Lru/yoomoney/sdk/gui/dialog/PopupContent;", "popupContent", "Lru/yoomoney/sdk/gui/dialog/PopupView;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lru/yoomoney/sdk/gui/dialog/PopupView;", "popupView", "", "value", "getContentValue", "()Ljava/lang/CharSequence;", "Z", "(Ljava/lang/CharSequence;)V", "contentValue", "f", "Companion", "DialogListener", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PopupDialogFragment extends BaseNoTitleDialogFragment {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private DialogListener listener;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private PopupContent popupContent;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private PopupView popupView;

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, m150671d2 = {"Lru/yoomoney/sdk/gui/dialog/PopupDialogFragment$DialogListener;", "", "", "a", "()V", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static abstract class DialogListener {
        /* JADX INFO: renamed from: a */
        public void m166148a() {
        }

        /* JADX INFO: renamed from: b */
        public void m166149b() {
        }

        /* JADX INFO: renamed from: c */
        public void m166150c() {
        }
    }

    /* JADX INFO: renamed from: V */
    private final void m166143V() {
        String hideText;
        String actionText;
        PopupView popupView = this.popupView;
        if (popupView == null) {
            Intrinsics.m151734B("popupView");
            popupView = null;
        }
        PrimaryButtonView actionView = popupView.getActionView();
        PopupContent popupContent = this.popupContent;
        ViewExtensions.m166278h(actionView, (popupContent != null ? popupContent.getActionText() : null) != null);
        PopupContent popupContent2 = this.popupContent;
        if (popupContent2 != null && (actionText = popupContent2.getActionText()) != null) {
            actionView.setText(actionText);
            actionView.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.gui.dialog.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PopupDialogFragment.m166146Y(this.f189729b, view);
                }
            });
        }
        FlatButtonDisableView hideView = popupView.getHideView();
        PopupContent popupContent3 = this.popupContent;
        ViewExtensions.m166278h(hideView, (popupContent3 != null ? popupContent3.getHideText() : null) != null);
        PopupContent popupContent4 = this.popupContent;
        if (popupContent4 != null && (hideText = popupContent4.getHideText()) != null) {
            hideView.setText(hideText);
            hideView.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.gui.dialog.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PopupDialogFragment.m166144W(this.f189730b, view);
                }
            });
        }
        popupView.getCloseView().setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.gui.dialog.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PopupDialogFragment.m166145X(this.f189731b, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public static final void m166144W(PopupDialogFragment this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        DialogListener dialogListener = this$0.listener;
        if (dialogListener != null) {
            dialogListener.m166150c();
        }
        this$0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public static final void m166145X(PopupDialogFragment this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        DialogListener dialogListener = this$0.listener;
        if (dialogListener != null) {
            dialogListener.m166149b();
        }
        this$0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public static final void m166146Y(PopupDialogFragment this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        DialogListener dialogListener = this$0.listener;
        if (dialogListener != null) {
            dialogListener.m166148a();
        }
    }

    /* JADX INFO: renamed from: Z */
    public final void m166147Z(CharSequence charSequence) {
        PopupView popupView = this.popupView;
        if (popupView == null) {
            Intrinsics.m151734B("popupView");
            popupView = null;
        }
        TextView textContentView = popupView.getTextContentView();
        if (charSequence == null) {
            ViewExtensions.m166275e(textContentView);
        } else {
            ViewExtensions.m166279i(textContentView);
            textContentView.setText(charSequence);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.m151744j(dialog, "dialog");
        super.onCancel(dialog);
        DialogListener dialogListener = this.listener;
        if (dialogListener != null) {
            dialogListener.m166149b();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m151744j(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext()");
        PopupView popupView = new PopupView(contextRequireContext, null, 2, null);
        this.popupView = popupView;
        return popupView;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
            Window window = dialog.getWindow();
            if (window != null) {
                window.setBackgroundDrawable(new ColorDrawable(0));
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Integer image;
        Intrinsics.m151744j(view, "view");
        Bundle arguments = getArguments();
        PopupView popupView = null;
        PopupContent popupContent = arguments != null ? (PopupContent) arguments.getParcelable("content") : null;
        if (!(popupContent instanceof PopupContent)) {
            popupContent = null;
        }
        this.popupContent = popupContent;
        PopupView popupView2 = this.popupView;
        if (popupView2 == null) {
            Intrinsics.m151734B("popupView");
            popupView2 = null;
        }
        ImageView imageView = popupView2.getImageView();
        PopupContent popupContent2 = this.popupContent;
        if (popupContent2 == null || (image = popupContent2.getImage()) == null) {
            ViewExtensions.m166275e(imageView);
        } else {
            imageView.setImageResource(image.intValue());
        }
        PopupContent popupContent3 = this.popupContent;
        m166147Z(popupContent3 != null ? popupContent3.getDescription() : null);
        PopupContent popupContent4 = this.popupContent;
        PopupView popupView3 = this.popupView;
        if (popupView3 == null) {
            Intrinsics.m151734B("popupView");
            popupView3 = null;
        }
        TextView titleView = popupView3.getTitleView();
        PopupContent popupContent5 = this.popupContent;
        titleView.setText(popupContent5 != null ? popupContent5.getTitle() : null);
        if (popupContent4 instanceof PopupContent.ListContent) {
            PopupView popupView4 = this.popupView;
            if (popupView4 == null) {
                Intrinsics.m151734B("popupView");
                popupView4 = null;
            }
            ViewExtensions.m166279i(popupView4.getListContentView());
            PopupView popupView5 = this.popupView;
            if (popupView5 == null) {
                Intrinsics.m151734B("popupView");
            } else {
                popupView = popupView5;
            }
            popupView.setListContentItems(((PopupContent.ListContent) popupContent4).getContent());
        } else if (popupContent4 instanceof PopupContent.TitleListContent) {
            PopupView popupView6 = this.popupView;
            if (popupView6 == null) {
                Intrinsics.m151734B("popupView");
                popupView6 = null;
            }
            ViewExtensions.m166279i(popupView6.getListContentView());
            PopupView popupView7 = this.popupView;
            if (popupView7 == null) {
                Intrinsics.m151734B("popupView");
            } else {
                popupView = popupView7;
            }
            popupView.setTitleListContentItems(((PopupContent.TitleListContent) popupContent4).getContent());
        }
        m166143V();
    }
}
