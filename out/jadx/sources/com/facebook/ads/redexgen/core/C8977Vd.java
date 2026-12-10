package com.facebook.ads.redexgen.core;

import android.app.Activity;
import android.app.AlertDialog;
import android.widget.EditText;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.util.activity.ActivityUtils;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vd */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8977Vd implements InterfaceC8400MI {
    public static byte[] A04;
    public C9236Zr A00;
    public C75808W A01;
    public InterfaceC8744Rq A02;
    public final Executor A03;

    static {
        A06();
    }

    public static String A03(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 53);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A04 = new byte[]{98, 103, 103, 97, 100, 105, 97, 99, 102, 98, 99, 96, 103, 97, 98, 92, 87, 89, 94, 93, 91, 90, 92, 94, 86, 86, 91, 90, 93, 90, 95, 80, 90, 80, 92, 90, 80, 93, 89, 80, 80, 94, 80, 89, 88, Ascii.NAK, 80, Ascii.f52493VT, Ascii.f52489SI, 91, 80, 8, 88, Ascii.f52489SI, 91, 94, 93, 92, 94, 93, 95, 8, 95, 10, 95, 89, Ascii.f52480CR, 94, 89, 94, Ascii.f52489SI, 92, Ascii.f52493VT, 10, 91, 90, 10, 91, 94, 124, 115, 126, 120, 113, 109, 65, 89, 0, 79, 84, 72, 69, 82, 83, 0, 76, 79, 71, 73, 78, 0, 65, 83, 0, 89, 79, 85, 0, 84, 79, 0, 68, 69, 66, 85, 71, Ascii.f52492US, 0, 104, 79, 87, 0, 68, 79, 0, 89, 79, 85, 0, 82, 69, 80, 82, 79, 68, 85, 67, 69, 0, 84, 72, 69, 0, 73, 83, 83, 85, 69, Ascii.f52492US, 53, 3, 8, 2, 70, 52, 3, Ascii.SYN, 9, Ascii.DC4, Ascii.DC2, 62, 1, 8, Ascii.f52484GS, 73, 33, 8, Ascii.f52481EM, Ascii.f52481EM, Ascii.f52482FF, 7, Ascii.f52482FF, Ascii.f52480CR, 86, Ascii.ESC, Ascii.f52481EM, Ascii.f52481EM, Ascii.f52492US, 9, 9, 37, Ascii.f52490SO, Ascii.NAK, 17, Ascii.f52492US, Ascii.DC4, Ascii.f52481EM, Ascii.ESC, Ascii.f52490SO, Ascii.f52492US, Ascii.f52484GS, Ascii.NAK, 8, 3, 37, 19, Ascii.f52488RS, 47, 32, 37, 41, 34, 56, 19, 56, 37, 33, 41, 99, 108, 105, 101, 110, 116, 95, 116, 111, 107, 101, 110, 89, 85, 84, 92, 83, 93, 101, 83, 94, 1, 0, Ascii.SYN, 6, Ascii.ETB, Ascii.f52482FF, Ascii.NAK, 17, Ascii.f52482FF, 10, Ascii.f52493VT, 47, 39, 54, 35, 38, 35, 54, 35, 57, 61, 39, 55, Ascii.f52493VT, 61, 58, 50, 59, 116, 114, 100, 115, 94, 104, 101, 100, 111, 117, 104, 103, 104, 100, 115};
    }

    public C8977Vd(Executor executor, C75808W c75808w, C9237Zs c9237Zs) {
        this.A00 = c9237Zs.A01();
        this.A02 = C8762S8.A01(this.A00);
        this.A03 = executor;
        this.A01 = c75808w;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> A02(String str) {
        C8758S4 c8758s4 = new C8758S4();
        C8758S4 c8758s5 = new C8758S4();
        C8758S4 c8758s6 = new C8758S4();
        c8758s4.put(A03(257, 15, 52), AbstractC74556H.A00().A03());
        c8758s4.put(A03(220, 9, 15), A03(15, 15, 91));
        c8758s4.put(A03(186, 11, 79), A03(0, 15, 101));
        c8758s4.put(A03(174, 12, 79), A03(30, 48, 92));
        c8758s4.put(A03(197, 11, 121), (System.currentTimeMillis() / 1000) + A03(0, 0, 108));
        String strA09 = this.A01.A09();
        if (strA09 != null) {
            c8758s6.put(A03(208, 12, 53), strA09);
        }
        c8758s5.put(A03(229, 11, 80), str);
        c8758s5.put(A03(248, 9, 97), AbstractC8351LV.A01(c8758s6));
        c8758s4.A04(A03(PsExtractor.VIDEO_STREAM_MASK, 8, 119), AbstractC8351LV.A01(c8758s5));
        return c8758s4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A07(C75808W c75808w) {
        this.A01 = c75808w;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8400MI
    public final void ADZ() {
        Activity activityA00 = ActivityUtils.A00();
        if (activityA00 == null) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(activityA00);
        builder.setTitle(A03(160, 14, 92));
        EditText editText = new EditText(activityA00);
        editText.setSingleLine(false);
        editText.setImeOptions(1073741824);
        editText.setHint(A03(84, 65, 21));
        editText.setMaxLines(2);
        editText.setMinLines(2);
        builder.setView(editText);
        builder.setNegativeButton(A03(78, 6, 40), new DialogInterfaceOnClickListenerC8397MF(this));
        builder.setPositiveButton(A03(149, 11, 83), new DialogInterfaceOnClickListenerC8398MG(this, editText));
        builder.create().show();
    }
}
