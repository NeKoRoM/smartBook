package com.yandex.metrica.uiaccessor;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
public class FragmentLifecycleCallback extends FragmentManager.FragmentLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    private final C21218a.a f149494a;

    /* JADX INFO: renamed from: b */
    private final WeakReference f149495b;

    public FragmentLifecycleCallback(@NonNull C21218a.a aVar, @NonNull Activity activity) {
        this.f149494a = aVar;
        this.f149495b = new WeakReference(activity);
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentAttached(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @NonNull Context context) {
        super.onFragmentAttached(fragmentManager, fragment, context);
        Activity activity = (Activity) this.f149495b.get();
        if (activity != null) {
            this.f149494a.fragmentAttached(activity);
        }
    }
}
