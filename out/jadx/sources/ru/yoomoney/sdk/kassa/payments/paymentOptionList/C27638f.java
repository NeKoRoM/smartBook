package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.Amount;
import ru.yoomoney.sdk.kassa.payments.model.C27405p;
import ru.yoomoney.sdk.kassa.payments.model.ConfirmationType;
import ru.yoomoney.sdk.kassa.payments.model.EnumC27378g;
import ru.yoomoney.sdk.kassa.payments.model.LinkedCard;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.f */
/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class C27638f extends Lambda implements Function0<LinkedCard> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Iterator f193506g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C27642g f193507h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ Amount f193508i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C27405p f193509j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27638f(Iterator it, C27642g c27642g, Amount amount, C27405p c27405p) {
        super(0);
        this.f193506g = it;
        this.f193507h = c27642g;
        this.f193508i = amount;
        this.f193509j = c27405p;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String strB = SequencesKt.m157794B(SequencesKt.m157804L(SequencesKt.m157786j(new C27634e(this.f193507h)), 16), "", null, null, 0, null, null, 62, null);
        int iIntValue = ((Number) this.f193506g.next()).intValue();
        C27642g c27642g = this.f193507h;
        c27642g.getClass();
        return new LinkedCard(iIntValue, this.f193508i, this.f193509j, null, null, strB, EnumC27378g.values()[c27642g.f193520d.nextInt(EnumC27378g.values().length)], StringsKt.m157989I0(strB, 4, 12, StringsKt.m157959F("*", 8)).toString(), this.f193507h.f193520d.nextInt(10) < 5 ? "testCardName" : null, true, true, CollectionsKt.m151033e(ConfirmationType.REDIRECT), false);
    }
}
