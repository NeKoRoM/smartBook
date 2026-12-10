package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class UnsignedTypes {

    /* JADX INFO: renamed from: a */
    public static final UnsignedTypes f176603a = new UnsignedTypes();

    /* JADX INFO: renamed from: b */
    private static final Set f176604b;

    /* JADX INFO: renamed from: c */
    private static final Set f176605c;

    /* JADX INFO: renamed from: d */
    private static final HashMap f176606d;

    /* JADX INFO: renamed from: e */
    private static final HashMap f176607e;

    /* JADX INFO: renamed from: f */
    private static final HashMap f176608f;

    /* JADX INFO: renamed from: g */
    private static final Set f176609g;

    static {
        UnsignedType[] unsignedTypeArrValues = UnsignedType.values();
        ArrayList arrayList = new ArrayList(unsignedTypeArrValues.length);
        for (UnsignedType unsignedType : unsignedTypeArrValues) {
            arrayList.add(unsignedType.m152496d());
        }
        f176604b = CollectionsKt.m151147t1(arrayList);
        UnsignedArrayType[] unsignedArrayTypeArrValues = UnsignedArrayType.values();
        ArrayList arrayList2 = new ArrayList(unsignedArrayTypeArrValues.length);
        for (UnsignedArrayType unsignedArrayType : unsignedArrayTypeArrValues) {
            arrayList2.add(unsignedArrayType.m152492b());
        }
        f176605c = CollectionsKt.m151147t1(arrayList2);
        f176606d = new HashMap();
        f176607e = new HashMap();
        f176608f = MapsKt.m151208m(TuplesKt.m150704a(UnsignedArrayType.f176588d, Name.m155663g("ubyteArrayOf")), TuplesKt.m150704a(UnsignedArrayType.f176589f, Name.m155663g("ushortArrayOf")), TuplesKt.m150704a(UnsignedArrayType.f176590g, Name.m155663g("uintArrayOf")), TuplesKt.m150704a(UnsignedArrayType.f176591h, Name.m155663g("ulongArrayOf")));
        UnsignedType[] unsignedTypeArrValues2 = UnsignedType.values();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (UnsignedType unsignedType2 : unsignedTypeArrValues2) {
            linkedHashSet.add(unsignedType2.m152494b().m155626j());
        }
        f176609g = linkedHashSet;
        for (UnsignedType unsignedType3 : UnsignedType.values()) {
            f176606d.put(unsignedType3.m152494b(), unsignedType3.m152495c());
            f176607e.put(unsignedType3.m152495c(), unsignedType3.m152494b());
        }
    }

    private UnsignedTypes() {
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m152497d(KotlinType type) {
        ClassifierDescriptor classifierDescriptorMo152538d;
        Intrinsics.m151744j(type, "type");
        if (TypeUtils.m157408w(type) || (classifierDescriptorMo152538d = type.mo156539J0().mo152538d()) == null) {
            return false;
        }
        return f176603a.m152500c(classifierDescriptorMo152538d);
    }

    /* JADX INFO: renamed from: a */
    public final ClassId m152498a(ClassId arrayClassId) {
        Intrinsics.m151744j(arrayClassId, "arrayClassId");
        return (ClassId) f176606d.get(arrayClassId);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m152499b(Name name) {
        Intrinsics.m151744j(name, "name");
        return f176609g.contains(name);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m152500c(DeclarationDescriptor descriptor) {
        Intrinsics.m151744j(descriptor, "descriptor");
        DeclarationDescriptor declarationDescriptorMo152520b = descriptor.mo152520b();
        return (declarationDescriptorMo152520b instanceof PackageFragmentDescriptor) && Intrinsics.m151739e(((PackageFragmentDescriptor) declarationDescriptorMo152520b).mo152790d(), StandardNames.f176493v) && f176604b.contains(descriptor.getName());
    }
}
