package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class MultiFieldValueClassRepresentation<Type extends SimpleTypeMarker> extends ValueClassRepresentation<Type> {

    /* JADX INFO: renamed from: a */
    private final List f176772a;

    /* JADX INFO: renamed from: b */
    private final Map f176773b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiFieldValueClassRepresentation(List underlyingPropertyNamesToTypes) {
        super(null);
        Intrinsics.m151744j(underlyingPropertyNamesToTypes, "underlyingPropertyNamesToTypes");
        this.f176772a = underlyingPropertyNamesToTypes;
        Map mapZ = MapsKt.m151221z(mo152763a());
        if (mapZ.size() != mo152763a().size()) {
            throw new IllegalArgumentException("Some properties have the same names");
        }
        this.f176773b = mapZ;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation
    /* JADX INFO: renamed from: a */
    public List mo152763a() {
        return this.f176772a;
    }

    public String toString() {
        return "MultiFieldValueClassRepresentation(underlyingPropertyNamesToTypes=" + mo152763a() + ')';
    }
}
