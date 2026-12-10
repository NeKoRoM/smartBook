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
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.C13467f5;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.base.BaseNoTitleDialogFragment;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;
import ru.yoomoney.sdk.gui.widget.button.PrimaryButtonView;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0016\u0018\u0000 42\u00020\u0001:\u0003456B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0003J!\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010\u0003J\u0015\u0010\"\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u0015\u0010&\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u0015\u0010(\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b(\u0010'J\u0015\u0010)\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0010¢\u0006\u0004\b)\u0010*R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010+R\u0016\u0010-\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u0010/\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00101\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00100R\u0018\u00102\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103¨\u00067"}, m150671d2 = {"Lru/yoomoney/sdk/gui/dialog/YmAlertDialog;", "Lru/yoomoney/sdk/gui/base/BaseNoTitleDialogFragment;", "<init>", "()V", "Lru/yoomoney/sdk/gui/dialog/YmAlertDialog$DialogContent;", "content", "", "V", "(Lru/yoomoney/sdk/gui/dialog/YmAlertDialog$DialogContent;)V", "U", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onStart", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Lru/yoomoney/sdk/gui/dialog/YmAlertDialog$DialogListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "attachListener", "(Lru/yoomoney/sdk/gui/dialog/YmAlertDialog$DialogListener;)V", "detachListener", "Landroidx/fragment/app/FragmentManager;", "manager", C13467f5.f100134u, "(Landroidx/fragment/app/FragmentManager;)V", "", "color", "setNegativeButtonColor", "(I)V", "setPositiveButtonColor", "setAdditionalContentView", "(Landroid/view/View;)V", "Lru/yoomoney/sdk/gui/dialog/YmAlertDialog$DialogListener;", "Lru/yoomoney/sdk/gui/dialog/YmAlertDialogView;", "dialogView", "Lru/yoomoney/sdk/gui/dialog/YmAlertDialogView;", "negativeButtonTextColor", "Ljava/lang/Integer;", "positiveButtonTextColor", "additionalContentView", "Landroid/view/View;", "Companion", "DialogContent", "DialogListener", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class YmAlertDialog extends BaseNoTitleDialogFragment {

    @NotNull
    public static final String CONTENT_KEY = "content";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String TAG = "YmAlertDialog";

    @Nullable
    private View additionalContentView;
    private YmAlertDialogView dialogView;

    @Nullable
    private DialogListener listener;

    @Nullable
    private Integer negativeButtonTextColor;

    @Nullable
    private Integer positiveButtonTextColor;

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/gui/dialog/YmAlertDialog$Companion;", "", "<init>", "()V", "Landroidx/fragment/app/FragmentManager;", "manager", "Lru/yoomoney/sdk/gui/dialog/YmAlertDialog$DialogContent;", "content", "Lru/yoomoney/sdk/gui/dialog/YmAlertDialog;", "a", "(Landroidx/fragment/app/FragmentManager;Lru/yoomoney/sdk/gui/dialog/YmAlertDialog$DialogContent;)Lru/yoomoney/sdk/gui/dialog/YmAlertDialog;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/fragment/app/FragmentManager;)Lru/yoomoney/sdk/gui/dialog/YmAlertDialog;", "", "CONTENT_KEY", "Ljava/lang/String;", "TAG", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final YmAlertDialog m166166a(FragmentManager manager, DialogContent content) {
            Intrinsics.m151744j(manager, "manager");
            Intrinsics.m151744j(content, "content");
            YmAlertDialog ymAlertDialogM166167b = m166167b(manager);
            if (ymAlertDialogM166167b != null) {
                return ymAlertDialogM166167b;
            }
            YmAlertDialog ymAlertDialog = new YmAlertDialog();
            Bundle bundle = new Bundle();
            bundle.putSerializable("content", content);
            ymAlertDialog.setArguments(bundle);
            return ymAlertDialog;
        }

        /* JADX INFO: renamed from: b */
        public final YmAlertDialog m166167b(FragmentManager manager) {
            Intrinsics.m151744j(manager, "manager");
            return (YmAlertDialog) manager.m31016m0(YmAlertDialog.TAG);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0011\u0018\u00002\u00020\u0001BM\b\u0007\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0010\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\r\u001a\u0004\b\f\u0010\u000fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\u0015¨\u0006\u0018"}, m150671d2 = {"Lru/yoomoney/sdk/gui/dialog/YmAlertDialog$DialogContent;", "Ljava/io/Serializable;", "", "title", "content", "actionPositiveText", "actionNegativeText", "", "isPositiveActionAlert", "isNegativeActionAlert", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/String;", "c", "f", "a", "g", "Z", "()Z", "h", "e", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class DialogContent implements Serializable {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String title;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String content;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final String actionPositiveText;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final String actionNegativeText;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final boolean isPositiveActionAlert;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private final boolean isNegativeActionAlert;

        public DialogContent(String str, String str2, String str3, String str4, boolean z2, boolean z3) {
            this.title = str;
            this.content = str2;
            this.actionPositiveText = str3;
            this.actionNegativeText = str4;
            this.isPositiveActionAlert = z2;
            this.isNegativeActionAlert = z3;
        }

        public /* synthetic */ DialogContent(String str, String str2, String str3, String str4, boolean z2, boolean z3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? null : str2, (i3 & 4) != 0 ? null : str3, (i3 & 8) == 0 ? str4 : null, (i3 & 16) != 0 ? false : z2, (i3 & 32) != 0 ? false : z3);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getActionNegativeText() {
            return this.actionNegativeText;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getActionPositiveText() {
            return this.actionPositiveText;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getContent() {
            return this.content;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getIsNegativeActionAlert() {
            return this.isNegativeActionAlert;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getIsPositiveActionAlert() {
            return this.isPositiveActionAlert;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016¨\u0006\u0006"}, m150671d2 = {"Lru/yoomoney/sdk/gui/dialog/YmAlertDialog$DialogListener;", "", "onDismiss", "", "onNegativeClick", "onPositiveClick", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public interface DialogListener {

        /* JADX INFO: loaded from: classes13.dex */
        @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class DefaultImpls {
            /* JADX INFO: renamed from: a */
            public static void m166174a(DialogListener dialogListener) {
            }

            /* JADX INFO: renamed from: b */
            public static void m166175b(DialogListener dialogListener) {
            }
        }

        void onDismiss();

        void onNegativeClick();

        void onPositiveClick();
    }

    /* JADX INFO: renamed from: U */
    private final void m166162U() {
        View view = this.additionalContentView;
        if (view != null) {
            YmAlertDialogView ymAlertDialogView = this.dialogView;
            if (ymAlertDialogView == null) {
                Intrinsics.m151734B("dialogView");
                ymAlertDialogView = null;
            }
            ymAlertDialogView.getAdditionalContentView().addView(view);
        }
    }

    /* JADX INFO: renamed from: V */
    private final void m166163V(DialogContent content) {
        YmAlertDialogView ymAlertDialogView = this.dialogView;
        if (ymAlertDialogView == null) {
            Intrinsics.m151734B("dialogView");
            ymAlertDialogView = null;
        }
        PrimaryButtonView buttonPositiveAlert = content.getIsPositiveActionAlert() ? ymAlertDialogView.getButtonPositiveAlert() : ymAlertDialogView.getButtonPositive();
        ViewExtensions.m166278h(buttonPositiveAlert, content.getActionPositiveText() != null);
        String actionPositiveText = content.getActionPositiveText();
        if (actionPositiveText != null) {
            buttonPositiveAlert.setText(actionPositiveText);
            buttonPositiveAlert.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.gui.dialog.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    YmAlertDialog.m166164W(this.f189734b, view);
                }
            });
        }
        Integer num = this.positiveButtonTextColor;
        if (num != null) {
            buttonPositiveAlert.setTextColor(num.intValue());
        }
        PrimaryButtonView buttonNegativeAlert = content.getIsNegativeActionAlert() ? ymAlertDialogView.getButtonNegativeAlert() : ymAlertDialogView.getButtonNegative();
        ViewExtensions.m166278h(buttonNegativeAlert, content.getActionNegativeText() != null);
        String actionNegativeText = content.getActionNegativeText();
        if (actionNegativeText != null) {
            buttonNegativeAlert.setText(actionNegativeText);
            buttonNegativeAlert.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.gui.dialog.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    YmAlertDialog.m166165X(this.f189735b, view);
                }
            });
        }
        Integer num2 = this.negativeButtonTextColor;
        if (num2 != null) {
            buttonNegativeAlert.setTextColor(num2.intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public static final void m166164W(YmAlertDialog this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        DialogListener dialogListener = this$0.listener;
        if (dialogListener != null) {
            dialogListener.onPositiveClick();
        }
        this$0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public static final void m166165X(YmAlertDialog this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        DialogListener dialogListener = this$0.listener;
        if (dialogListener != null) {
            dialogListener.onNegativeClick();
        }
        this$0.dismiss();
    }

    @JvmStatic
    @NotNull
    public static final YmAlertDialog create(@NotNull FragmentManager fragmentManager, @NotNull DialogContent dialogContent) {
        return INSTANCE.m166166a(fragmentManager, dialogContent);
    }

    @JvmStatic
    @Nullable
    public static final YmAlertDialog getIfShown(@NotNull FragmentManager fragmentManager) {
        return INSTANCE.m166167b(fragmentManager);
    }

    public final void attachListener(@NotNull DialogListener listener) {
        Intrinsics.m151744j(listener, "listener");
        this.listener = listener;
    }

    public final void detachListener() {
        this.listener = null;
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.m151744j(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext()");
        YmAlertDialogView ymAlertDialogView = new YmAlertDialogView(contextRequireContext, null, 2, null);
        this.dialogView = ymAlertDialogView;
        return ymAlertDialogView;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(@NotNull DialogInterface dialog) {
        Intrinsics.m151744j(dialog, "dialog");
        super.onDismiss(dialog);
        DialogListener dialogListener = this.listener;
        if (dialogListener != null) {
            dialogListener.onDismiss();
        }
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
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        Bundle arguments = getArguments();
        YmAlertDialogView ymAlertDialogView = null;
        Serializable serializable = arguments != null ? arguments.getSerializable("content") : null;
        DialogContent dialogContent = serializable instanceof DialogContent ? (DialogContent) serializable : null;
        if (dialogContent != null) {
            YmAlertDialogView ymAlertDialogView2 = this.dialogView;
            if (ymAlertDialogView2 == null) {
                Intrinsics.m151734B("dialogView");
                ymAlertDialogView2 = null;
            }
            AppCompatTextView titleView = ymAlertDialogView2.getTitleView();
            String title = dialogContent.getTitle();
            ViewExtensions.m166278h(titleView, !(title == null || title.length() == 0));
            YmAlertDialogView ymAlertDialogView3 = this.dialogView;
            if (ymAlertDialogView3 == null) {
                Intrinsics.m151734B("dialogView");
                ymAlertDialogView3 = null;
            }
            ymAlertDialogView3.getTitleView().setText(dialogContent.getTitle());
            YmAlertDialogView ymAlertDialogView4 = this.dialogView;
            if (ymAlertDialogView4 == null) {
                Intrinsics.m151734B("dialogView");
                ymAlertDialogView4 = null;
            }
            AppCompatTextView messageView = ymAlertDialogView4.getMessageView();
            String content = dialogContent.getContent();
            ViewExtensions.m166278h(messageView, !(content == null || content.length() == 0));
            YmAlertDialogView ymAlertDialogView5 = this.dialogView;
            if (ymAlertDialogView5 == null) {
                Intrinsics.m151734B("dialogView");
            } else {
                ymAlertDialogView = ymAlertDialogView5;
            }
            ymAlertDialogView.getMessageView().setText(dialogContent.getContent());
            m166163V(dialogContent);
            m166162U();
        }
    }

    public final void setAdditionalContentView(@NotNull View view) {
        Intrinsics.m151744j(view, "view");
        this.additionalContentView = view;
    }

    public final void setNegativeButtonColor(int color) {
        this.negativeButtonTextColor = Integer.valueOf(color);
    }

    public final void setPositiveButtonColor(int color) {
        this.positiveButtonTextColor = Integer.valueOf(color);
    }

    public final void show(@NotNull FragmentManager manager) {
        Intrinsics.m151744j(manager, "manager");
        manager.m31005i0();
        Fragment fragmentM31016m0 = manager.m31016m0(TAG);
        if (fragmentM31016m0 != null && fragmentM31016m0.isAdded() && (fragmentM31016m0 instanceof YmAlertDialog)) {
            ((YmAlertDialog) fragmentM31016m0).dismissAllowingStateLoss();
        }
        super.show(manager, TAG);
    }
}
