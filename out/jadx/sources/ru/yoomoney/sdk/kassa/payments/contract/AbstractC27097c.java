package ru.yoomoney.sdk.kassa.payments.contract;

import com.json.mediationsdk.metadata.C13781a;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.SavePaymentMethod;
import ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.C27057n;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27384j;
import ru.yoomoney.sdk.kassa.payments.model.SavePaymentMethodOptionTexts;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC27097c {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.c$a */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class a extends AbstractC27097c {

        /* JADX INFO: renamed from: a */
        public final CharSequence f192015a;

        /* JADX INFO: renamed from: b */
        public final CharSequence f192016b;

        /* JADX INFO: renamed from: c */
        public final boolean f192017c;

        /* JADX INFO: renamed from: d */
        public final boolean f192018d;

        /* JADX INFO: renamed from: e */
        public final boolean f192019e;

        /* JADX INFO: renamed from: f */
        public final SavePaymentMethod f192020f;

        /* JADX INFO: renamed from: g */
        public final AbstractC27138n0 f192021g;

        /* JADX INFO: renamed from: h */
        public final AbstractC27384j f192022h;

        /* JADX INFO: renamed from: i */
        public final boolean f192023i;

        /* JADX INFO: renamed from: j */
        public final String f192024j;

        /* JADX INFO: renamed from: k */
        public final SavePaymentMethodOptionTexts f192025k;

        /* JADX INFO: renamed from: l */
        public final String f192026l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(CharSequence shopTitle, CharSequence shopSubtitle, boolean z2, boolean z3, boolean z4, SavePaymentMethod savePaymentMethod, AbstractC27138n0 contractInfo, AbstractC27384j confirmation, boolean z5, String str, SavePaymentMethodOptionTexts savePaymentMethodOptionTexts, String str2) {
            super(0);
            Intrinsics.m151744j(shopTitle, "shopTitle");
            Intrinsics.m151744j(shopSubtitle, "shopSubtitle");
            Intrinsics.m151744j(savePaymentMethod, "savePaymentMethod");
            Intrinsics.m151744j(contractInfo, "contractInfo");
            Intrinsics.m151744j(confirmation, "confirmation");
            Intrinsics.m151744j(savePaymentMethodOptionTexts, "savePaymentMethodOptionTexts");
            this.f192015a = shopTitle;
            this.f192016b = shopSubtitle;
            this.f192017c = z2;
            this.f192018d = z3;
            this.f192019e = z4;
            this.f192020f = savePaymentMethod;
            this.f192021g = contractInfo;
            this.f192022h = confirmation;
            this.f192023i = z5;
            this.f192024j = str;
            this.f192025k = savePaymentMethodOptionTexts;
            this.f192026l = str2;
        }

        /* JADX INFO: renamed from: a */
        public static a m166945a(a aVar, boolean z2, boolean z3, AbstractC27138n0.g gVar, int i3) {
            CharSequence shopTitle = (i3 & 1) != 0 ? aVar.f192015a : null;
            CharSequence shopSubtitle = (i3 & 2) != 0 ? aVar.f192016b : null;
            boolean z4 = (i3 & 4) != 0 ? aVar.f192017c : false;
            boolean z5 = (i3 & 8) != 0 ? aVar.f192018d : z2;
            boolean z6 = (i3 & 16) != 0 ? aVar.f192019e : z3;
            SavePaymentMethod savePaymentMethod = (i3 & 32) != 0 ? aVar.f192020f : null;
            AbstractC27138n0 contractInfo = (i3 & 64) != 0 ? aVar.f192021g : gVar;
            AbstractC27384j confirmation = (i3 & 128) != 0 ? aVar.f192022h : null;
            boolean z7 = (i3 & 256) != 0 ? aVar.f192023i : false;
            String str = (i3 & 512) != 0 ? aVar.f192024j : null;
            SavePaymentMethodOptionTexts savePaymentMethodOptionTexts = (i3 & 1024) != 0 ? aVar.f192025k : null;
            String str2 = (i3 & C13781a.f101803n) != 0 ? aVar.f192026l : null;
            aVar.getClass();
            Intrinsics.m151744j(shopTitle, "shopTitle");
            Intrinsics.m151744j(shopSubtitle, "shopSubtitle");
            Intrinsics.m151744j(savePaymentMethod, "savePaymentMethod");
            Intrinsics.m151744j(contractInfo, "contractInfo");
            Intrinsics.m151744j(confirmation, "confirmation");
            Intrinsics.m151744j(savePaymentMethodOptionTexts, "savePaymentMethodOptionTexts");
            return new a(shopTitle, shopSubtitle, z4, z5, z6, savePaymentMethod, contractInfo, confirmation, z7, str, savePaymentMethodOptionTexts, str2);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.m151739e(this.f192015a, aVar.f192015a) && Intrinsics.m151739e(this.f192016b, aVar.f192016b) && this.f192017c == aVar.f192017c && this.f192018d == aVar.f192018d && this.f192019e == aVar.f192019e && this.f192020f == aVar.f192020f && Intrinsics.m151739e(this.f192021g, aVar.f192021g) && Intrinsics.m151739e(this.f192022h, aVar.f192022h) && this.f192023i == aVar.f192023i && Intrinsics.m151739e(this.f192024j, aVar.f192024j) && Intrinsics.m151739e(this.f192025k, aVar.f192025k) && Intrinsics.m151739e(this.f192026l, aVar.f192026l);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v17, types: [int] */
        /* JADX WARN: Type inference failed for: r0v22 */
        /* JADX WARN: Type inference failed for: r0v23 */
        /* JADX WARN: Type inference failed for: r0v24 */
        /* JADX WARN: Type inference failed for: r0v25 */
        /* JADX WARN: Type inference failed for: r0v26 */
        /* JADX WARN: Type inference failed for: r0v27 */
        /* JADX WARN: Type inference failed for: r0v4, types: [int] */
        /* JADX WARN: Type inference failed for: r0v6, types: [int] */
        /* JADX WARN: Type inference failed for: r0v8, types: [int] */
        /* JADX WARN: Type inference failed for: r1v4, types: [int] */
        /* JADX WARN: Type inference failed for: r1v6, types: [int] */
        /* JADX WARN: Type inference failed for: r1v8, types: [int] */
        /* JADX WARN: Type inference failed for: r2v0 */
        /* JADX WARN: Type inference failed for: r2v1, types: [int] */
        /* JADX WARN: Type inference failed for: r2v5 */
        public final int hashCode() {
            int iHashCode = (this.f192016b.hashCode() + (this.f192015a.hashCode() * 31)) * 31;
            boolean z2 = this.f192017c;
            ?? r2 = z2;
            if (z2) {
                r2 = 1;
            }
            int i3 = (iHashCode + r2) * 31;
            boolean z3 = this.f192018d;
            ?? r3 = z3;
            if (z3) {
                r3 = 1;
            }
            int i4 = (i3 + r3) * 31;
            boolean z4 = this.f192019e;
            ?? r4 = z4;
            if (z4) {
                r4 = 1;
            }
            int iHashCode2 = (this.f192022h.hashCode() + ((this.f192021g.hashCode() + ((this.f192020f.hashCode() + ((i4 + r4) * 31)) * 31)) * 31)) * 31;
            boolean z5 = this.f192023i;
            int i5 = (iHashCode2 + (z5 ? 1 : z5)) * 31;
            String str = this.f192024j;
            int iHashCode3 = (this.f192025k.hashCode() + ((i5 + (str == null ? 0 : str.hashCode())) * 31)) * 31;
            String str2 = this.f192026l;
            return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
        }

        public final String toString() {
            return "Content(shopTitle=" + ((Object) this.f192015a) + ", shopSubtitle=" + ((Object) this.f192016b) + ", isSinglePaymentMethod=" + this.f192017c + ", shouldSavePaymentMethod=" + this.f192018d + ", shouldSavePaymentInstrument=" + this.f192019e + ", savePaymentMethod=" + this.f192020f + ", contractInfo=" + this.f192021g + ", confirmation=" + this.f192022h + ", isSplitPayment=" + this.f192023i + ", customerId=" + this.f192024j + ", savePaymentMethodOptionTexts=" + this.f192025k + ", userAgreementUrl=" + this.f192026l + ')';
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.c$b */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class b extends AbstractC27097c {

        /* JADX INFO: renamed from: a */
        public final Throwable f192027a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Throwable error) {
            super(0);
            Intrinsics.m151744j(error, "error");
            this.f192027a = error;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.m151739e(this.f192027a, ((b) obj).f192027a);
        }

        public final int hashCode() {
            return this.f192027a.hashCode();
        }

        public final String toString() {
            return C27057n.m166929a(new StringBuilder("Error(error="), this.f192027a, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.c$c */
    public static final class c extends AbstractC27097c {

        /* JADX INFO: renamed from: a */
        public static final c f192028a = new c();

        public c() {
            super(0);
        }

        public final String toString() {
            return "State.Loading";
        }
    }

    public AbstractC27097c() {
    }

    public /* synthetic */ AbstractC27097c(int i3) {
        this();
    }
}
