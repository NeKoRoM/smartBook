package com.yandex.metrica.impl.p356ob;

import android.annotation.TargetApi;
import android.telephony.CellIdentityLte;
import com.google.api.Service;
import com.yandex.metrica.DoNotInline;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fk */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150669bv = {1, 0, 3}, m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, m150671d2 = {"Lcom/yandex/metrica/impl/ob/fk;", "", "Landroid/telephony/CellIdentityLte;", "cellIdentityLte", "", "a", "(Landroid/telephony/CellIdentityLte;)I", "<init>", "()V", "mobmetricalib_publicBinaryProdRelease"}, m150672k = 1, m150673mv = {1, 1, 15})
@TargetApi(Service.MONITORING_FIELD_NUMBER)
@DoNotInline
public final class C20651fk {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C20651fk f147404a = new C20651fk();

    private C20651fk() {
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final int m132129a(@NotNull CellIdentityLte cellIdentityLte) {
        return cellIdentityLte.getBandwidth();
    }
}
