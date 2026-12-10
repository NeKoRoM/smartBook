package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.gms.drive.MetadataChangeSet;
import com.json.InterfaceC13347c3;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import okhttp3.internal.p420ws.WebSocketProtocol;
import okio.Utf8;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zj */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9228Zj extends AbstractRunnableC8294KY {
    public static byte[] A05;
    public final /* synthetic */ int A00;
    public final /* synthetic */ C75317j A01;
    public final /* synthetic */ InterfaceC755587 A02;
    public final /* synthetic */ C75638F A03;
    public final /* synthetic */ String A04;

    static {
        A02();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 7);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A05 = new byte[]{115, -97, -64, -67, -48, -62, 123, -66, -51, -68, -50, -61, 123, -67, -64, -66, -68, -48, -50, -64, 123, -50, -96, -55, -47, -60, -51, -54, -55, -56, -64, -55, -49, -97, -68, -49, -68, -85, -51, -54, -47, -60, -65, -64, -51, 123, -55, -54, -49, 123, -60, -55, -59, -64, -66, -49, -64, -65, 113, -121, -116, -119, 62, -121, -111, 62, -116, -109, -118, -118, Utf8.REPLACEMENT_BYTE, -109, -106, -106, -101, -90, -101, -95, -96, -109, -98, -111, -101, -96, -104, -95, 116, -119, 116, 124, Ascii.DEL, 116, 117, Ascii.DEL, 120, 114, 119, 124, -122, 126, 114, -122, -125, 116, 118, 120, -26, -28, -26, -21, -24, -106, -119, -121, -109, -106, -120, -125, -120, -123, -104, -123, -122, -123, -105, -119, -59, -72, -60, -56, -72, -58, -57, -78, -68, -73, -115, -113, 124, -114, -109, -118, Ascii.DEL, -104, -102, -121, -103, -98, -107, -118, -124, -120, -108, -119, -118};
    }

    public C9228Zj(C75317j c75317j, String str, int i3, C75638F c75638f, InterfaceC755587 interfaceC755587) {
        this.A01 = c75317j;
        this.A04 = str;
        this.A00 = i3;
        this.A03 = c75638f;
        this.A02 = interfaceC755587;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        String strA03;
        Map<String, String> mapA59;
        String strA7d;
        try {
            if (C755688.A0K(this.A01, this.A04, this.A00, this.A03)) {
                return;
            }
            C8219JI.A08(this.A01, EnumC8211JA.A0A.toString() + A00(0, 1, 50) + this.A04);
            Throwable cause = this.A03.getCause();
            if (cause != null) {
                strA03 = AbstractC8367Ll.A03(this.A01, cause);
            } else if (AbstractC8189Io.A0R(this.A01)) {
                C75317j c75317j = this.A01;
                Throwable deLogExceptionCause = this.A03;
                strA03 = AbstractC8367Ll.A03(c75317j, deLogExceptionCause);
            } else {
                strA03 = A00(0, 0, 81) + this.A03.getMessage();
            }
            if (AbstractC8189Io.A0V(this.A01)) {
                mapA59 = this.A01.A03().A59();
            } else if (this.A02 != null) {
                mapA59 = this.A02.A7L();
            } else if (C755688.A02) {
                C755688.A0F(new RuntimeException(A00(1, 57, 84), this.A03));
                mapA59 = new HashMap<>();
            } else {
                mapA59 = this.A01.A03().A59();
            }
            mapA59.put(A00(136, 7, 19), this.A04);
            mapA59.put(A00(143, 12, 30), String.valueOf(this.A00));
            JSONObject jSONObjectA03 = this.A03.A03();
            if (jSONObjectA03 != null) {
                mapA59.put(A00(71, 15, 43), jSONObjectA03.toString());
            }
            if ((A00(106, 5, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES).equals(this.A04) || A00(InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL, 15, 29).equals(this.A04)) && (strA7d = this.A01.A03().A7d()) != null) {
                mapA59.put(A00(86, 20, 12), strA7d);
            }
            String strA0B = this.A01.A0B();
            if (strA0B != null && !TextUtils.isEmpty(strA0B)) {
                mapA59.put(A00(WebSocketProtocol.PAYLOAD_SHORT, 10, 76), strA0B);
            }
            InterfaceC755486 interfaceC755486 = (InterfaceC755486) C755688.A0A.get();
            if (interfaceC755486 == null) {
                C755688.A0F(new RuntimeException(A00(58, 13, 23)));
            } else {
                interfaceC755486.AHg(strA03, mapA59, this.A01);
            }
        } catch (Throwable t2) {
            C755688.A0F(t2);
        }
    }
}
