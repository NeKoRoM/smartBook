package com.google.android.datatransport.runtime;

import com.google.android.datatransport.runtime.firebase.transport.ClientMetrics;
import com.google.firebase.encoders.annotations.Encodable;
import com.google.firebase.encoders.proto.ProtobufEncoder;

/* JADX INFO: loaded from: classes.dex */
@Encodable
public abstract class ProtoEncoderDoNotUse {

    /* JADX INFO: renamed from: a */
    private static final ProtobufEncoder f73032a = ProtobufEncoder.m85018a().m85024c(AutoProtoEncoderDoNotUseEncoder.f72956a).m85023b();

    /* JADX INFO: renamed from: a */
    public static byte[] m66807a(Object obj) {
        return f73032a.m85020c(obj);
    }

    /* JADX INFO: renamed from: b */
    public abstract ClientMetrics m66808b();
}
