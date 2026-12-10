package kotlin.reflect.jvm.internal.impl.load.java.lazy;

/* JADX INFO: loaded from: classes14.dex */
public interface JavaResolverSettings {

    /* JADX INFO: loaded from: classes11.dex */
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f177531a = new Companion();

        private Companion() {
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static final class Default implements JavaResolverSettings {

        /* JADX INFO: renamed from: a */
        public static final Default f177532a = new Default();

        private Default() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.JavaResolverSettings
        /* JADX INFO: renamed from: a */
        public boolean mo153610a() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.JavaResolverSettings
        /* JADX INFO: renamed from: b */
        public boolean mo153611b() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.JavaResolverSettings
        /* JADX INFO: renamed from: c */
        public boolean mo153612c() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.JavaResolverSettings
        /* JADX INFO: renamed from: d */
        public boolean mo153613d() {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo153610a();

    /* JADX INFO: renamed from: b */
    boolean mo153611b();

    /* JADX INFO: renamed from: c */
    boolean mo153612c();

    /* JADX INFO: renamed from: d */
    boolean mo153613d();
}
