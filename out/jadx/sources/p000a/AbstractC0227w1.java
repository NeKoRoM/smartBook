package p000a;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.viewbinding.ViewBinding;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import p000a.AbstractC0058f2;
import p000a.AbstractC0227w1;
import ru.yoomoney.sdk.kassa.payments.R;
import spay.sdk.RedirectActivity;

/* JADX INFO: renamed from: a.w1 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"La/w1;", "La/f2;", "VM", "Landroidx/viewbinding/ViewBinding;", "B", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "SPaySDK_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public abstract class AbstractC0227w1<VM extends AbstractC0058f2, B extends ViewBinding> extends BottomSheetDialogFragment {

    /* JADX INFO: renamed from: b */
    public C0107k1 f1218b;

    /* JADX INFO: renamed from: c */
    public AbstractC0058f2 f1219c;

    /* JADX INFO: renamed from: d */
    public BottomSheetBehavior f1220d;

    /* JADX INFO: renamed from: f */
    public final int f1221f = 3;

    /* JADX INFO: renamed from: g */
    public ViewBinding f1222g;

    /* JADX INFO: renamed from: a.w1$a */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ Dialog f1223g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Dialog dialog) {
            super(0);
            this.f1223g = dialog;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            this.f1223g.dismiss();
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: a.w1$b */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            FragmentActivity activity = AbstractC0227w1.this.getActivity();
            if (activity != null) {
                activity.finish();
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: X */
    public static final void m146X(AbstractC0227w1 this$0, DialogInterface dialogInterface) {
        Intrinsics.m151744j(this$0, "this$0");
        BottomSheetBehavior bottomSheetBehavior = this$0.f1220d;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.m75251f(this$0.f1221f);
        }
    }

    /* JADX INFO: renamed from: V */
    public AbstractC0058f2.a mo20V(Bundle bundle) {
        Intrinsics.m151744j(bundle, "<this>");
        return null;
    }

    /* JADX INFO: renamed from: W */
    public final ViewBinding m147W() {
        ViewBinding viewBinding = this.f1222g;
        if (viewBinding != null) {
            return viewBinding;
        }
        throw new IllegalStateException("Trying to access viewBinding outside of lifecycle");
    }

    /* JADX INFO: renamed from: Y */
    public ViewBinding mo7Y() {
        return null;
    }

    /* JADX INFO: renamed from: Z */
    public final AbstractC0058f2 m148Z() {
        AbstractC0058f2 abstractC0058f2 = this.f1219c;
        if (abstractC0058f2 != null) {
            return abstractC0058f2;
        }
        Intrinsics.m151734B("viewModel");
        return null;
    }

    /* JADX INFO: renamed from: a0 */
    public abstract Class mo8a0();

    /* JADX INFO: renamed from: b0 */
    public abstract void mo9b0();

    /* JADX INFO: renamed from: c0 */
    public void mo10c0() {
    }

    /* JADX INFO: renamed from: d0 */
    public void mo11d0() {
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.m151744j(context, "context");
        mo9b0();
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.m151744j(dialog, "dialog");
        super.onCancel(dialog);
        m148Z().mo54h(AbstractC0058f2.b.ON_CANCEL);
        Intrinsics.m151744j(this, "<this>");
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.m151742h(fragmentActivityRequireActivity, "null cannot be cast to non-null type spay.sdk.RedirectActivity");
        ((RedirectActivity) fragmentActivityRequireActivity).m167460b();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(2, R.style.f191550a);
        if (getArguments() == null) {
            setArguments(new Bundle());
        }
        C0107k1 c0107k1 = this.f1218b;
        if (c0107k1 == null) {
            Intrinsics.m151734B("viewModelFactory");
            c0107k1 = null;
        }
        AbstractC0058f2 abstractC0058f2 = (AbstractC0058f2) new ViewModelProvider(this, c0107k1).get(mo8a0());
        Intrinsics.m151744j(abstractC0058f2, "<set-?>");
        this.f1219c = abstractC0058f2;
        AbstractC0058f2 abstractC0058f2M148Z = m148Z();
        Bundle bundleRequireArguments = requireArguments();
        Intrinsics.m151743i(bundleRequireArguments, "requireArguments()");
        abstractC0058f2M148Z.mo53g(mo20V(bundleRequireArguments));
        m148Z().mo54h(AbstractC0058f2.b.ON_CREATE);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.m151743i(dialogOnCreateDialog, "super.onCreateDialog(savedInstanceState)");
        AbstractC0058f2 abstractC0058f2M148Z = m148Z();
        a action = new a(dialogOnCreateDialog);
        abstractC0058f2M148Z.getClass();
        Intrinsics.m151744j(action, "action");
        abstractC0058f2M148Z.f384f = action;
        b action2 = new b();
        Intrinsics.m151744j(action2, "action");
        abstractC0058f2M148Z.f385g = action2;
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.m151744j(inflater, "inflater");
        this.f1222g = mo7Y();
        View root = m147W().getRoot();
        Intrinsics.m151743i(root, "binding.root");
        mo10c0();
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        m148Z().mo54h(AbstractC0058f2.b.ON_DESTROY);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        m148Z().mo54h(AbstractC0058f2.b.ON_PAUSE);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        m148Z().mo54h(AbstractC0058f2.b.ON_RESUME);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        m148Z().mo54h(AbstractC0058f2.b.ON_START);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        m148Z().mo54h(AbstractC0058f2.b.ON_STOP);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.m151744j(view, "view");
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        BottomSheetDialog bottomSheetDialog = dialog instanceof BottomSheetDialog ? (BottomSheetDialog) dialog : null;
        this.f1220d = bottomSheetDialog != null ? bottomSheetDialog.getBehavior() : null;
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: b.p
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    AbstractC0227w1.m146X(this.f49648a, dialogInterface);
                }
            });
        }
        mo11d0();
    }
}
