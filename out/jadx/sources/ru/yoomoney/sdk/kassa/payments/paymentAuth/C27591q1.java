package ru.yoomoney.sdk.kassa.payments.paymentAuth;

import java.util.Comparator;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27374e;
import ru.yoomoney.sdk.kassa.payments.model.EnumC27372d;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.q1 */
/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class C27591q1 implements Function2<EnumC27372d, AbstractC27374e[], AbstractC27374e> {

    /* JADX INFO: renamed from: b */
    public final C27527a f193377b = new C27527a();

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.q1$a */
    public static final class a extends Lambda implements Function1<AbstractC27374e, Boolean> {
        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            AbstractC27374e it = (AbstractC27374e) obj;
            Intrinsics.m151744j(it, "it");
            C27527a c27527a = C27591q1.this.f193377b;
            return Boolean.valueOf(ArraysKt.m150978h0(c27527a.f193183b, it.m167030a()));
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.q1$b */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class b extends Lambda implements Function2<AbstractC27374e, AbstractC27374e, Integer> {
        public b() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C27527a c27527a = C27591q1.this.f193377b;
            EnumC27372d enumC27372dM167030a = ((AbstractC27374e) obj).m167030a();
            EnumC27372d enumC27372dM167030a2 = ((AbstractC27374e) obj2).m167030a();
            if (!ArraysKt.m150978h0(c27527a.f193183b, enumC27372dM167030a)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (ArraysKt.m150978h0(c27527a.f193183b, enumC27372dM167030a2)) {
                return Integer.valueOf(enumC27372dM167030a == enumC27372dM167030a2 ? 0 : enumC27372dM167030a.compareTo(enumC27372dM167030a2));
            }
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    /* JADX INFO: renamed from: b */
    public static final int m167098b(Function2 tmp0, Object obj, Object obj2) {
        Intrinsics.m151744j(tmp0, "$tmp0");
        return ((Number) tmp0.invoke(obj, obj2)).intValue();
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final AbstractC27374e invoke(EnumC27372d defaultAuthType, AbstractC27374e[] authTypeStates) {
        Intrinsics.m151744j(defaultAuthType, "defaultAuthType");
        Intrinsics.m151744j(authTypeStates, "authTypeStates");
        AbstractC27374e abstractC27374e = null;
        AbstractC27374e[] abstractC27374eArr = ArraysKt.m150978h0(this.f193377b.f193183b, defaultAuthType) ? authTypeStates : null;
        if (abstractC27374eArr != null) {
            for (AbstractC27374e abstractC27374e2 : abstractC27374eArr) {
                if (abstractC27374e2.m167030a() == defaultAuthType) {
                    abstractC27374e = abstractC27374e2;
                    break;
                }
            }
            if (abstractC27374e != null) {
                return abstractC27374e;
            }
        }
        Sequence sequenceR = SequencesKt.m157815r(ArraysKt.m150968c0(authTypeStates), new a());
        final b bVar = new b();
        return (AbstractC27374e) SequencesKt.m157818u(SequencesKt.m157802J(sequenceR, new Comparator() { // from class: ru.yoomoney.sdk.kassa.payments.paymentAuth.r1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C27591q1.m167098b(bVar, obj, obj2);
            }
        }));
    }
}
