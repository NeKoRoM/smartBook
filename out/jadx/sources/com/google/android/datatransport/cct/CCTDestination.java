package com.google.android.datatransport.cct;

import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.runtime.EncodedDestination;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class CCTDestination implements EncodedDestination {

    /* JADX INFO: renamed from: c */
    static final String f72742c;

    /* JADX INFO: renamed from: d */
    static final String f72743d;

    /* JADX INFO: renamed from: e */
    private static final String f72744e;

    /* JADX INFO: renamed from: f */
    private static final Set f72745f;

    /* JADX INFO: renamed from: g */
    public static final CCTDestination f72746g;

    /* JADX INFO: renamed from: h */
    public static final CCTDestination f72747h;

    /* JADX INFO: renamed from: a */
    private final String f72748a;

    /* JADX INFO: renamed from: b */
    private final String f72749b;

    static {
        String strM66617a = StringMerger.m66617a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f72742c = strM66617a;
        String strM66617a2 = StringMerger.m66617a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        f72743d = strM66617a2;
        String strM66617a3 = StringMerger.m66617a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f72744e = strM66617a3;
        f72745f = Collections.unmodifiableSet(new HashSet(Arrays.asList(Encoding.m66585b("proto"), Encoding.m66585b("json"))));
        f72746g = new CCTDestination(strM66617a, null);
        f72747h = new CCTDestination(strM66617a2, strM66617a3);
    }

    public CCTDestination(String str, String str2) {
        this.f72748a = str;
        this.f72749b = str2;
    }

    /* JADX INFO: renamed from: c */
    public static CCTDestination m66596c(byte[] bArr) {
        String str = new String(bArr, Charset.forName(C16907C.UTF8_NAME));
        if (!str.startsWith("1$")) {
            throw new IllegalArgumentException("Version marker missing from extras");
        }
        String[] strArrSplit = str.substring(2).split(Pattern.quote("\\"), 2);
        if (strArrSplit.length != 2) {
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        String str2 = strArrSplit[0];
        if (str2.isEmpty()) {
            throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            str3 = null;
        }
        return new CCTDestination(str2, str3);
    }

    @Override // com.google.android.datatransport.runtime.EncodedDestination
    /* JADX INFO: renamed from: a */
    public Set mo66597a() {
        return f72745f;
    }

    /* JADX INFO: renamed from: b */
    public byte[] m66598b() {
        String str = this.f72749b;
        if (str == null && this.f72748a == null) {
            return null;
        }
        String str2 = this.f72748a;
        if (str == null) {
            str = "";
        }
        return String.format("%s%s%s%s", "1$", str2, "\\", str).getBytes(Charset.forName(C16907C.UTF8_NAME));
    }

    /* JADX INFO: renamed from: d */
    public String m66599d() {
        return this.f72749b;
    }

    /* JADX INFO: renamed from: e */
    public String m66600e() {
        return this.f72748a;
    }

    @Override // com.google.android.datatransport.runtime.Destination
    public byte[] getExtras() {
        return m66598b();
    }

    @Override // com.google.android.datatransport.runtime.Destination
    public String getName() {
        return "cct";
    }
}
