package dagger.android;

/* JADX INFO: loaded from: classes11.dex */
public interface AndroidInjector<T> {

    /* JADX INFO: loaded from: classes.dex */
    @Deprecated
    public static abstract class Builder<T> implements Factory<T> {
        @Override // dagger.android.AndroidInjector.Factory
        /* JADX INFO: renamed from: a */
        public final AndroidInjector mo143716a(Object obj) {
            m143718c(obj);
            return m143717b();
        }

        /* JADX INFO: renamed from: b */
        public abstract AndroidInjector m143717b();

        /* JADX INFO: renamed from: c */
        public abstract void m143718c(Object obj);
    }

    public interface Factory<T> {
        /* JADX INFO: renamed from: a */
        AndroidInjector mo143716a(Object obj);
    }

    /* JADX INFO: renamed from: a */
    void mo143715a(Object obj);
}
