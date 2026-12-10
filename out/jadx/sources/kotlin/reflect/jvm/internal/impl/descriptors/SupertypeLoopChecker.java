package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;

/* JADX INFO: loaded from: classes7.dex */
public interface SupertypeLoopChecker {

    /* JADX INFO: loaded from: classes11.dex */
    public static final class EMPTY implements SupertypeLoopChecker {

        /* JADX INFO: renamed from: a */
        public static final EMPTY f176802a = new EMPTY();

        private EMPTY() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker
        /* JADX INFO: renamed from: a */
        public Collection mo152821a(TypeConstructor currentTypeConstructor, Collection superTypes, Function1 neighbors, Function1 reportLoop) {
            Intrinsics.m151744j(currentTypeConstructor, "currentTypeConstructor");
            Intrinsics.m151744j(superTypes, "superTypes");
            Intrinsics.m151744j(neighbors, "neighbors");
            Intrinsics.m151744j(reportLoop, "reportLoop");
            return superTypes;
        }
    }

    /* JADX INFO: renamed from: a */
    Collection mo152821a(TypeConstructor typeConstructor, Collection collection, Function1 function1, Function1 function2);
}
