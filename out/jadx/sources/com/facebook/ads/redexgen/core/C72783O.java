package com.facebook.ads.redexgen.core;

import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: Add missing generic type declarations: [E] */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3O */
/* JADX INFO: loaded from: assets/audience_network.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\r\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002 \u00012\u0006\u0010\u0003\u001a\u0002H\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m150671d2 = {"<anonymous>", "", "E", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/CharSequence;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class C72783O<E> extends AbstractC74896r implements InterfaceC8118Hd<E, CharSequence> {
    public static byte[] A01;
    public static String[] A02 = {"myGvayzKyHjMQEIVnJngawcUxLve9dSw", "2Qe1VU4DTht28N06OT2Ihgi6oEKZqtec", "K0Li6ixfMtV0yZyxCQAKXgUatNnBOdUM", "fO5swDl5NsVWlWfEmM", "VHq1YhoMTFYvBPIbWX", "Ou2XCvX7MjVMMc63rBnsB152pi", "9GBk78KeH101Q3mSP0uttZ9ZoKvhLy8x", "cwulO8Q8e8Se0d6UTyiWa0crzgg6O8Y"};
    public final /* synthetic */ AbstractC8142I1<E> A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C72783O(AbstractC8142I1<? extends E> abstractC8142I1) {
        super(1);
        this.A00 = abstractC8142I1;
    }

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 70);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        String[] strArr = A02;
        if (strArr[0].charAt(12) != strArr[6].charAt(12)) {
            throw new RuntimeException();
        }
        A02[3] = "5dLUOQ3MAe9BBWnkDO";
        A01 = new byte[]{-87, -11, -23, -22, -12, -95, -60, -16, -19, -19, -26, -28, -11, -22, -16, -17, -86};
    }

    static {
        A02();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.InterfaceC8118Hd
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final CharSequence A9K(E e3) {
        return e3 == this.A00 ? A01(0, 17, 59) : String.valueOf(e3);
    }
}
