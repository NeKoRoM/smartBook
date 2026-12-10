package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.sync.SyncModifiableBundle;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.71 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C749671 implements InterfaceC8257Jw, InterfaceC8774SK {
    public static byte[] A0A;
    public static String[] A0B = {"IFN7jxPm5iUVHezzrmxS", "S0eu2eNSRgR", "zAFRaPaLH2briFok", "kmV", "0tQTfhSJ7", "pW9DdJxYDevwUXMYU", "23M9j", "tE9Nw4uJT9AR2sagm"};
    public final C75317j A00;
    public final InterfaceC754880 A01;
    public final InterfaceC8744Rq A02;
    public final InterfaceC8775SL A03;
    public final C8783ST A04;
    public final InterfaceC8784SU A05;
    public final String A06;
    public final Map<EnumC8770SG, C8260Jz> A09 = new HashMap();
    public final Map<EnumC8770SG, AbstractC750179> A08 = new HashMap();
    public final List<InterfaceC8788SY> A07 = new ArrayList();

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0A, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 21);
        }
        return new String(bArrCopyOfRange);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 13 out of bounds for length 13
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private void A04() throws Throwable {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        synchronized (this) {
            for (C8260Jz c8260Jz : this.A09.values()) {
                if (c8260Jz.A9b()) {
                    map.put(c8260Jz, EnumC8791Sb.A05);
                } else {
                    map.put(c8260Jz, EnumC8791Sb.A04);
                }
            }
            new AtomicReference();
            new AtomicReference();
            Iterator<AbstractC750179> it = this.A08.values().iterator();
            while (it.hasNext()) {
                it.next();
                InterfaceC8769SF interfaceC8769SF = null;
                if (interfaceC8769SF.A9b()) {
                    throw new NullPointerException(A01(349, 20, 51));
                }
            }
            Iterator<InterfaceC8788SY> it2 = this.A07.iterator();
            if (it2.hasNext()) {
                it2.next();
                throw new NullPointerException(A01(424, 22, 120));
            }
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        AtomicReference atomicReference = new AtomicReference();
        AtomicReference atomicReference2 = new AtomicReference();
        JSONObject jSONObjectA03 = A03(map, map2, map3, map4);
        String.format(Locale.US, A01(188, 33, 57), this.A06, jSONObjectA03.toString(2));
        this.A02.AET(this.A06, (A01(327, 8, 121) + URLEncoder.encode(jSONObjectA03.toString())).getBytes(), new C8254Jt(this, atomicReference, atomicReference2, countDownLatch));
        while (countDownLatch.getCount() > 0) {
            try {
                countDownLatch.await();
            } catch (InterruptedException unused) {
            }
        }
        synchronized (this) {
            if (atomicReference2.get() != null) {
                throw ((Throwable) atomicReference2.get());
            }
            Set<InterfaceC8787SX> setA02 = A02((JSONObject) atomicReference.get());
            HashMap map5 = new HashMap();
            HashMap map6 = new HashMap();
            Iterator<InterfaceC8787SX> it3 = setA02.iterator();
            while (it3.hasNext()) {
                it3.next().A3v(map5, map6);
            }
            this.A03.A66(A00((JSONObject) atomicReference.get()));
            Iterator<InterfaceC8788SY> it4 = this.A07.iterator();
            if (it4.hasNext()) {
                it4.next();
                throw new NullPointerException(A01(401, 23, 20));
            }
        }
    }

    public static void A05() {
        A0A = new byte[]{102, -81, -71, 102, -72, -85, -71, -70, -72, -81, -87, -70, -85, -86, 116, 102, -103, -79, -81, -74, -74, -81, -76, -83, 102, -71, -65, -76, -87, -43, 4, 4, -76, -3, 2, -76, -10, -11, -9, -1, -5, 6, 3, 9, 2, -8, -62, -67, -37, -24, -24, -23, -18, -102, -35, -20, -33, -37, -18, -33, -102, -19, -33, -20, -16, -33, -20, -102, -36, -17, -24, -34, -26, -33, -102, -15, -29, -18, -30, -102, -24, -23, -24, -89, -19, -33, -20, -16, -33, -20, -102, -23, -15, -24, -33, -34, -102, -36, -17, -24, -34, -26, -33, -102, -61, -66, 123, -104, -85, -104, 87, -89, -87, -90, -102, -100, -86, -86, -96, -91, -98, 87, -90, -89, -85, -96, -90, -91, 87, -118, -81, -73, -94, -83, -86, -91, 97, -77, -90, -89, -77, -90, -76, -87, 97, -75, -86, -82, -90, 123, 97, 102, -91, -34, -11, 7, -80, 3, -11, 2, 6, -11, 2, -67, -1, 7, -2, -11, -12, -80, -14, 5, -2, -12, -4, -11, -80, -13, 2, -11, -15, 4, -11, -12, -54, -80, -75, 3, -95, -57, -68, -79, -74, -64, -67, -68, -73, -56, -81, -62, -73, -67, -68, 110, -64, -77, -65, -61, -77, -63, -62, 110, -62, -67, 110, 115, -63, -120, 88, 115, -63, -34, 4, -7, -18, -13, -3, -6, -7, -12, 5, -20, -1, -12, -6, -7, -85, -3, -16, -2, -5, -6, -7, -2, -16, -59, -107, -80, -2, -43, -5, -16, -27, -22, -12, -15, -16, -21, -4, -29, -10, -21, -15, -16, -94, -12, -9, -16, -94, -24, -29, -21, -18, -25, -26, -67, -94, -24, -15, -12, -27, -21, -16, -23, -94, -21, -16, -94, -89, -26, -94, -11, -25, -27, -15, -16, -26, -11, -28, -9, -16, -26, -18, -25, -11, -61, -49, -50, -44, -59, -40, -44, 124, 121, -116, 121, -90, -87, -82, -89, -91, -78, -80, -78, -87, -82, -76, -2, -17, 7, -6, -3, -17, -14, -53, -116, Ascii.DEL, -128, -116, Ascii.DEL, -115, -126, -10, -23, -11, -7, -23, -9, -8, -70, -83, -71, -67, -79, -70, -83, -69, -101, -63, -74, -85, -119, -74, -84, -102, -83, -69, -83, -68, -69, -82, -68, -71, -72, -73, -68, -82, 0, -14, -1, 3, -14, -1, -36, 4, -5, -14, -15, -49, 2, -5, -15, -7, -14, -48, -1, -14, -18, 1, -14, -15, -100, -94, -105, -116, -111, -101, -104, -105, -110, -93, -118, -99, -110, -104, -105, 111, -110, -105, -110, -100, -111, -114, -115, 0, 6, -5, -16, -11, -1, -4, -5, -10, 7, -18, 1, -10, -4, -5, -32, 1, -18, -1, 1, -14, -15, -11, -30, -13, -24, -26, -11, -32, -13, -26, -25, -13, -26, -12, -23, -32, -12};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private synchronized void A08(Throwable th) {
        Iterator<InterfaceC8788SY> it = this.A07.iterator();
        if (it.hasNext()) {
            it.next();
            new HashMap();
            new HashMap();
            throw new NullPointerException(A01(401, 23, 20));
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 7 out of bounds for length 7
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.core.InterfaceC8257Jw
    public final synchronized InterfaceC8769SF A54(EnumC8770SG enumC8770SG) {
        if (enumC8770SG.A03() != EnumC8772SI.A04) {
            throw new IllegalArgumentException(A01(47, 59, 101));
        }
        if (this.A09.containsKey(enumC8770SG)) {
            return this.A09.get(enumC8770SG);
        }
        C8260Jz c8260Jz = new C8260Jz(enumC8770SG);
        this.A09.put(enumC8770SG, c8260Jz);
        Iterator<InterfaceC8788SY> it = this.A07.iterator();
        if (it.hasNext()) {
            it.next();
            throw new NullPointerException(A01(377, 24, 120));
        }
        String.format(Locale.US, A01(153, 35, 123), enumC8770SG);
        return c8260Jz;
    }

    static {
        A05();
    }

    public C749671(C75317j c75317j, InterfaceC754880 interfaceC754880, InterfaceC8744Rq interfaceC8744Rq, String str, InterfaceC8784SU interfaceC8784SU, C8783ST c8783st, InterfaceC8773SJ interfaceC8773SJ) {
        this.A00 = c75317j;
        this.A01 = interfaceC754880;
        this.A02 = interfaceC8744Rq;
        this.A06 = str;
        this.A05 = interfaceC8784SU;
        this.A04 = c8783st;
        this.A03 = interfaceC8773SJ.A4r(this);
    }

    public static int A00(JSONObject jSONObject) throws JSONException {
        int time = jSONObject.getJSONObject(A01(335, 7, 5)).getInt(A01(446, 16, 108));
        if (time > 0) {
            return time;
        }
        throw new JSONException(String.format(Locale.US, A01(TsExtractor.TS_STREAM_TYPE_AC3, 24, 44), Integer.valueOf(time)));
    }

    private Set<InterfaceC8787SX> A02(JSONObject jSONObject) throws JSONException {
        HashSet hashSet = new HashSet();
        JSONObject jSONObject2 = jSONObject.getJSONObject(A01(369, 8, 52));
        JSONObject data = jSONObject.getJSONObject(A01(298, 7, InterfaceC13347c3.d.b.f99516g));
        Iterator<C8260Jz> it = this.A09.values().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            String[] strArr = A0B;
            if (strArr[6].length() == strArr[0].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0B;
            strArr2[1] = "GiFNWD8Qhge";
            strArr2[3] = "8JT";
            if (zHasNext) {
                final C8260Jz next = it.next();
                switch (C8786SW.A01[EnumC8792Sc.A00(jSONObject2.getString(next.A7Y().A04())).ordinal()]) {
                    case 1:
                        final JSONObject fingerprint = data.getJSONObject(next.A7Y().A04()).getJSONObject(A01(312, 4, 3));
                        final JSONObject responseObject = data.getJSONObject(next.A7Y().A04()).optJSONObject(A01(316, 11, 43));
                        hashSet.add(new AbstractC8252Jr(next, fingerprint, responseObject) { // from class: com.facebook.ads.redexgen.X.76
                            public final JSONObject A00;
                            public final JSONObject A01;

                            {
                                EnumC8792Sc enumC8792Sc = EnumC8792Sc.A03;
                                this.A00 = fingerprint;
                                this.A01 = responseObject;
                            }

                            @Override // com.facebook.ads.redexgen.core.AbstractC8252Jr, com.facebook.ads.redexgen.core.InterfaceC8787SX
                            public final void A3v(Map<InterfaceC8769SF, EnumC8792Sc> map, Map<SyncModifiableBundle, EnumC8779SP> map2) {
                                super.A00.A03(this.A00, this.A01);
                                super.A3v(map, map2);
                            }
                        });
                        break;
                    case 2:
                        hashSet.add(new AbstractC8252Jr(next) { // from class: com.facebook.ads.redexgen.X.73
                            {
                                EnumC8792Sc enumC8792Sc = EnumC8792Sc.A04;
                            }
                        });
                        break;
                    default:
                        throw new AssertionError();
                }
            } else {
                Iterator<AbstractC750179> it2 = this.A08.values().iterator();
                while (it2.hasNext()) {
                    it2.next();
                    final AbstractC750179 abstractC750179 = null;
                    switch (C8786SW.A00[EnumC8779SP.A00(jSONObject2.getString(abstractC750179.A7Y().A04())).ordinal()]) {
                        case 1:
                            hashSet.add(new AbstractC8253Js(abstractC750179) { // from class: com.facebook.ads.redexgen.X.77
                                {
                                    EnumC8779SP enumC8779SP = EnumC8779SP.A03;
                                }
                            });
                            break;
                        case 2:
                            hashSet.add(new AbstractC8253Js(abstractC750179) { // from class: com.facebook.ads.redexgen.X.72
                                public static byte[] A00;

                                static {
                                    A01();
                                }

                                public static String A00(int i3, int i4, int i5) {
                                    byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
                                    for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
                                        bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 102);
                                    }
                                    return new String(bArrCopyOfRange);
                                }

                                public static void A01() {
                                    A00 = new byte[]{48, 34, 49, Ascii.f52489SI, 34, 46, 50, 38, 47, 34, 48, Ascii.DLE, 54, 43, 32};
                                }

                                {
                                    EnumC8779SP enumC8779SP = EnumC8779SP.A04;
                                }

                                @Override // com.facebook.ads.redexgen.core.AbstractC8253Js, com.facebook.ads.redexgen.core.InterfaceC8787SX
                                public final void A3v(Map<InterfaceC8769SF, EnumC8792Sc> map, Map<SyncModifiableBundle, EnumC8779SP> map2) {
                                    throw new NullPointerException(A00(0, 15, 87));
                                }
                            });
                            break;
                        default:
                            throw new AssertionError();
                    }
                }
                return hashSet;
            }
        }
    }

    private JSONObject A03(Map<InterfaceC8769SF, EnumC8791Sb> map, Map<SyncModifiableBundle, EnumC8778SO> map2, Map<SyncModifiableBundle, JSONObject> clientBundleData, Map<SyncModifiableBundle, JSONObject> clientBundleFingerprint) throws JSONException {
        String strA01;
        JSONObject syncRequest = new JSONObject();
        for (Map.Entry<InterfaceC8769SF, EnumC8791Sb> entry : map.entrySet()) {
            syncRequest.put(entry.getKey().A7Y().A04(), entry.getValue().A03());
        }
        for (Map.Entry<SyncModifiableBundle, EnumC8778SO> entry2 : map2.entrySet()) {
            entry2.getKey();
            InterfaceC8769SF interfaceC8769SF = null;
            String strA04 = interfaceC8769SF.A7Y().A04();
            String strA03 = entry2.getValue().A03();
            String[] strArr = A0B;
            if (strArr[1].length() == strArr[3].length()) {
                throw new RuntimeException();
            }
            A0B[4] = "GjL9vB6wh";
            syncRequest.put(strA04, strA03);
        }
        JSONObject jSONObject = new JSONObject();
        Iterator<Map.Entry<InterfaceC8769SF, EnumC8791Sb>> it = map.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            strA01 = A01(316, 11, 43);
            if (!zHasNext) {
                break;
            }
            Map.Entry<InterfaceC8769SF, EnumC8791Sb> next = it.next();
            if (next.getValue() == EnumC8791Sb.A05) {
                JSONObject updateData = new JSONObject();
                InterfaceC8769SF key = next.getKey();
                jSONObject.put(key.A7Y().A04(), updateData);
                if (next.getKey().A7Y().A05()) {
                    JSONObject request = key.A7T();
                    updateData.put(strA01, request);
                } else {
                    updateData.put(strA01, JSONObject.NULL);
                }
                EnumC8770SG enumC8770SGA7Y = key.A7Y();
                String[] strArr2 = A0B;
                if (strArr2[7].length() != strArr2[2].length()) {
                    String[] strArr3 = A0B;
                    strArr3[1] = "cfjTgROdu8b";
                    strArr3[3] = "qIs";
                    jSONObject.put(enumC8770SGA7Y.A04(), updateData);
                } else {
                    A0B[4] = "vaTQWmMwm";
                    jSONObject.put(enumC8770SGA7Y.A04(), updateData);
                }
            }
        }
        for (Map.Entry<SyncModifiableBundle, EnumC8778SO> entry3 : map2.entrySet()) {
            JSONObject updateData2 = new JSONObject();
            InterfaceC8769SF key2 = entry3.getKey();
            JSONObject request2 = clientBundleFingerprint.get(entry3.getKey());
            updateData2.put(strA01, request2);
            if (entry3.getValue() == EnumC8778SO.A05) {
                String strA02 = A01(312, 4, 3);
                JSONObject request3 = clientBundleData.get(key2);
                updateData2.put(strA02, request3);
                jSONObject.put(key2.A7Y().A04(), updateData2);
            } else {
                jSONObject.put(key2.A7Y().A04(), updateData2);
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry<String, String> entry4 : this.A05.A7L().entrySet()) {
            if (entry4.getValue() != null) {
                jSONObject2.put(entry4.getKey(), entry4.getValue());
            }
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(A01(342, 7, InterfaceC13347c3.d.b.f99518i), syncRequest);
        jSONObject3.put(A01(298, 7, InterfaceC13347c3.d.b.f99516g), jSONObject);
        jSONObject3.put(A01(305, 7, 75), jSONObject2);
        return jSONObject3;
    }

    public static void A06(String str, AtomicReference<JSONObject> atomicReference, AtomicReference<Throwable> atomicReference2) {
        String.format(Locale.US, A01(221, 28, 118), str);
        try {
            atomicReference.set((JSONObject) new JSONTokener(str).nextValue());
        } catch (ClassCastException | JSONException e3) {
            atomicReference2.set(e3);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8257Jw, com.facebook.ads.redexgen.core.InterfaceC75377p
    public final void A68() {
        this.A03.A67();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8774SK
    public final void AFt() {
        if (this.A01.A9e()) {
            String str = A01(106, 23, 34) + this.A01.A76().A07() + A01(0, 29, 49);
            A08(new C8790Sa());
            return;
        }
        try {
            if (!C8187Im.A1x(this.A00) || this.A00.A03().A9T()) {
                A04();
                return;
            }
            throw new IllegalStateException(A01(29, 18, 127));
        } catch (Throwable th) {
            String.format(Locale.US, A01(249, 49, InterfaceC13347c3.d.b.f99516g), Integer.valueOf(this.A04.A01()));
            A08(th);
            this.A03.A66(this.A04.A01());
        }
    }
}
