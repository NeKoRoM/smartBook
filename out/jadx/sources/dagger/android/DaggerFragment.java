package dagger.android;

import android.app.Fragment;
import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public abstract class DaggerFragment extends Fragment implements HasAndroidInjector {

    /* JADX INFO: renamed from: b */
    DispatchingAndroidInjector f162324b;

    @Override // dagger.android.HasAndroidInjector
    /* JADX INFO: renamed from: a */
    public AndroidInjector mo143719a() {
        return this.f162324b;
    }

    @Override // android.app.Fragment
    public void onAttach(Context context) {
        AndroidInjection.m143710c(this);
        super.onAttach(context);
    }
}
