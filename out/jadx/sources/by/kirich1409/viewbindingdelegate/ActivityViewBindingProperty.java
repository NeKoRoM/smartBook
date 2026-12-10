package by.kirich1409.viewbindingdelegate;

import androidx.annotation.RestrictTo;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.view.ComponentActivity;
import androidx.viewbinding.ViewBinding;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0003\u0018\u0000*\n\b\u0000\u0010\u0002 \u0000*\u00020\u0001*\n\b\u0001\u0010\u0004 \u0001*\u00020\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005B9\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m150671d2 = {"Lby/kirich1409/viewbindingdelegate/ActivityViewBindingProperty;", "Landroidx/activity/ComponentActivity;", "A", "Landroidx/viewbinding/ViewBinding;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lby/kirich1409/viewbindingdelegate/LifecycleViewBindingProperty;", "Lkotlin/Function1;", "", "onViewDestroyed", "", "viewNeedsInitialization", "viewBinder", "<init>", "(Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;)V", "thisRef", "Landroidx/lifecycle/LifecycleOwner;", "j", "(Landroidx/activity/ComponentActivity;)Landroidx/lifecycle/LifecycleOwner;", CampaignEx.JSON_KEY_AD_K, "(Landroidx/activity/ComponentActivity;)Z", "f", "Z", "com.github.kirich1409.ViewBindingPropertyDelegate.core"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@RestrictTo
final class ActivityViewBindingProperty<A extends ComponentActivity, T extends ViewBinding> extends LifecycleViewBindingProperty<A, T> {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final boolean viewNeedsInitialization;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivityViewBindingProperty(Function1 onViewDestroyed, boolean z2, Function1 viewBinder) {
        super(viewBinder, onViewDestroyed);
        Intrinsics.m151744j(onViewDestroyed, "onViewDestroyed");
        Intrinsics.m151744j(viewBinder, "viewBinder");
        this.viewNeedsInitialization = z2;
    }

    public /* synthetic */ ActivityViewBindingProperty(Function1 function1, boolean z2, Function1 function2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, (i3 & 2) != 0 ? true : z2, function2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // by.kirich1409.viewbindingdelegate.LifecycleViewBindingProperty
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public LifecycleOwner mo42685c(ComponentActivity thisRef) {
        Intrinsics.m151744j(thisRef, "thisRef");
        return thisRef;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // by.kirich1409.viewbindingdelegate.LifecycleViewBindingProperty
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public boolean mo42686e(ComponentActivity thisRef) {
        Intrinsics.m151744j(thisRef, "thisRef");
        return (this.viewNeedsInitialization && thisRef.getWindow() == null) ? false : true;
    }
}
