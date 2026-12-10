package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class MappingUtilKt {
    /* JADX INFO: renamed from: a */
    public static final TypeConstructorSubstitution m152662a(ClassDescriptor from, ClassDescriptor to) {
        Intrinsics.m151744j(from, "from");
        Intrinsics.m151744j(to, "to");
        from.mo152533s().size();
        to.mo152533s().size();
        TypeConstructorSubstitution.Companion companion = TypeConstructorSubstitution.f179864c;
        List listMo152533s = from.mo152533s();
        Intrinsics.m151743i(listMo152533s, "from.declaredTypeParameters");
        List list = listMo152533s;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((TypeParameterDescriptor) it.next()).mo152527m());
        }
        List listMo152533s2 = to.mo152533s();
        Intrinsics.m151743i(listMo152533s2, "to.declaredTypeParameters");
        List list2 = listMo152533s2;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            SimpleType simpleTypeMo152678r = ((TypeParameterDescriptor) it2.next()).mo152678r();
            Intrinsics.m151743i(simpleTypeMo152678r, "it.defaultType");
            arrayList2.add(TypeUtilsKt.m157600a(simpleTypeMo152678r));
        }
        return TypeConstructorSubstitution.Companion.m157334e(companion, MapsKt.m151221z(CollectionsKt.m151157y1(arrayList, arrayList2)), false, 2, null);
    }
}
