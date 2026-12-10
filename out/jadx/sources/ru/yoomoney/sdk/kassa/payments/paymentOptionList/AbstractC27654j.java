package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import kotlin.jvm.internal.Intrinsics;
import p000a.C0229w3;
import p000a.C0245y;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.Amount;
import ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.C27057n;
import ru.yoomoney.sdk.kassa.payments.model.C27421y;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.j */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC27654j {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.j$a */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class a extends AbstractC27654j {

        /* JADX INFO: renamed from: a */
        public final String f193585a;

        /* JADX INFO: renamed from: b */
        public final AbstractC27686r f193586b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String yooMoneyLogoUrl, AbstractC27686r content) {
            super(0);
            Intrinsics.m151744j(yooMoneyLogoUrl, "yooMoneyLogoUrl");
            Intrinsics.m151744j(content, "content");
            this.f193585a = yooMoneyLogoUrl;
            this.f193586b = content;
        }

        @Override // ru.yoomoney.sdk.kassa.payments.paymentOptionList.AbstractC27654j
        /* JADX INFO: renamed from: a */
        public final String mo167116a() {
            return this.f193585a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.m151739e(this.f193585a, aVar.f193585a) && Intrinsics.m151739e(this.f193586b, aVar.f193586b);
        }

        public final int hashCode() {
            return this.f193586b.hashCode() + (this.f193585a.hashCode() * 31);
        }

        public final String toString() {
            return "Content(yooMoneyLogoUrl=" + this.f193585a + ", content=" + this.f193586b + ')';
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.j$b */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class b extends AbstractC27654j {

        /* JADX INFO: renamed from: a */
        public final String f193587a;

        /* JADX INFO: renamed from: b */
        public final C27421y f193588b;

        /* JADX INFO: renamed from: c */
        public final AbstractC27686r f193589c;

        /* JADX INFO: renamed from: d */
        public final int f193590d;

        /* JADX INFO: renamed from: e */
        public final Amount f193591e;

        /* JADX INFO: renamed from: f */
        public final String f193592f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String yooMoneyLogoUrl, C27421y instrumentBankCard, AbstractC27686r content, int i3, Amount amount, String instrumentId) {
            super(0);
            Intrinsics.m151744j(yooMoneyLogoUrl, "yooMoneyLogoUrl");
            Intrinsics.m151744j(instrumentBankCard, "instrumentBankCard");
            Intrinsics.m151744j(content, "content");
            Intrinsics.m151744j(amount, "amount");
            Intrinsics.m151744j(instrumentId, "instrumentId");
            this.f193587a = yooMoneyLogoUrl;
            this.f193588b = instrumentBankCard;
            this.f193589c = content;
            this.f193590d = i3;
            this.f193591e = amount;
            this.f193592f = instrumentId;
        }

        @Override // ru.yoomoney.sdk.kassa.payments.paymentOptionList.AbstractC27654j
        /* JADX INFO: renamed from: a */
        public final String mo167116a() {
            return this.f193587a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.m151739e(this.f193587a, bVar.f193587a) && Intrinsics.m151739e(this.f193588b, bVar.f193588b) && Intrinsics.m151739e(this.f193589c, bVar.f193589c) && this.f193590d == bVar.f193590d && Intrinsics.m151739e(this.f193591e, bVar.f193591e) && Intrinsics.m151739e(this.f193592f, bVar.f193592f);
        }

        public final int hashCode() {
            return this.f193592f.hashCode() + ((this.f193591e.hashCode() + ((this.f193590d + ((this.f193589c.hashCode() + ((this.f193588b.hashCode() + (this.f193587a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ContentWithUnbindingAlert(yooMoneyLogoUrl=");
            sb.append(this.f193587a);
            sb.append(", instrumentBankCard=");
            sb.append(this.f193588b);
            sb.append(", content=");
            sb.append(this.f193589c);
            sb.append(", optionId=");
            sb.append(this.f193590d);
            sb.append(", amount=");
            sb.append(this.f193591e);
            sb.append(", instrumentId=");
            return C0245y.m153a(sb, this.f193592f, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.j$c */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class c extends AbstractC27654j {

        /* JADX INFO: renamed from: a */
        public final String f193593a;

        /* JADX INFO: renamed from: b */
        public final Throwable f193594b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String yooMoneyLogoUrl, Throwable error) {
            super(0);
            Intrinsics.m151744j(yooMoneyLogoUrl, "yooMoneyLogoUrl");
            Intrinsics.m151744j(error, "error");
            this.f193593a = yooMoneyLogoUrl;
            this.f193594b = error;
        }

        @Override // ru.yoomoney.sdk.kassa.payments.paymentOptionList.AbstractC27654j
        /* JADX INFO: renamed from: a */
        public final String mo167116a() {
            return this.f193593a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.m151739e(this.f193593a, cVar.f193593a) && Intrinsics.m151739e(this.f193594b, cVar.f193594b);
        }

        public final int hashCode() {
            return this.f193594b.hashCode() + (this.f193593a.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Error(yooMoneyLogoUrl=");
            sb.append(this.f193593a);
            sb.append(", error=");
            return C27057n.m166929a(sb, this.f193594b, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.j$d */
    public static final class d extends AbstractC27654j {

        /* JADX INFO: renamed from: a */
        public final String f193595a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String yooMoneyLogoUrl) {
            super(0);
            Intrinsics.m151744j(yooMoneyLogoUrl, "yooMoneyLogoUrl");
            this.f193595a = yooMoneyLogoUrl;
        }

        @Override // ru.yoomoney.sdk.kassa.payments.paymentOptionList.AbstractC27654j
        /* JADX INFO: renamed from: a */
        public final String mo167116a() {
            return this.f193595a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && Intrinsics.m151739e(this.f193595a, ((d) obj).f193595a);
        }

        public final int hashCode() {
            return this.f193595a.hashCode();
        }

        public final String toString() {
            return C0245y.m153a(new StringBuilder("Loading(yooMoneyLogoUrl="), this.f193595a, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.j$e */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class e extends AbstractC27654j {

        /* JADX INFO: renamed from: a */
        public final int f193596a;

        /* JADX INFO: renamed from: b */
        public final String f193597b;

        /* JADX INFO: renamed from: c */
        public final a f193598c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i3, String yooMoneyLogoUrl, a content) {
            super(0);
            Intrinsics.m151744j(yooMoneyLogoUrl, "yooMoneyLogoUrl");
            Intrinsics.m151744j(content, "content");
            this.f193596a = i3;
            this.f193597b = yooMoneyLogoUrl;
            this.f193598c = content;
        }

        @Override // ru.yoomoney.sdk.kassa.payments.paymentOptionList.AbstractC27654j
        /* JADX INFO: renamed from: a */
        public final String mo167116a() {
            return this.f193597b;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return this.f193596a == eVar.f193596a && Intrinsics.m151739e(this.f193597b, eVar.f193597b) && Intrinsics.m151739e(this.f193598c, eVar.f193598c);
        }

        public final int hashCode() {
            return this.f193598c.hashCode() + C0229w3.m149a(this.f193597b, this.f193596a * 31, 31);
        }

        public final String toString() {
            return "WaitingForAuthState(yoomoneyOptionId=" + this.f193596a + ", yooMoneyLogoUrl=" + this.f193597b + ", content=" + this.f193598c + ')';
        }
    }

    public AbstractC27654j() {
    }

    public /* synthetic */ AbstractC27654j(int i3) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo167116a();
}
