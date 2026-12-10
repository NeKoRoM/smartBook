package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;

/* JADX INFO: loaded from: classes9.dex */
public interface DeserializationConfiguration {

    /* JADX INFO: loaded from: classes13.dex */
    public static final class Default implements DeserializationConfiguration {

        /* JADX INFO: renamed from: a */
        public static final Default f179449a = new Default();

        private Default() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationConfiguration
        /* JADX INFO: renamed from: a */
        public BinaryVersion mo156806a() {
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationConfiguration
        /* JADX INFO: renamed from: b */
        public boolean mo156807b() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationConfiguration
        /* JADX INFO: renamed from: c */
        public boolean mo156808c() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationConfiguration
        /* JADX INFO: renamed from: d */
        public boolean mo156809d() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationConfiguration
        /* JADX INFO: renamed from: e */
        public boolean mo156810e() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationConfiguration
        /* JADX INFO: renamed from: f */
        public boolean mo156811f() {
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationConfiguration
        /* JADX INFO: renamed from: g */
        public boolean mo156812g() {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    BinaryVersion mo156806a();

    /* JADX INFO: renamed from: b */
    boolean mo156807b();

    /* JADX INFO: renamed from: c */
    boolean mo156808c();

    /* JADX INFO: renamed from: d */
    boolean mo156809d();

    /* JADX INFO: renamed from: e */
    boolean mo156810e();

    /* JADX INFO: renamed from: f */
    boolean mo156811f();

    /* JADX INFO: renamed from: g */
    boolean mo156812g();
}
