package ru.yoomoney.sdk.kassa.payments.utils;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ru.yoomoney.sdk.kassa.payments.R;
import ru.yoomoney.sdk.kassa.payments.model.EnumC27378g;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.utils.c */
/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class C27868c {

    /* JADX INFO: renamed from: a */
    public static final int f194144a = R.drawable.f191214o0;

    /* JADX INFO: renamed from: b */
    public static final Lazy f194145b = LazyKt.m150666b(a.f194146g);

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.utils.c$a */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<List<? extends C27866a>> {

        /* JADX INFO: renamed from: g */
        public static final a f194146g = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C27867b.m167194a();
        }
    }

    /* JADX INFO: renamed from: a */
    public static final int m167195a(String pan) {
        Intrinsics.m151744j(pan, "pan");
        String strE1 = StringsKt.m158069E1(StringsKt.m157963J(pan, " ", "", false, 4, null), 6);
        int i3 = f194144a;
        Iterator it = ((List) f194145b.getValue()).iterator();
        while (true) {
            Object obj = null;
            if (!it.hasNext()) {
                break;
            }
            C27866a c27866a = (C27866a) it.next();
            for (Object obj2 : c27866a.f194142c) {
                if (Intrinsics.m151739e((String) obj2, strE1)) {
                    obj = obj2;
                    break;
                }
            }
            if (((String) obj) != null) {
                i3 = c27866a.f194143d;
            }
        }
        int i4 = f194144a;
        if (i3 != i4) {
            return i3;
        }
        if (StringsKt.m157971R(pan, "4", false, 2, null)) {
            return R.drawable.f191230y;
        }
        return StringsKt.m157971R(pan, CampaignEx.CLICKMODE_ON, false, 2, null) ? R.drawable.f191229x : i4;
    }

    /* JADX INFO: renamed from: b */
    public static final int m167196b(String pan, EnumC27378g brand) {
        Intrinsics.m151744j(pan, "pan");
        Intrinsics.m151744j(brand, "brand");
        int iM167195a = m167195a(pan);
        Integer numValueOf = Integer.valueOf(iM167195a);
        if (iM167195a == f194144a) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        Intrinsics.m151744j(brand, "<this>");
        switch (brand) {
            case MASTER_CARD:
                return R.drawable.f191229x;
            case VISA:
                return R.drawable.f191230y;
            case MIR:
                return R.drawable.f191167I;
            case AMERICAN_EXPRESS:
                return R.drawable.f191231z;
            case JCB:
                return R.drawable.f191165G;
            case CUP:
                return R.drawable.f191160B;
            case DINERS_CLUB:
                return R.drawable.f191162D;
            case BANK_CARD:
                return R.drawable.f191159A;
            case DISCOVER_CARD:
                return R.drawable.f191163E;
            case INSTA_PAYMENT:
            case INSTA_PAYMENT_TM:
                return R.drawable.f191164F;
            case LASER:
                return R.drawable.f191166H;
            case DANKORT:
                return R.drawable.f191161C;
            case SOLO:
                return R.drawable.f191168J;
            case SWITCH:
                return R.drawable.f191169K;
            case UNKNOWN:
                return R.drawable.f191214o0;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
