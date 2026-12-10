package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;

/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public final class InlineClassRepresentation<Type extends SimpleTypeMarker> extends ValueClassRepresentation<Type> {

    /* JADX INFO: renamed from: a */
    private final Name f176762a;

    /* JADX INFO: renamed from: b */
    private final SimpleTypeMarker f176763b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InlineClassRepresentation(Name underlyingPropertyName, SimpleTypeMarker underlyingType) {
        super(null);
        Intrinsics.m151744j(underlyingPropertyName, "underlyingPropertyName");
        Intrinsics.m151744j(underlyingType, "underlyingType");
        this.f176762a = underlyingPropertyName;
        this.f176763b = underlyingType;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation
    /* JADX INFO: renamed from: a */
    public List mo152763a() {
        return CollectionsKt.m151033e(TuplesKt.m150704a(this.f176762a, this.f176763b));
    }

    /* JADX INFO: renamed from: c */
    public final Name m152764c() {
        return this.f176762a;
    }

    /* JADX INFO: renamed from: d */
    public final SimpleTypeMarker m152765d() {
        return this.f176763b;
    }

    public String toString() {
        return "InlineClassRepresentation(underlyingPropertyName=" + this.f176762a + ", underlyingType=" + this.f176763b + ')';
    }
}
