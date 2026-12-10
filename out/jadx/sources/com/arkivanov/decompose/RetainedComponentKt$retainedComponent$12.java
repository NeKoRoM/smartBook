package com.arkivanov.decompose;

import com.arkivanov.essenty.lifecycle.LifecycleRegistryExtKt;
import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0010\b\u0001\u0010\u0003*\u00020\u0004*\u00020\u0005*\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "O", "Landroidx/lifecycle/LifecycleOwner;", "Landroidx/savedstate/SavedStateRegistryOwner;", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
final class RetainedComponentKt$retainedComponent$12 extends Lambda implements Function0<Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function0 f61147g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ RetainedComponentHolder f61148h;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m168321invoke();
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m168321invoke() {
        if (((Boolean) this.f61147g.invoke()).booleanValue()) {
            return;
        }
        LifecycleRegistryExtKt.m55134b(this.f61148h.getLifecycle());
    }
}
