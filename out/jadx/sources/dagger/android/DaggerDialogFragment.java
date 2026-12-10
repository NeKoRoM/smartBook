package dagger.android;

import android.app.DialogFragment;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class DaggerDialogFragment extends DialogFragment implements HasAndroidInjector {

    /* JADX INFO: renamed from: b */
    DispatchingAndroidInjector f162323b;

    @Override // dagger.android.HasAndroidInjector
    /* JADX INFO: renamed from: a */
    public AndroidInjector mo143719a() {
        return this.f162323b;
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onAttach(Context context) {
        AndroidInjection.m143710c(this);
        super.onAttach(context);
    }
}
