package com.kursx.smartbook.p214di.module;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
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
public final class ActivityModule_ProvideActivityFactory implements Factory<FragmentActivity> {

    /* JADX INFO: renamed from: a */
    private final Provider f108365a;

    /* JADX INFO: renamed from: b */
    public static FragmentActivity m101862b(Context context) {
        return (FragmentActivity) Preconditions.m143820e(ActivityModule.f108364a.m101859a(context));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public FragmentActivity get() {
        return m101862b((Context) this.f108365a.get());
    }
}
