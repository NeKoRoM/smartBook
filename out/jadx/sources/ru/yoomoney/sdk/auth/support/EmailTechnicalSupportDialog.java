package ru.yoomoney.sdk.auth.support;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.json.C13467f5;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.databinding.AuthEmailConfirmSupportBinding;
import ru.yoomoney.sdk.auth.utils.CoreFragmentExtensions;
import ru.yoomoney.sdk.gui.widgetV2.dialog.BottomSheetDialogExtentionsKt;
import ru.yoomoney.sdk.gui.widgetV2.dialog.YmBaseBottomSheetDialogFragment;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001e"}, m150671d2 = {"Lru/yoomoney/sdk/auth/support/EmailTechnicalSupportDialog;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBaseBottomSheetDialogFragment;", "()V", "_binding", "Lru/yoomoney/sdk/auth/databinding/AuthEmailConfirmSupportBinding;", "binding", "getBinding", "()Lru/yoomoney/sdk/auth/databinding/AuthEmailConfirmSupportBinding;", EmailTechnicalSupportDialog.KEY_EXPLANATION_TEXT, "", "getExplanationText", "()Ljava/lang/String;", "explanationText$delegate", "Lkotlin/Lazy;", EmailTechnicalSupportDialog.KEY_SUPPORT_EMAIL, "getSupportEmail", "supportEmail$delegate", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroyView", "", "onViewCreated", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "savedInstanceState", "Landroid/os/Bundle;", "Companion", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class EmailTechnicalSupportDialog extends YmBaseBottomSheetDialogFragment {

    @NotNull
    private static final String KEY_EXPLANATION_TEXT = "explanationText";

    @NotNull
    private static final String KEY_SUPPORT_EMAIL = "supportEmail";

    @Nullable
    private AuthEmailConfirmSupportBinding _binding;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = EmailTechnicalSupportDialog.class.getName();

    /* JADX INFO: renamed from: supportEmail$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy supportEmail = LazyKt.m150666b(new C26838c());

    /* JADX INFO: renamed from: explanationText$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy explanationText = LazyKt.m150666b(new C26836a());

    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \u0007*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m150671d2 = {"Lru/yoomoney/sdk/auth/support/EmailTechnicalSupportDialog$Companion;", "", "()V", "KEY_EXPLANATION_TEXT", "", "KEY_SUPPORT_EMAIL", "TAG", "kotlin.jvm.PlatformType", C13467f5.f100134u, "", "manager", "Landroidx/fragment/app/FragmentManager;", EmailTechnicalSupportDialog.KEY_EXPLANATION_TEXT, EmailTechnicalSupportDialog.KEY_SUPPORT_EMAIL, "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void show(@NotNull FragmentManager manager, @NotNull String explanationText, @NotNull String supportEmail) {
            Intrinsics.m151744j(manager, "manager");
            Intrinsics.m151744j(explanationText, "explanationText");
            Intrinsics.m151744j(supportEmail, "supportEmail");
            Fragment fragmentM31016m0 = manager.m31016m0(EmailTechnicalSupportDialog.TAG);
            EmailTechnicalSupportDialog emailTechnicalSupportDialog = fragmentM31016m0 instanceof EmailTechnicalSupportDialog ? (EmailTechnicalSupportDialog) fragmentM31016m0 : null;
            if (emailTechnicalSupportDialog == null) {
                emailTechnicalSupportDialog = new EmailTechnicalSupportDialog();
            }
            Bundle bundle = new Bundle();
            bundle.putString(EmailTechnicalSupportDialog.KEY_SUPPORT_EMAIL, supportEmail);
            bundle.putString(EmailTechnicalSupportDialog.KEY_EXPLANATION_TEXT, explanationText);
            emailTechnicalSupportDialog.setArguments(bundle);
            emailTechnicalSupportDialog.show(manager, EmailTechnicalSupportDialog.TAG);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.support.EmailTechnicalSupportDialog$a */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class C26836a extends Lambda implements Function0<String> {
        public C26836a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Bundle arguments = EmailTechnicalSupportDialog.this.getArguments();
            String string = arguments != null ? arguments.getString(EmailTechnicalSupportDialog.KEY_EXPLANATION_TEXT) : null;
            if (string == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Intrinsics.m151743i(string, "requireNotNull(arguments…ng(KEY_EXPLANATION_TEXT))");
            return string;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.support.EmailTechnicalSupportDialog$b */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class C26837b extends Lambda implements Function1<String, Unit> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ View f189542b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26837b(View view) {
            super(1);
            this.f189542b = view;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            BottomSheetDialogExtentionsKt.m166555a(EmailTechnicalSupportDialog.this).m75238V0(this.f189542b.getMeasuredHeight());
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.support.EmailTechnicalSupportDialog$c */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class C26838c extends Lambda implements Function0<String> {
        public C26838c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Bundle arguments = EmailTechnicalSupportDialog.this.getArguments();
            String string = arguments != null ? arguments.getString(EmailTechnicalSupportDialog.KEY_SUPPORT_EMAIL) : null;
            if (string == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Intrinsics.m151743i(string, "requireNotNull(arguments…tring(KEY_SUPPORT_EMAIL))");
            return string;
        }
    }

    private final AuthEmailConfirmSupportBinding getBinding() {
        AuthEmailConfirmSupportBinding authEmailConfirmSupportBinding = this._binding;
        Intrinsics.m151741g(authEmailConfirmSupportBinding);
        return authEmailConfirmSupportBinding;
    }

    private final String getExplanationText() {
        return (String) this.explanationText.getValue();
    }

    private final String getSupportEmail() {
        return (String) this.supportEmail.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onViewCreated$lambda-0, reason: not valid java name */
    public static final void m168827onViewCreated$lambda0(EmailTechnicalSupportDialog this$0, View view, View view2) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(view, "$view");
        CoreFragmentExtensions.openLinkInBrowser(this$0, view, "https://yoomoney.ru/page?id=536720#feedback");
        this$0.dismiss();
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.dialog.YmBaseBottomSheetDialogFragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container) {
        Intrinsics.m151744j(inflater, "inflater");
        this._binding = AuthEmailConfirmSupportBinding.inflate(inflater, container, false);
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
    public void onViewCreated(@NotNull final View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        super.onViewCreated(view, savedInstanceState);
        YmBaseBottomSheetDialogFragment.attachListener$default(this, new C26837b(view), null, 2, null);
        getBinding().text.setText(getExplanationText());
        getBinding().button.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.support.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                EmailTechnicalSupportDialog.m168827onViewCreated$lambda0(this.f189549b, view, view2);
            }
        });
    }
}
