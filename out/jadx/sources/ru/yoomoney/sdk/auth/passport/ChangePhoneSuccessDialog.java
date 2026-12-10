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
import ru.yoomoney.sdk.auth.databinding.AuthChangePhoneInformationBinding;
import ru.yoomoney.sdk.gui.widget.text.TextTitle3View;
import ru.yoomoney.sdk.gui.widgetV2.dialog.BottomSheetDialogExtentionsKt;
import ru.yoomoney.sdk.gui.widgetV2.dialog.YmBaseBottomSheetDialogFragment;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u001a\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u001d\u0010\b\u001a\u0004\u0018\u00010\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006\u001b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/ChangePhoneSuccessDialog;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBaseBottomSheetDialogFragment;", "()V", "_binding", "Lru/yoomoney/sdk/auth/databinding/AuthChangePhoneInformationBinding;", "binding", "getBinding", "()Lru/yoomoney/sdk/auth/databinding/AuthChangePhoneInformationBinding;", "phone", "", "getPhone", "()Ljava/lang/String;", "phone$delegate", "Lkotlin/Lazy;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroyView", "", "onViewCreated", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "savedInstanceState", "Landroid/os/Bundle;", "Companion", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ChangePhoneSuccessDialog extends YmBaseBottomSheetDialogFragment {

    @NotNull
    private static final String KEY_PHONE = "phone";

    @Nullable
    private AuthChangePhoneInformationBinding _binding;

    /* JADX INFO: renamed from: phone$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy phone = LazyKt.m150666b(new C26542b());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = ChangePhoneSuccessDialog.class.getName();

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n \u0006*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/ChangePhoneSuccessDialog$Companion;", "", "()V", "KEY_PHONE", "", "TAG", "kotlin.jvm.PlatformType", C13467f5.f100134u, "", "manager", "Landroidx/fragment/app/FragmentManager;", "phone", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void show(@NotNull FragmentManager manager, @Nullable String phone) {
            Intrinsics.m151744j(manager, "manager");
            Fragment fragmentM31016m0 = manager.m31016m0(ChangePhoneSuccessDialog.TAG);
            ChangePhoneSuccessDialog changePhoneSuccessDialog = fragmentM31016m0 instanceof ChangePhoneSuccessDialog ? (ChangePhoneSuccessDialog) fragmentM31016m0 : null;
            if (changePhoneSuccessDialog == null) {
                changePhoneSuccessDialog = new ChangePhoneSuccessDialog();
            }
            Bundle bundle = new Bundle();
            bundle.putString("phone", phone);
            changePhoneSuccessDialog.setArguments(bundle);
            changePhoneSuccessDialog.show(manager, ChangePhoneSuccessDialog.TAG);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.passport.ChangePhoneSuccessDialog$a */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class C26541a extends Lambda implements Function1<String, Unit> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ View f189104b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26541a(View view) {
            super(1);
            this.f189104b = view;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            BottomSheetDialogExtentionsKt.m166555a(ChangePhoneSuccessDialog.this).m75238V0(this.f189104b.getMeasuredHeight());
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.passport.ChangePhoneSuccessDialog$b */
    public static final class C26542b extends Lambda implements Function0<String> {
        public C26542b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Bundle arguments = ChangePhoneSuccessDialog.this.getArguments();
            if (arguments != null) {
                return arguments.getString("phone");
            }
            return null;
        }
    }

    private final AuthChangePhoneInformationBinding getBinding() {
        AuthChangePhoneInformationBinding authChangePhoneInformationBinding = this._binding;
        Intrinsics.m151741g(authChangePhoneInformationBinding);
        return authChangePhoneInformationBinding;
    }

    private final String getPhone() {
        return (String) this.phone.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onViewCreated$lambda-1, reason: not valid java name */
    public static final void m168797onViewCreated$lambda1(ChangePhoneSuccessDialog this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.dismiss();
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.dialog.YmBaseBottomSheetDialogFragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container) {
        Intrinsics.m151744j(inflater, "inflater");
        this._binding = AuthChangePhoneInformationBinding.inflate(inflater, container, false);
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
        YmBaseBottomSheetDialogFragment.attachListener$default(this, new C26541a(view), null, 2, null);
        if (getPhone() != null) {
            TextTitle3View textTitle3View = getBinding().title;
            Intrinsics.m151743i(textTitle3View, "binding.title");
            textTitle3View.setVisibility(0);
            getBinding().title.setText(getString(C26106R.string.auth_change_phone_success_title, getPhone()));
        }
        getBinding().button.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.passport.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ChangePhoneSuccessDialog.m168797onViewCreated$lambda1(this.f189121b, view2);
            }
        });
    }
}
