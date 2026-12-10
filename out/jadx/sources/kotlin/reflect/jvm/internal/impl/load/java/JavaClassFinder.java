package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Arrays;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes10.dex */
public interface JavaClassFinder {

    /* JADX INFO: loaded from: classes11.dex */
    public static final class Request {

        /* JADX INFO: renamed from: a */
        private final ClassId f177319a;

        /* JADX INFO: renamed from: b */
        private final byte[] f177320b;

        /* JADX INFO: renamed from: c */
        private final JavaClass f177321c;

        public Request(ClassId classId, byte[] bArr, JavaClass javaClass) {
            Intrinsics.m151744j(classId, "classId");
            this.f177319a = classId;
            this.f177320b = bArr;
            this.f177321c = javaClass;
        }

        public /* synthetic */ Request(ClassId classId, byte[] bArr, JavaClass javaClass, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(classId, (i3 & 2) != 0 ? null : bArr, (i3 & 4) != 0 ? null : javaClass);
        }

        /* JADX INFO: renamed from: a */
        public final ClassId m153391a() {
            return this.f177319a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Request)) {
                return false;
            }
            Request request = (Request) obj;
            return Intrinsics.m151739e(this.f177319a, request.f177319a) && Intrinsics.m151739e(this.f177320b, request.f177320b) && Intrinsics.m151739e(this.f177321c, request.f177321c);
        }

        public int hashCode() {
            int iHashCode = this.f177319a.hashCode() * 31;
            byte[] bArr = this.f177320b;
            int iHashCode2 = (iHashCode + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
            JavaClass javaClass = this.f177321c;
            return iHashCode2 + (javaClass != null ? javaClass.hashCode() : 0);
        }

        public String toString() {
            return "Request(classId=" + this.f177319a + ", previouslyFoundClassFileContent=" + Arrays.toString(this.f177320b) + ", outerClass=" + this.f177321c + ')';
        }
    }

    /* JADX INFO: renamed from: a */
    Set mo153165a(FqName fqName);

    /* JADX INFO: renamed from: b */
    JavaClass mo153166b(Request request);

    /* JADX INFO: renamed from: c */
    JavaPackage mo153167c(FqName fqName, boolean z2);
}
