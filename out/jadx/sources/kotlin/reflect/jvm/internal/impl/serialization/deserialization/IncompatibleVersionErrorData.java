package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;

/* JADX INFO: loaded from: classes13.dex */
public final class IncompatibleVersionErrorData<T> {

    /* JADX INFO: renamed from: a */
    private final Object f179471a;

    /* JADX INFO: renamed from: b */
    private final Object f179472b;

    /* JADX INFO: renamed from: c */
    private final Object f179473c;

    /* JADX INFO: renamed from: d */
    private final Object f179474d;

    /* JADX INFO: renamed from: e */
    private final String f179475e;

    /* JADX INFO: renamed from: f */
    private final ClassId f179476f;

    public IncompatibleVersionErrorData(Object obj, Object obj2, Object obj3, Object obj4, String filePath, ClassId classId) {
        Intrinsics.m151744j(filePath, "filePath");
        Intrinsics.m151744j(classId, "classId");
        this.f179471a = obj;
        this.f179472b = obj2;
        this.f179473c = obj3;
        this.f179474d = obj4;
        this.f179475e = filePath;
        this.f179476f = classId;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IncompatibleVersionErrorData)) {
            return false;
        }
        IncompatibleVersionErrorData incompatibleVersionErrorData = (IncompatibleVersionErrorData) obj;
        return Intrinsics.m151739e(this.f179471a, incompatibleVersionErrorData.f179471a) && Intrinsics.m151739e(this.f179472b, incompatibleVersionErrorData.f179472b) && Intrinsics.m151739e(this.f179473c, incompatibleVersionErrorData.f179473c) && Intrinsics.m151739e(this.f179474d, incompatibleVersionErrorData.f179474d) && Intrinsics.m151739e(this.f179475e, incompatibleVersionErrorData.f179475e) && Intrinsics.m151739e(this.f179476f, incompatibleVersionErrorData.f179476f);
    }

    public int hashCode() {
        Object obj = this.f179471a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f179472b;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.f179473c;
        int iHashCode3 = (iHashCode2 + (obj3 == null ? 0 : obj3.hashCode())) * 31;
        Object obj4 = this.f179474d;
        return ((((iHashCode3 + (obj4 != null ? obj4.hashCode() : 0)) * 31) + this.f179475e.hashCode()) * 31) + this.f179476f.hashCode();
    }

    public String toString() {
        return "IncompatibleVersionErrorData(actualVersion=" + this.f179471a + ", compilerVersion=" + this.f179472b + ", languageVersion=" + this.f179473c + ", expectedVersion=" + this.f179474d + ", filePath=" + this.f179475e + ", classId=" + this.f179476f + ')';
    }
}
