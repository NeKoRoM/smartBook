package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.name.ClassId;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class ProtoBasedClassDataFinder implements ClassDataFinder {

    /* JADX INFO: renamed from: a */
    private final NameResolver f179507a;

    /* JADX INFO: renamed from: b */
    private final BinaryVersion f179508b;

    /* JADX INFO: renamed from: c */
    private final Function1 f179509c;

    /* JADX INFO: renamed from: d */
    private final Map f179510d;

    public ProtoBasedClassDataFinder(ProtoBuf.PackageFragment proto, NameResolver nameResolver, BinaryVersion metadataVersion, Function1 classSource) {
        Intrinsics.m151744j(proto, "proto");
        Intrinsics.m151744j(nameResolver, "nameResolver");
        Intrinsics.m151744j(metadataVersion, "metadataVersion");
        Intrinsics.m151744j(classSource, "classSource");
        this.f179507a = nameResolver;
        this.f179508b = metadataVersion;
        this.f179509c = classSource;
        List listM154844G = proto.m154844G();
        Intrinsics.m151743i(listM154844G, "proto.class_List");
        List list = listM154844G;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(CollectionsKt.m151055y(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap.put(NameResolverUtilKt.m156852a(this.f179507a, ((ProtoBuf.Class) obj).m154449C0()), obj);
        }
        this.f179510d = linkedHashMap;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.ClassDataFinder
    /* JADX INFO: renamed from: a */
    public ClassData mo154141a(ClassId classId) {
        Intrinsics.m151744j(classId, "classId");
        ProtoBuf.Class r2 = (ProtoBuf.Class) this.f179510d.get(classId);
        if (r2 == null) {
            return null;
        }
        return new ClassData(this.f179507a, r2, this.f179508b, (SourceElement) this.f179509c.invoke(classId));
    }

    /* JADX INFO: renamed from: b */
    public final Collection m156854b() {
        return this.f179510d.keySet();
    }
}
