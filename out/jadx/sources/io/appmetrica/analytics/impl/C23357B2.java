package io.appmetrica.analytics.impl;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import com.google.api.Service;
import io.appmetrica.analytics.coreapi.internal.annotations.DoNotInline;
import io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.B2 */
/* JADX INFO: loaded from: classes9.dex */
@DoNotInline
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¨\u0006\n"}, m150671d2 = {"Lio/appmetrica/analytics/impl/B2;", "", "Landroid/content/Context;", "context", "Lio/appmetrica/analytics/impl/d2;", "converter", "Lio/appmetrica/analytics/impl/E2;", "a", "<init>", "()V", "analytics_binaryProdRelease"}, m150672k = 1, m150673mv = {1, 6, 0})
@TargetApi(Service.MONITORING_FIELD_NUMBER)
public final class C23357B2 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C23357B2 f162985a = new C23357B2();

    private C23357B2() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final EnumC23407D2 m143970a(C24040d2 c24040d2, UsageStatsManager usageStatsManager) {
        int appStandbyBucket = usageStatsManager.getAppStandbyBucket();
        c24040d2.getClass();
        if (AndroidUtils.isApiAchieved(28)) {
            if (AndroidUtils.isApiAchieved(30) && appStandbyBucket == 45) {
                return EnumC23407D2.RESTRICTED;
            }
            if (appStandbyBucket == 10) {
                return EnumC23407D2.ACTIVE;
            }
            if (appStandbyBucket == 20) {
                return EnumC23407D2.WORKING_SET;
            }
            if (appStandbyBucket == 30) {
                return EnumC23407D2.FREQUENT;
            }
            if (appStandbyBucket == 40) {
                return EnumC23407D2.RARE;
            }
        }
        return null;
    }

    @JvmStatic
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final C23432E2 m143971a(@NotNull Context context, @NotNull final C24040d2 converter) {
        return new C23432E2((EnumC23407D2) SystemServiceUtils.accessSystemServiceByNameSafely(context, "usagestats", "getting app standby bucket", "usageStatsManager", new FunctionWithThrowable() { // from class: io.appmetrica.analytics.impl.eo
            @Override // io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable
            public final Object apply(Object obj) {
                return C23357B2.m143970a(converter, (UsageStatsManager) obj);
            }
        }), (Boolean) SystemServiceUtils.accessSystemServiceByNameSafely(context, "activity", "getting is background restricted", "activityManager", new FunctionWithThrowable() { // from class: io.appmetrica.analytics.impl.fo
            @Override // io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable
            public final Object apply(Object obj) {
                return C23357B2.m143972a((ActivityManager) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final Boolean m143972a(ActivityManager activityManager) {
        return Boolean.valueOf(activityManager.isBackgroundRestricted());
    }
}
