package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Collection;
import java.util.LinkedList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class OverridingUtilsKt {
    /* JADX INFO: renamed from: a */
    public static final Collection m156532a(Collection collection, Function1 descriptorByHandle) {
        Intrinsics.m151744j(collection, "<this>");
        Intrinsics.m151744j(descriptorByHandle, "descriptorByHandle");
        if (collection.size() <= 1) {
            return collection;
        }
        LinkedList linkedList = new LinkedList(collection);
        SmartSet smartSetM157734a = SmartSet.f180234d.m157734a();
        while (!linkedList.isEmpty()) {
            Object objU0 = CollectionsKt.m151148u0(linkedList);
            final SmartSet smartSetM157734a2 = SmartSet.f180234d.m157734a();
            Collection collectionM156418p = OverridingUtil.m156418p(objU0, linkedList, descriptorByHandle, new Function1<Object, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.OverridingUtilsKt$selectMostSpecificInEachOverridableGroup$overridableGroup$1
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m156533b(Object it) {
                    SmartSet smartSet = smartSetM157734a2;
                    Intrinsics.m151743i(it, "it");
                    smartSet.add(it);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m156533b(obj);
                    return Unit.f175455a;
                }
            });
            Intrinsics.m151743i(collectionM156418p, "conflictedHandles = Smar…nflictedHandles.add(it) }");
            if (collectionM156418p.size() == 1 && smartSetM157734a2.isEmpty()) {
                Object objX0 = CollectionsKt.m151110X0(collectionM156418p);
                Intrinsics.m151743i(objX0, "overridableGroup.single()");
                smartSetM157734a.add(objX0);
            } else {
                Object objM156402L = OverridingUtil.m156402L(collectionM156418p, descriptorByHandle);
                Intrinsics.m151743i(objM156402L, "selectMostSpecificMember…roup, descriptorByHandle)");
                CallableDescriptor callableDescriptor = (CallableDescriptor) descriptorByHandle.invoke(objM156402L);
                for (Object it : collectionM156418p) {
                    Intrinsics.m151743i(it, "it");
                    if (!OverridingUtil.m156395B(callableDescriptor, (CallableDescriptor) descriptorByHandle.invoke(it))) {
                        smartSetM157734a2.add(it);
                    }
                }
                if (!smartSetM157734a2.isEmpty()) {
                    smartSetM157734a.addAll(smartSetM157734a2);
                }
                smartSetM157734a.add(objM156402L);
            }
        }
        return smartSetM157734a;
    }
}
