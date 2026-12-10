package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;

/* JADX INFO: loaded from: classes10.dex */
public final class TypeAliasExpansion {

    /* JADX INFO: renamed from: e */
    public static final Companion f179838e = new Companion(null);

    /* JADX INFO: renamed from: a */
    private final TypeAliasExpansion f179839a;

    /* JADX INFO: renamed from: b */
    private final TypeAliasDescriptor f179840b;

    /* JADX INFO: renamed from: c */
    private final List f179841c;

    /* JADX INFO: renamed from: d */
    private final Map f179842d;

    /* JADX INFO: loaded from: classes14.dex */
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final TypeAliasExpansion m157290a(TypeAliasExpansion typeAliasExpansion, TypeAliasDescriptor typeAliasDescriptor, List arguments) {
            Intrinsics.m151744j(typeAliasDescriptor, "typeAliasDescriptor");
            Intrinsics.m151744j(arguments, "arguments");
            List parameters = typeAliasDescriptor.mo152527m().getParameters();
            Intrinsics.m151743i(parameters, "typeAliasDescriptor.typeConstructor.parameters");
            List list = parameters;
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((TypeParameterDescriptor) it.next()).mo152665a());
            }
            return new TypeAliasExpansion(typeAliasExpansion, typeAliasDescriptor, arguments, MapsKt.m151221z(CollectionsKt.m151157y1(arrayList, arguments)), null);
        }
    }

    private TypeAliasExpansion(TypeAliasExpansion typeAliasExpansion, TypeAliasDescriptor typeAliasDescriptor, List list, Map map) {
        this.f179839a = typeAliasExpansion;
        this.f179840b = typeAliasDescriptor;
        this.f179841c = list;
        this.f179842d = map;
    }

    public /* synthetic */ TypeAliasExpansion(TypeAliasExpansion typeAliasExpansion, TypeAliasDescriptor typeAliasDescriptor, List list, Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(typeAliasExpansion, typeAliasDescriptor, list, map);
    }

    /* JADX INFO: renamed from: a */
    public final List m157286a() {
        return this.f179841c;
    }

    /* JADX INFO: renamed from: b */
    public final TypeAliasDescriptor m157287b() {
        return this.f179840b;
    }

    /* JADX INFO: renamed from: c */
    public final TypeProjection m157288c(TypeConstructor constructor) {
        Intrinsics.m151744j(constructor, "constructor");
        ClassifierDescriptor classifierDescriptorMo152538d = constructor.mo152538d();
        if (classifierDescriptorMo152538d instanceof TypeParameterDescriptor) {
            return (TypeProjection) this.f179842d.get(classifierDescriptorMo152538d);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m157289d(TypeAliasDescriptor descriptor) {
        Intrinsics.m151744j(descriptor, "descriptor");
        if (!Intrinsics.m151739e(this.f179840b, descriptor)) {
            TypeAliasExpansion typeAliasExpansion = this.f179839a;
            if (!(typeAliasExpansion != null ? typeAliasExpansion.m157289d(descriptor) : false)) {
                return false;
            }
        }
        return true;
    }
}
