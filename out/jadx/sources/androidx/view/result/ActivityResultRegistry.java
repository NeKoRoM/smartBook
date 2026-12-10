package androidx.view.result;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.core.app.ActivityOptionsCompat;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleEventObserver;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.view.result.contract.ActivityResultContract;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.random.Random;

/* JADX INFO: loaded from: classes13.dex */
public abstract class ActivityResultRegistry {

    /* JADX INFO: renamed from: a */
    private final Map f1588a = new HashMap();

    /* JADX INFO: renamed from: b */
    final Map f1589b = new HashMap();

    /* JADX INFO: renamed from: c */
    private final Map f1590c = new HashMap();

    /* JADX INFO: renamed from: d */
    ArrayList f1591d = new ArrayList();

    /* JADX INFO: renamed from: e */
    final transient Map f1592e = new HashMap();

    /* JADX INFO: renamed from: f */
    final Map f1593f = new HashMap();

    /* JADX INFO: renamed from: g */
    final Bundle f1594g = new Bundle();

    /* JADX INFO: loaded from: classes4.dex */
    private static class CallbackAndContract<O> {

        /* JADX INFO: renamed from: a */
        final ActivityResultCallback f1605a;

        /* JADX INFO: renamed from: b */
        final ActivityResultContract f1606b;

        CallbackAndContract(ActivityResultCallback activityResultCallback, ActivityResultContract activityResultContract) {
            this.f1605a = activityResultCallback;
            this.f1606b = activityResultContract;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static class LifecycleContainer {

        /* JADX INFO: renamed from: a */
        final Lifecycle f1607a;

        /* JADX INFO: renamed from: b */
        private final ArrayList f1608b = new ArrayList();

        LifecycleContainer(Lifecycle lifecycle) {
            this.f1607a = lifecycle;
        }

        /* JADX INFO: renamed from: a */
        void m432a(LifecycleEventObserver lifecycleEventObserver) {
            this.f1607a.mo31327a(lifecycleEventObserver);
            this.f1608b.add(lifecycleEventObserver);
        }

        /* JADX INFO: renamed from: b */
        void m433b() {
            Iterator it = this.f1608b.iterator();
            while (it.hasNext()) {
                this.f1607a.mo31330d((LifecycleEventObserver) it.next());
            }
            this.f1608b.clear();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m421a(int i3, String str) {
        this.f1588a.put(Integer.valueOf(i3), str);
        this.f1589b.put(str, Integer.valueOf(i3));
    }

    /* JADX INFO: renamed from: d */
    private void m422d(String str, int i3, Intent intent, CallbackAndContract callbackAndContract) {
        if (callbackAndContract == null || callbackAndContract.f1605a == null || !this.f1591d.contains(str)) {
            this.f1593f.remove(str);
            this.f1594g.putParcelable(str, new ActivityResult(i3, intent));
        } else {
            callbackAndContract.f1605a.onActivityResult(callbackAndContract.f1606b.mo418c(i3, intent));
            this.f1591d.remove(str);
        }
    }

    /* JADX INFO: renamed from: e */
    private int m423e() {
        int iMo151841j = Random.INSTANCE.mo151841j(2147418112);
        while (true) {
            int i3 = iMo151841j + 65536;
            if (!this.f1588a.containsKey(Integer.valueOf(i3))) {
                return i3;
            }
            iMo151841j = Random.INSTANCE.mo151841j(2147418112);
        }
    }

    /* JADX INFO: renamed from: k */
    private void m424k(String str) {
        if (((Integer) this.f1589b.get(str)) != null) {
            return;
        }
        m421a(m423e(), str);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m425b(int i3, int i4, Intent intent) {
        String str = (String) this.f1588a.get(Integer.valueOf(i3));
        if (str == null) {
            return false;
        }
        m422d(str, i4, intent, (CallbackAndContract) this.f1592e.get(str));
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m426c(int i3, Object obj) {
        ActivityResultCallback activityResultCallback;
        String str = (String) this.f1588a.get(Integer.valueOf(i3));
        if (str == null) {
            return false;
        }
        CallbackAndContract callbackAndContract = (CallbackAndContract) this.f1592e.get(str);
        if (callbackAndContract == null || (activityResultCallback = callbackAndContract.f1605a) == null) {
            this.f1594g.remove(str);
            this.f1593f.put(str, obj);
            return true;
        }
        if (!this.f1591d.remove(str)) {
            return true;
        }
        activityResultCallback.onActivityResult(obj);
        return true;
    }

    /* JADX INFO: renamed from: f */
    public abstract void mo265f(int i3, ActivityResultContract activityResultContract, Object obj, ActivityOptionsCompat activityOptionsCompat);

    /* JADX INFO: renamed from: g */
    public final void m427g(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
        if (stringArrayList == null || integerArrayList == null) {
            return;
        }
        this.f1591d = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
        this.f1594g.putAll(bundle.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT"));
        for (int i3 = 0; i3 < stringArrayList.size(); i3++) {
            String str = stringArrayList.get(i3);
            if (this.f1589b.containsKey(str)) {
                Integer num = (Integer) this.f1589b.remove(str);
                if (!this.f1594g.containsKey(str)) {
                    this.f1588a.remove(num);
                }
            }
            m421a(integerArrayList.get(i3).intValue(), stringArrayList.get(i3));
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m428h(Bundle bundle) {
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(this.f1589b.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(this.f1589b.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(this.f1591d));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) this.f1594g.clone());
    }

    /* JADX INFO: renamed from: i */
    public final ActivityResultLauncher m429i(final String str, final ActivityResultContract activityResultContract, ActivityResultCallback activityResultCallback) {
        m424k(str);
        this.f1592e.put(str, new CallbackAndContract(activityResultCallback, activityResultContract));
        if (this.f1593f.containsKey(str)) {
            Object obj = this.f1593f.get(str);
            this.f1593f.remove(str);
            activityResultCallback.onActivityResult(obj);
        }
        ActivityResult activityResult = (ActivityResult) this.f1594g.getParcelable(str);
        if (activityResult != null) {
            this.f1594g.remove(str);
            activityResultCallback.onActivityResult(activityResultContract.mo418c(activityResult.m410d(), activityResult.m409c()));
        }
        return new ActivityResultLauncher<Object>() { // from class: androidx.activity.result.ActivityResultRegistry.3
            @Override // androidx.view.result.ActivityResultLauncher
            /* JADX INFO: renamed from: b */
            public void mo372b(Object obj2, ActivityOptionsCompat activityOptionsCompat) throws Exception {
                Integer num = (Integer) ActivityResultRegistry.this.f1589b.get(str);
                if (num != null) {
                    ActivityResultRegistry.this.f1591d.add(str);
                    try {
                        ActivityResultRegistry.this.mo265f(num.intValue(), activityResultContract, obj2, activityOptionsCompat);
                        return;
                    } catch (Exception e3) {
                        ActivityResultRegistry.this.f1591d.remove(str);
                        throw e3;
                    }
                }
                throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + activityResultContract + " and input " + obj2 + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
            }

            @Override // androidx.view.result.ActivityResultLauncher
            /* JADX INFO: renamed from: c */
            public void mo373c() {
                ActivityResultRegistry.this.m431l(str);
            }
        };
    }

    /* JADX INFO: renamed from: j */
    public final ActivityResultLauncher m430j(final String str, LifecycleOwner lifecycleOwner, final ActivityResultContract activityResultContract, final ActivityResultCallback activityResultCallback) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        if (lifecycle.mo31328b().m31339b(Lifecycle.State.STARTED)) {
            throw new IllegalStateException("LifecycleOwner " + lifecycleOwner + " is attempting to register while current state is " + lifecycle.mo31328b() + ". LifecycleOwners must call register before they are STARTED.");
        }
        m424k(str);
        LifecycleContainer lifecycleContainer = (LifecycleContainer) this.f1590c.get(str);
        if (lifecycleContainer == null) {
            lifecycleContainer = new LifecycleContainer(lifecycle);
        }
        lifecycleContainer.m432a(new LifecycleEventObserver() { // from class: androidx.activity.result.ActivityResultRegistry.1
            @Override // androidx.p504lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (!Lifecycle.Event.ON_START.equals(event)) {
                    if (Lifecycle.Event.ON_STOP.equals(event)) {
                        ActivityResultRegistry.this.f1592e.remove(str);
                        return;
                    } else {
                        if (Lifecycle.Event.ON_DESTROY.equals(event)) {
                            ActivityResultRegistry.this.m431l(str);
                            return;
                        }
                        return;
                    }
                }
                ActivityResultRegistry.this.f1592e.put(str, new CallbackAndContract(activityResultCallback, activityResultContract));
                if (ActivityResultRegistry.this.f1593f.containsKey(str)) {
                    Object obj = ActivityResultRegistry.this.f1593f.get(str);
                    ActivityResultRegistry.this.f1593f.remove(str);
                    activityResultCallback.onActivityResult(obj);
                }
                ActivityResult activityResult = (ActivityResult) ActivityResultRegistry.this.f1594g.getParcelable(str);
                if (activityResult != null) {
                    ActivityResultRegistry.this.f1594g.remove(str);
                    activityResultCallback.onActivityResult(activityResultContract.mo418c(activityResult.m410d(), activityResult.m409c()));
                }
            }
        });
        this.f1590c.put(str, lifecycleContainer);
        return new ActivityResultLauncher<Object>() { // from class: androidx.activity.result.ActivityResultRegistry.2
            @Override // androidx.view.result.ActivityResultLauncher
            /* JADX INFO: renamed from: b */
            public void mo372b(Object obj, ActivityOptionsCompat activityOptionsCompat) throws Exception {
                Integer num = (Integer) ActivityResultRegistry.this.f1589b.get(str);
                if (num != null) {
                    ActivityResultRegistry.this.f1591d.add(str);
                    try {
                        ActivityResultRegistry.this.mo265f(num.intValue(), activityResultContract, obj, activityOptionsCompat);
                        return;
                    } catch (Exception e3) {
                        ActivityResultRegistry.this.f1591d.remove(str);
                        throw e3;
                    }
                }
                throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + activityResultContract + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
            }

            @Override // androidx.view.result.ActivityResultLauncher
            /* JADX INFO: renamed from: c */
            public void mo373c() {
                ActivityResultRegistry.this.m431l(str);
            }
        };
    }

    /* JADX INFO: renamed from: l */
    final void m431l(String str) {
        Integer num;
        if (!this.f1591d.contains(str) && (num = (Integer) this.f1589b.remove(str)) != null) {
            this.f1588a.remove(num);
        }
        this.f1592e.remove(str);
        if (this.f1593f.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f1593f.get(str));
            this.f1593f.remove(str);
        }
        if (this.f1594g.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f1594g.getParcelable(str));
            this.f1594g.remove(str);
        }
        LifecycleContainer lifecycleContainer = (LifecycleContainer) this.f1590c.get(str);
        if (lifecycleContainer != null) {
            lifecycleContainer.m433b();
            this.f1590c.remove(str);
        }
    }
}
