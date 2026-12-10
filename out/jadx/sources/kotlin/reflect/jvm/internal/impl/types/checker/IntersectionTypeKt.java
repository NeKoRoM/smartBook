package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.types.DynamicTypesKt;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class IntersectionTypeKt {
    /* JADX INFO: renamed from: a */
    public static final UnwrappedType m157491a(List types) {
        SimpleType simpleTypeM157194R0;
        Intrinsics.m151744j(types, "types");
        int size = types.size();
        if (size == 0) {
            throw new IllegalStateException("Expected some types");
        }
        if (size == 1) {
            return (UnwrappedType) CollectionsKt.m151111Y0(types);
        }
        List<UnwrappedType> list = types;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        boolean z2 = false;
        boolean z3 = false;
        for (UnwrappedType unwrappedType : list) {
            z2 = z2 || KotlinTypeKt.m157237a(unwrappedType);
            if (unwrappedType instanceof SimpleType) {
                simpleTypeM157194R0 = (SimpleType) unwrappedType;
            } else {
                if (!(unwrappedType instanceof FlexibleType)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (DynamicTypesKt.m157190a(unwrappedType)) {
                    return unwrappedType;
                }
                simpleTypeM157194R0 = ((FlexibleType) unwrappedType).m157194R0();
                z3 = true;
            }
            arrayList.add(simpleTypeM157194R0);
        }
        if (z2) {
            return ErrorUtils.m157577d(ErrorTypeKind.f180071x0, types.toString());
        }
        if (!z3) {
            return TypeIntersector.f179941a.m157543c(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(FlexibleTypesKt.m157205d((UnwrappedType) it.next()));
        }
        TypeIntersector typeIntersector = TypeIntersector.f179941a;
        return KotlinTypeFactory.m157223d(typeIntersector.m157543c(arrayList), typeIntersector.m157543c(arrayList2));
    }
}
