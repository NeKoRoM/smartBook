package ru.yoomoney.sdk.auth.passport;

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
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.auth.databinding.AuthChangeEmailInformationBinding;
import ru.yoomoney.sdk.gui.widget.text.TextBodyView;
import ru.yoomoney.sdk.gui.widget.text.TextTitle3View;
import ru.yoomoney.sdk.gui.widgetV2.dialog.BottomSheetDialogExtentionsKt;
import ru.yoomoney.sdk.gui.widgetV2.dialog.YmBaseBottomSheetDialogFragment;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\u001a\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00172\b\u0010 \u001a\u0004\u0018\u00010!H\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u001d\u0010\b\u001a\u0004\u0018\u00010\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0013\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0014\u0010\u0011¨\u0006#"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/ChangeEmailSuccessDialog;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBaseBottomSheetDialogFragment;", "()V", "_binding", "Lru/yoomoney/sdk/auth/databinding/AuthChangeEmailInformationBinding;", "binding", "getBinding", "()Lru/yoomoney/sdk/auth/databinding/AuthChangeEmailInformationBinding;", "email", "", "getEmail", "()Ljava/lang/String;", "email$delegate", "Lkotlin/Lazy;", ChangeEmailSuccessDialog.KEY_MARKETING_ACCEPTED, "", "getMarketingAccepted", "()Z", "marketingAccepted$delegate", ChangeEmailSuccessDialog.KEY_USER_HAD_EMAIL, "getUserHadEmail", "userHadEmail$delegate", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroyView", "", "onViewCreated", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "savedInstanceState", "Landroid/os/Bundle;", "Companion", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ChangeEmailSuccessDialog extends YmBaseBottomSheetDialogFragment {

    @NotNull
    private static final String KEY_EMAIL = "email";

    @NotNull
    private static final String KEY_MARKETING_ACCEPTED = "marketingAccepted";

    @NotNull
    private static final String KEY_USER_HAD_EMAIL = "userHadEmail";

    @Nullable
    private AuthChangeEmailInformationBinding _binding;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = ChangeEmailSuccessDialog.class.getName();

    /* JADX INFO: renamed from: email$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy email = LazyKt.m150666b(new C26537a());

    /* JADX INFO: renamed from: userHadEmail$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy userHadEmail = LazyKt.m150666b(new C26540d());

    /* JADX INFO: renamed from: marketingAccepted$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy marketingAccepted = LazyKt.m150666b(new C26538b());

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J,\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n \b*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/ChangeEmailSuccessDialog$Companion;", "", "()V", "KEY_EMAIL", "", "KEY_MARKETING_ACCEPTED", "KEY_USER_HAD_EMAIL", "TAG", "kotlin.jvm.PlatformType", C13467f5.f100134u, "", "manager", "Landroidx/fragment/app/FragmentManager;", "email", ChangeEmailSuccessDialog.KEY_USER_HAD_EMAIL, "", ChangeEmailSuccessDialog.KEY_MARKETING_ACCEPTED, "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void show$default(Companion companion, FragmentManager fragmentManager, String str, boolean z2, boolean z3, int i3, Object obj) {
            if ((i3 & 4) != 0) {
                z2 = true;
            }
            if ((i3 & 8) != 0) {
                z3 = false;
            }
            companion.show(fragmentManager, str, z2, z3);
        }

        public final void show(@NotNull FragmentManager manager, @Nullable String email, boolean userHadEmail, boolean marketingAccepted) {
            Intrinsics.m151744j(manager, "manager");
            Fragment fragmentM31016m0 = manager.m31016m0(ChangeEmailSuccessDialog.TAG);
            ChangeEmailSuccessDialog changeEmailSuccessDialog = fragmentM31016m0 instanceof ChangeEmailSuccessDialog ? (ChangeEmailSuccessDialog) fragmentM31016m0 : null;
            if (changeEmailSuccessDialog == null) {
                changeEmailSuccessDialog = new ChangeEmailSuccessDialog();
            }
            Bundle bundle = new Bundle();
            bundle.putString("email", email);
            bundle.putBoolean(ChangeEmailSuccessDialog.KEY_USER_HAD_EMAIL, userHadEmail);
            bundle.putBoolean(ChangeEmailSuccessDialog.KEY_MARKETING_ACCEPTED, marketingAccepted);
            changeEmailSuccessDialog.setArguments(bundle);
            changeEmailSuccessDialog.show(manager, ChangeEmailSuccessDialog.TAG);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.passport.ChangeEmailSuccessDialog$a */
    public static final class C26537a extends Lambda implements Function0<String> {
        public C26537a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Bundle arguments = ChangeEmailSuccessDialog.this.getArguments();
            if (arguments != null) {
                return arguments.getString("email");
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.passport.ChangeEmailSuccessDialog$b */
    public static final class C26538b extends Lambda implements Function0<Boolean> {
        public C26538b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Bundle arguments = ChangeEmailSuccessDialog.this.getArguments();
            return Boolean.valueOf(arguments != null ? arguments.getBoolean(ChangeEmailSuccessDialog.KEY_MARKETING_ACCEPTED) : false);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.passport.ChangeEmailSuccessDialog$c */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class C26539c extends Lambda implements Function1<String, Unit> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ View f189101b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26539c(View view) {
            super(1);
            this.f189101b = view;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            BottomSheetDialogExtentionsKt.m166555a(ChangeEmailSuccessDialog.this).m75238V0(this.f189101b.getMeasuredHeight());
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.passport.ChangeEmailSuccessDialog$d */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class C26540d extends Lambda implements Function0<Boolean> {
        public C26540d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Bundle arguments = ChangeEmailSuccessDialog.this.getArguments();
            return Boolean.valueOf(arguments != null ? arguments.getBoolean(ChangeEmailSuccessDialog.KEY_USER_HAD_EMAIL) : true);
        }
    }

    private final AuthChangeEmailInformationBinding getBinding() {
        AuthChangeEmailInformationBinding authChangeEmailInformationBinding = this._binding;
        Intrinsics.m151741g(authChangeEmailInformationBinding);
        return authChangeEmailInformationBinding;
    }

    private final String getEmail() {
        return (String) this.email.getValue();
    }

    private final boolean getMarketingAccepted() {
        return ((Boolean) this.marketingAccepted.getValue()).booleanValue();
    }

    private final boolean getUserHadEmail() {
        return ((Boolean) this.userHadEmail.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onViewCreated$lambda-1, reason: not valid java name */
    public static final void m168796onViewCreated$lambda1(ChangeEmailSuccessDialog this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.dismiss();
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.dialog.YmBaseBottomSheetDialogFragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container) {
        Intrinsics.m151744j(inflater, "inflater");
        this._binding = AuthChangeEmailInformationBinding.inflate(inflater, container, false);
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
        int i3;
        Intrinsics.m151744j(view, "view");
        super.onViewCreated(view, savedInstanceState);
        YmBaseBottomSheetDialogFragment.attachListener$default(this, new C26539c(view), null, 2, null);
        if (getEmail() != null) {
            TextTitle3View textTitle3View = getBinding().title;
            Intrinsics.m151743i(textTitle3View, "binding.title");
            textTitle3View.setVisibility(0);
            getBinding().title.setText(getString(getUserHadEmail() ? C26106R.string.auth_change_email_success_title_change : C26106R.string.auth_change_email_success_title_add, getEmail()));
        }
        TextBodyView textBodyView = getBinding().text;
        if (getUserHadEmail()) {
            i3 = C26106R.string.auth_change_email_success_text_changed;
        } else {
            i3 = getMarketingAccepted() ? C26106R.string.auth_change_email_success_text_add_marketing : C26106R.string.auth_change_email_success_text_add;
        }
        textBodyView.setText(getString(i3));
        getBinding().button.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.passport.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ChangeEmailSuccessDialog.m168796onViewCreated$lambda1(this.f189118b, view2);
            }
        });
    }
}
