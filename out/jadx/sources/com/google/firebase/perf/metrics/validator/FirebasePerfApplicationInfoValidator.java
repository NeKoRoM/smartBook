package com.google.firebase.perf.metrics.validator;

import com.google.firebase.perf.logging.AndroidLogger;
import com.google.firebase.perf.p201v1.ApplicationInfo;

/* JADX INFO: loaded from: classes14.dex */
public class FirebasePerfApplicationInfoValidator extends PerfMetricValidator {

    /* JADX INFO: renamed from: b */
    private static final AndroidLogger f91549b = AndroidLogger.m85770e();

    /* JADX INFO: renamed from: a */
    private final ApplicationInfo f91550a;

    FirebasePerfApplicationInfoValidator(ApplicationInfo applicationInfo) {
        this.f91550a = applicationInfo;
    }

    /* JADX INFO: renamed from: g */
    private boolean m85860g() {
        ApplicationInfo applicationInfo = this.f91550a;
        if (applicationInfo == null) {
            f91549b.m85779j("ApplicationInfo is null");
            return false;
        }
        if (!applicationInfo.m86140s()) {
            f91549b.m85779j("GoogleAppId is null");
            return false;
        }
        if (!this.f91550a.m86138q()) {
            f91549b.m85779j("AppInstanceId is null");
            return false;
        }
        if (!this.f91550a.m86139r()) {
            f91549b.m85779j("ApplicationProcessState is null");
            return false;
        }
        if (!this.f91550a.m86137p()) {
            return true;
        }
        if (!this.f91550a.m86136m().m86109l()) {
            f91549b.m85779j("AndroidAppInfo.packageName is null");
            return false;
        }
        if (this.f91550a.m86136m().m86110m()) {
            return true;
        }
        f91549b.m85779j("AndroidAppInfo.sdkVersion is null");
        return false;
    }

    @Override // com.google.firebase.perf.metrics.validator.PerfMetricValidator
    /* JADX INFO: renamed from: c */
    public boolean mo85861c() {
        if (m85860g()) {
            return true;
        }
        f91549b.m85779j("ApplicationInfo is invalid");
        return false;
    }
}
