package com.kursx.smartbook.p214di;

import com.kursx.smartbook.shared.EncrDataImpl;
import dagger.Lazy;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class KoinInitializer_Factory implements Factory<KoinInitializer> {

    /* JADX INFO: renamed from: a */
    private final Provider f108332a;

    /* JADX INFO: renamed from: b */
    private final Provider f108333b;

    /* JADX INFO: renamed from: c */
    private final Provider f108334c;

    /* JADX INFO: renamed from: d */
    private final Provider f108335d;

    /* JADX INFO: renamed from: e */
    private final Provider f108336e;

    /* JADX INFO: renamed from: f */
    private final Provider f108337f;

    /* JADX INFO: renamed from: g */
    private final Provider f108338g;

    /* JADX INFO: renamed from: h */
    private final Provider f108339h;

    /* JADX INFO: renamed from: i */
    private final Provider f108340i;

    /* JADX INFO: renamed from: j */
    private final Provider f108341j;

    /* JADX INFO: renamed from: k */
    private final Provider f108342k;

    /* JADX INFO: renamed from: l */
    private final Provider f108343l;

    /* JADX INFO: renamed from: m */
    private final Provider f108344m;

    /* JADX INFO: renamed from: n */
    private final Provider f108345n;

    /* JADX INFO: renamed from: o */
    private final Provider f108346o;

    /* JADX INFO: renamed from: p */
    private final Provider f108347p;

    /* JADX INFO: renamed from: b */
    public static KoinInitializer m101857b(CoroutineScope coroutineScope, EncrDataImpl encrDataImpl, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, Lazy lazy6, Lazy lazy7, Lazy lazy8, Lazy lazy9, Lazy lazy10, Lazy lazy11, Lazy lazy12, Lazy lazy13, Lazy lazy14) {
        return new KoinInitializer(coroutineScope, encrDataImpl, lazy, lazy2, lazy3, lazy4, lazy5, lazy6, lazy7, lazy8, lazy9, lazy10, lazy11, lazy12, lazy13, lazy14);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public KoinInitializer get() {
        return m101857b((CoroutineScope) this.f108332a.get(), (EncrDataImpl) this.f108333b.get(), DoubleCheck.m143796b(this.f108334c), DoubleCheck.m143796b(this.f108335d), DoubleCheck.m143796b(this.f108336e), DoubleCheck.m143796b(this.f108337f), DoubleCheck.m143796b(this.f108338g), DoubleCheck.m143796b(this.f108339h), DoubleCheck.m143796b(this.f108340i), DoubleCheck.m143796b(this.f108341j), DoubleCheck.m143796b(this.f108342k), DoubleCheck.m143796b(this.f108343l), DoubleCheck.m143796b(this.f108344m), DoubleCheck.m143796b(this.f108345n), DoubleCheck.m143796b(this.f108346o), DoubleCheck.m143796b(this.f108347p));
    }
}
