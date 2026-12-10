package io.ktor.network.tls;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\b\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0007R\u0017\u0010\u0017\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, m150671d2 = {"Lio/ktor/network/tls/OID;", "", "", "identifier", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "g", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "[I", "getAsArray", "()[I", "asArray", "c", "Companion", "ktor-network-tls"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class OID {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d */
    private static final OID f168691d = new OID("2.5.4.10");

    /* JADX INFO: renamed from: e */
    private static final OID f168692e = new OID("2.5.4.11");

    /* JADX INFO: renamed from: f */
    private static final OID f168693f = new OID("2.5.4.6");

    /* JADX INFO: renamed from: g */
    private static final OID f168694g = new OID("2.5.4.3");

    /* JADX INFO: renamed from: h */
    private static final OID f168695h = new OID("2.5.29.17");

    /* JADX INFO: renamed from: i */
    private static final OID f168696i = new OID("2.5.29.19");

    /* JADX INFO: renamed from: j */
    private static final OID f168697j = new OID("2.5.29.15");

    /* JADX INFO: renamed from: k */
    private static final OID f168698k = new OID("2.5.29.37");

    /* JADX INFO: renamed from: l */
    private static final OID f168699l = new OID("1.3.6.1.5.5.7.3.1");

    /* JADX INFO: renamed from: m */
    private static final OID f168700m = new OID("1.3.6.1.5.5.7.3.2");

    /* JADX INFO: renamed from: n */
    private static final OID f168701n = new OID("1 2 840 113549 1 1 1");

    /* JADX INFO: renamed from: o */
    private static final OID f168702o = new OID("1.2.840.10045.2.1");

    /* JADX INFO: renamed from: p */
    private static final OID f168703p = new OID("1.2.840.10045.4.3.3");

    /* JADX INFO: renamed from: q */
    private static final OID f168704q = new OID("1.2.840.10045.4.3.2");

    /* JADX INFO: renamed from: r */
    private static final OID f168705r = new OID("1.2.840.113549.1.1.13");

    /* JADX INFO: renamed from: s */
    private static final OID f168706s = new OID("1.2.840.113549.1.1.12");

    /* JADX INFO: renamed from: t */
    private static final OID f168707t = new OID("1.2.840.113549.1.1.11");

    /* JADX INFO: renamed from: u */
    private static final OID f168708u = new OID("1.2.840.113549.1.1.5");

    /* JADX INFO: renamed from: v */
    private static final OID f168709v = new OID("1.2.840.10045.3.1.7");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String identifier;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int[] asArray;

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m150671d2 = {"Lio/ktor/network/tls/OID$Companion;", "", "<init>", "()V", "Lio/ktor/network/tls/OID;", "ECDSAwithSHA384Encryption", "Lio/ktor/network/tls/OID;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lio/ktor/network/tls/OID;", "ECDSAwithSHA256Encryption", "a", "RSAwithSHA512Encryption", "f", "RSAwithSHA384Encryption", "e", "RSAwithSHA256Encryption", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "RSAwithSHA1Encryption", "c", "ktor-network-tls"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final OID m147810a() {
            return OID.f168704q;
        }

        /* JADX INFO: renamed from: b */
        public final OID m147811b() {
            return OID.f168703p;
        }

        /* JADX INFO: renamed from: c */
        public final OID m147812c() {
            return OID.f168708u;
        }

        /* JADX INFO: renamed from: d */
        public final OID m147813d() {
            return OID.f168707t;
        }

        /* JADX INFO: renamed from: e */
        public final OID m147814e() {
            return OID.f168706s;
        }

        /* JADX INFO: renamed from: f */
        public final OID m147815f() {
            return OID.f168705r;
        }
    }

    public OID(String identifier) {
        Intrinsics.m151744j(identifier, "identifier");
        this.identifier = identifier;
        List listO0 = StringsKt.m157995O0(identifier, new String[]{".", " "}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listO0, 10));
        Iterator it = listO0.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(Integer.parseInt(StringsKt.m158044o1((String) it.next()).toString())));
        }
        this.asArray = CollectionsKt.m151135n1(arrayList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OID) && Intrinsics.m151739e(this.identifier, ((OID) other).identifier);
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getIdentifier() {
        return this.identifier;
    }

    public int hashCode() {
        return this.identifier.hashCode();
    }

    public String toString() {
        return "OID(identifier=" + this.identifier + ')';
    }
}
