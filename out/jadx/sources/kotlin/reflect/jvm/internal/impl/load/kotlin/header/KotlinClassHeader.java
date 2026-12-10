package kotlin.reflect.jvm.internal.impl.load.kotlin.header;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;

/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class KotlinClassHeader {

    /* JADX INFO: renamed from: a */
    private final Kind f177956a;

    /* JADX INFO: renamed from: b */
    private final JvmMetadataVersion f177957b;

    /* JADX INFO: renamed from: c */
    private final String[] f177958c;

    /* JADX INFO: renamed from: d */
    private final String[] f177959d;

    /* JADX INFO: renamed from: e */
    private final String[] f177960e;

    /* JADX INFO: renamed from: f */
    private final String f177961f;

    /* JADX INFO: renamed from: g */
    private final int f177962g;

    /* JADX INFO: renamed from: h */
    private final String f177963h;

    /* JADX INFO: renamed from: i */
    private final byte[] f177964i;

    /* JADX INFO: loaded from: classes.dex */
    @SourceDebugExtension
    public enum Kind {
        UNKNOWN(0),
        CLASS(1),
        FILE_FACADE(2),
        SYNTHETIC_CLASS(3),
        MULTIFILE_CLASS(4),
        MULTIFILE_CLASS_PART(5);


        /* JADX INFO: renamed from: c */
        public static final Companion f177965c = new Companion(null);

        /* JADX INFO: renamed from: d */
        private static final Map f177966d;

        /* JADX INFO: renamed from: b */
        private final int f177974b;

        /* JADX INFO: loaded from: classes11.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final Kind m154248a(int i3) {
                Kind kind = (Kind) Kind.f177966d.get(Integer.valueOf(i3));
                return kind == null ? Kind.UNKNOWN : kind;
            }
        }

        static {
            Kind[] kindArrValues = values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(kindArrValues.length), 16));
            for (Kind kind : kindArrValues) {
                linkedHashMap.put(Integer.valueOf(kind.f177974b), kind);
            }
            f177966d = linkedHashMap;
        }

        Kind(int i3) {
            this.f177974b = i3;
        }

        /* JADX INFO: renamed from: c */
        public static final Kind m154247c(int i3) {
            return f177965c.m154248a(i3);
        }
    }

    public KotlinClassHeader(Kind kind, JvmMetadataVersion metadataVersion, String[] strArr, String[] strArr2, String[] strArr3, String str, int i3, String str2, byte[] bArr) {
        Intrinsics.m151744j(kind, "kind");
        Intrinsics.m151744j(metadataVersion, "metadataVersion");
        this.f177956a = kind;
        this.f177957b = metadataVersion;
        this.f177958c = strArr;
        this.f177959d = strArr2;
        this.f177960e = strArr3;
        this.f177961f = str;
        this.f177962g = i3;
        this.f177963h = str2;
        this.f177964i = bArr;
    }

    /* JADX INFO: renamed from: h */
    private final boolean m154234h(int i3, int i4) {
        return (i3 & i4) != 0;
    }

    /* JADX INFO: renamed from: a */
    public final String[] m154235a() {
        return this.f177958c;
    }

    /* JADX INFO: renamed from: b */
    public final String[] m154236b() {
        return this.f177959d;
    }

    /* JADX INFO: renamed from: c */
    public final Kind m154237c() {
        return this.f177956a;
    }

    /* JADX INFO: renamed from: d */
    public final JvmMetadataVersion m154238d() {
        return this.f177957b;
    }

    /* JADX INFO: renamed from: e */
    public final String m154239e() {
        String str = this.f177961f;
        if (this.f177956a == Kind.MULTIFILE_CLASS_PART) {
            return str;
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final List m154240f() {
        String[] strArr = this.f177958c;
        if (this.f177956a != Kind.MULTIFILE_CLASS) {
            strArr = null;
        }
        List listG = strArr != null ? ArraysKt.m150870g(strArr) : null;
        return listG == null ? CollectionsKt.m151042n() : listG;
    }

    /* JADX INFO: renamed from: g */
    public final String[] m154241g() {
        return this.f177960e;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m154242i() {
        return m154234h(this.f177962g, 2);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m154243j() {
        return m154234h(this.f177962g, 64) && !m154234h(this.f177962g, 32);
    }

    /* JADX INFO: renamed from: k */
    public final boolean m154244k() {
        return m154234h(this.f177962g, 16) && !m154234h(this.f177962g, 32);
    }

    public String toString() {
        return this.f177956a + " version=" + this.f177957b;
    }
}
