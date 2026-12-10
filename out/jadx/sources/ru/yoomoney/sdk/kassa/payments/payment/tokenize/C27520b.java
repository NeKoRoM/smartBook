package ru.yoomoney.sdk.kassa.payments.payment.tokenize;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.DelayKt;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.Amount;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27367a0;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27369b0;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27384j;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27387k0;
import ru.yoomoney.sdk.kassa.payments.model.C27375e0;
import ru.yoomoney.sdk.kassa.payments.model.C27404o0;
import ru.yoomoney.sdk.kassa.payments.model.C27421y;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.tokenize.b */
/* JADX INFO: loaded from: classes.dex */
public final class C27520b implements InterfaceC27525g {

    /* JADX INFO: renamed from: a */
    public final boolean f193139a;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.tokenize.b$a */
    /* JADX INFO: loaded from: classes9.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.payment.tokenize.MockTokenizeRepository", m151441f = "MockTokenizeRepository.kt", m151442l = {46}, m151443m = "getToken")
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public C27520b f193140l;

        /* JADX INFO: renamed from: m */
        public AbstractC27367a0 f193141m;

        /* JADX INFO: renamed from: n */
        public AbstractC27369b0 f193142n;

        /* JADX INFO: renamed from: o */
        public AbstractC27384j f193143o;

        /* JADX INFO: renamed from: p */
        public boolean f193144p;

        /* JADX INFO: renamed from: q */
        public boolean f193145q;

        /* JADX INFO: renamed from: r */
        public /* synthetic */ Object f193146r;

        /* JADX INFO: renamed from: t */
        public int f193148t;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f193146r = obj;
            this.f193148t |= Integer.MIN_VALUE;
            return C27520b.this.mo167076c(null, null, null, false, false, null, this);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.tokenize.b$b */
    /* JADX INFO: loaded from: classes10.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.payment.tokenize.MockTokenizeRepository", m151441f = "MockTokenizeRepository.kt", m151442l = {IronSourceConstants.TEST_SUITE_OPENED_SUCCESSFULLY}, m151443m = "getToken")
    public static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public C27520b f193149l;

        /* JADX INFO: renamed from: m */
        public C27421y f193150m;

        /* JADX INFO: renamed from: n */
        public Amount f193151n;

        /* JADX INFO: renamed from: o */
        public String f193152o;

        /* JADX INFO: renamed from: p */
        public AbstractC27384j f193153p;

        /* JADX INFO: renamed from: q */
        public boolean f193154q;

        /* JADX INFO: renamed from: r */
        public /* synthetic */ Object f193155r;

        /* JADX INFO: renamed from: t */
        public int f193157t;

        public b(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f193155r = obj;
            this.f193157t |= Integer.MIN_VALUE;
            return C27520b.this.mo167074a(null, null, null, false, null, null, this);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.tokenize.b$c */
    /* JADX INFO: loaded from: classes5.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.payment.tokenize.MockTokenizeRepository", m151441f = "MockTokenizeRepository.kt", m151442l = {96}, m151443m = "getToken")
    public static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public C27520b f193158l;

        /* JADX INFO: renamed from: m */
        public Amount f193159m;

        /* JADX INFO: renamed from: n */
        public AbstractC27384j f193160n;

        /* JADX INFO: renamed from: o */
        public String f193161o;

        /* JADX INFO: renamed from: p */
        public boolean f193162p;

        /* JADX INFO: renamed from: q */
        public /* synthetic */ Object f193163q;

        /* JADX INFO: renamed from: s */
        public int f193165s;

        public c(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f193163q = obj;
            this.f193165s |= Integer.MIN_VALUE;
            return C27520b.this.mo167075b(null, null, false, null, null, null, this);
        }
    }

    public C27520b(boolean z2) {
        this.f193139a = z2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.kassa.payments.payment.tokenize.InterfaceC27525g
    /* JADX INFO: renamed from: a */
    public final Object mo167074a(AbstractC27367a0 abstractC27367a0, C27421y c27421y, Amount amount, boolean z2, String str, AbstractC27384j abstractC27384j, Continuation continuation) {
        b bVar;
        C27520b c27520b;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i3 = bVar.f193157t;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bVar.f193157t = i3 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object obj = bVar.f193155r;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = bVar.f193157t;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            bVar.f193149l = this;
            bVar.f193150m = c27421y;
            bVar.f193151n = amount;
            bVar.f193152o = str;
            bVar.f193153p = abstractC27384j;
            bVar.f193154q = z2;
            bVar.f193157t = 1;
            if (DelayKt.m158438b(1000L, bVar) == objF) {
                return objF;
            }
            c27520b = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z2 = bVar.f193154q;
            abstractC27384j = bVar.f193153p;
            str = bVar.f193152o;
            amount = bVar.f193151n;
            c27421y = bVar.f193150m;
            c27520b = bVar.f193149l;
            ResultKt.m150695b(obj);
        }
        if (c27520b.f193139a) {
            return new AbstractC27387k0.a(new C27404o0(0));
        }
        return new AbstractC27387k0.b(new C27375e0("THIS IS A TEST TOKEN. \nTo get production token, remove mockConfiguration from your TestParameters object, that is used in Checkout.createTokenizeIntent()). \n\nParameters: " + c27421y + ", " + amount + ", " + z2 + ", " + str + ", " + abstractC27384j, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.kassa.payments.payment.tokenize.InterfaceC27525g
    /* JADX INFO: renamed from: b */
    public final Object mo167075b(Amount amount, AbstractC27367a0 abstractC27367a0, boolean z2, AbstractC27384j abstractC27384j, String str, String str2, Continuation continuation) {
        c cVar;
        C27520b c27520b;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i3 = cVar.f193165s;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                cVar.f193165s = i3 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object obj = cVar.f193163q;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = cVar.f193165s;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            cVar.f193158l = this;
            cVar.f193159m = amount;
            cVar.f193160n = abstractC27384j;
            cVar.f193161o = str2;
            cVar.f193162p = z2;
            cVar.f193165s = 1;
            if (DelayKt.m158438b(1000L, cVar) == objF) {
                return objF;
            }
            c27520b = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z2 = cVar.f193162p;
            str2 = cVar.f193161o;
            abstractC27384j = cVar.f193160n;
            amount = cVar.f193159m;
            c27520b = cVar.f193158l;
            ResultKt.m150695b(obj);
        }
        if (c27520b.f193139a) {
            return new AbstractC27387k0.a(new C27404o0(0));
        }
        return new AbstractC27387k0.b(new C27375e0("THIS IS A TEST TOKEN. \nTo get production token, remove mockConfiguration from your TestParameters object, that is used in Checkout.createTokenizeIntent()). \n\nParameters: " + amount + ", " + z2 + ", " + str2 + ", " + abstractC27384j, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.kassa.payments.payment.tokenize.InterfaceC27525g
    /* JADX INFO: renamed from: c */
    public final Object mo167076c(Amount amount, AbstractC27367a0 abstractC27367a0, AbstractC27369b0 abstractC27369b0, boolean z2, boolean z3, AbstractC27384j abstractC27384j, Continuation continuation) {
        a aVar;
        C27520b c27520b;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i3 = aVar.f193148t;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                aVar.f193148t = i3 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f193146r;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = aVar.f193148t;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            aVar.f193140l = this;
            aVar.f193141m = abstractC27367a0;
            aVar.f193142n = abstractC27369b0;
            aVar.f193143o = abstractC27384j;
            aVar.f193144p = z2;
            aVar.f193145q = z3;
            aVar.f193148t = 1;
            if (DelayKt.m158438b(1000L, aVar) == objF) {
                return objF;
            }
            c27520b = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z3 = aVar.f193145q;
            z2 = aVar.f193144p;
            abstractC27384j = aVar.f193143o;
            abstractC27369b0 = aVar.f193142n;
            abstractC27367a0 = aVar.f193141m;
            c27520b = aVar.f193140l;
            ResultKt.m150695b(obj);
        }
        if (c27520b.f193139a) {
            return new AbstractC27387k0.a(new C27404o0(0));
        }
        return new AbstractC27387k0.b(new C27375e0("THIS IS A TEST TOKEN. \nTo get production token, remove mockConfiguration from your TestParameters object, that is used in Checkout.createTokenizeIntent()). \n\nParameters: " + abstractC27367a0 + ", " + abstractC27369b0 + ", " + z2 + ", " + z3 + ", " + abstractC27384j, null));
    }
}
