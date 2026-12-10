package by.kirich1409.viewbindingdelegate;

import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.viewbinding.ViewBinding;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u0000*\n\b\u0000\u0010\u0002 \u0000*\u00020\u0001*\n\b\u0001\u0010\u0004 \u0001*\u00020\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005B7\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m150671d2 = {"Lby/kirich1409/viewbindingdelegate/DialogFragmentViewBindingProperty;", "Landroidx/fragment/app/DialogFragment;", "F", "Landroidx/viewbinding/ViewBinding;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lby/kirich1409/viewbindingdelegate/LifecycleViewBindingProperty;", "", "viewNeedsInitialization", "Lkotlin/Function1;", "viewBinder", "", "onViewDestroyed", "<init>", "(ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "thisRef", "Landroidx/lifecycle/LifecycleOwner;", "j", "(Landroidx/fragment/app/DialogFragment;)Landroidx/lifecycle/LifecycleOwner;", CampaignEx.JSON_KEY_AD_K, "(Landroidx/fragment/app/DialogFragment;)Z", "f", "Z", "com.github.kirich1409.ViewBindingPropertyDelegate.core"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class DialogFragmentViewBindingProperty<F extends DialogFragment, T extends ViewBinding> extends LifecycleViewBindingProperty<F, T> {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final boolean viewNeedsInitialization;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogFragmentViewBindingProperty(boolean z2, Function1 viewBinder, Function1 onViewDestroyed) {
        super(viewBinder, onViewDestroyed);
        Intrinsics.m151744j(viewBinder, "viewBinder");
        Intrinsics.m151744j(onViewDestroyed, "onViewDestroyed");
        this.viewNeedsInitialization = z2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // by.kirich1409.viewbindingdelegate.LifecycleViewBindingProperty
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public LifecycleOwner mo42685c(DialogFragment thisRef) {
        Intrinsics.m151744j(thisRef, "thisRef");
        View view = thisRef.getView();
        DialogFragment dialogFragment = thisRef;
        if (view != null) {
            try {
                LifecycleOwner viewLifecycleOwner = thisRef.getViewLifecycleOwner();
                Intrinsics.m151743i(viewLifecycleOwner, "{\n            try {\n    …)\n            }\n        }");
                dialogFragment = viewLifecycleOwner;
            } catch (IllegalStateException unused) {
                throw new IllegalStateException("Fragment doesn't have a view associated with it or the view has been destroyed");
            }
        }
        return dialogFragment;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // by.kirich1409.viewbindingdelegate.LifecycleViewBindingProperty
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public boolean mo42686e(DialogFragment thisRef) {
        Intrinsics.m151744j(thisRef, "thisRef");
        if (!this.viewNeedsInitialization) {
            return true;
        }
        if (thisRef.getShowsDialog()) {
            return thisRef.getDialog() != null;
        }
        return thisRef.getView() != null;
    }
}
