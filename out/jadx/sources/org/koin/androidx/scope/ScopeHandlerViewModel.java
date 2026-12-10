package org.koin.androidx.scope;

import androidx.p504lifecycle.ViewModel;
import kotlin.Metadata;
import org.koin.core.scope.Scope;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003R$\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m150671d2 = {"Lorg/koin/androidx/scope/ScopeHandlerViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "", "f", "Lorg/koin/core/scope/Scope;", "c", "Lorg/koin/core/scope/Scope;", "getScope", "()Lorg/koin/core/scope/Scope;", "g", "(Lorg/koin/core/scope/Scope;)V", "scope", "koin-android_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class ScopeHandlerViewModel extends ViewModel {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Scope scope;

    @Override // androidx.p504lifecycle.ViewModel
    /* JADX INFO: renamed from: f */
    protected void mo31059f() {
        super.mo31059f();
        Scope scope = this.scope;
        if (scope != null && scope.m165195m()) {
            scope.m165191h().m165039a("Closing scope " + this.scope);
            scope.m165187c();
        }
        this.scope = null;
    }

    /* JADX INFO: renamed from: g */
    public final void m164891g(Scope scope) {
        this.scope = scope;
    }

    public final Scope getScope() {
        return this.scope;
    }
}
