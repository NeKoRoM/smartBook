package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.InlineClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.MultiFieldValueClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;

/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class ValueClassUtilKt {
    /* JADX INFO: renamed from: a */
    public static final ValueClassRepresentation m156896a(ProtoBuf.Class r6, NameResolver nameResolver, TypeTable typeTable, Function1 typeDeserializer, Function1 typeOfPublicProperty) {
        SimpleTypeMarker simpleTypeMarker;
        List listM154462P0;
        Intrinsics.m151744j(r6, "<this>");
        Intrinsics.m151744j(nameResolver, "nameResolver");
        Intrinsics.m151744j(typeTable, "typeTable");
        Intrinsics.m151744j(typeDeserializer, "typeDeserializer");
        Intrinsics.m151744j(typeOfPublicProperty, "typeOfPublicProperty");
        if (r6.m154456J0() <= 0) {
            if (!r6.m154484l1()) {
                return null;
            }
            Name nameM156853b = NameResolverUtilKt.m156853b(nameResolver, r6.m154453G0());
            ProtoBuf.Type typeM155404i = ProtoTypeTableUtilKt.m155404i(r6, typeTable);
            if ((typeM155404i != null && (simpleTypeMarker = (SimpleTypeMarker) typeDeserializer.invoke(typeM155404i)) != null) || (simpleTypeMarker = (SimpleTypeMarker) typeOfPublicProperty.invoke(nameM156853b)) != null) {
                return new InlineClassRepresentation(nameM156853b, simpleTypeMarker);
            }
            throw new IllegalStateException(("cannot determine underlying type for value class " + NameResolverUtilKt.m156853b(nameResolver, r6.m154449C0()) + " with property " + nameM156853b).toString());
        }
        List multiFieldValueClassUnderlyingNameList = r6.m154457K0();
        Intrinsics.m151743i(multiFieldValueClassUnderlyingNameList, "multiFieldValueClassUnderlyingNameList");
        List<Integer> list = multiFieldValueClassUnderlyingNameList;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        for (Integer it : list) {
            Intrinsics.m151743i(it, "it");
            arrayList.add(NameResolverUtilKt.m156853b(nameResolver, it.intValue()));
        }
        Pair pairM150704a = TuplesKt.m150704a(Integer.valueOf(r6.m154460N0()), Integer.valueOf(r6.m154459M0()));
        if (Intrinsics.m151739e(pairM150704a, TuplesKt.m150704a(Integer.valueOf(arrayList.size()), 0))) {
            List multiFieldValueClassUnderlyingTypeIdList = r6.m154461O0();
            Intrinsics.m151743i(multiFieldValueClassUnderlyingTypeIdList, "multiFieldValueClassUnderlyingTypeIdList");
            List<Integer> list2 = multiFieldValueClassUnderlyingTypeIdList;
            listM154462P0 = new ArrayList(CollectionsKt.m151055y(list2, 10));
            for (Integer it2 : list2) {
                Intrinsics.m151743i(it2, "it");
                listM154462P0.add(typeTable.m155416a(it2.intValue()));
            }
        } else {
            if (!Intrinsics.m151739e(pairM150704a, TuplesKt.m150704a(0, Integer.valueOf(arrayList.size())))) {
                throw new IllegalStateException(("class " + NameResolverUtilKt.m156853b(nameResolver, r6.m154449C0()) + " has illegal multi-field value class representation").toString());
            }
            listM154462P0 = r6.m154462P0();
        }
        Intrinsics.m151743i(listM154462P0, "when (typeIdCount to typ…epresentation\")\n        }");
        List list3 = listM154462P0;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(list3, 10));
        Iterator it3 = list3.iterator();
        while (it3.hasNext()) {
            arrayList2.add(typeDeserializer.invoke(it3.next()));
        }
        return new MultiFieldValueClassRepresentation(CollectionsKt.m151157y1(arrayList, arrayList2));
    }
}
