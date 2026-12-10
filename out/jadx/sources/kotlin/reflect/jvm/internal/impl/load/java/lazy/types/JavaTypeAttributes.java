package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.ErasureTypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;

/* JADX INFO: loaded from: classes14.dex */
public final class JavaTypeAttributes extends ErasureTypeAttributes {

    /* JADX INFO: renamed from: d */
    private final TypeUsage f177701d;

    /* JADX INFO: renamed from: e */
    private final JavaTypeFlexibility f177702e;

    /* JADX INFO: renamed from: f */
    private final boolean f177703f;

    /* JADX INFO: renamed from: g */
    private final boolean f177704g;

    /* JADX INFO: renamed from: h */
    private final Set f177705h;

    /* JADX INFO: renamed from: i */
    private final SimpleType f177706i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaTypeAttributes(TypeUsage howThisTypeIsUsed, JavaTypeFlexibility flexibility, boolean z2, boolean z3, Set set, SimpleType simpleType) {
        super(howThisTypeIsUsed, set, simpleType);
        Intrinsics.m151744j(howThisTypeIsUsed, "howThisTypeIsUsed");
        Intrinsics.m151744j(flexibility, "flexibility");
        this.f177701d = howThisTypeIsUsed;
        this.f177702e = flexibility;
        this.f177703f = z2;
        this.f177704g = z3;
        this.f177705h = set;
        this.f177706i = simpleType;
    }

    public /* synthetic */ JavaTypeAttributes(TypeUsage typeUsage, JavaTypeFlexibility javaTypeFlexibility, boolean z2, boolean z3, Set set, SimpleType simpleType, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(typeUsage, (i3 & 2) != 0 ? JavaTypeFlexibility.INFLEXIBLE : javaTypeFlexibility, (i3 & 4) != 0 ? false : z2, (i3 & 8) != 0 ? false : z3, (i3 & 16) != 0 ? null : set, (i3 & 32) != 0 ? null : simpleType);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ JavaTypeAttributes m153834f(JavaTypeAttributes javaTypeAttributes, TypeUsage typeUsage, JavaTypeFlexibility javaTypeFlexibility, boolean z2, boolean z3, Set set, SimpleType simpleType, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            typeUsage = javaTypeAttributes.f177701d;
        }
        if ((i3 & 2) != 0) {
            javaTypeFlexibility = javaTypeAttributes.f177702e;
        }
        JavaTypeFlexibility javaTypeFlexibility2 = javaTypeFlexibility;
        if ((i3 & 4) != 0) {
            z2 = javaTypeAttributes.f177703f;
        }
        boolean z4 = z2;
        if ((i3 & 8) != 0) {
            z3 = javaTypeAttributes.f177704g;
        }
        boolean z5 = z3;
        if ((i3 & 16) != 0) {
            set = javaTypeAttributes.f177705h;
        }
        Set set2 = set;
        if ((i3 & 32) != 0) {
            simpleType = javaTypeAttributes.f177706i;
        }
        return javaTypeAttributes.m153839e(typeUsage, javaTypeFlexibility2, z4, z5, set2, simpleType);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.ErasureTypeAttributes
    /* JADX INFO: renamed from: a */
    public SimpleType mo153835a() {
        return this.f177706i;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.ErasureTypeAttributes
    /* JADX INFO: renamed from: b */
    public TypeUsage mo153836b() {
        return this.f177701d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.ErasureTypeAttributes
    /* JADX INFO: renamed from: c */
    public Set mo153837c() {
        return this.f177705h;
    }

    /* JADX INFO: renamed from: e */
    public final JavaTypeAttributes m153839e(TypeUsage howThisTypeIsUsed, JavaTypeFlexibility flexibility, boolean z2, boolean z3, Set set, SimpleType simpleType) {
        Intrinsics.m151744j(howThisTypeIsUsed, "howThisTypeIsUsed");
        Intrinsics.m151744j(flexibility, "flexibility");
        return new JavaTypeAttributes(howThisTypeIsUsed, flexibility, z2, z3, set, simpleType);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.ErasureTypeAttributes
    public boolean equals(Object obj) {
        if (!(obj instanceof JavaTypeAttributes)) {
            return false;
        }
        JavaTypeAttributes javaTypeAttributes = (JavaTypeAttributes) obj;
        return Intrinsics.m151739e(javaTypeAttributes.mo153835a(), mo153835a()) && javaTypeAttributes.mo153836b() == mo153836b() && javaTypeAttributes.f177702e == this.f177702e && javaTypeAttributes.f177703f == this.f177703f && javaTypeAttributes.f177704g == this.f177704g;
    }

    /* JADX INFO: renamed from: g */
    public final JavaTypeFlexibility m153840g() {
        return this.f177702e;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m153841h() {
        return this.f177704g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.ErasureTypeAttributes
    public int hashCode() {
        SimpleType simpleTypeMo153835a = mo153835a();
        int iHashCode = simpleTypeMo153835a != null ? simpleTypeMo153835a.hashCode() : 0;
        int iHashCode2 = iHashCode + (iHashCode * 31) + mo153836b().hashCode();
        int iHashCode3 = iHashCode2 + (iHashCode2 * 31) + this.f177702e.hashCode();
        int i3 = iHashCode3 + (iHashCode3 * 31) + (this.f177703f ? 1 : 0);
        return i3 + (i3 * 31) + (this.f177704g ? 1 : 0);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m153842i() {
        return this.f177703f;
    }

    /* JADX INFO: renamed from: j */
    public final JavaTypeAttributes m153843j(boolean z2) {
        return m153834f(this, null, null, z2, false, null, null, 59, null);
    }

    /* JADX INFO: renamed from: k */
    public JavaTypeAttributes m153844k(SimpleType simpleType) {
        return m153834f(this, null, null, false, false, null, simpleType, 31, null);
    }

    /* JADX INFO: renamed from: l */
    public final JavaTypeAttributes m153845l(JavaTypeFlexibility flexibility) {
        Intrinsics.m151744j(flexibility, "flexibility");
        return m153834f(this, null, flexibility, false, false, null, null, 61, null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.ErasureTypeAttributes
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public JavaTypeAttributes mo153838d(TypeParameterDescriptor typeParameter) {
        Intrinsics.m151744j(typeParameter, "typeParameter");
        return m153834f(this, null, null, false, false, mo153837c() != null ? SetsKt.m151250m(mo153837c(), typeParameter) : SetsKt.m151241d(typeParameter), null, 47, null);
    }

    public String toString() {
        return "JavaTypeAttributes(howThisTypeIsUsed=" + this.f177701d + ", flexibility=" + this.f177702e + ", isRaw=" + this.f177703f + ", isForAnnotationParameter=" + this.f177704g + ", visitedTypeParameters=" + this.f177705h + ", defaultType=" + this.f177706i + ')';
    }
}
