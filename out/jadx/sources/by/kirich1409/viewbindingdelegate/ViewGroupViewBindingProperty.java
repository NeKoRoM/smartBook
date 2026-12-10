package by.kirich1409.viewbindingdelegate;

import android.view.ViewGroup;
import androidx.annotation.RestrictTo;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.View;
import androidx.viewbinding.ViewBinding;
import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000*\n\b\u0000\u0010\u0002 \u0000*\u00020\u0001*\n\b\u0001\u0010\u0004 \u0001*\u00020\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Lby/kirich1409/viewbindingdelegate/ViewGroupViewBindingProperty;", "Landroid/view/ViewGroup;", "V", "Landroidx/viewbinding/ViewBinding;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lby/kirich1409/viewbindingdelegate/LifecycleViewBindingProperty;", "thisRef", "Landroidx/lifecycle/LifecycleOwner;", "j", "(Landroid/view/ViewGroup;)Landroidx/lifecycle/LifecycleOwner;", "com.github.kirich1409.ViewBindingPropertyDelegate.core"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@PublishedApi
@RestrictTo
public final class ViewGroupViewBindingProperty<V extends ViewGroup, T extends ViewBinding> extends LifecycleViewBindingProperty<V, T> {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // by.kirich1409.viewbindingdelegate.LifecycleViewBindingProperty
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public LifecycleOwner mo42685c(ViewGroup thisRef) {
        Intrinsics.m151744j(thisRef, "thisRef");
        LifecycleOwner lifecycleOwnerM31491a = View.m31491a(thisRef);
        if (lifecycleOwnerM31491a != null) {
            return lifecycleOwnerM31491a;
        }
        throw new IllegalStateException("Fragment doesn't have a view associated with it or the view has been destroyed");
    }
}
