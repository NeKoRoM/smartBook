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
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;

/* JADX INFO: loaded from: classes11.dex */
public abstract class TypeConstructorSubstitution extends TypeSubstitution {

    /* JADX INFO: renamed from: c */
    public static final Companion f179864c = new Companion(null);

    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: e */
        public static /* synthetic */ TypeConstructorSubstitution m157334e(Companion companion, Map map, boolean z2, int i3, Object obj) {
            if ((i3 & 2) != 0) {
                z2 = false;
            }
            return companion.m157338d(map, z2);
        }

        /* JADX INFO: renamed from: a */
        public final TypeSubstitution m157335a(KotlinType kotlinType) {
            Intrinsics.m151744j(kotlinType, "kotlinType");
            return m157336b(kotlinType.mo156539J0(), kotlinType.mo156537H0());
        }

        /* JADX INFO: renamed from: b */
        public final TypeSubstitution m157336b(TypeConstructor typeConstructor, List arguments) {
            Intrinsics.m151744j(typeConstructor, "typeConstructor");
            Intrinsics.m151744j(arguments, "arguments");
            List parameters = typeConstructor.getParameters();
            Intrinsics.m151743i(parameters, "typeConstructor.parameters");
            TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) CollectionsKt.m151095I0(parameters);
            if (typeParameterDescriptor == null || !typeParameterDescriptor.mo152674D()) {
                return new IndexedParametersSubstitution(parameters, arguments);
            }
            List parameters2 = typeConstructor.getParameters();
            Intrinsics.m151743i(parameters2, "typeConstructor.parameters");
            List list = parameters2;
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((TypeParameterDescriptor) it.next()).mo152527m());
            }
            return m157334e(this, MapsKt.m151221z(CollectionsKt.m151157y1(arrayList, arguments)), false, 2, null);
        }

        /* JADX INFO: renamed from: c */
        public final TypeConstructorSubstitution m157337c(Map map) {
            Intrinsics.m151744j(map, "map");
            return m157334e(this, map, false, 2, null);
        }

        /* JADX INFO: renamed from: d */
        public final TypeConstructorSubstitution m157338d(final Map map, final boolean z2) {
            Intrinsics.m151744j(map, "map");
            return new TypeConstructorSubstitution() { // from class: kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution$Companion$createByConstructorsMap$1
                @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
                /* JADX INFO: renamed from: a */
                public boolean mo157179a() {
                    return z2;
                }

                @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
                /* JADX INFO: renamed from: f */
                public boolean mo153874f() {
                    return map.isEmpty();
                }

                @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution
                /* JADX INFO: renamed from: k */
                public TypeProjection mo157270k(TypeConstructor key) {
                    Intrinsics.m151744j(key, "key");
                    return (TypeProjection) map.get(key);
                }
            };
        }
    }

    /* JADX INFO: renamed from: i */
    public static final TypeSubstitution m157332i(TypeConstructor typeConstructor, List list) {
        return f179864c.m157336b(typeConstructor, list);
    }

    /* JADX INFO: renamed from: j */
    public static final TypeConstructorSubstitution m157333j(Map map) {
        return f179864c.m157337c(map);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
    /* JADX INFO: renamed from: e */
    public TypeProjection mo153873e(KotlinType key) {
        Intrinsics.m151744j(key, "key");
        return mo157270k(key.mo156539J0());
    }

    /* JADX INFO: renamed from: k */
    public abstract TypeProjection mo157270k(TypeConstructor typeConstructor);
}
