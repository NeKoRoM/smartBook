package org.koin.androidx.scope;

import androidx.p504lifecycle.ViewModel;
import kotlin.Metadata;
import org.koin.core.Koin;
import org.koin.core.annotation.KoinExperimentalAPI;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.component.KoinScopeComponentKt;
import org.koin.core.scope.Scope;

/* JADX INFO: loaded from: classes12.dex */
@KoinExperimentalAPI
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0007\u0010\u0004R\u001a\u0010\r\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m150671d2 = {"Lorg/koin/androidx/scope/ScopeViewModel;", "Landroidx/lifecycle/ViewModel;", "Lorg/koin/core/component/KoinScopeComponent;", "<init>", "()V", "", "g", "f", "Lorg/koin/core/scope/Scope;", "c", "Lorg/koin/core/scope/Scope;", "getScope", "()Lorg/koin/core/scope/Scope;", "scope", "koin-android_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public abstract class ScopeViewModel extends ViewModel implements KoinScopeComponent {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Scope scope = KoinScopeComponentKt.m164998a(this, this);

    @Override // androidx.p504lifecycle.ViewModel
    /* JADX INFO: renamed from: f */
    protected void mo31059f() {
        super.mo31059f();
        m164892g();
        getScope().m165187c();
    }

    /* JADX INFO: renamed from: g */
    public void m164892g() {
    }

    @Override // org.koin.core.component.KoinScopeComponent
    public Scope getScope() {
        return this.scope;
    }

    @Override // org.koin.core.component.KoinComponent
    /* JADX INFO: renamed from: m */
    public Koin mo101244m() {
        return KoinScopeComponent.DefaultImpls.m164997a(this);
    }
}
