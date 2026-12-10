package kotlin.reflect.jvm.internal.impl.types;

import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public class ErasureTypeAttributes {

    /* JADX INFO: renamed from: a */
    private final TypeUsage f179779a;

    /* JADX INFO: renamed from: b */
    private final Set f179780b;

    /* JADX INFO: renamed from: c */
    private final SimpleType f179781c;

    public ErasureTypeAttributes(TypeUsage howThisTypeIsUsed, Set set, SimpleType simpleType) {
        Intrinsics.m151744j(howThisTypeIsUsed, "howThisTypeIsUsed");
        this.f179779a = howThisTypeIsUsed;
        this.f179780b = set;
        this.f179781c = simpleType;
    }

    /* JADX INFO: renamed from: a */
    public SimpleType mo153835a() {
        return this.f179781c;
    }

    /* JADX INFO: renamed from: b */
    public TypeUsage mo153836b() {
        return this.f179779a;
    }

    /* JADX INFO: renamed from: c */
    public Set mo153837c() {
        return this.f179780b;
    }

    /* JADX INFO: renamed from: d */
    public ErasureTypeAttributes mo153838d(TypeParameterDescriptor typeParameter) {
        Set setD;
        Intrinsics.m151744j(typeParameter, "typeParameter");
        TypeUsage typeUsageMo153836b = mo153836b();
        Set setMo153837c = mo153837c();
        if (setMo153837c == null || (setD = SetsKt.m151250m(setMo153837c, typeParameter)) == null) {
            setD = SetsKt.m151241d(typeParameter);
        }
        return new ErasureTypeAttributes(typeUsageMo153836b, setD, mo153835a());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ErasureTypeAttributes)) {
            return false;
        }
        ErasureTypeAttributes erasureTypeAttributes = (ErasureTypeAttributes) obj;
        return Intrinsics.m151739e(erasureTypeAttributes.mo153835a(), mo153835a()) && erasureTypeAttributes.mo153836b() == mo153836b();
    }

    public int hashCode() {
        SimpleType simpleTypeMo153835a = mo153835a();
        int iHashCode = simpleTypeMo153835a != null ? simpleTypeMo153835a.hashCode() : 0;
        return iHashCode + (iHashCode * 31) + mo153836b().hashCode();
    }
}
