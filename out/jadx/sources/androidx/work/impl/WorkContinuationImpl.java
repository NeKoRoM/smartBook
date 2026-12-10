package androidx.work.impl;

import android.text.TextUtils;
import androidx.annotation.RestrictTo;
import androidx.work.ExistingWorkPolicy;
import androidx.work.Logger;
import androidx.work.Operation;
import androidx.work.WorkContinuation;
import androidx.work.WorkRequest;
import androidx.work.impl.utils.EnqueueRunnable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
@RestrictTo
public class WorkContinuationImpl extends WorkContinuation {

    /* JADX INFO: renamed from: j */
    private static final String f48841j = Logger.m41906i("WorkContinuationImpl");

    /* JADX INFO: renamed from: a */
    private final WorkManagerImpl f48842a;

    /* JADX INFO: renamed from: b */
    private final String f48843b;

    /* JADX INFO: renamed from: c */
    private final ExistingWorkPolicy f48844c;

    /* JADX INFO: renamed from: d */
    private final List f48845d;

    /* JADX INFO: renamed from: e */
    private final List f48846e;

    /* JADX INFO: renamed from: f */
    private final List f48847f;

    /* JADX INFO: renamed from: g */
    private final List f48848g;

    /* JADX INFO: renamed from: h */
    private boolean f48849h;

    /* JADX INFO: renamed from: i */
    private Operation f48850i;

    public WorkContinuationImpl(WorkManagerImpl workManagerImpl, String str, ExistingWorkPolicy existingWorkPolicy, List list) {
        this(workManagerImpl, str, existingWorkPolicy, list, null);
    }

    public WorkContinuationImpl(WorkManagerImpl workManagerImpl, String str, ExistingWorkPolicy existingWorkPolicy, List list, List list2) {
        this.f48842a = workManagerImpl;
        this.f48843b = str;
        this.f48844c = existingWorkPolicy;
        this.f48845d = list;
        this.f48848g = list2;
        this.f48846e = new ArrayList(list.size());
        this.f48847f = new ArrayList();
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                this.f48847f.addAll(((WorkContinuationImpl) it.next()).f48847f);
            }
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (existingWorkPolicy == ExistingWorkPolicy.REPLACE && ((WorkRequest) list.get(i3)).getWorkSpec().getNextScheduleTimeOverride() != Long.MAX_VALUE) {
                throw new IllegalArgumentException("Next Schedule Time Override must be used with ExistingPeriodicWorkPolicyUPDATE (preferably) or KEEP");
            }
            String strM41953b = ((WorkRequest) list.get(i3)).m41953b();
            this.f48846e.add(strM41953b);
            this.f48847f.add(strM41953b);
        }
    }

    public WorkContinuationImpl(WorkManagerImpl workManagerImpl, List list) {
        this(workManagerImpl, null, ExistingWorkPolicy.KEEP, list, null);
    }

    /* JADX INFO: renamed from: i */
    private static boolean m42025i(WorkContinuationImpl workContinuationImpl, Set set) {
        set.addAll(workContinuationImpl.m42029c());
        Set setM42026l = m42026l(workContinuationImpl);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (setM42026l.contains((String) it.next())) {
                return true;
            }
        }
        List listM42031e = workContinuationImpl.m42031e();
        if (listM42031e != null && !listM42031e.isEmpty()) {
            Iterator it2 = listM42031e.iterator();
            while (it2.hasNext()) {
                if (m42025i((WorkContinuationImpl) it2.next(), set)) {
                    return true;
                }
            }
        }
        set.removeAll(workContinuationImpl.m42029c());
        return false;
    }

    /* JADX INFO: renamed from: l */
    public static Set m42026l(WorkContinuationImpl workContinuationImpl) {
        HashSet hashSet = new HashSet();
        List listM42031e = workContinuationImpl.m42031e();
        if (listM42031e != null && !listM42031e.isEmpty()) {
            Iterator it = listM42031e.iterator();
            while (it.hasNext()) {
                hashSet.addAll(((WorkContinuationImpl) it.next()).m42029c());
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: a */
    public Operation m42027a() {
        if (this.f48849h) {
            Logger.m41904e().mo41914k(f48841j, "Already enqueued work ids (" + TextUtils.join(", ", this.f48846e) + ")");
        } else {
            EnqueueRunnable enqueueRunnable = new EnqueueRunnable(this);
            this.f48842a.m42081r().mo42541b(enqueueRunnable);
            this.f48850i = enqueueRunnable.m42447d();
        }
        return this.f48850i;
    }

    /* JADX INFO: renamed from: b */
    public ExistingWorkPolicy m42028b() {
        return this.f48844c;
    }

    /* JADX INFO: renamed from: c */
    public List m42029c() {
        return this.f48846e;
    }

    /* JADX INFO: renamed from: d */
    public String m42030d() {
        return this.f48843b;
    }

    /* JADX INFO: renamed from: e */
    public List m42031e() {
        return this.f48848g;
    }

    /* JADX INFO: renamed from: f */
    public List m42032f() {
        return this.f48845d;
    }

    /* JADX INFO: renamed from: g */
    public WorkManagerImpl m42033g() {
        return this.f48842a;
    }

    /* JADX INFO: renamed from: h */
    public boolean m42034h() {
        return m42025i(this, new HashSet());
    }

    /* JADX INFO: renamed from: j */
    public boolean m42035j() {
        return this.f48849h;
    }

    /* JADX INFO: renamed from: k */
    public void m42036k() {
        this.f48849h = true;
    }
}
