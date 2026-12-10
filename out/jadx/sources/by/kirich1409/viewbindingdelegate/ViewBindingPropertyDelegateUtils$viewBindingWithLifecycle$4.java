package by.kirich1409.viewbindingdelegate;

import androidx.p504lifecycle.LifecycleOwner;
import androidx.viewbinding.ViewBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001J\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m150671d2 = {"by/kirich1409/viewbindingdelegate/ViewBindingPropertyDelegateUtils$viewBindingWithLifecycle$4", "Lby/kirich1409/viewbindingdelegate/LifecycleViewBindingProperty;", "thisRef", "Landroidx/lifecycle/LifecycleOwner;", "c", "(Ljava/lang/Object;)Landroidx/lifecycle/LifecycleOwner;", "f", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "com.github.kirich1409.ViewBindingPropertyDelegate.core"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ViewBindingPropertyDelegateUtils$viewBindingWithLifecycle$4 extends LifecycleViewBindingProperty<Object, ViewBinding> {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final LifecycleOwner lifecycleOwner;

    @Override // by.kirich1409.viewbindingdelegate.LifecycleViewBindingProperty
    /* JADX INFO: renamed from: c */
    protected LifecycleOwner mo42685c(Object thisRef) {
        Intrinsics.m151744j(thisRef, "thisRef");
        return this.lifecycleOwner;
    }
}
