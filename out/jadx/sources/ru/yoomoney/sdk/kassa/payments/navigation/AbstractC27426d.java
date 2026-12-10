package ru.yoomoney.sdk.kassa.payments.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import p000a.C0225w;
import p000a.C0245y;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.Amount;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27367a0;
import ru.yoomoney.sdk.kassa.payments.model.C27421y;
import ru.yoomoney.sdk.kassa.payments.payment.tokenize.AbstractC27521c;
import ru.yoomoney.sdk.kassa.payments.payment.tokenize.C27523e;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.navigation.d */
/* JADX INFO: loaded from: classes12.dex */
public abstract class AbstractC27426d {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.navigation.d$a */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class a extends AbstractC27426d {

        /* JADX INFO: renamed from: a */
        public final String f192832a;

        /* JADX INFO: renamed from: b */
        public final String f192833b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String confirmationUrl, String paymentId) {
            super(0);
            Intrinsics.m151744j(confirmationUrl, "confirmationUrl");
            Intrinsics.m151744j(paymentId, "paymentId");
            this.f192832a = confirmationUrl;
            this.f192833b = paymentId;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.m151739e(this.f192832a, aVar.f192832a) && Intrinsics.m151739e(this.f192833b, aVar.f192833b);
        }

        public final int hashCode() {
            return this.f192833b.hashCode() + (this.f192832a.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("BankList(confirmationUrl=");
            sb.append(this.f192832a);
            sb.append(", paymentId=");
            return C0245y.m153a(sb, this.f192833b, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.navigation.d$b */
    public static final class b extends AbstractC27426d {

        /* JADX INFO: renamed from: a */
        public final int f192834a;

        /* JADX INFO: renamed from: b */
        public final String f192835b;

        public b(String str, int i3) {
            super(0);
            this.f192834a = i3;
            this.f192835b = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f192834a == bVar.f192834a && Intrinsics.m151739e(this.f192835b, bVar.f192835b);
        }

        public final int hashCode() {
            int i3 = this.f192834a * 31;
            String str = this.f192835b;
            return i3 + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Contract(paymentOptionId=");
            sb.append(this.f192834a);
            sb.append(", instrumentId=");
            return C0245y.m153a(sb, this.f192835b, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.navigation.d$c */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class c extends AbstractC27426d {

        /* JADX INFO: renamed from: a */
        public static final c f192836a = new c();

        /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.navigation.d$c$a */
        /* JADX INFO: loaded from: classes10.dex */
        public enum a implements Serializable {
            SUCCESS,
            CANCEL
        }

        public c() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.navigation.d$d */
    /* JADX INFO: loaded from: classes.dex */
    public static final class d extends AbstractC27426d {

        /* JADX INFO: renamed from: a */
        public final Amount f192840a;

        /* JADX INFO: renamed from: b */
        public final boolean f192841b;

        /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.navigation.d$d$a */
        /* JADX INFO: loaded from: classes9.dex */
        public enum a implements Serializable {
            SUCCESS,
            CANCEL
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Amount amount, boolean z2) {
            super(0);
            Intrinsics.m151744j(amount, "amount");
            this.f192840a = amount;
            this.f192841b = z2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Intrinsics.m151739e(this.f192840a, dVar.f192840a) && this.f192841b == dVar.f192841b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v3 */
        public final int hashCode() {
            int iHashCode = this.f192840a.hashCode() * 31;
            boolean z2 = this.f192841b;
            ?? r2 = z2;
            if (z2) {
                r2 = 1;
            }
            return iHashCode + r2;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("PaymentAuth(amount=");
            sb.append(this.f192840a);
            sb.append(", linkWalletToApp=");
            return C0225w.m145a(sb, this.f192841b, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.navigation.d$e */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class e extends AbstractC27426d {

        /* JADX INFO: renamed from: a */
        public final c.a f192845a;

        public e(c.a aVar) {
            super(0);
            this.f192845a = aVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof e) && this.f192845a == ((e) obj).f192845a;
        }

        public final int hashCode() {
            c.a aVar = this.f192845a;
            if (aVar == null) {
                return 0;
            }
            return aVar.hashCode();
        }

        public final String toString() {
            return "PaymentOptions(moneyAuthResult=" + this.f192845a + ')';
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.navigation.d$f */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class f extends AbstractC27426d {
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            ((f) obj).getClass();
            return Intrinsics.m151739e(null, null);
        }

        public final int hashCode() {
            throw null;
        }

        public final String toString() {
            return "SBPConfirmation(confirmationData=null)";
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.navigation.d$g */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class g extends AbstractC27426d {

        /* JADX INFO: renamed from: a */
        public static final g f192846a = new g();

        public g() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.navigation.d$h */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class h extends AbstractC27426d {

        /* JADX INFO: renamed from: a */
        public static final h f192847a = new h();

        public h() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.navigation.d$i */
    public static final class i extends AbstractC27426d {

        /* JADX INFO: renamed from: a */
        public final AbstractC27521c f192848a;

        /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.navigation.d$i$a */
        /* JADX INFO: loaded from: classes13.dex */
        public enum a implements Serializable {
            CANCEL
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(AbstractC27521c tokenizeInputModel) {
            super(0);
            Intrinsics.m151744j(tokenizeInputModel, "tokenizeInputModel");
            this.f192848a = tokenizeInputModel;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof i) && Intrinsics.m151739e(this.f192848a, ((i) obj).f192848a);
        }

        public final int hashCode() {
            return this.f192848a.hashCode();
        }

        public final String toString() {
            return "Tokenize(tokenizeInputModel=" + this.f192848a + ')';
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.navigation.d$j */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class j extends AbstractC27426d {

        /* JADX INFO: renamed from: a */
        public static final j f192851a = new j();

        public j() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.navigation.d$k */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class k extends AbstractC27426d {

        /* JADX INFO: renamed from: a */
        public final C27523e f192852a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(C27523e tokenOutputModel) {
            super(0);
            Intrinsics.m151744j(tokenOutputModel, "tokenOutputModel");
            this.f192852a = tokenOutputModel;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof k) && Intrinsics.m151739e(this.f192852a, ((k) obj).f192852a);
        }

        public final int hashCode() {
            return this.f192852a.hashCode();
        }

        public final String toString() {
            return "TokenizeSuccessful(tokenOutputModel=" + this.f192852a + ')';
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.navigation.d$l */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class l extends AbstractC27426d {

        /* JADX INFO: renamed from: a */
        public final C27421y f192853a;

        /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.navigation.d$l$a */
        /* JADX INFO: loaded from: classes7.dex */
        @Parcelize
        public static final class a implements Parcelable {

            @NotNull
            public static final Parcelable.Creator<a> CREATOR = new C28405a();

            /* JADX INFO: renamed from: b */
            public final String f192854b;

            /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.navigation.d$l$a$a, reason: collision with other inner class name */
            /* JADX INFO: loaded from: classes3.dex */
            public static final class C28405a implements Parcelable.Creator<a> {
                @Override // android.os.Parcelable.Creator
                public final a createFromParcel(Parcel parcel) {
                    Intrinsics.m151744j(parcel, "parcel");
                    return new a(parcel.readString());
                }

                @Override // android.os.Parcelable.Creator
                public final a[] newArray(int i3) {
                    return new a[i3];
                }
            }

            public a(String panUnbindingCard) {
                Intrinsics.m151744j(panUnbindingCard, "panUnbindingCard");
                this.f192854b = panUnbindingCard;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.m151739e(this.f192854b, ((a) obj).f192854b);
            }

            public final int hashCode() {
                return this.f192854b.hashCode();
            }

            public final String toString() {
                return C0245y.m153a(new StringBuilder("Success(panUnbindingCard="), this.f192854b, ')');
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel out, int i3) {
                Intrinsics.m151744j(out, "out");
                out.writeString(this.f192854b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(C27421y instrumentBankCard) {
            super(0);
            Intrinsics.m151744j(instrumentBankCard, "instrumentBankCard");
            this.f192853a = instrumentBankCard;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof l) && Intrinsics.m151739e(this.f192853a, ((l) obj).f192853a);
        }

        public final int hashCode() {
            return this.f192853a.hashCode();
        }

        public final String toString() {
            return "UnbindInstrument(instrumentBankCard=" + this.f192853a + ')';
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.navigation.d$m */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class m extends AbstractC27426d {

        /* JADX INFO: renamed from: a */
        public final AbstractC27367a0 f192855a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(AbstractC27367a0 paymentOption) {
            super(0);
            Intrinsics.m151744j(paymentOption, "paymentOption");
            this.f192855a = paymentOption;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof m) && Intrinsics.m151739e(this.f192855a, ((m) obj).f192855a);
        }

        public final int hashCode() {
            return this.f192855a.hashCode();
        }

        public final String toString() {
            return "UnbindLinkedCard(paymentOption=" + this.f192855a + ')';
        }
    }

    public AbstractC27426d() {
    }

    public /* synthetic */ AbstractC27426d(int i3) {
        this();
    }
}
