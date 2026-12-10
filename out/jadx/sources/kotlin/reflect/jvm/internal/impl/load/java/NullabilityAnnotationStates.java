package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.collections.MapsKt;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes10.dex */
public interface NullabilityAnnotationStates<T> {

    /* JADX INFO: renamed from: a */
    public static final Companion f177402a = Companion.f177403a;

    /* JADX INFO: loaded from: classes12.dex */
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f177403a = new Companion();

        /* JADX INFO: renamed from: b */
        private static final NullabilityAnnotationStates f177404b = new NullabilityAnnotationStatesImpl(MapsKt.m151206k());

        private Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final NullabilityAnnotationStates m153462a() {
            return f177404b;
        }
    }

    /* JADX INFO: renamed from: a */
    Object mo153461a(FqName fqName);
}
