package kotlin.reflect.jvm.internal.impl.resolve.constants;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutionKt;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class IntegerLiteralTypeConstructor implements TypeConstructor {

    /* JADX INFO: renamed from: f */
    public static final Companion f179244f = new Companion(null);

    /* JADX INFO: renamed from: a */
    private final long f179245a;

    /* JADX INFO: renamed from: b */
    private final ModuleDescriptor f179246b;

    /* JADX INFO: renamed from: c */
    private final Set f179247c;

    /* JADX INFO: renamed from: d */
    private final SimpleType f179248d;

    /* JADX INFO: renamed from: e */
    private final Lazy f179249e;

    /* JADX INFO: loaded from: classes3.dex */
    @SourceDebugExtension
    public static final class Companion {

        /* JADX INFO: loaded from: classes5.dex */
        private enum Mode {
            COMMON_SUPER_TYPE,
            INTERSECTION_TYPE
        }

        /* JADX INFO: loaded from: classes6.dex */
        public /* synthetic */ class WhenMappings {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f179253a;

            static {
                int[] iArr = new int[Mode.values().length];
                try {
                    iArr[Mode.COMMON_SUPER_TYPE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Mode.INTERSECTION_TYPE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f179253a = iArr;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        private final SimpleType m156587a(Collection collection, Mode mode) {
            if (collection.isEmpty()) {
                return null;
            }
            Iterator it = collection.iterator();
            if (!it.hasNext()) {
                throw new UnsupportedOperationException("Empty collection can't be reduced.");
            }
            Object next = it.next();
            while (it.hasNext()) {
                SimpleType simpleType = (SimpleType) it.next();
                next = IntegerLiteralTypeConstructor.f179244f.m156590e((SimpleType) next, simpleType, mode);
            }
            return (SimpleType) next;
        }

        /* JADX INFO: renamed from: c */
        private final SimpleType m156588c(IntegerLiteralTypeConstructor integerLiteralTypeConstructor, IntegerLiteralTypeConstructor integerLiteralTypeConstructor2, Mode mode) {
            Set setA0;
            int i3 = WhenMappings.f179253a[mode.ordinal()];
            if (i3 == 1) {
                setA0 = CollectionsKt.m151087A0(integerLiteralTypeConstructor.m156586k(), integerLiteralTypeConstructor2.m156586k());
            } else {
                if (i3 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                setA0 = CollectionsKt.m151149u1(integerLiteralTypeConstructor.m156586k(), integerLiteralTypeConstructor2.m156586k());
            }
            return KotlinTypeFactory.m157224e(TypeAttributes.f179844c.m157306h(), new IntegerLiteralTypeConstructor(integerLiteralTypeConstructor.f179245a, integerLiteralTypeConstructor.f179246b, setA0, null), false);
        }

        /* JADX INFO: renamed from: d */
        private final SimpleType m156589d(IntegerLiteralTypeConstructor integerLiteralTypeConstructor, SimpleType simpleType) {
            if (integerLiteralTypeConstructor.m156586k().contains(simpleType)) {
                return simpleType;
            }
            return null;
        }

        /* JADX INFO: renamed from: e */
        private final SimpleType m156590e(SimpleType simpleType, SimpleType simpleType2, Mode mode) {
            if (simpleType == null || simpleType2 == null) {
                return null;
            }
            TypeConstructor typeConstructorMo156539J0 = simpleType.mo156539J0();
            TypeConstructor typeConstructorMo156539J1 = simpleType2.mo156539J0();
            boolean z2 = typeConstructorMo156539J0 instanceof IntegerLiteralTypeConstructor;
            if (z2 && (typeConstructorMo156539J1 instanceof IntegerLiteralTypeConstructor)) {
                return m156588c((IntegerLiteralTypeConstructor) typeConstructorMo156539J0, (IntegerLiteralTypeConstructor) typeConstructorMo156539J1, mode);
            }
            if (z2) {
                return m156589d((IntegerLiteralTypeConstructor) typeConstructorMo156539J0, simpleType2);
            }
            if (typeConstructorMo156539J1 instanceof IntegerLiteralTypeConstructor) {
                return m156589d((IntegerLiteralTypeConstructor) typeConstructorMo156539J1, simpleType);
            }
            return null;
        }

        /* JADX INFO: renamed from: b */
        public final SimpleType m156591b(Collection types) {
            Intrinsics.m151744j(types, "types");
            return m156587a(types, Mode.INTERSECTION_TYPE);
        }
    }

    private IntegerLiteralTypeConstructor(long j3, ModuleDescriptor moduleDescriptor, Set set) {
        this.f179248d = KotlinTypeFactory.m157224e(TypeAttributes.f179844c.m157306h(), this, false);
        this.f179249e = LazyKt.m150666b(new Function0<List<SimpleType>>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerLiteralTypeConstructor$supertypes$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final List invoke() {
                SimpleType simpleTypeMo152678r = this.f179254g.mo152898o().m152456x().mo152678r();
                Intrinsics.m151743i(simpleTypeMo152678r, "builtIns.comparable.defaultType");
                List listT = CollectionsKt.m151048t(TypeSubstitutionKt.m157361f(simpleTypeMo152678r, CollectionsKt.m151033e(new TypeProjectionImpl(Variance.IN_VARIANCE, this.f179254g.f179248d)), null, 2, null));
                if (!this.f179254g.m156584m()) {
                    listT.add(this.f179254g.mo152898o().m152429L());
                }
                return listT;
            }
        });
        this.f179245a = j3;
        this.f179246b = moduleDescriptor;
        this.f179247c = set;
    }

    public /* synthetic */ IntegerLiteralTypeConstructor(long j3, ModuleDescriptor moduleDescriptor, Set set, DefaultConstructorMarker defaultConstructorMarker) {
        this(j3, moduleDescriptor, set);
    }

    /* JADX INFO: renamed from: l */
    private final List m156583l() {
        return (List) this.f179249e.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public final boolean m156584m() {
        Collection collectionM156603a = PrimitiveTypeUtilKt.m156603a(this.f179246b);
        if ((collectionM156603a instanceof Collection) && collectionM156603a.isEmpty()) {
            return true;
        }
        Iterator it = collectionM156603a.iterator();
        while (it.hasNext()) {
            if (this.f179247c.contains((KotlinType) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: n */
    private final String m156585n() {
        return '[' + CollectionsKt.m151091E0(this.f179247c, StringUtils.COMMA, null, null, 0, null, new Function1<KotlinType, CharSequence>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerLiteralTypeConstructor$valueToString$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(KotlinType it) {
                Intrinsics.m151744j(it, "it");
                return it.toString();
            }
        }, 30, null) + ']';
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    /* JADX INFO: renamed from: a */
    public TypeConstructor mo152895a(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m151744j(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    /* JADX INFO: renamed from: d */
    public ClassifierDescriptor mo152538d() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    /* JADX INFO: renamed from: e */
    public boolean mo152539e() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    public List getParameters() {
        return CollectionsKt.m151042n();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    /* JADX INFO: renamed from: i */
    public Collection mo152897i() {
        return m156583l();
    }

    /* JADX INFO: renamed from: k */
    public final Set m156586k() {
        return this.f179247c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    /* JADX INFO: renamed from: o */
    public KotlinBuiltIns mo152898o() {
        return this.f179246b.mo152775o();
    }

    public String toString() {
        return "IntegerLiteralType" + m156585n();
    }
}
