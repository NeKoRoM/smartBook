package dagger.hilt.android.internal.modules;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ActivityModule_ProvideFragmentActivityFactory implements Factory<FragmentActivity> {

    /* JADX INFO: renamed from: a */
    private final Provider f162377a;

    /* JADX INFO: renamed from: b */
    public static FragmentActivity m143776b(Activity activity) {
        return (FragmentActivity) Preconditions.m143820e(ActivityModule.m143775a(activity));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public FragmentActivity get() {
        return m143776b((Activity) this.f162377a.get());
    }
}
