package androidx.work.impl.utils;

import androidx.annotation.RestrictTo;
import androidx.arch.core.util.Function;
import androidx.p504lifecycle.LiveData;
import androidx.p504lifecycle.MediatorLiveData;
import androidx.p504lifecycle.Observer;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class LiveDataUtils {

    /* JADX INFO: renamed from: androidx.work.impl.utils.LiveDataUtils$1 */
    /* JADX INFO: loaded from: classes6.dex */
    class C36961 implements Observer<Object> {

        /* JADX INFO: renamed from: a */
        Object f49329a = null;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ TaskExecutor f49330b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Object f49331c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Function f49332d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ MediatorLiveData f49333e;

        C36961(TaskExecutor taskExecutor, Object obj, Function function, MediatorLiveData mediatorLiveData) {
            this.f49330b = taskExecutor;
            this.f49331c = obj;
            this.f49332d = function;
            this.f49333e = mediatorLiveData;
        }

        @Override // androidx.p504lifecycle.Observer
        /* JADX INFO: renamed from: a */
        public void mo30816a(final Object obj) {
            this.f49330b.mo42541b(new Runnable() { // from class: androidx.work.impl.utils.LiveDataUtils.1.1
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (C36961.this.f49331c) {
                        try {
                            Object objApply = C36961.this.f49332d.apply(obj);
                            C36961 c36961 = C36961.this;
                            Object obj2 = c36961.f49329a;
                            if (obj2 == null && objApply != null) {
                                c36961.f49329a = objApply;
                                c36961.f49333e.mo31382m(objApply);
                            } else if (obj2 != null && !obj2.equals(objApply)) {
                                C36961 c36962 = C36961.this;
                                c36962.f49329a = objApply;
                                c36962.f49333e.mo31382m(objApply);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public static LiveData m42473a(LiveData liveData, Function function, TaskExecutor taskExecutor) {
        Object obj = new Object();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.m31390p(liveData, new C36961(taskExecutor, obj, function, mediatorLiveData));
        return mediatorLiveData;
    }
}
