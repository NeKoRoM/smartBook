package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.BuildConfig;
import io.appmetrica.analytics.coreutils.internal.executors.BlockingExecutor;
import io.appmetrica.analytics.coreutils.internal.network.UserAgent;
import io.appmetrica.analytics.networktasks.internal.AESRSARequestBodyEncrypter;
import io.appmetrica.analytics.networktasks.internal.AllHostsExponentialBackoffPolicy;
import io.appmetrica.analytics.networktasks.internal.DefaultResponseValidityChecker;
import io.appmetrica.analytics.networktasks.internal.ExponentialBackoffDataHolder;
import io.appmetrica.analytics.networktasks.internal.FullUrlFormer;
import io.appmetrica.analytics.networktasks.internal.NetworkTask;
import io.appmetrica.analytics.networktasks.internal.RequestDataHolder;
import io.appmetrica.analytics.networktasks.internal.ResponseDataHolder;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.qd */
/* JADX INFO: loaded from: classes4.dex */
public final class C24394qd {

    /* JADX INFO: renamed from: a */
    public static final C24394qd f165578a = new C24394qd();

    /* JADX INFO: renamed from: b */
    public static final LinkedHashMap f165579b = new LinkedHashMap();

    /* JADX INFO: renamed from: c */
    public static final String f165580c = UserAgent.getFor(BuildConfig.LIBRARY_PACKAGE_NAME, "7.2.1", "50115794");

    /* JADX INFO: renamed from: a */
    public static final NetworkTask m145711a(C24123g5 c24123g5) {
        AESRSARequestBodyEncrypter aESRSARequestBodyEncrypter = new AESRSARequestBodyEncrypter();
        C24475tg c24475tg = new C24475tg(aESRSARequestBodyEncrypter);
        C24444sb c24444sb = new C24444sb(c24123g5);
        return new NetworkTask(new BlockingExecutor(), new C24494u9(c24123g5.f164837a), new AllHostsExponentialBackoffPolicy(f165578a.m145712a(EnumC24342od.REPORT)), new C23686Og(c24123g5, c24475tg, c24444sb, new FullUrlFormer(c24475tg, c24444sb), new RequestDataHolder(), new ResponseDataHolder(new DefaultResponseValidityChecker()), c24123g5.m145170h(), c24123g5.m145177o(), c24123g5.m145183u(), aESRSARequestBodyEncrypter), CollectionsKt.m151033e(new C24141gn()), f165580c);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized ExponentialBackoffDataHolder m145712a(EnumC24342od enumC24342od) {
        Object exponentialBackoffDataHolder;
        try {
            LinkedHashMap linkedHashMap = f165579b;
            exponentialBackoffDataHolder = linkedHashMap.get(enumC24342od);
            if (exponentialBackoffDataHolder == null) {
                exponentialBackoffDataHolder = new ExponentialBackoffDataHolder(new C24469ta(C24235ka.f165164C.m145391w(), enumC24342od));
                linkedHashMap.put(enumC24342od, exponentialBackoffDataHolder);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (ExponentialBackoffDataHolder) exponentialBackoffDataHolder;
    }
}
