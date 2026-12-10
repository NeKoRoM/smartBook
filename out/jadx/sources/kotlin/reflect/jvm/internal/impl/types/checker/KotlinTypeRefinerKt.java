package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleCapability;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class KotlinTypeRefinerKt {

    /* JADX INFO: renamed from: a */
    private static final ModuleCapability f179912a = new ModuleCapability("KotlinTypeRefiner");

    /* JADX INFO: renamed from: a */
    public static final ModuleCapability m157505a() {
        return f179912a;
    }

    /* JADX INFO: renamed from: b */
    public static final List m157506b(KotlinTypeRefiner kotlinTypeRefiner, Iterable types) {
        Intrinsics.m151744j(kotlinTypeRefiner, "<this>");
        Intrinsics.m151744j(types, "types");
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(types, 10));
        Iterator it = types.iterator();
        while (it.hasNext()) {
            arrayList.add(kotlinTypeRefiner.mo157160a((KotlinType) it.next()));
        }
        return arrayList;
    }
}
