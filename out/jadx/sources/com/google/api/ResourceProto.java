package com.google.api;

import com.google.protobuf.DescriptorProtos;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.WireFormat;

/* JADX INFO: loaded from: classes2.dex */
public final class ResourceProto {

    /* JADX INFO: renamed from: a */
    public static final GeneratedMessageLite.GeneratedExtension f85898a;

    /* JADX INFO: renamed from: b */
    public static final GeneratedMessageLite.GeneratedExtension f85899b;

    /* JADX INFO: renamed from: c */
    public static final GeneratedMessageLite.GeneratedExtension f85900c;

    static {
        DescriptorProtos.FieldOptions defaultInstance = DescriptorProtos.FieldOptions.getDefaultInstance();
        ResourceReference resourceReferenceM79144h = ResourceReference.m79144h();
        ResourceReference resourceReferenceM79144h2 = ResourceReference.m79144h();
        WireFormat.FieldType fieldType = WireFormat.FieldType.MESSAGE;
        f85898a = GeneratedMessageLite.newSingularGeneratedExtension(defaultInstance, resourceReferenceM79144h, resourceReferenceM79144h2, null, 1055, fieldType, ResourceReference.class);
        f85899b = GeneratedMessageLite.newRepeatedGeneratedExtension(DescriptorProtos.FileOptions.getDefaultInstance(), ResourceDescriptor.m79140h(), null, 1053, fieldType, false, ResourceDescriptor.class);
        f85900c = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.MessageOptions.getDefaultInstance(), ResourceDescriptor.m79140h(), ResourceDescriptor.m79140h(), null, 1053, fieldType, ResourceDescriptor.class);
    }
}
