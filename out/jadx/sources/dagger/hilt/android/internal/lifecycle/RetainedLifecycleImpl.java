package dagger.hilt.android.internal.lifecycle;

import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.internal.ThreadUtil;
import dagger.hilt.android.lifecycle.RetainedLifecycle;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes11.dex */
public final class RetainedLifecycleImpl implements ActivityRetainedLifecycle, ViewModelLifecycle {

    /* JADX INFO: renamed from: a */
    private final Set f162340a = new HashSet();

    /* JADX INFO: renamed from: b */
    private boolean f162341b = false;

    /* JADX INFO: renamed from: a */
    public void m143742a() {
        ThreadUtil.m143732a();
        this.f162341b = true;
        Iterator it = this.f162340a.iterator();
        while (it.hasNext()) {
            ((RetainedLifecycle.OnClearedListener) it.next()).m143785a();
        }
    }
}
