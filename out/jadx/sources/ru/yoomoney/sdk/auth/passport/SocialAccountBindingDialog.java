package ru.yoomoney.sdk.auth.passport;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentManager;
import com.json.C13467f5;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.databinding.AuthSocialAccountBindingDialogBinding;
import ru.yoomoney.sdk.auth.p464ui.PrimaryButtonView;
import ru.yoomoney.sdk.gui.widgetV2.dialog.BottomSheetDialogExtentionsKt;
import ru.yoomoney.sdk.gui.widgetV2.dialog.YmBaseBottomSheetDialogFragment;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u001a\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u001a\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/SocialAccountBindingDialog;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBaseBottomSheetDialogFragment;", "title", "", "actionText", "(Ljava/lang/String;Ljava/lang/String;)V", "_binding", "Lru/yoomoney/sdk/auth/databinding/AuthSocialAccountBindingDialogBinding;", "binding", "getBinding", "()Lru/yoomoney/sdk/auth/databinding/AuthSocialAccountBindingDialogBinding;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroyView", "", "onViewCreated", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "savedInstanceState", "Landroid/os/Bundle;", "Companion", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class SocialAccountBindingDialog extends YmBaseBottomSheetDialogFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "SocialAccountBindingDialog";

    @Nullable
    private AuthSocialAccountBindingDialogBinding _binding;

    @NotNull
    private final String actionText;

    @NotNull
    private final String title;

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/SocialAccountBindingDialog$Companion;", "", "()V", "TAG", "", "kotlin.jvm.PlatformType", C13467f5.f100134u, "", "manager", "Landroidx/fragment/app/FragmentManager;", "title", "actionText", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void show(@NotNull FragmentManager manager, @NotNull String title, @NotNull String actionText) {
            Intrinsics.m151744j(manager, "manager");
            Intrinsics.m151744j(title, "title");
            Intrinsics.m151744j(actionText, "actionText");
            new SocialAccountBindingDialog(title, actionText).show(manager, SocialAccountBindingDialog.TAG);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.passport.SocialAccountBindingDialog$a */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class C26555a extends Lambda implements Function1<String, Unit> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ View f189117b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26555a(View view) {
            super(1);
            this.f189117b = view;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            BottomSheetDialogExtentionsKt.m166555a(SocialAccountBindingDialog.this).m75238V0(this.f189117b.getMeasuredHeight());
            return Unit.f175455a;
        }
    }

    public SocialAccountBindingDialog(@NotNull String title, @NotNull String actionText) {
        Intrinsics.m151744j(title, "title");
        Intrinsics.m151744j(actionText, "actionText");
        this.title = title;
        this.actionText = actionText;
    }

    private final AuthSocialAccountBindingDialogBinding getBinding() {
        AuthSocialAccountBindingDialogBinding authSocialAccountBindingDialogBinding = this._binding;
        Intrinsics.m151741g(authSocialAccountBindingDialogBinding);
        return authSocialAccountBindingDialogBinding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onViewCreated$lambda-1$lambda-0, reason: not valid java name */
    public static final void m168804onViewCreated$lambda1$lambda0(SocialAccountBindingDialog this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.dismiss();
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.dialog.YmBaseBottomSheetDialogFragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container) {
        Intrinsics.m151744j(inflater, "inflater");
        this._binding = AuthSocialAccountBindingDialogBinding.inflate(inflater, container, false);
        LinearLayout root = getBinding().getRoot();
        Intrinsics.m151743i(root, "binding.root");
        return root;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.dialog.YmBaseBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        super.onViewCreated(view, savedInstanceState);
        YmBaseBottomSheetDialogFragment.attachListener$default(this, new C26555a(view), null, 2, null);
        getBinding().title.setText(this.title);
        PrimaryButtonView primaryButtonView = getBinding().action;
        primaryButtonView.setText(this.actionText);
        primaryButtonView.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.passport.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SocialAccountBindingDialog.m168804onViewCreated$lambda1$lambda0(this.f189185b, view2);
            }
        });
    }
}
