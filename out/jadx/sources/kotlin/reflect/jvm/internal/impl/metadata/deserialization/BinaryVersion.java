package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public abstract class BinaryVersion {

    /* JADX INFO: renamed from: f */
    public static final Companion f178569f = new Companion(null);

    /* JADX INFO: renamed from: a */
    private final int[] f178570a;

    /* JADX INFO: renamed from: b */
    private final int f178571b;

    /* JADX INFO: renamed from: c */
    private final int f178572c;

    /* JADX INFO: renamed from: d */
    private final int f178573d;

    /* JADX INFO: renamed from: e */
    private final List f178574e;

    /* JADX INFO: loaded from: classes14.dex */
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public BinaryVersion(int... numbers) {
        List listN;
        Intrinsics.m151744j(numbers, "numbers");
        this.f178570a = numbers;
        Integer numX0 = ArraysKt.m151010x0(numbers, 0);
        this.f178571b = numX0 != null ? numX0.intValue() : -1;
        Integer numX1 = ArraysKt.m151010x0(numbers, 1);
        this.f178572c = numX1 != null ? numX1.intValue() : -1;
        Integer numX2 = ArraysKt.m151010x0(numbers, 2);
        this.f178573d = numX2 != null ? numX2.intValue() : -1;
        if (numbers.length <= 3) {
            listN = CollectionsKt.m151042n();
        } else {
            if (numbers.length > 1024) {
                throw new IllegalArgumentException("BinaryVersion with length more than 1024 are not supported. Provided length " + numbers.length + '.');
            }
            listN = CollectionsKt.m151137o1(ArraysKt.m150869f(numbers).subList(3, numbers.length));
        }
        this.f178574e = listN;
    }

    /* JADX INFO: renamed from: a */
    public final int m155371a() {
        return this.f178571b;
    }

    /* JADX INFO: renamed from: b */
    public final int m155372b() {
        return this.f178572c;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m155373c(int i3, int i4, int i5) {
        int i6 = this.f178571b;
        if (i6 > i3) {
            return true;
        }
        if (i6 < i3) {
            return false;
        }
        int i7 = this.f178572c;
        if (i7 > i4) {
            return true;
        }
        return i7 >= i4 && this.f178573d >= i5;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m155374d(BinaryVersion version) {
        Intrinsics.m151744j(version, "version");
        return m155373c(version.f178571b, version.f178572c, version.f178573d);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m155375e(int i3, int i4, int i5) {
        int i6 = this.f178571b;
        if (i6 < i3) {
            return true;
        }
        if (i6 > i3) {
            return false;
        }
        int i7 = this.f178572c;
        if (i7 < i4) {
            return true;
        }
        return i7 <= i4 && this.f178573d <= i5;
    }

    public boolean equals(Object obj) {
        if (obj != null && Intrinsics.m151739e(getClass(), obj.getClass())) {
            BinaryVersion binaryVersion = (BinaryVersion) obj;
            if (this.f178571b == binaryVersion.f178571b && this.f178572c == binaryVersion.f178572c && this.f178573d == binaryVersion.f178573d && Intrinsics.m151739e(this.f178574e, binaryVersion.f178574e)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    protected final boolean m155376f(BinaryVersion ourVersion) {
        Intrinsics.m151744j(ourVersion, "ourVersion");
        int i3 = this.f178571b;
        if (i3 == 0) {
            if (ourVersion.f178571b != 0 || this.f178572c != ourVersion.f178572c) {
                return false;
            }
        } else if (i3 != ourVersion.f178571b || this.f178572c > ourVersion.f178572c) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final int[] m155377g() {
        return this.f178570a;
    }

    public int hashCode() {
        int i3 = this.f178571b;
        int i4 = i3 + (i3 * 31) + this.f178572c;
        int i5 = i4 + (i4 * 31) + this.f178573d;
        return i5 + (i5 * 31) + this.f178574e.hashCode();
    }

    public String toString() {
        int[] iArrM155377g = m155377g();
        ArrayList arrayList = new ArrayList();
        for (int i3 : iArrM155377g) {
            if (i3 == -1) {
                break;
            }
            arrayList.add(Integer.valueOf(i3));
        }
        return arrayList.isEmpty() ? "unknown" : CollectionsKt.m151091E0(arrayList, ".", null, null, 0, null, null, 62, null);
    }
}
