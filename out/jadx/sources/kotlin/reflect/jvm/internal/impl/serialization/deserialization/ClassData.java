package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;

/* JADX INFO: loaded from: classes10.dex */
public final class ClassData {

    /* JADX INFO: renamed from: a */
    private final NameResolver f179414a;

    /* JADX INFO: renamed from: b */
    private final ProtoBuf.Class f179415b;

    /* JADX INFO: renamed from: c */
    private final BinaryVersion f179416c;

    /* JADX INFO: renamed from: d */
    private final SourceElement f179417d;

    public ClassData(NameResolver nameResolver, ProtoBuf.Class classProto, BinaryVersion metadataVersion, SourceElement sourceElement) {
        Intrinsics.m151744j(nameResolver, "nameResolver");
        Intrinsics.m151744j(classProto, "classProto");
        Intrinsics.m151744j(metadataVersion, "metadataVersion");
        Intrinsics.m151744j(sourceElement, "sourceElement");
        this.f179414a = nameResolver;
        this.f179415b = classProto;
        this.f179416c = metadataVersion;
        this.f179417d = sourceElement;
    }

    /* JADX INFO: renamed from: a */
    public final NameResolver m156769a() {
        return this.f179414a;
    }

    /* JADX INFO: renamed from: b */
    public final ProtoBuf.Class m156770b() {
        return this.f179415b;
    }

    /* JADX INFO: renamed from: c */
    public final BinaryVersion m156771c() {
        return this.f179416c;
    }

    /* JADX INFO: renamed from: d */
    public final SourceElement m156772d() {
        return this.f179417d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClassData)) {
            return false;
        }
        ClassData classData = (ClassData) obj;
        return Intrinsics.m151739e(this.f179414a, classData.f179414a) && Intrinsics.m151739e(this.f179415b, classData.f179415b) && Intrinsics.m151739e(this.f179416c, classData.f179416c) && Intrinsics.m151739e(this.f179417d, classData.f179417d);
    }

    public int hashCode() {
        return (((((this.f179414a.hashCode() * 31) + this.f179415b.hashCode()) * 31) + this.f179416c.hashCode()) * 31) + this.f179417d.hashCode();
    }

    public String toString() {
        return "ClassData(nameResolver=" + this.f179414a + ", classProto=" + this.f179415b + ", metadataVersion=" + this.f179416c + ", sourceElement=" + this.f179417d + ')';
    }
}
