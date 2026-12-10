package kotlin.reflect.jvm.internal;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.Variance;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0016\u0012\u0004\u0012\u00020\u0002 \u0003*\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0004"}, m150671d2 = {"<anonymous>", "", "Lkotlin/reflect/KTypeProjection;", "kotlin.jvm.PlatformType", "invoke"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class KTypeImpl$arguments$2 extends Lambda implements Function0<List<? extends KTypeProjection>> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ KTypeImpl f176332g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Function0 f176333h;

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f176337a;

        static {
            int[] iArr = new int[Variance.values().length];
            try {
                iArr[Variance.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Variance.IN_VARIANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Variance.OUT_VARIANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f176337a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KTypeImpl$arguments$2(KTypeImpl kTypeImpl, Function0 function0) {
        super(0);
        this.f176332g = kTypeImpl;
        this.f176333h = function0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final List m152241c(Lazy lazy) {
        return (List) lazy.getValue();
    }

    @Override // kotlin.jvm.functions.Function0
    public final List invoke() {
        KTypeProjection kTypeProjectionM151945d;
        List listMo156537H0 = this.f176332g.getType().mo156537H0();
        if (listMo156537H0.isEmpty()) {
            return CollectionsKt.m151042n();
        }
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        final KTypeImpl kTypeImpl = this.f176332g;
        final Lazy lazyA = LazyKt.m150665a(lazyThreadSafetyMode, new Function0<List<? extends Type>>() { // from class: kotlin.reflect.jvm.internal.KTypeImpl$arguments$2$parameterizedTypeArguments$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final List invoke() {
                Type typeMo151761c = kTypeImpl.mo151761c();
                Intrinsics.m151741g(typeMo151761c);
                return ReflectClassUtilKt.m153217d(typeMo151761c);
            }
        });
        List list = listMo156537H0;
        Function0 function0 = this.f176333h;
        final KTypeImpl kTypeImpl2 = this.f176332g;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        final int i3 = 0;
        for (Object obj : list) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            TypeProjection typeProjection = (TypeProjection) obj;
            if (typeProjection.mo157263b()) {
                kTypeProjectionM151945d = KTypeProjection.INSTANCE.m151944c();
            } else {
                KotlinType type = typeProjection.getType();
                Intrinsics.m151743i(type, "typeProjection.type");
                KTypeImpl kTypeImpl3 = new KTypeImpl(type, function0 == null ? null : new Function0<Type>() { // from class: kotlin.reflect.jvm.internal.KTypeImpl$arguments$2$1$type$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Type invoke() {
                        Type typeMo151761c = kTypeImpl2.mo151761c();
                        if (typeMo151761c instanceof Class) {
                            Class cls = (Class) typeMo151761c;
                            Class<?> componentType = cls.isArray() ? cls.getComponentType() : Object.class;
                            Intrinsics.m151743i(componentType, "{\n                      …                        }");
                            return componentType;
                        }
                        if (typeMo151761c instanceof GenericArrayType) {
                            if (i3 == 0) {
                                Type genericComponentType = ((GenericArrayType) typeMo151761c).getGenericComponentType();
                                Intrinsics.m151743i(genericComponentType, "{\n                      …                        }");
                                return genericComponentType;
                            }
                            throw new KotlinReflectionInternalError("Array type has been queried for a non-0th argument: " + kTypeImpl2);
                        }
                        if (!(typeMo151761c instanceof ParameterizedType)) {
                            throw new KotlinReflectionInternalError("Non-generic type has been queried for arguments: " + kTypeImpl2);
                        }
                        Type type2 = (Type) KTypeImpl$arguments$2.m152241c(lazyA).get(i3);
                        if (type2 instanceof WildcardType) {
                            WildcardType wildcardType = (WildcardType) type2;
                            Type[] lowerBounds = wildcardType.getLowerBounds();
                            Intrinsics.m151743i(lowerBounds, "argument.lowerBounds");
                            Type type3 = (Type) ArraysKt.m150996q0(lowerBounds);
                            if (type3 == null) {
                                Type[] upperBounds = wildcardType.getUpperBounds();
                                Intrinsics.m151743i(upperBounds, "argument.upperBounds");
                                type2 = (Type) ArraysKt.m150994p0(upperBounds);
                            } else {
                                type2 = type3;
                            }
                        }
                        Intrinsics.m151743i(type2, "{\n                      …                        }");
                        return type2;
                    }
                });
                int i5 = WhenMappings.f176337a[typeProjection.mo157264c().ordinal()];
                if (i5 == 1) {
                    kTypeProjectionM151945d = KTypeProjection.INSTANCE.m151945d(kTypeImpl3);
                } else if (i5 == 2) {
                    kTypeProjectionM151945d = KTypeProjection.INSTANCE.m151942a(kTypeImpl3);
                } else {
                    if (i5 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    kTypeProjectionM151945d = KTypeProjection.INSTANCE.m151943b(kTypeImpl3);
                }
            }
            arrayList.add(kTypeProjectionM151945d);
            i3 = i4;
        }
        return arrayList;
    }
}
