package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class DescriptorKindFilter {

    /* JADX INFO: renamed from: c */
    public static final Companion f179309c;

    /* JADX INFO: renamed from: d */
    private static int f179310d;

    /* JADX INFO: renamed from: e */
    private static final int f179311e;

    /* JADX INFO: renamed from: f */
    private static final int f179312f;

    /* JADX INFO: renamed from: g */
    private static final int f179313g;

    /* JADX INFO: renamed from: h */
    private static final int f179314h;

    /* JADX INFO: renamed from: i */
    private static final int f179315i;

    /* JADX INFO: renamed from: j */
    private static final int f179316j;

    /* JADX INFO: renamed from: k */
    private static final int f179317k;

    /* JADX INFO: renamed from: l */
    private static final int f179318l;

    /* JADX INFO: renamed from: m */
    private static final int f179319m;

    /* JADX INFO: renamed from: n */
    private static final int f179320n;

    /* JADX INFO: renamed from: o */
    public static final DescriptorKindFilter f179321o;

    /* JADX INFO: renamed from: p */
    public static final DescriptorKindFilter f179322p;

    /* JADX INFO: renamed from: q */
    public static final DescriptorKindFilter f179323q;

    /* JADX INFO: renamed from: r */
    public static final DescriptorKindFilter f179324r;

    /* JADX INFO: renamed from: s */
    public static final DescriptorKindFilter f179325s;

    /* JADX INFO: renamed from: t */
    public static final DescriptorKindFilter f179326t;

    /* JADX INFO: renamed from: u */
    public static final DescriptorKindFilter f179327u;

    /* JADX INFO: renamed from: v */
    public static final DescriptorKindFilter f179328v;

    /* JADX INFO: renamed from: w */
    public static final DescriptorKindFilter f179329w;

    /* JADX INFO: renamed from: x */
    public static final DescriptorKindFilter f179330x;

    /* JADX INFO: renamed from: y */
    private static final List f179331y;

    /* JADX INFO: renamed from: z */
    private static final List f179332z;

    /* JADX INFO: renamed from: a */
    private final List f179333a;

    /* JADX INFO: renamed from: b */
    private final int f179334b;

    /* JADX INFO: loaded from: classes11.dex */
    @SourceDebugExtension
    public static final class Companion {

        /* JADX INFO: loaded from: classes7.dex */
        private static final class MaskToName {

            /* JADX INFO: renamed from: a */
            private final int f179335a;

            /* JADX INFO: renamed from: b */
            private final String f179336b;

            public MaskToName(int i3, String name) {
                Intrinsics.m151744j(name, "name");
                this.f179335a = i3;
                this.f179336b = name;
            }

            /* JADX INFO: renamed from: a */
            public final int m156700a() {
                return this.f179335a;
            }

            /* JADX INFO: renamed from: b */
            public final String m156701b() {
                return this.f179336b;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j */
        public final int m156691j() {
            int i3 = DescriptorKindFilter.f179310d;
            DescriptorKindFilter.f179310d <<= 1;
            return i3;
        }

        /* JADX INFO: renamed from: b */
        public final int m156692b() {
            return DescriptorKindFilter.f179317k;
        }

        /* JADX INFO: renamed from: c */
        public final int m156693c() {
            return DescriptorKindFilter.f179318l;
        }

        /* JADX INFO: renamed from: d */
        public final int m156694d() {
            return DescriptorKindFilter.f179315i;
        }

        /* JADX INFO: renamed from: e */
        public final int m156695e() {
            return DescriptorKindFilter.f179311e;
        }

        /* JADX INFO: renamed from: f */
        public final int m156696f() {
            return DescriptorKindFilter.f179314h;
        }

        /* JADX INFO: renamed from: g */
        public final int m156697g() {
            return DescriptorKindFilter.f179312f;
        }

        /* JADX INFO: renamed from: h */
        public final int m156698h() {
            return DescriptorKindFilter.f179313g;
        }

        /* JADX INFO: renamed from: i */
        public final int m156699i() {
            return DescriptorKindFilter.f179316j;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Companion.MaskToName maskToName;
        Companion.MaskToName maskToName2;
        Companion companion = new Companion(null);
        f179309c = companion;
        f179310d = 1;
        int iM156691j = companion.m156691j();
        f179311e = iM156691j;
        int iM156691j2 = companion.m156691j();
        f179312f = iM156691j2;
        int iM156691j3 = companion.m156691j();
        f179313g = iM156691j3;
        int iM156691j4 = companion.m156691j();
        f179314h = iM156691j4;
        int iM156691j5 = companion.m156691j();
        f179315i = iM156691j5;
        int iM156691j6 = companion.m156691j();
        f179316j = iM156691j6;
        int iM156691j7 = companion.m156691j() - 1;
        f179317k = iM156691j7;
        int i3 = iM156691j | iM156691j2 | iM156691j3;
        f179318l = i3;
        int i4 = iM156691j2 | iM156691j5 | iM156691j6;
        f179319m = i4;
        int i5 = iM156691j5 | iM156691j6;
        f179320n = i5;
        int i6 = 2;
        f179321o = new DescriptorKindFilter(iM156691j7, 0 == true ? 1 : 0, i6, 0 == true ? 1 : 0);
        f179322p = new DescriptorKindFilter(i5, 0 == true ? 1 : 0, i6, 0 == true ? 1 : 0);
        f179323q = new DescriptorKindFilter(iM156691j, 0 == true ? 1 : 0, i6, 0 == true ? 1 : 0);
        f179324r = new DescriptorKindFilter(iM156691j2, 0 == true ? 1 : 0, i6, 0 == true ? 1 : 0);
        f179325s = new DescriptorKindFilter(iM156691j3, 0 == true ? 1 : 0, i6, 0 == true ? 1 : 0);
        f179326t = new DescriptorKindFilter(i3, 0 == true ? 1 : 0, i6, 0 == true ? 1 : 0);
        f179327u = new DescriptorKindFilter(iM156691j4, 0 == true ? 1 : 0, i6, 0 == true ? 1 : 0);
        f179328v = new DescriptorKindFilter(iM156691j5, 0 == true ? 1 : 0, i6, 0 == true ? 1 : 0);
        f179329w = new DescriptorKindFilter(iM156691j6, 0 == true ? 1 : 0, i6, 0 == true ? 1 : 0);
        f179330x = new DescriptorKindFilter(i4, 0 == true ? 1 : 0, i6, 0 == true ? 1 : 0);
        Field[] fields = DescriptorKindFilter.class.getFields();
        Intrinsics.m151743i(fields, "T::class.java.fields");
        ArrayList<Field> arrayList = new ArrayList();
        for (Field field : fields) {
            if (Modifier.isStatic(field.getModifiers())) {
                arrayList.add(field);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Field field2 : arrayList) {
            Object obj = field2.get(null);
            DescriptorKindFilter descriptorKindFilter = obj instanceof DescriptorKindFilter ? (DescriptorKindFilter) obj : null;
            if (descriptorKindFilter != null) {
                int i7 = descriptorKindFilter.f179334b;
                String name = field2.getName();
                Intrinsics.m151743i(name, "field.name");
                maskToName2 = new Companion.MaskToName(i7, name);
            } else {
                maskToName2 = null;
            }
            if (maskToName2 != null) {
                arrayList2.add(maskToName2);
            }
        }
        f179331y = arrayList2;
        Field[] fields2 = DescriptorKindFilter.class.getFields();
        Intrinsics.m151743i(fields2, "T::class.java.fields");
        ArrayList arrayList3 = new ArrayList();
        for (Field field3 : fields2) {
            if (Modifier.isStatic(field3.getModifiers())) {
                arrayList3.add(field3);
            }
        }
        ArrayList<Field> arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (Intrinsics.m151739e(((Field) obj2).getType(), Integer.TYPE)) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Field field4 : arrayList4) {
            Object obj3 = field4.get(null);
            Intrinsics.m151742h(obj3, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj3).intValue();
            if (iIntValue == ((-iIntValue) & iIntValue)) {
                String name2 = field4.getName();
                Intrinsics.m151743i(name2, "field.name");
                maskToName = new Companion.MaskToName(iIntValue, name2);
            } else {
                maskToName = null;
            }
            if (maskToName != null) {
                arrayList5.add(maskToName);
            }
        }
        f179332z = arrayList5;
    }

    public DescriptorKindFilter(int i3, List excludes) {
        Intrinsics.m151744j(excludes, "excludes");
        this.f179333a = excludes;
        Iterator it = excludes.iterator();
        while (it.hasNext()) {
            i3 &= ~((DescriptorKindExclude) it.next()).mo156675a();
        }
        this.f179334b = i3;
    }

    public /* synthetic */ DescriptorKindFilter(int i3, List list, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i3, (i4 & 2) != 0 ? CollectionsKt.m151042n() : list);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m156686a(int i3) {
        return (i3 & this.f179334b) != 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.m151739e(DescriptorKindFilter.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.DescriptorKindFilter");
        DescriptorKindFilter descriptorKindFilter = (DescriptorKindFilter) obj;
        return Intrinsics.m151739e(this.f179333a, descriptorKindFilter.f179333a) && this.f179334b == descriptorKindFilter.f179334b;
    }

    public int hashCode() {
        return (this.f179333a.hashCode() * 31) + this.f179334b;
    }

    /* JADX INFO: renamed from: l */
    public final List m156687l() {
        return this.f179333a;
    }

    /* JADX INFO: renamed from: m */
    public final int m156688m() {
        return this.f179334b;
    }

    /* JADX INFO: renamed from: n */
    public final DescriptorKindFilter m156689n(int i3) {
        int i4 = i3 & this.f179334b;
        if (i4 == 0) {
            return null;
        }
        return new DescriptorKindFilter(i4, this.f179333a);
    }

    public String toString() {
        Object next;
        Iterator it = f179331y.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Companion.MaskToName) next).m156700a() != this.f179334b);
        Companion.MaskToName maskToName = (Companion.MaskToName) next;
        String strM156701b = maskToName != null ? maskToName.m156701b() : null;
        if (strM156701b == null) {
            List<Companion.MaskToName> list = f179332z;
            ArrayList arrayList = new ArrayList();
            for (Companion.MaskToName maskToName2 : list) {
                String strM156701b2 = m156686a(maskToName2.m156700a()) ? maskToName2.m156701b() : null;
                if (strM156701b2 != null) {
                    arrayList.add(strM156701b2);
                }
            }
            strM156701b = CollectionsKt.m151091E0(arrayList, " | ", null, null, 0, null, null, 62, null);
        }
        return "DescriptorKindFilter(" + strM156701b + ", " + this.f179333a + ')';
    }
}
