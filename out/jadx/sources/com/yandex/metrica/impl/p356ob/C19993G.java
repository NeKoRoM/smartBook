package com.yandex.metrica.impl.p356ob;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import com.google.api.Service;
import com.yandex.metrica.DoNotInline;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.G */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150669bv = {1, 0, 3}, m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b"}, m150671d2 = {"Lcom/yandex/metrica/impl/ob/G;", "", "Landroid/content/Context;", "context", "Lcom/yandex/metrica/impl/ob/D;", "converter", "Lcom/yandex/metrica/impl/ob/H;", "a", "(Landroid/content/Context;Lcom/yandex/metrica/impl/ob/D;)Lcom/yandex/metrica/impl/ob/H;", "<init>", "()V", "mobmetricalib_publicBinaryProdRelease"}, m150672k = 1, m150673mv = {1, 1, 15})
@TargetApi(Service.MONITORING_FIELD_NUMBER)
@DoNotInline
public final class C19993G {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C19993G f145194a = new C19993G();

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.G$a */
    /* JADX INFO: loaded from: classes7.dex */
    static final class a<T, R> implements InterfaceC20415Wm<UsageStatsManager, C20018H.a> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C19918D f145195a;

        a(C19918D c19918d) {
            this.f145195a = c19918d;
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20415Wm
        /* JADX INFO: renamed from: a */
        public C20018H.a mo130323a(UsageStatsManager usageStatsManager) {
            C19918D c19918d = this.f145195a;
            int appStandbyBucket = usageStatsManager.getAppStandbyBucket();
            c19918d.getClass();
            if (C20345U2.m131417a(28)) {
                if (C20345U2.m131417a(30) && appStandbyBucket == 45) {
                    return C20018H.a.RESTRICTED;
                }
                if (appStandbyBucket == 10) {
                    return C20018H.a.ACTIVE;
                }
                if (appStandbyBucket == 20) {
                    return C20018H.a.WORKING_SET;
                }
                if (appStandbyBucket == 30) {
                    return C20018H.a.FREQUENT;
                }
                if (appStandbyBucket == 40) {
                    return C20018H.a.RARE;
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.G$b */
    /* JADX INFO: loaded from: classes4.dex */
    static final class b<T, R> implements InterfaceC20415Wm<ActivityManager, Boolean> {

        /* JADX INFO: renamed from: a */
        public static final b f145196a = new b();

        b() {
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20415Wm
        /* JADX INFO: renamed from: a */
        public Boolean mo130323a(ActivityManager activityManager) {
            return Boolean.valueOf(activityManager.isBackgroundRestricted());
        }
    }

    private C19993G() {
    }

    @JvmStatic
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final C20018H m130322a(@NotNull Context context, @NotNull C19918D converter) {
        return new C20018H((C20018H.a) C20345U2.m131402a(new a(converter), context, "usagestats", "getting app standby bucket", "usageStatsManager"), (Boolean) C20345U2.m131402a(b.f145196a, context, "activity", "getting is background restricted", "activityManager"));
    }
}
