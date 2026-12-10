package ru.yoomoney.sdk.kassa.payments.contract;

import kotlin.jvm.internal.Intrinsics;
import p000a.C0229w3;
import p000a.C0245y;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.v0 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class AbstractC27154v0 {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.v0$a */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class a extends AbstractC27154v0 {

        /* JADX INFO: renamed from: a */
        public final String f192237a;

        /* JADX INFO: renamed from: b */
        public final String f192238b;

        /* JADX INFO: renamed from: c */
        public final String f192239c;

        /* JADX INFO: renamed from: d */
        public final String f192240d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String title, String subtitle, String screenTitle, String screenText) {
            super(0);
            Intrinsics.m151744j(title, "title");
            Intrinsics.m151744j(subtitle, "subtitle");
            Intrinsics.m151744j(screenTitle, "screenTitle");
            Intrinsics.m151744j(screenText, "screenText");
            this.f192237a = title;
            this.f192238b = subtitle;
            this.f192239c = screenTitle;
            this.f192240d = screenText;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.m151739e(this.f192237a, aVar.f192237a) && Intrinsics.m151739e(this.f192238b, aVar.f192238b) && Intrinsics.m151739e(this.f192239c, aVar.f192239c) && Intrinsics.m151739e(this.f192240d, aVar.f192240d);
        }

        public final int hashCode() {
            return this.f192240d.hashCode() + C0229w3.m149a(this.f192239c, C0229w3.m149a(this.f192238b, this.f192237a.hashCode() * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("MessageSavePaymentMethodOption(title=");
            sb.append(this.f192237a);
            sb.append(", subtitle=");
            sb.append(this.f192238b);
            sb.append(", screenTitle=");
            sb.append(this.f192239c);
            sb.append(", screenText=");
            return C0245y.m153a(sb, this.f192240d, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.v0$b */
    /* JADX INFO: loaded from: classes.dex */
    public static final class b extends AbstractC27154v0 {

        /* JADX INFO: renamed from: a */
        public static final b f192241a = new b();

        public b() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.v0$c */
    public static final class c extends AbstractC27154v0 {

        /* JADX INFO: renamed from: a */
        public final String f192242a;

        /* JADX INFO: renamed from: b */
        public final String f192243b;

        /* JADX INFO: renamed from: c */
        public final String f192244c;

        /* JADX INFO: renamed from: d */
        public final String f192245d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String title, String subtitle, String screenTitle, String screenText) {
            super(0);
            Intrinsics.m151744j(title, "title");
            Intrinsics.m151744j(subtitle, "subtitle");
            Intrinsics.m151744j(screenTitle, "screenTitle");
            Intrinsics.m151744j(screenText, "screenText");
            this.f192242a = title;
            this.f192243b = subtitle;
            this.f192244c = screenTitle;
            this.f192245d = screenText;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.m151739e(this.f192242a, cVar.f192242a) && Intrinsics.m151739e(this.f192243b, cVar.f192243b) && Intrinsics.m151739e(this.f192244c, cVar.f192244c) && Intrinsics.m151739e(this.f192245d, cVar.f192245d);
        }

        public final int hashCode() {
            return this.f192245d.hashCode() + C0229w3.m149a(this.f192244c, C0229w3.m149a(this.f192243b, this.f192242a.hashCode() * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("SwitchSavePaymentMethodOption(title=");
            sb.append(this.f192242a);
            sb.append(", subtitle=");
            sb.append(this.f192243b);
            sb.append(", screenTitle=");
            sb.append(this.f192244c);
            sb.append(", screenText=");
            return C0245y.m153a(sb, this.f192245d, ')');
        }
    }

    public AbstractC27154v0() {
    }

    public /* synthetic */ AbstractC27154v0(int i3) {
        this();
    }
}
