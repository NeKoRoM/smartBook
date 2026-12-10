package io.appmetrica.analytics.impl;

import android.annotation.TargetApi;
import android.content.Context;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import com.yandex.metrica.impl.p356ob.AbstractC21088vp;
import io.appmetrica.analytics.coreapi.internal.annotations.DoNotInline;
import io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.pk */
/* JADX INFO: loaded from: classes.dex */
@DoNotInline
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\t"}, m150671d2 = {"Lio/appmetrica/analytics/impl/pk;", "", "Landroid/content/Context;", "context", "", "Lio/appmetrica/analytics/impl/jk;", "a", "<init>", "()V", "analytics_binaryProdRelease"}, m150672k = 1, m150673mv = {1, 6, 0})
@TargetApi(23)
public final class C24375pk {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C24375pk f165535a = new C24375pk();

    private C24375pk() {
    }

    @JvmStatic
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final List<C24219jk> m145671a(@NotNull Context context) {
        List list = (List) SystemServiceUtils.accessSystemServiceByNameSafely(context, "telephony_subscription_service", "getting active subcription info list", "SubscriptionManager", new FunctionWithThrowable() { // from class: io.appmetrica.analytics.impl.ep
            @Override // io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable
            public final Object apply(Object obj) {
                return C24375pk.m145672a((SubscriptionManager) obj);
            }
        });
        if (list == null) {
            return CollectionsKt.m151042n();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            SubscriptionInfo subscriptionInfoM133297a = AbstractC21088vp.m133297a(it.next());
            Integer numM145734a = AndroidUtils.isApiAchieved(29) ? C24401qk.m145734a(subscriptionInfoM133297a) : Integer.valueOf(subscriptionInfoM133297a.getMcc());
            Integer numM145735b = AndroidUtils.isApiAchieved(29) ? C24401qk.m145735b(subscriptionInfoM133297a) : Integer.valueOf(subscriptionInfoM133297a.getMnc());
            boolean z2 = subscriptionInfoM133297a.getDataRoaming() == 1;
            CharSequence carrierName = subscriptionInfoM133297a.getCarrierName();
            arrayList.add(new C24219jk(numM145734a, numM145735b, z2, carrierName != null ? carrierName.toString() : null));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final List m145672a(SubscriptionManager subscriptionManager) {
        return subscriptionManager.getActiveSubscriptionInfoList();
    }
}
