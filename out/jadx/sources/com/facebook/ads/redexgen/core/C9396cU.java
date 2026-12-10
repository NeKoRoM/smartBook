package com.facebook.ads.redexgen.core;

import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import okio.Utf8;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cU */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9396cU implements InterfaceC71160k, InterfaceC71200p {
    public static byte[] A0C;
    public static String[] A0D = {"axrzCdv0FVVdCRJ2G5bzsKW6gzdnjkd", "bTiRlDodVRVUvI5asAv5OrmPjdR2kQoL", "0F0kzsbgf", "9OhtkIX5JTQzZAf31yyS0L6RFdCICf7G", "a5UohLNEI7iVSyxaj4LiJgBVL6R7sy1L", "7foeJoxu0TAivWs2uWCvQbVxkZa0ERHH", "EHJaWrfXkxbvFmDXjSXoaOL8kiGJisUm", "EwwWMCMqNj"};
    public static final String A0E;
    public int A00;
    public C9384cI A01;
    public InterfaceC713514 A02;
    public C713615 A03;
    public InterfaceC8230JT A04;
    public List<C9007W7> A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public final C9237Zs A0A;
    public final String A0B;

    public static String A02(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0C, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 27);
            if (A0D[0].length() != 31) {
                throw new RuntimeException();
            }
            String[] strArr = A0D;
            strArr[4] = "ypXQoKhxcHRWJrqojmqi5sMtZ7xfThaX";
            strArr[6] = "2LOy6kLjroQDrfbojOuFHdbjLd88ORkx";
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A0C = new byte[]{55, Ascii.DC2, Ascii.ETB, 6, 2, 19, 4, 86, Ascii.ETB, Ascii.SUB, 4, 19, Ascii.ETB, Ascii.DC2, Ascii.f52489SI, 86, Ascii.SUB, Ascii.f52481EM, Ascii.ETB, Ascii.DC2, 19, Ascii.DC2, 86, Ascii.DC2, Ascii.ETB, 2, Ascii.ETB, 2, 45, 40, 34, 42, 97, 41, 32, 49, 49, 36, 47, 36, 37, 97, 46, 47, 97, 45, 46, 34, 42, 50, 34, 51, 36, 36, 47, 97, 32, 37, 87, 120, 125, 119, Ascii.DEL, 52, 120, 123, 115, 115, 113, 112, 119, 117, 120, 120, 113, 102, 64, 109, 100, 113, 46, 44, Utf8.REPLACEMENT_BYTE, 41, 46, 35, 57, 85, 87, 68, 82, 95, 88, 82, 114, 101, 50, 61, 56, 32, 49, 38, 49, 48, Ascii.f52493VT, 55, 56, 61, 55, Utf8.REPLACEMENT_BYTE, Ascii.f52493VT, 48, 49, 56, 53, 45, Ascii.f52493VT, 57, 39, Ascii.SYN, Ascii.f52482FF, 32, Ascii.f52483FS, Ascii.f52480CR, Ascii.SUB, Ascii.f52488RS, Ascii.f52493VT, Ascii.SYN, 9, Ascii.SUB, 32, Ascii.f52488RS, Ascii.f52482FF, 32, Ascii.f52483FS, Ascii.f52493VT, Ascii.f52488RS, 32, 9, 77, Ascii.DEL, 112, 101, 120, 103, 116, 36, 57, 54, 39, 36, Utf8.REPLACEMENT_BYTE, 56, 35, 106, 113, 118, 110, 106, 122, 86, 123, 10, Ascii.NAK, Ascii.f52481EM, Ascii.f52493VT};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 7 out of bounds for length 7
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private void A06(Map<String, String> map, Map<String, String> map2) {
        try {
            new Handler().postDelayed(new C9397cV(this, map2, A03(map)), this.A01.A07() * 1000);
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0122  */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 9 out of bounds for length 9
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final void A0M(Map<String, String> map) {
        boolean z2;
        if (A0R()) {
            if (C8187Im.A1w(this.A0A) && C8386M4.A03(map)) {
                Log.e(A0E, A02(27, 31, 90));
                return;
            }
            HashMap map2 = new HashMap();
            if (map != null) {
                map2.putAll(map);
            }
            if (this.A01.A0e()) {
                map2.put(A02(87, 7, 45), String.valueOf(A0E().A04()));
                map2.put(A02(80, 7, 86), String.valueOf(A0E().A03()));
            }
            map2.put(A02(70, 10, 15), AdPlacementType.NATIVE.name());
            map2.put(A02(154, 8, 4), this.A0B);
            if (this.A01.A0C() != null) {
                map2.put(A02(119, 21, 100), String.valueOf(this.A01.A0C().A17()));
                map2.put(A02(96, 23, 79), String.valueOf(this.A01.A0C().A0U()));
            }
            AbstractC71130h abstractC71130hA00 = C71140i.A00(this.A0A, this.A0A.A09(), this.A01.A6r(), this.A01.A0B(), map2, this.A01.A0C() != null ? this.A01.A0C().A1Q() : null);
            EnumC71120g enumC71120gA0C = EnumC71120g.A09;
            if (abstractC71130hA00 != null) {
                enumC71120gA0C = abstractC71130hA00.A0C();
            }
            if ((abstractC71130hA00 instanceof C8045GQ) || (abstractC71130hA00 instanceof C8059Gf)) {
                boolean zA0g = AbstractC8385M3.A0g(this.A0A, enumC71120gA0C, map2);
                String[] strArr = A0D;
                if (strArr[4].charAt(16) != strArr[6].charAt(16)) {
                    throw new RuntimeException();
                }
                A0D[5] = "kwfiBSqx7XAKe0021CxmCpt6QDry9hKe";
                if (zA0g) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            if (z2 || enumC71120gA0C == EnumC71120g.A06) {
                return;
            }
            AbstractC8332LC.A04(this.A0A, A02(58, 12, 15));
            if (this.A02 != null) {
                InterfaceC713514 interfaceC713514 = this.A02;
                String[] strArr2 = A0D;
                if (strArr2[4].charAt(16) != strArr2[6].charAt(16)) {
                    interfaceC713514.ACn(this);
                } else {
                    A0D[0] = "IDlncozxZ6Zb4pDO4gSYUoZYwzxF1Fi";
                    interfaceC713514.ACn(this);
                }
            }
        }
    }

    static {
        A04();
        A0E = C9396cU.class.getSimpleName();
    }

    public C9396cU(C9237Zs c9237Zs) {
        this(c9237Zs, new C9384cI());
    }

    public C9396cU(C9237Zs c9237Zs, C9384cI c9384cI) {
        this.A0B = UUID.randomUUID().toString();
        this.A00 = 200;
        this.A01 = c9384cI;
        this.A0A = c9237Zs;
    }

    private Map<String, String> A03(Map<String, String> map) {
        HashMap map2 = new HashMap();
        String strA02 = A02(162, 4, InterfaceC13347c3.d.b.f99513d);
        if (map.containsKey(strA02)) {
            map2.put(strA02, map.get(strA02));
        }
        String strA03 = A02(146, 8, 76);
        if (map.containsKey(strA03)) {
            map2.put(strA03, map.get(strA03));
        }
        return map2;
    }

    private void A05(C9384cI c9384cI) {
        if (!this.A06) {
            this.A01 = c9384cI;
            List<C9384cI> listA0c = this.A01.A0c();
            if (listA0c != null && listA0c.size() > 0) {
                int size = listA0c.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i3 = 0; i3 < size; i3++) {
                    C9396cU adapter = new C9396cU(this.A0A);
                    adapter.A05(listA0c.get(i3));
                    arrayList.add(new C9007W7(this.A0A, adapter, (C75818X) null, this.A04));
                }
                this.A05 = arrayList;
            }
            this.A06 = true;
            this.A07 = A07();
            return;
        }
        throw new IllegalStateException(A02(0, 27, InterfaceC13347c3.d.b.f99516g));
    }

    private boolean A07() {
        return (!(this.A01.A0e() || TextUtils.isEmpty(this.A01.A0V())) || (!TextUtils.isEmpty(this.A01.A0S()) && this.A01.A0e())) && (this.A01.A0F() != null || this.A01.A0e()) && (this.A01.A0E() != null || A82() == AdPlacementType.NATIVE_BANNER);
    }

    public final int A08() {
        return this.A01.A02();
    }

    public final int A09() {
        return this.A01.A05();
    }

    public final int A0A() {
        int iA06 = this.A01.A06();
        if (iA06 < 0 || iA06 > 100) {
            return 0;
        }
        return iA06;
    }

    public final int A0B() {
        return this.A00;
    }

    public final int A0C() {
        return this.A01.A08();
    }

    public final int A0D() {
        return this.A01.A09();
    }

    public final C9384cI A0E() {
        return this.A01;
    }

    public final InterfaceC713514 A0F() {
        return this.A02;
    }

    public final String A0G() {
        return this.A01.A0Y();
    }

    public final List<C9007W7> A0H() {
        if (!A0R()) {
            return null;
        }
        return this.A05;
    }

    public final void A0I() {
        if (!this.A09) {
            String strA0Z = A0E().A0Z();
            if (strA0Z != null) {
                InterfaceC8208J7 interfaceC8208J7A09 = this.A0A.A09();
                String[] strArr = A0D;
                if (strArr[1].charAt(25) != strArr[3].charAt(25)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0D;
                strArr2[4] = "MHNGbcOaMZIG61BxjY7eI95TuiNlx0Gr";
                strArr2[6] = "kvjKrlZQ6RBIZv1Jj5ESJw4vFB55PB3z";
                interfaceC8208J7A09.AEU(strA0Z);
            }
            this.A09 = true;
        }
    }

    public final void A0J() {
        if (this.A05 != null && !this.A05.isEmpty()) {
            Iterator<C9007W7> it = this.A05.iterator();
            while (it.hasNext()) {
                it.next().unregisterView();
            }
        }
    }

    public final void A0K(InterfaceC713514 interfaceC713514) {
        this.A02 = interfaceC713514;
    }

    public final void A0L(C9237Zs c9237Zs, InterfaceC713514 interfaceC713514, InterfaceC8208J7 interfaceC8208J7, C71871u c71871u, InterfaceC8230JT interfaceC8230JT) {
        int iA06;
        this.A02 = interfaceC713514;
        this.A04 = interfaceC8230JT;
        JSONObject jSONObjectA03 = c71871u.A03();
        C75818X c75818xA01 = c71871u.A01();
        if (c75818xA01 != null) {
            iA06 = c75818xA01.A06();
        } else {
            iA06 = 200;
        }
        this.A00 = iA06;
        A05(AbstractC713716.A00(c9237Zs, jSONObjectA03, AbstractC8351LV.A02(jSONObjectA03, A02(94, 2, 10))));
        if (AbstractC71170l.A06(c9237Zs, this, interfaceC8208J7)) {
            c9237Zs.A0E().A4g();
            interfaceC713514.ACr(this, C8242Jg.A00(AdErrorType.NO_FILL));
        } else {
            if (interfaceC713514 != null) {
                interfaceC713514.ACo(this);
            }
            this.A03 = new C713615(c9237Zs, this.A0B, this, interfaceC713514);
            this.A03.A02();
        }
    }

    public final void A0N(Map<String, String> extraData) {
        this.A0A.A09().A9w(this.A01.A6r(), extraData);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0035  */
    /* JADX WARN: Code duplicated, block: B:19:0x0040  */
    /* JADX WARN: Code duplicated, block: B:22:0x007a  */
    /* JADX WARN: Code duplicated, block: B:24:0x0082  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:31:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:34:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:36:0x0105  */
    public final void A0O(Map<String, String> map) {
        HashMap map2;
        boolean zA0U;
        String strA0X;
        String[] strArr;
        if (A0R() && !this.A08) {
            if (this.A02 != null) {
                InterfaceC713514 interfaceC713514 = this.A02;
                if (A0D[7].length() == 10) {
                    A0D[2] = "N1HzTzVNk";
                    interfaceC713514.ACp(this);
                    map2 = new HashMap();
                    if (map != null) {
                        map2.putAll(map);
                    }
                    if (this.A01.A0e()) {
                        map2.put(A02(87, 7, 45), String.valueOf(A0E().A04()));
                        map2.put(A02(80, 7, 86), String.valueOf(A0E().A03()));
                    }
                    if (TextUtils.isEmpty(A6r())) {
                        if (!this.A01.A0e()) {
                            this.A0A.A0E().A36();
                            strA0X = this.A01.A0X();
                            strArr = A0D;
                            if (strArr[1].charAt(25) == strArr[3].charAt(25)) {
                                String[] strArr2 = A0D;
                                strArr2[1] = "Q8Us8dZOubCsANiQB8YQBmsKLdjgWIPJ";
                                strArr2[3] = "Pg8pQUM49Vm5a0t7ebabBeivyd2Kgjff";
                                AbstractC72152M.A02(strA0X, AbstractC8360Le.A00(A02(IronSourceConstants.USING_CACHE_FOR_INIT_EVENT, 6, 10)));
                            }
                        }
                        this.A0A.A09().AA6(A6r(), map2);
                        C8303Kh.A00(this.A0A).A0E(AdPlacementType.NATIVE.toString(), A6r());
                        if (A0T()) {
                            A06(map, map2);
                        } else {
                            zA0U = A0U();
                            if (A0D[2].length() == 9) {
                                A0D[2] = "BGAjHSzJz";
                                if (zA0U) {
                                    A06(map, map2);
                                }
                            }
                        }
                        this.A08 = true;
                        return;
                    }
                    if (A0T()) {
                        zA0U = A0U();
                        if (A0D[2].length() == 9) {
                            A0D[2] = "BGAjHSzJz";
                            if (zA0U) {
                                A06(map, map2);
                            }
                        }
                    } else {
                        A06(map, map2);
                    }
                    this.A08 = true;
                    return;
                }
            } else {
                map2 = new HashMap();
                if (map != null) {
                    map2.putAll(map);
                }
                if (this.A01.A0e()) {
                    map2.put(A02(87, 7, 45), String.valueOf(A0E().A04()));
                    map2.put(A02(80, 7, 86), String.valueOf(A0E().A03()));
                }
                if (TextUtils.isEmpty(A6r())) {
                    if (!this.A01.A0e()) {
                        this.A0A.A0E().A36();
                        strA0X = this.A01.A0X();
                        strArr = A0D;
                        if (strArr[1].charAt(25) == strArr[3].charAt(25)) {
                            String[] strArr3 = A0D;
                            strArr3[1] = "Q8Us8dZOubCsANiQB8YQBmsKLdjgWIPJ";
                            strArr3[3] = "Pg8pQUM49Vm5a0t7ebabBeivyd2Kgjff";
                            AbstractC72152M.A02(strA0X, AbstractC8360Le.A00(A02(IronSourceConstants.USING_CACHE_FOR_INIT_EVENT, 6, 10)));
                        }
                    }
                    this.A0A.A09().AA6(A6r(), map2);
                    C8303Kh.A00(this.A0A).A0E(AdPlacementType.NATIVE.toString(), A6r());
                    if (A0T()) {
                        zA0U = A0U();
                        if (A0D[2].length() == 9) {
                            A0D[2] = "BGAjHSzJz";
                            if (zA0U) {
                                A06(map, map2);
                            }
                        }
                    } else {
                        A06(map, map2);
                    }
                    this.A08 = true;
                    return;
                }
                if (A0T()) {
                    zA0U = A0U();
                    if (A0D[2].length() == 9) {
                        A0D[2] = "BGAjHSzJz";
                        if (zA0U) {
                            A06(map, map2);
                        }
                    }
                } else {
                    A06(map, map2);
                }
                this.A08 = true;
                return;
            }
            throw new RuntimeException();
        }
    }

    public final boolean A0P() {
        return true;
    }

    public final boolean A0Q() {
        return A0R() && this.A01.A0B() != null;
    }

    public final boolean A0R() {
        return this.A06 && this.A07;
    }

    public final boolean A0S() {
        return this.A01.A0d();
    }

    public final boolean A0T() {
        return C8187Im.A1R(this.A0A) && A0R() && this.A01.A0f();
    }

    public final boolean A0U() {
        return C8187Im.A1R(this.A0A) && A0R() && this.A01.A0g();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC71160k
    public final String A6r() {
        return this.A01.A6r();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC71160k
    public final Collection<String> A7B() {
        return A0E().A7B();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC71160k
    public final EnumC71150j A7c() {
        return A0E().A7c();
    }

    public AdPlacementType A82() {
        return AdPlacementType.NATIVE;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC71200p
    public final boolean AH5() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC71200p
    public final void onDestroy() {
        if (this.A03 != null) {
            C713615 c713615 = this.A03;
            String[] strArr = A0D;
            if (strArr[4].charAt(16) != strArr[6].charAt(16)) {
                throw new RuntimeException();
            }
            A0D[7] = "xLZjaQWgus";
            c713615.A03();
        }
    }
}
