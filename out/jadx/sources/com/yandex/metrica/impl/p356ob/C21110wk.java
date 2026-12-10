package com.yandex.metrica.impl.p356ob;

import android.annotation.TargetApi;
import android.content.Context;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import com.group_ib.sdk.AbstractC12608w1;
import com.yandex.metrica.DoNotInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.wk */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150669bv = {1, 0, 3}, m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\n"}, m150671d2 = {"Lcom/yandex/metrica/impl/ob/wk;", "", "Landroid/content/Context;", "context", "", "Lcom/yandex/metrica/impl/ob/uk;", "a", "(Landroid/content/Context;)Ljava/util/List;", "<init>", "()V", "mobmetricalib_publicBinaryProdRelease"}, m150672k = 1, m150673mv = {1, 1, 15})
@TargetApi(23)
@DoNotInline
public final class C21110wk {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C21110wk f149164a = new C21110wk();

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.wk$a */
    /* JADX INFO: loaded from: classes.dex */
    static final class a<T, R> implements InterfaceC20415Wm<SubscriptionManager, List<? extends SubscriptionInfo>> {

        /* JADX INFO: renamed from: a */
        public static final a f149165a = new a();

        a() {
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20415Wm
        /* JADX INFO: renamed from: a */
        public List<? extends SubscriptionInfo> mo130323a(SubscriptionManager subscriptionManager) {
            return AbstractC12608w1.m89171a(subscriptionManager).getActiveSubscriptionInfoList();
        }
    }

    private C21110wk() {
    }

    @JvmStatic
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final List<C21056uk> m133346a(@NotNull Context context) {
        List list = (List) C20345U2.m131402a(a.f149165a, context, "telephony_subscription_service", "getting active subcription info list", "SubscriptionManager");
        if (list == null) {
            return CollectionsKt.m151042n();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            SubscriptionInfo subscriptionInfoM133297a = AbstractC21088vp.m133297a(it.next());
            Integer numM133391a = C20345U2.m131417a(29) ? C21137xk.m133391a(subscriptionInfoM133297a) : Integer.valueOf(subscriptionInfoM133297a.getMcc());
            Integer numM133392b = C20345U2.m131417a(29) ? C21137xk.m133392b(subscriptionInfoM133297a) : Integer.valueOf(subscriptionInfoM133297a.getMnc());
            boolean z2 = subscriptionInfoM133297a.getDataRoaming() == 1;
            CharSequence carrierName = subscriptionInfoM133297a.getCarrierName();
            arrayList.add(new C21056uk(numM133391a, numM133392b, z2, carrierName != null ? carrierName.toString() : null));
        }
        return arrayList;
    }
}
