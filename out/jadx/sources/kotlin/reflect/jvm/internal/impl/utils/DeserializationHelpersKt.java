package kotlin.reflect.jvm.internal.impl.utils;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationConfiguration;

/* JADX INFO: loaded from: classes7.dex */
public final class DeserializationHelpersKt {
    /* JADX INFO: renamed from: a */
    public static final JvmMetadataVersion m157712a(DeserializationConfiguration deserializationConfiguration) {
        Intrinsics.m151744j(deserializationConfiguration, "<this>");
        BinaryVersion binaryVersionMo156806a = deserializationConfiguration.mo156806a();
        JvmMetadataVersion jvmMetadataVersion = binaryVersionMo156806a instanceof JvmMetadataVersion ? (JvmMetadataVersion) binaryVersionMo156806a : null;
        return jvmMetadataVersion == null ? JvmMetadataVersion.f178730i : jvmMetadataVersion;
    }
}
