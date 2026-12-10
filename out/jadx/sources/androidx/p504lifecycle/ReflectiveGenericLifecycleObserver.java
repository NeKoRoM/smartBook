package androidx.p504lifecycle;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
class ReflectiveGenericLifecycleObserver implements LifecycleEventObserver {

    /* JADX INFO: renamed from: b */
    private final Object f38278b;

    /* JADX INFO: renamed from: c */
    private final ClassesInfoCache.CallbackInfo f38279c;

    ReflectiveGenericLifecycleObserver(Object obj) {
        this.f38278b = obj;
        this.f38279c = ClassesInfoCache.f38107c.m31294c(obj.getClass());
    }

    @Override // androidx.p504lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        this.f38279c.m31297a(lifecycleOwner, event, this.f38278b);
    }
}
