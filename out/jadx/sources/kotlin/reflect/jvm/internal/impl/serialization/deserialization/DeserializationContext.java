package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionSpecificBehaviorKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

/* JADX INFO: loaded from: classes4.dex */
public final class DeserializationContext {

    /* JADX INFO: renamed from: a */
    private final DeserializationComponents f179450a;

    /* JADX INFO: renamed from: b */
    private final NameResolver f179451b;

    /* JADX INFO: renamed from: c */
    private final DeclarationDescriptor f179452c;

    /* JADX INFO: renamed from: d */
    private final TypeTable f179453d;

    /* JADX INFO: renamed from: e */
    private final VersionRequirementTable f179454e;

    /* JADX INFO: renamed from: f */
    private final BinaryVersion f179455f;

    /* JADX INFO: renamed from: g */
    private final DeserializedContainerSource f179456g;

    /* JADX INFO: renamed from: h */
    private final TypeDeserializer f179457h;

    /* JADX INFO: renamed from: i */
    private final MemberDeserializer f179458i;

    public DeserializationContext(DeserializationComponents components, NameResolver nameResolver, DeclarationDescriptor containingDeclaration, TypeTable typeTable, VersionRequirementTable versionRequirementTable, BinaryVersion metadataVersion, DeserializedContainerSource deserializedContainerSource, TypeDeserializer typeDeserializer, List typeParameters) {
        String strMo154148a;
        Intrinsics.m151744j(components, "components");
        Intrinsics.m151744j(nameResolver, "nameResolver");
        Intrinsics.m151744j(containingDeclaration, "containingDeclaration");
        Intrinsics.m151744j(typeTable, "typeTable");
        Intrinsics.m151744j(versionRequirementTable, "versionRequirementTable");
        Intrinsics.m151744j(metadataVersion, "metadataVersion");
        Intrinsics.m151744j(typeParameters, "typeParameters");
        this.f179450a = components;
        this.f179451b = nameResolver;
        this.f179452c = containingDeclaration;
        this.f179453d = typeTable;
        this.f179454e = versionRequirementTable;
        this.f179455f = metadataVersion;
        this.f179456g = deserializedContainerSource;
        this.f179457h = new TypeDeserializer(this, typeDeserializer, typeParameters, "Deserializer for \"" + containingDeclaration.getName() + '\"', (deserializedContainerSource == null || (strMo154148a = deserializedContainerSource.mo154148a()) == null) ? "[container not found]" : strMo154148a);
        this.f179458i = new MemberDeserializer(this);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ DeserializationContext m156813b(DeserializationContext deserializationContext, DeclarationDescriptor declarationDescriptor, List list, NameResolver nameResolver, TypeTable typeTable, VersionRequirementTable versionRequirementTable, BinaryVersion binaryVersion, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            nameResolver = deserializationContext.f179451b;
        }
        NameResolver nameResolver2 = nameResolver;
        if ((i3 & 8) != 0) {
            typeTable = deserializationContext.f179453d;
        }
        TypeTable typeTable2 = typeTable;
        if ((i3 & 16) != 0) {
            versionRequirementTable = deserializationContext.f179454e;
        }
        VersionRequirementTable versionRequirementTable2 = versionRequirementTable;
        if ((i3 & 32) != 0) {
            binaryVersion = deserializationContext.f179455f;
        }
        return deserializationContext.m156814a(declarationDescriptor, list, nameResolver2, typeTable2, versionRequirementTable2, binaryVersion);
    }

    /* JADX INFO: renamed from: a */
    public final DeserializationContext m156814a(DeclarationDescriptor descriptor, List typeParameterProtos, NameResolver nameResolver, TypeTable typeTable, VersionRequirementTable versionRequirementTable, BinaryVersion metadataVersion) {
        Intrinsics.m151744j(descriptor, "descriptor");
        Intrinsics.m151744j(typeParameterProtos, "typeParameterProtos");
        Intrinsics.m151744j(nameResolver, "nameResolver");
        Intrinsics.m151744j(typeTable, "typeTable");
        VersionRequirementTable versionRequirementTable2 = versionRequirementTable;
        Intrinsics.m151744j(versionRequirementTable2, "versionRequirementTable");
        Intrinsics.m151744j(metadataVersion, "metadataVersion");
        DeserializationComponents deserializationComponents = this.f179450a;
        if (!VersionSpecificBehaviorKt.m155421b(metadataVersion)) {
            versionRequirementTable2 = this.f179454e;
        }
        return new DeserializationContext(deserializationComponents, nameResolver, descriptor, typeTable, versionRequirementTable2, metadataVersion, this.f179456g, this.f179457h, typeParameterProtos);
    }

    /* JADX INFO: renamed from: c */
    public final DeserializationComponents m156815c() {
        return this.f179450a;
    }

    /* JADX INFO: renamed from: d */
    public final DeserializedContainerSource m156816d() {
        return this.f179456g;
    }

    /* JADX INFO: renamed from: e */
    public final DeclarationDescriptor m156817e() {
        return this.f179452c;
    }

    /* JADX INFO: renamed from: f */
    public final MemberDeserializer m156818f() {
        return this.f179458i;
    }

    /* JADX INFO: renamed from: g */
    public final NameResolver m156819g() {
        return this.f179451b;
    }

    /* JADX INFO: renamed from: h */
    public final StorageManager m156820h() {
        return this.f179450a.m156804u();
    }

    /* JADX INFO: renamed from: i */
    public final TypeDeserializer m156821i() {
        return this.f179457h;
    }

    /* JADX INFO: renamed from: j */
    public final TypeTable m156822j() {
        return this.f179453d;
    }

    /* JADX INFO: renamed from: k */
    public final VersionRequirementTable m156823k() {
        return this.f179454e;
    }
}
