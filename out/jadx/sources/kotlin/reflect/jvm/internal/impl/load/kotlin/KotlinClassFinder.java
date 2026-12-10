package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.KotlinMetadataFinder;

/* JADX INFO: loaded from: classes2.dex */
public interface KotlinClassFinder extends KotlinMetadataFinder {

    /* JADX INFO: loaded from: classes8.dex */
    public static abstract class Result {

        /* JADX INFO: loaded from: classes.dex */
        public static final class ClassFileContent extends Result {

            /* JADX INFO: renamed from: a */
            private final byte[] f177921a;

            /* JADX INFO: renamed from: b */
            public final byte[] m154186b() {
                return this.f177921a;
            }
        }

        /* JADX INFO: loaded from: classes.dex */
        public static final class KotlinClass extends Result {

            /* JADX INFO: renamed from: a */
            private final KotlinJvmBinaryClass f177922a;

            /* JADX INFO: renamed from: b */
            private final byte[] f177923b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public KotlinClass(KotlinJvmBinaryClass kotlinJvmBinaryClass, byte[] bArr) {
                super(null);
                Intrinsics.m151744j(kotlinJvmBinaryClass, "kotlinJvmBinaryClass");
                this.f177922a = kotlinJvmBinaryClass;
                this.f177923b = bArr;
            }

            public /* synthetic */ KotlinClass(KotlinJvmBinaryClass kotlinJvmBinaryClass, byte[] bArr, int i3, DefaultConstructorMarker defaultConstructorMarker) {
                this(kotlinJvmBinaryClass, (i3 & 2) != 0 ? null : bArr);
            }

            /* JADX INFO: renamed from: b */
            public final KotlinJvmBinaryClass m154187b() {
                return this.f177922a;
            }
        }

        private Result() {
        }

        public /* synthetic */ Result(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final KotlinJvmBinaryClass m154185a() {
            KotlinClass kotlinClass = this instanceof KotlinClass ? (KotlinClass) this : null;
            if (kotlinClass != null) {
                return kotlinClass.m154187b();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    Result mo153176a(ClassId classId, JvmMetadataVersion jvmMetadataVersion);

    /* JADX INFO: renamed from: b */
    Result mo153177b(JavaClass javaClass, JvmMetadataVersion jvmMetadataVersion);
}
