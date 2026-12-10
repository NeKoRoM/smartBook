package kotlin.reflect.jvm.internal.impl.resolve.jvm;

import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: loaded from: classes8.dex */
public interface SyntheticJavaPartsProvider {

    /* JADX INFO: renamed from: a */
    public static final Companion f179298a = Companion.f179299a;

    /* JADX INFO: loaded from: classes11.dex */
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f179299a = new Companion();

        /* JADX INFO: renamed from: b */
        private static final CompositeSyntheticJavaPartsProvider f179300b = new CompositeSyntheticJavaPartsProvider(CollectionsKt.m151042n());

        private Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final CompositeSyntheticJavaPartsProvider m156669a() {
            return f179300b;
        }
    }

    /* JADX INFO: renamed from: a */
    void mo156640a(LazyJavaResolverContext lazyJavaResolverContext, ClassDescriptor classDescriptor, List list);

    /* JADX INFO: renamed from: b */
    void mo156641b(LazyJavaResolverContext lazyJavaResolverContext, ClassDescriptor classDescriptor, Name name, Collection collection);

    /* JADX INFO: renamed from: c */
    List mo156642c(LazyJavaResolverContext lazyJavaResolverContext, ClassDescriptor classDescriptor);

    /* JADX INFO: renamed from: d */
    List mo156643d(LazyJavaResolverContext lazyJavaResolverContext, ClassDescriptor classDescriptor);

    /* JADX INFO: renamed from: e */
    void mo156644e(LazyJavaResolverContext lazyJavaResolverContext, ClassDescriptor classDescriptor, Name name, Collection collection);

    /* JADX INFO: renamed from: f */
    void mo156645f(LazyJavaResolverContext lazyJavaResolverContext, ClassDescriptor classDescriptor, Name name, List list);

    /* JADX INFO: renamed from: g */
    List mo156646g(LazyJavaResolverContext lazyJavaResolverContext, ClassDescriptor classDescriptor);
}
