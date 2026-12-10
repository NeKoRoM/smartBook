package org.koin.androidx.scope;

import androidx.p504lifecycle.AbstractC2380a;
import androidx.p504lifecycle.DefaultLifecycleObserver;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.view.ComponentActivity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.koin.core.Koin;
import org.koin.core.component.KoinScopeComponentKt;
import org.koin.core.scope.Scope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J$\u0010\n\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00022\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\bH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R \u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00030\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0018¨\u0006\u001a"}, m150671d2 = {"Lorg/koin/androidx/scope/LifecycleViewModelScopeDelegate;", "Lkotlin/properties/ReadOnlyProperty;", "Landroidx/lifecycle/LifecycleOwner;", "Lorg/koin/core/scope/Scope;", "", "e", "(Landroidx/lifecycle/LifecycleOwner;)Z", "thisRef", "Lkotlin/reflect/KProperty;", "property", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/lifecycle/LifecycleOwner;Lkotlin/reflect/KProperty;)Lorg/koin/core/scope/Scope;", "Landroidx/activity/ComponentActivity;", "a", "Landroidx/activity/ComponentActivity;", "lifecycleOwner", "Lorg/koin/core/Koin;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lorg/koin/core/Koin;", "koin", "Lkotlin/Function1;", "c", "Lkotlin/jvm/functions/Function1;", "createScope", "Lorg/koin/core/scope/Scope;", "_scope", "koin-android_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LifecycleViewModelScopeDelegate implements ReadOnlyProperty<LifecycleOwner, Scope> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ComponentActivity lifecycleOwner;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Koin koin;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Function1 createScope;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Scope _scope;

    /* JADX INFO: renamed from: org.koin.androidx.scope.LifecycleViewModelScopeDelegate$1 */
    @Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"Lorg/koin/core/Koin;", CampaignEx.JSON_KEY_AD_K, "Lorg/koin/core/scope/Scope;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lorg/koin/core/Koin;)Lorg/koin/core/scope/Scope;"}, m150672k = 3, m150673mv = {1, 9, 0})
    final class C259351 extends Lambda implements Function1<Koin, Scope> {

        /* JADX INFO: renamed from: g */
        final /* synthetic */ ComponentActivity f187107g;

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Scope invoke(Koin k3) {
            Intrinsics.m151744j(k3, "k");
            return Koin.m164975c(k3, KoinScopeComponentKt.m165001d(this.f187107g).getValue(), KoinScopeComponentKt.m165001d(this.f187107g), null, 4, null);
        }
    }

    /* JADX INFO: renamed from: org.koin.androidx.scope.LifecycleViewModelScopeDelegate$2 */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"org/koin/androidx/scope/LifecycleViewModelScopeDelegate$2", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Landroidx/lifecycle/LifecycleOwner;", "owner", "", "r", "(Landroidx/lifecycle/LifecycleOwner;)V", "koin-android_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public final class C259362 implements DefaultLifecycleObserver {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ScopeHandlerViewModel f187108b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ LifecycleViewModelScopeDelegate f187109c;

        @Override // androidx.p504lifecycle.DefaultLifecycleObserver
        /* JADX INFO: renamed from: K */
        public /* synthetic */ void mo17045K(LifecycleOwner lifecycleOwner) {
            AbstractC2380a.m31504f(this, lifecycleOwner);
        }

        @Override // androidx.p504lifecycle.DefaultLifecycleObserver
        /* JADX INFO: renamed from: g */
        public /* synthetic */ void mo17047g(LifecycleOwner lifecycleOwner) {
            AbstractC2380a.m31502d(this, lifecycleOwner);
        }

        @Override // androidx.p504lifecycle.DefaultLifecycleObserver
        /* JADX INFO: renamed from: i */
        public /* synthetic */ void mo17048i(LifecycleOwner lifecycleOwner) {
            AbstractC2380a.m31501c(this, lifecycleOwner);
        }

        @Override // androidx.p504lifecycle.DefaultLifecycleObserver
        /* JADX INFO: renamed from: p */
        public /* synthetic */ void mo17052p(LifecycleOwner lifecycleOwner) {
            AbstractC2380a.m31500b(this, lifecycleOwner);
        }

        @Override // androidx.p504lifecycle.DefaultLifecycleObserver
        /* JADX INFO: renamed from: q */
        public /* synthetic */ void mo17053q(LifecycleOwner lifecycleOwner) {
            AbstractC2380a.m31503e(this, lifecycleOwner);
        }

        @Override // androidx.p504lifecycle.DefaultLifecycleObserver
        /* JADX INFO: renamed from: r */
        public void mo17054r(LifecycleOwner owner) {
            Intrinsics.m151744j(owner, "owner");
            if (this.f187108b.getScope() == null) {
                this.f187108b.m164891g((Scope) this.f187109c.createScope.invoke(this.f187109c.koin));
            }
            this.f187109c._scope = this.f187108b.getScope();
        }
    }

    /* JADX INFO: renamed from: e */
    private final boolean m164888e(LifecycleOwner lifecycleOwner) {
        return lifecycleOwner.getLifecycle().getState().m31339b(Lifecycle.State.CREATED);
    }

    @Override // kotlin.properties.ReadOnlyProperty
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Scope getValue(LifecycleOwner thisRef, KProperty property) {
        Intrinsics.m151744j(thisRef, "thisRef");
        Intrinsics.m151744j(property, "property");
        Scope scope = this._scope;
        if (scope != null) {
            Intrinsics.m151741g(scope);
            return scope;
        }
        if (!m164888e(thisRef)) {
            throw new IllegalStateException(("can't get Scope for " + this.lifecycleOwner + " - LifecycleOwner is not Active").toString());
        }
        Scope scopeM164984i = this.koin.m164984i(KoinScopeComponentKt.m165001d(this.lifecycleOwner).getValue());
        if (scopeM164984i == null) {
            scopeM164984i = (Scope) this.createScope.invoke(this.koin);
        }
        this._scope = scopeM164984i;
        this.koin.getLogger().m165039a("got scope: " + this._scope + " for " + this.lifecycleOwner);
        Scope scope2 = this._scope;
        Intrinsics.m151741g(scope2);
        return scope2;
    }
}
