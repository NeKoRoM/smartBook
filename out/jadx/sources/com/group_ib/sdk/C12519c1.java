package com.group_ib.sdk;

import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.group_ib.sdk.c1 */
/* JADX INFO: loaded from: classes13.dex */
public final class C12519c1 extends FragmentManager.FragmentLifecycleCallbacks {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ boolean f94209b = true;

    /* JADX INFO: renamed from: a */
    public final C12614y f94210a;

    public C12519c1(C12614y c12614y) {
        if (!f94209b && c12614y == null) {
            throw new AssertionError();
        }
        this.f94210a = c12614y;
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public final void onFragmentResumed(FragmentManager fragmentManager, Fragment fragment) {
        super.onFragmentResumed(fragmentManager, fragment);
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            C12572n1.m89100n("FragmentLifecycleHandler", "Fragment resumed: ".concat(fragment.getClass().getSimpleName()));
            try {
                C12614y.a aVar = this.f94210a.f94508d;
                if (aVar != null) {
                    ((HandlerC12518c0) aVar).m88999b(new C12582q(new C12602v(activity, fragment), new JSONObject().put("t", System.currentTimeMillis())));
                }
            } catch (Exception e3) {
                C12572n1.m89095i("FragmentLifecycleHandler", "Failed to add fragment navigation event", e3);
            }
        }
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public final void onFragmentStarted(FragmentManager fragmentManager, Fragment fragment) {
        super.onFragmentStarted(fragmentManager, fragment);
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            C12614y c12614y = this.f94210a;
            c12614y.getClass();
            if (activity.getWindow().getCallback() instanceof WindowCallbackC12566m) {
                return;
            }
            HashMap map = c12614y.f94506b;
            C12614y.a aVar = c12614y.f94508d;
            Window window = activity.getWindow();
            Window.Callback callback = window.getCallback();
            if (!(callback instanceof WindowCallbackC12566m)) {
                WindowCallbackC12566m windowCallbackC12566m = new WindowCallbackC12566m(aVar, activity, callback);
                window.setCallback(windowCallbackC12566m);
                callback = windowCallbackC12566m;
            }
            map.put(activity, (WindowCallbackC12566m) callback);
        }
    }
}
