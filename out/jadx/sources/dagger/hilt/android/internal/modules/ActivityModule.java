package dagger.hilt.android.internal.modules;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import dagger.Module;
import dagger.hilt.InstallIn;

/* JADX INFO: loaded from: classes7.dex */
@Module
@InstallIn
abstract class ActivityModule {
    /* JADX INFO: renamed from: a */
    static FragmentActivity m143775a(Activity activity) {
        try {
            return (FragmentActivity) activity;
        } catch (ClassCastException e3) {
            throw new IllegalStateException("Expected activity to be a FragmentActivity: " + activity, e3);
        }
    }
}
