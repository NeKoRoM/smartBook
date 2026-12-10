package kotlin.reflect.jvm.internal.impl.storage;

/* JADX INFO: loaded from: classes2.dex */
class SingleThreadValue<T> {

    /* JADX INFO: renamed from: a */
    private final Object f179724a;

    /* JADX INFO: renamed from: b */
    private final Thread f179725b = Thread.currentThread();

    SingleThreadValue(Object obj) {
        this.f179724a = obj;
    }

    /* JADX INFO: renamed from: a */
    public Object m157094a() {
        if (m157095b()) {
            return this.f179724a;
        }
        throw new IllegalStateException("No value in this thread (hasValue should be checked before)");
    }

    /* JADX INFO: renamed from: b */
    public boolean m157095b() {
        return this.f179725b == Thread.currentThread();
    }
}
