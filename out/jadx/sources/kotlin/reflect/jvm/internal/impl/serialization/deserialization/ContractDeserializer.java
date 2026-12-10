package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;

/* JADX INFO: loaded from: classes5.dex */
public interface ContractDeserializer {

    /* JADX INFO: renamed from: a */
    public static final Companion f179425a = Companion.f179426a;

    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f179426a = new Companion();

        /* JADX INFO: renamed from: b */
        private static final ContractDeserializer f179427b = new ContractDeserializer() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.ContractDeserializer$Companion$DEFAULT$1
            @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.ContractDeserializer
            /* JADX INFO: renamed from: a */
            public Pair mo156782a(ProtoBuf.Function proto, FunctionDescriptor ownerFunction, TypeTable typeTable, TypeDeserializer typeDeserializer) {
                Intrinsics.m151744j(proto, "proto");
                Intrinsics.m151744j(ownerFunction, "ownerFunction");
                Intrinsics.m151744j(typeTable, "typeTable");
                Intrinsics.m151744j(typeDeserializer, "typeDeserializer");
                return null;
            }
        };

        private Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final ContractDeserializer m156783a() {
            return f179427b;
        }
    }

    /* JADX INFO: renamed from: a */
    Pair mo156782a(ProtoBuf.Function function, FunctionDescriptor functionDescriptor, TypeTable typeTable, TypeDeserializer typeDeserializer);
}
