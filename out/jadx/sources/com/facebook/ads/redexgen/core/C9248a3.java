package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.api.BuildConfigApi;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.a3 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9248a3 implements InterfaceC744769 {
    public static byte[] A03;
    public static String[] A04 = {"1hpByTARN6eOnQ", "46DvCO0dFj9d90pc7Bl3Va1pW3afVu0G", "LtfSHnVMNf9jD1VPw2QJdb6akNXb3KRw", "UXeRQ2HNaneiXsHAoGvRBzblNiVPPyfq", "WcHPi3i27m6LdaHLnkH9ENRpFxyJu3g8", "FTcDokCppzFM6olvGfJVNXVubstDZ8VZ", "v3Z7C81p3UBYKX6nY0MAEeka3DNz7RKw", "vwYfKziuTy1RLYscQHjTEDI4uYjWuvBq"};
    public final InterfaceC8769SF A01;
    public Set<InterfaceC74506C> A00 = new HashSet();
    public final List<InterfaceC74496B> A02 = new ArrayList();

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 81);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A03 = new byte[]{75, 75, 78, Ascii.CAN, 81, 75, 78, Ascii.CAN, 39, 53, 53, 35, 50, 53};
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 10 out of bounds for length 8
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public synchronized void A03() {
        if (!this.A01.A9b()) {
            BuildConfigApi.isDebug();
            return;
        }
        Set<InterfaceC74506C> setA01 = A01(this.A01.A75());
        if (!this.A00.equals(setA01) && setA01 != null) {
            this.A00 = setA01;
            Iterator<InterfaceC74496B> it = this.A02.iterator();
            while (it.hasNext()) {
                it.next().A3z();
            }
        }
        if (BuildConfigApi.isDebug()) {
            for (InterfaceC74506C interfaceC74506C : this.A00) {
                String.format(Locale.US, A00(0, 8, 58), interfaceC74506C.A8b(), interfaceC74506C.getUrl());
            }
        }
    }

    static {
        A02();
    }

    public C9248a3(InterfaceC8257Jw interfaceC8257Jw) {
        this.A01 = interfaceC8257Jw.A54(EnumC8770SG.A0B);
        this.A01.A3n(new C9249a4(this));
        A03();
    }

    public static Set<InterfaceC74506C> A01(JSONObject jSONObject) {
        C9247a2 c9247a2A00;
        HashSet hashSet = new HashSet();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(A00(8, 6, 23));
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        int i3 = 0;
        while (true) {
            int i4 = jSONArrayOptJSONArray.length();
            if (A04[2].charAt(7) != 'M') {
                throw new RuntimeException();
            }
            A04[0] = "HjevAVNXdTQxpc55Yqf8Zim5Y";
            if (i3 < i4) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i3);
                if (jSONObjectOptJSONObject == null || (c9247a2A00 = C9247a2.A00(jSONObjectOptJSONObject)) == null) {
                    return null;
                }
                hashSet.add(c9247a2A00);
                i3++;
            } else {
                return hashSet;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC744769
    public final void A3l(InterfaceC74496B interfaceC74496B) {
        this.A02.add(interfaceC74496B);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC744769
    public final synchronized Set<InterfaceC74506C> A6Q() {
        return new HashSet(this.A00);
    }
}
