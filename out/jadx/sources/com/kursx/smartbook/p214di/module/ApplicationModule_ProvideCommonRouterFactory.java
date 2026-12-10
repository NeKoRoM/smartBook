package com.kursx.smartbook.p214di.module;

import android.content.Context;
import com.kursx.smartbook.common.CommonRouter;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes12.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ApplicationModule_ProvideCommonRouterFactory implements Factory<CommonRouter> {

    /* JADX INFO: renamed from: a */
    private final Provider f108374a;

    /* JADX INFO: renamed from: b */
    public static CommonRouter m101883b(Context context) {
        return (CommonRouter) Preconditions.m143820e(ApplicationModule.f108372a.m101872b(context));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public CommonRouter get() {
        return m101883b((Context) this.f108374a.get());
    }
}
