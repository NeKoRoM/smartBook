package com.yandex.metrica.impl.p356ob;

import com.json.mediationsdk.metadata.C13781a;
import com.yandex.metrica.IParamsCallback;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.wi */
/* JADX INFO: loaded from: classes5.dex */
public final class C21108wi {

    /* JADX INFO: renamed from: a */
    @NotNull
    private C21135xi f149162a = new C21135xi();

    @Nullable
    /* JADX INFO: renamed from: a */
    public final C20659g1 m133341a(@NotNull String str) {
        Boolean boolM133388b;
        String str2;
        C21135xi c21135xi = this.f149162a;
        if (str.hashCode() != 949037879 || !str.equals(IParamsCallback.YANDEX_MOBILE_METRICA_FEATURE_LIB_SSL_ENABLED) || (boolM133388b = c21135xi.m133388b()) == null) {
            return null;
        }
        boolean zBooleanValue = boolM133388b.booleanValue();
        EnumC20605e1 enumC20605e1M133389c = c21135xi.m133389c();
        String strM133387a = c21135xi.m133387a();
        if (zBooleanValue) {
            str2 = C13781a.f101796g;
        } else {
            if (zBooleanValue) {
                throw new NoWhenBranchMatchedException();
            }
            str2 = "false";
        }
        return new C20659g1(str2, enumC20605e1M133389c, strM133387a);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final synchronized C21135xi m133342a() {
        return this.f149162a;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m133343a(@NotNull C21135xi c21135xi) {
        this.f149162a = c21135xi;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m133344a(@NotNull List<String> list, @NotNull Map<String, C20659g1> map) {
        Boolean boolM133388b;
        String str;
        try {
            for (String str2 : list) {
                if (str2.hashCode() == 949037879 && str2.equals(IParamsCallback.YANDEX_MOBILE_METRICA_FEATURE_LIB_SSL_ENABLED) && (boolM133388b = this.f149162a.m133388b()) != null) {
                    boolean zBooleanValue = boolM133388b.booleanValue();
                    EnumC20605e1 enumC20605e1M133389c = this.f149162a.m133389c();
                    String strM133387a = this.f149162a.m133387a();
                    if (zBooleanValue) {
                        str = C13781a.f101796g;
                    } else {
                        if (zBooleanValue) {
                            throw new NoWhenBranchMatchedException();
                        }
                        str = "false";
                    }
                    map.put(IParamsCallback.YANDEX_MOBILE_METRICA_FEATURE_LIB_SSL_ENABLED, new C20659g1(str, enumC20605e1M133389c, strM133387a));
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
