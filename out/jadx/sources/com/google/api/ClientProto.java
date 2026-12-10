package com.google.api;

import com.google.protobuf.DescriptorProtos;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.WireFormat;
import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes2.dex */
public final class ClientProto {

    /* JADX INFO: renamed from: a */
    public static final GeneratedMessageLite.GeneratedExtension f85770a;

    /* JADX INFO: renamed from: b */
    public static final GeneratedMessageLite.GeneratedExtension f85771b;

    /* JADX INFO: renamed from: c */
    public static final GeneratedMessageLite.GeneratedExtension f85772c;

    static {
        DescriptorProtos.MethodOptions defaultInstance = DescriptorProtos.MethodOptions.getDefaultInstance();
        WireFormat.FieldType fieldType = WireFormat.FieldType.STRING;
        f85770a = GeneratedMessageLite.newRepeatedGeneratedExtension(defaultInstance, null, null, IronSourceError.ERROR_DO_IS_CALL_LOAD_BEFORE_SHOW, fieldType, false, String.class);
        f85771b = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.ServiceOptions.getDefaultInstance(), "", null, null, 1049, fieldType, String.class);
        f85772c = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.ServiceOptions.getDefaultInstance(), "", null, null, 1050, fieldType, String.class);
    }
}
