package ru.yoomoney.sdk.kassa.payments.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.e */
/* JADX INFO: loaded from: classes14.dex */
public abstract class AbstractC27374e {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.e$a */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class a extends AbstractC27374e {

        /* JADX INFO: renamed from: a */
        public static final a f192723a = new a();

        public a() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.e$b */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class b extends AbstractC27374e {

        /* JADX INFO: renamed from: a */
        public static final b f192724a = new b();

        public b() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.e$c */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class c extends AbstractC27374e {

        /* JADX INFO: renamed from: a */
        public static final c f192725a = new c();

        public c() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.e$d */
    public static final class d extends AbstractC27374e {

        /* JADX INFO: renamed from: a */
        public static final d f192726a = new d();

        public d() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.e$e */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class e extends AbstractC27374e {

        /* JADX INFO: renamed from: a */
        public final int f192727a;

        /* JADX INFO: renamed from: b */
        public final int f192728b;

        /* JADX INFO: renamed from: c */
        public final Integer f192729c;

        /* JADX INFO: renamed from: d */
        public final Integer f192730d;

        public e(int i3, int i4, Integer num, Integer num2) {
            super(0);
            this.f192727a = i3;
            this.f192728b = i4;
            this.f192729c = num;
            this.f192730d = num2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return this.f192727a == eVar.f192727a && this.f192728b == eVar.f192728b && Intrinsics.m151739e(this.f192729c, eVar.f192729c) && Intrinsics.m151739e(this.f192730d, eVar.f192730d);
        }

        public final int hashCode() {
            int i3 = (this.f192728b + (this.f192727a * 31)) * 31;
            Integer num = this.f192729c;
            int iHashCode = (i3 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.f192730d;
            return iHashCode + (num2 != null ? num2.hashCode() : 0);
        }

        public final String toString() {
            return "SMS(nextSessionTimeLeft=" + this.f192727a + ", codeLength=" + this.f192728b + ", attemptsCount=" + this.f192729c + ", attemptsLeft=" + this.f192730d + ')';
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.e$f */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class f extends AbstractC27374e {

        /* JADX INFO: renamed from: a */
        public static final f f192731a = new f();

        public f() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.e$g */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class g extends AbstractC27374e {

        /* JADX INFO: renamed from: a */
        public static final g f192732a = new g();

        public g() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.e$h */
    public static final class h extends AbstractC27374e {

        /* JADX INFO: renamed from: a */
        public static final h f192733a = new h();

        public h() {
            super(0);
        }
    }

    public AbstractC27374e() {
    }

    public /* synthetic */ AbstractC27374e(int i3) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public final EnumC27372d m167030a() {
        if (this instanceof e) {
            return EnumC27372d.SMS;
        }
        if (this instanceof g) {
            return EnumC27372d.TOTP;
        }
        if (this instanceof d) {
            return EnumC27372d.PUSH;
        }
        if (this instanceof f) {
            return EnumC27372d.SECURE_PASSWORD;
        }
        if (this instanceof c) {
            return EnumC27372d.OAUTH_TOKEN;
        }
        return this instanceof a ? EnumC27372d.EMERGENCY : EnumC27372d.UNKNOWN;
    }
}
