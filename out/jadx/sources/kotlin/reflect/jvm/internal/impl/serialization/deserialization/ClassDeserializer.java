package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.Iterator;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderKt;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ClassDeserializer {

    /* JADX INFO: renamed from: c */
    public static final Companion f179418c = new Companion(null);

    /* JADX INFO: renamed from: d */
    private static final Set f179419d = SetsKt.m151241d(ClassId.m155619m(StandardNames.FqNames.f176541d.m155652l()));

    /* JADX INFO: renamed from: a */
    private final DeserializationComponents f179420a;

    /* JADX INFO: renamed from: b */
    private final Function1 f179421b;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes4.dex */
    static final class ClassKey {

        /* JADX INFO: renamed from: a */
        private final ClassId f179422a;

        /* JADX INFO: renamed from: b */
        private final ClassData f179423b;

        public ClassKey(ClassId classId, ClassData classData) {
            Intrinsics.m151744j(classId, "classId");
            this.f179422a = classId;
            this.f179423b = classData;
        }

        /* JADX INFO: renamed from: a */
        public final ClassData m156778a() {
            return this.f179423b;
        }

        /* JADX INFO: renamed from: b */
        public final ClassId m156779b() {
            return this.f179422a;
        }

        public boolean equals(Object obj) {
            return (obj instanceof ClassKey) && Intrinsics.m151739e(this.f179422a, ((ClassKey) obj).f179422a);
        }

        public int hashCode() {
            return this.f179422a.hashCode();
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Set m156780a() {
            return ClassDeserializer.f179419d;
        }
    }

    public ClassDeserializer(DeserializationComponents components) {
        Intrinsics.m151744j(components, "components");
        this.f179420a = components;
        this.f179421b = components.m156804u().mo157056c(new Function1<ClassKey, ClassDescriptor>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.ClassDeserializer$classes$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ClassDescriptor invoke(ClassDeserializer.ClassKey key) {
                Intrinsics.m151744j(key, "key");
                return this.f179424g.m156775c(key);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public final ClassDescriptor m156775c(ClassKey classKey) {
        Object next;
        DeserializationContext deserializationContextM156784a;
        PackageFragmentDescriptor packageFragmentDescriptor;
        Name nameM155626j;
        ClassId classIdM156779b = classKey.m156779b();
        Iterator it = this.f179420a.m156794k().iterator();
        while (it.hasNext()) {
            ClassDescriptor classDescriptorMo152502b = ((ClassDescriptorFactory) it.next()).mo152502b(classIdM156779b);
            if (classDescriptorMo152502b != null) {
                return classDescriptorMo152502b;
            }
        }
        if (f179419d.contains(classIdM156779b)) {
            return null;
        }
        ClassData classDataM156778a = classKey.m156778a();
        if (classDataM156778a == null && (classDataM156778a = this.f179420a.m156788e().mo154141a(classIdM156779b)) == null) {
            return null;
        }
        NameResolver nameResolverM156769a = classDataM156778a.m156769a();
        ProtoBuf.Class classM156770b = classDataM156778a.m156770b();
        BinaryVersion binaryVersionM156771c = classDataM156778a.m156771c();
        SourceElement sourceElementM156772d = classDataM156778a.m156772d();
        ClassId classIdM155623g = classIdM156779b.m155623g();
        if (classIdM155623g != null) {
            ClassDescriptor classDescriptorM156776e = m156776e(this, classIdM155623g, null, 2, null);
            DeserializedClassDescriptor deserializedClassDescriptor = classDescriptorM156776e instanceof DeserializedClassDescriptor ? (DeserializedClassDescriptor) classDescriptorM156776e : null;
            if (deserializedClassDescriptor == null) {
                return null;
            }
            Name nameM155626j2 = classIdM156779b.m155626j();
            Intrinsics.m151743i(nameM155626j2, "classId.shortClassName");
            if (!deserializedClassDescriptor.m156934c1(nameM155626j2)) {
                return null;
            }
            deserializationContextM156784a = deserializedClassDescriptor.m156929V0();
        } else {
            PackageFragmentProvider packageFragmentProviderM156801r = this.f179420a.m156801r();
            FqName fqNameM155624h = classIdM156779b.m155624h();
            Intrinsics.m151743i(fqNameM155624h, "classId.packageFqName");
            Iterator it2 = PackageFragmentProviderKt.m152799c(packageFragmentProviderM156801r, fqNameM155624h).iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                packageFragmentDescriptor = (PackageFragmentDescriptor) next;
                if (!(packageFragmentDescriptor instanceof DeserializedPackageFragment)) {
                    break;
                }
                nameM155626j = classIdM156779b.m155626j();
                Intrinsics.m151743i(nameM155626j, "classId.shortClassName");
            } while (!((DeserializedPackageFragment) packageFragmentDescriptor).m156825G0(nameM155626j));
            PackageFragmentDescriptor packageFragmentDescriptor2 = (PackageFragmentDescriptor) next;
            if (packageFragmentDescriptor2 == null) {
                return null;
            }
            DeserializationComponents deserializationComponents = this.f179420a;
            ProtoBuf.TypeTable typeTableM154478f1 = classM156770b.m154478f1();
            Intrinsics.m151743i(typeTableM154478f1, "classProto.typeTable");
            TypeTable typeTable = new TypeTable(typeTableM154478f1);
            VersionRequirementTable.Companion companion = VersionRequirementTable.f178623b;
            ProtoBuf.VersionRequirementTable versionRequirementTableM154480h1 = classM156770b.m154480h1();
            Intrinsics.m151743i(versionRequirementTableM154480h1, "classProto.versionRequirementTable");
            deserializationContextM156784a = deserializationComponents.m156784a(packageFragmentDescriptor2, nameResolverM156769a, typeTable, companion.m155418a(versionRequirementTableM154480h1), binaryVersionM156771c, null);
        }
        return new DeserializedClassDescriptor(deserializationContextM156784a, classM156770b, nameResolverM156769a, binaryVersionM156771c, sourceElementM156772d);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ ClassDescriptor m156776e(ClassDeserializer classDeserializer, ClassId classId, ClassData classData, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            classData = null;
        }
        return classDeserializer.m156777d(classId, classData);
    }

    /* JADX INFO: renamed from: d */
    public final ClassDescriptor m156777d(ClassId classId, ClassData classData) {
        Intrinsics.m151744j(classId, "classId");
        return (ClassDescriptor) this.f179421b.invoke(new ClassKey(classId, classData));
    }
}
