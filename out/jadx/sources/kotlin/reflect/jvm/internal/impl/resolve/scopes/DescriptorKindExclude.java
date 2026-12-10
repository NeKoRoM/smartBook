package kotlin.reflect.jvm.internal.impl.resolve.scopes;

/* JADX INFO: loaded from: classes7.dex */
public abstract class DescriptorKindExclude {

    /* JADX INFO: loaded from: classes6.dex */
    public static final class NonExtensions extends DescriptorKindExclude {

        /* JADX INFO: renamed from: a */
        public static final NonExtensions f179306a = new NonExtensions();

        /* JADX INFO: renamed from: b */
        private static final int f179307b;

        static {
            DescriptorKindFilter.Companion companion = DescriptorKindFilter.f179309c;
            f179307b = (~(companion.m156699i() | companion.m156694d())) & companion.m156692b();
        }

        private NonExtensions() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindExclude
        /* JADX INFO: renamed from: a */
        public int mo156675a() {
            return f179307b;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    public static final class TopLevelPackages extends DescriptorKindExclude {

        /* JADX INFO: renamed from: a */
        public static final TopLevelPackages f179308a = new TopLevelPackages();

        private TopLevelPackages() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindExclude
        /* JADX INFO: renamed from: a */
        public int mo156675a() {
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract int mo156675a();

    public String toString() {
        return getClass().getSimpleName();
    }
}
