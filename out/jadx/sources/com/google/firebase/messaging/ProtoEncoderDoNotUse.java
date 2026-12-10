package com.google.firebase.messaging;

import com.google.firebase.encoders.annotations.Encodable;
import com.google.firebase.encoders.proto.ProtobufEncoder;
import com.google.firebase.messaging.reporting.MessagingClientEventExtension;

/* JADX INFO: loaded from: classes10.dex */
@Encodable
public abstract class ProtoEncoderDoNotUse {

    /* JADX INFO: renamed from: a */
    private static final ProtobufEncoder f91206a = ProtobufEncoder.m85018a().m85024c(AutoProtoEncoderDoNotUseEncoder.f91126a).m85023b();

    /* JADX INFO: renamed from: a */
    public static byte[] m85435a(Object obj) {
        return f91206a.m85020c(obj);
    }

    /* JADX INFO: renamed from: b */
    public abstract MessagingClientEventExtension m85436b();
}
