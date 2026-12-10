package com.facebook.ads.redexgen.core;

import android.content.Intent;
import android.os.Build;
import android.widget.RelativeLayout;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import io.appmetrica.analytics.BuildConfig;
import java.util.Arrays;
import okhttp3.internal.p420ws.WebSocketProtocol;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5V */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C74075V {
    public static byte[] A04;
    public static String[] A05 = {"MJXAzUwyiLvMzZCrP1QJf8uMs9b", "sHuNTXgsBnW3HGqskl7KH5QkikNWpABj", "q8u9vKEVkpk3dMxroB1EFzM5kwDKfJOq", "eyGwnlQBA4bCraIcft5FxvFgN7f8TC5N", "FmmRYKiwjJl3dX1FB2pV6kIWJpsNLC6h", "flBitaWG3wpDSjkerYNuTkR3r5UhRox3", "xkUQOvOGGj42jMnQjSDdoLzQvdQiYUba", "XqZ9VL6XKZ5Y"};
    public final Intent A00;
    public final C74025Q A01;
    public final C9237Zs A02;
    public final InterfaceC8208J7 A03;

    public static String A0K(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 59);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0L() {
        A04 = new byte[]{99, Ascii.DEL, 4, 1, 58, 1, 4, 17, 4, 58, 7, Ascii.DLE, Ascii.f52493VT, 1, 9, 0, 43, 41, 36, 36, 45, 58, Ascii.f52483FS, 49, 56, 45, 119, 124, 117, 125, 122, 113, 112, 85, 112, 80, 117, 96, 117, 86, 97, 122, 112, 120, 113, 35, 44, 41, 49, 32, 55, 32, 33, Ascii.SUB, 38, 41, 44, 38, 46, Ascii.SUB, 33, 32, 41, 36, 60, Ascii.SUB, 40, 54, 124, 115, 102, 123, 100, 119, 83, 118, 86, 115, 102, 115, 80, 103, 124, 118, 126, 119, 104, Ascii.DEL, 109, 123, 104, 126, Ascii.DEL, 126, 76, 115, 126, Ascii.DEL, 117, 91, 126, 94, 123, 110, 123, 88, 111, 116, 126, 118, Ascii.DEL, 36, 59, 54, 55, 61, Ascii.f52480CR, 38, 59, Utf8.REPLACEMENT_BYTE, 55, Ascii.f52480CR, 34, 61, 62, 62, 59, 60, 53, Ascii.f52480CR, 59, 60, 38, 55, 32, 36, 51, 62};
    }

    static {
        A0L();
    }

    public C74075V(C74025Q c74025q, Intent intent, InterfaceC8208J7 interfaceC8208J7, C9237Zs c9237Zs) {
        this.A01 = c74025q;
        this.A00 = intent;
        this.A03 = interfaceC8208J7;
        this.A02 = c9237Zs;
    }

    private AbstractC9379cD A00() {
        int i3 = Build.VERSION.SDK_INT;
        String strA0K = A0K(68, 18, 41);
        if (i3 >= 33) {
            return (AbstractC9379cD) this.A00.getSerializableExtra(strA0K, AbstractC9379cD.class);
        }
        Intent intent = this.A00;
        String[] strArr = A05;
        if (strArr[6].charAt(13) != strArr[2].charAt(13)) {
            throw new RuntimeException();
        }
        A05[1] = "LmjecX6z1NXmevkMdudhCsYVgseeBlBL";
        return (AbstractC9379cD) intent.getSerializableExtra(strA0K);
    }

    private C9377cB A01() {
        int i3 = Build.VERSION.SDK_INT;
        String strA0K = A0K(26, 19, 47);
        if (i3 >= 33) {
            return (C9377cB) this.A00.getSerializableExtra(strA0K, C9377cB.class);
        }
        return (C9377cB) this.A00.getSerializableExtra(strA0K);
    }

    private C8005Fm A02() {
        int i3 = Build.VERSION.SDK_INT;
        String strA0K = A0K(2, 14, 94);
        if (i3 >= 33) {
            return (C8005Fm) this.A00.getSerializableExtra(strA0K, C8005Fm.class);
        }
        return (C8005Fm) this.A00.getSerializableExtra(strA0K);
    }

    private C8003Fk A03() {
        int i3 = Build.VERSION.SDK_INT;
        String strA0K = A0K(86, 25, 33);
        if (i3 >= 33) {
            return (C8003Fk) this.A00.getSerializableExtra(strA0K, C8003Fk.class);
        }
        return (C8003Fk) this.A00.getSerializableExtra(strA0K);
    }

    private InterfaceC8410MS A05() {
        if (C8187Im.A2j(this.A02)) {
            String stringExtra = this.A00.getStringExtra(A0K(45, 23, WebSocketProtocol.PAYLOAD_SHORT));
            C74025Q c74025q = this.A01;
            C9237Zs c9237Zs = this.A02;
            InterfaceC8208J7 interfaceC8208J7 = this.A03;
            C9282ab c9282ab = new C9282ab(this.A01);
            Intent intent = this.A00;
            String clickDelayMs = A0K(16, 10, BuildConfig.API_LEVEL);
            String stringExtra2 = intent.getStringExtra(clickDelayMs);
            if (stringExtra == null) {
                stringExtra = A0K(0, 2, 117);
            }
            int i3 = Integer.parseInt(stringExtra);
            if (A05[5].charAt(3) != 'i') {
                throw new RuntimeException();
            }
            A05[4] = "YY09SF1W0j6b6KfCSgRusx8TJPca7HgC";
            return new ViewOnClickListenerC7810CI(c74025q, c9237Zs, interfaceC8208J7, c9282ab, stringExtra2, i3);
        }
        return new C8972VY(this.A01, this.A02, this.A03, new C9282ab(this.A01));
    }

    private C8949VA A06() {
        C8005Fm c8005FmA02 = A02();
        if (c8005FmA02 == null) {
            return null;
        }
        return new C8949VA(this.A02, this.A03, new C9282ab(this.A01), c8005FmA02, null, new C8945V6());
    }

    private C8949VA A07() {
        C8003Fk c8003FkA03 = A03();
        if (c8003FkA03 == null) {
            return null;
        }
        return new C8949VA(this.A02, this.A03, new C7942Ej(this.A01), c8003FkA03, c8003FkA03.A0m(), new C8944V5());
    }

    private final C8948V9 A08() {
        return new C8948V9(this.A02, this.A01);
    }

    private C8946V7 A09(RelativeLayout relativeLayout) {
        C8946V7 c8946v7 = new C8946V7(this.A02, new C9281aa(this), this.A03, new C9282ab(this.A01));
        c8946v7.A05(relativeLayout);
        c8946v7.A04(this.A00.getIntExtra(A0K(InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL, 27, 105), 200));
        AbstractC8385M3.A0M(relativeLayout, -16777216);
        return c8946v7;
    }

    private C7756BO A0A() {
        C8005Fm c8005FmA02 = A02();
        if (c8005FmA02 == null) {
            return null;
        }
        return new C7756BO(this.A02, this.A03, new C9282ab(this.A01), c8005FmA02, new C8945V6(), 1);
    }

    private C7756BO A0B() {
        C8003Fk c8003FkA03 = A03();
        if (c8003FkA03 == null) {
            return null;
        }
        return new C7756BO(this.A02, this.A03, new C9282ab(this.A01), c8003FkA03, new C8944V5(), 0);
    }

    private C8891UE A0C() {
        C8605Pb c8605PbA02;
        AbstractC9379cD abstractC9379cDA00 = A00();
        if (abstractC9379cDA00 == null || (c8605PbA02 = AbstractC8606Pc.A02(abstractC9379cDA00.A0l())) == null) {
            return null;
        }
        return new C8891UE(this.A02, new C9282ab(this.A01), c8605PbA02, abstractC9379cDA00.A1U());
    }

    private C8863Tm A0D(EnumC8277KG enumC8277KG) {
        InterfaceC8453N9 c8944v5;
        InterfaceC8409MR c7942Ej;
        C9377cB c9377cBA01 = A01();
        if (c9377cBA01 == null) {
            return null;
        }
        if (enumC8277KG == EnumC8277KG.A04) {
            c8944v5 = new C8945V6();
            c7942Ej = new C9282ab(this.A01);
        } else {
            c8944v5 = new C8944V5();
            c7942Ej = new C7942Ej(this.A01);
        }
        return new C8863Tm(this.A02, c8944v5, this.A03, c9377cBA01, new C74786f(this.A02), c7942Ej);
    }

    private C7674A4 A0E() {
        C8005Fm c8005FmA02 = A02();
        if (c8005FmA02 != null) {
            return new C7674A4(this.A02, new C8945V6(), this.A03, c8005FmA02, new C74786f(this.A02), new C9282ab(this.A01));
        }
        if (A05[1].charAt(5) != 'X') {
            throw new RuntimeException();
        }
        A05[3] = "TvLwsmu9uaa0faVP4fF8b7PGg31O8U7I";
        return null;
    }

    private C76459a A0F() {
        C8005Fm c8005FmA02 = A02();
        if (c8005FmA02 == null) {
            return null;
        }
        return new C76459a(this.A02, new C8945V6(), this.A03, c8005FmA02, new C74786f(this.A02), new C9282ab(this.A01));
    }

    private C76459a A0G() {
        C8003Fk c8003FkA03 = A03();
        if (c8003FkA03 == null) {
            return null;
        }
        return new C76459a(this.A02, new C8944V5(), this.A03, c8003FkA03, new C74786f(this.A02), new C7942Ej(this.A01));
    }

    private C8850TZ A0H() {
        C8003Fk c8003FkA03;
        C8003Fk c8003FkA04 = A03();
        if (c8003FkA04 == null || (c8003FkA03 = A03()) == null) {
            return null;
        }
        return new C8850TZ(this.A02, this.A03, c8003FkA04, c8003FkA03, new C7942Ej(this.A01), this.A01);
    }

    private C76449Z A0I() {
        C8005Fm dataBundle = A02();
        if (dataBundle == null) {
            return null;
        }
        dataBundle.A0s(this.A01.A08());
        return new C76449Z(this.A02, this.A03, new C74786f(this.A02), new C9282ab(this.A01), dataBundle);
    }

    private C76449Z A0J() {
        C8003Fk dataBundle = A03();
        if (dataBundle == null) {
            return null;
        }
        dataBundle.A0s(this.A01.A08());
        return new C76449Z(this.A02, this.A03, new C74786f(this.A02), new C9282ab(this.A01), dataBundle);
    }

    public final InterfaceC8410MS A0M(EnumC8277KG enumC8277KG, RelativeLayout relativeLayout) {
        if (enumC8277KG == null) {
            return null;
        }
        switch (C74065U.A00[enumC8277KG.ordinal()]) {
            case 1:
                if (relativeLayout != null) {
                    return A09(relativeLayout);
                }
                return null;
            case 2:
                return A0J();
            case 3:
                return A0G();
            case 4:
                return A07();
            case 5:
                return A05();
            case 6:
                C76459a c76459aA0F = A0F();
                if (A05[4].charAt(13) != '3') {
                    A05[1] = "IIJ0HXviRARge0yizoGTY0JUA2Nzjczv";
                    return c76459aA0F;
                }
                String[] strArr = A05;
                strArr[6] = "UHMFNKnwuKHYyMbevaCPtufG1H9dhH1t";
                strArr[2] = "s6UgSHR7PtydXMVItCKPjBxPhDp7nABU";
                return c76459aA0F;
            case 7:
                return A0E();
            case 8:
                return A0I();
            case 9:
                return A06();
            case 10:
                return A0C();
            case 11:
                C7756BO c7756boA0A = A0A();
                if (A05[5].charAt(3) != 'i') {
                    throw new RuntimeException();
                }
                A05[3] = "7AQwH6OZkLua7JLoKEhUfmskdEmJStMK";
                return c7756boA0A;
            case 12:
                return A0B();
            case 13:
            case 14:
                return A0D(enumC8277KG);
            case 15:
                return A08();
            case 16:
                return A0H();
            default:
                return null;
        }
    }
}
