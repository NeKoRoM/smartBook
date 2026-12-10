package com.yandex.div.histogram.util;

import com.yandex.div.histogram.HistogramRecordConfiguration;
import com.yandex.div.internal.Assert;
import com.yandex.div.internal.KAssert;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Lcom/yandex/div/histogram/util/HistogramUtils;", "", "<init>", "()V", "", "callType", "Lcom/yandex/div/histogram/HistogramRecordConfiguration;", "configuration", "", "a", "(Ljava/lang/String;Lcom/yandex/div/histogram/HistogramRecordConfiguration;)Z", "div-histogram_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class HistogramUtils {

    /* JADX INFO: renamed from: a */
    public static final HistogramUtils f135459a = new HistogramUtils();

    private HistogramUtils() {
    }

    /* JADX INFO: renamed from: a */
    public final boolean m123211a(String callType, HistogramRecordConfiguration configuration) {
        Intrinsics.m151744j(callType, "callType");
        Intrinsics.m151744j(configuration, "configuration");
        int iHashCode = callType.hashCode();
        if (iHashCode != 2106116) {
            if (iHashCode != 2106217) {
                if (iHashCode == 2688677 && callType.equals("Warm")) {
                    return configuration.mo123178i();
                }
            } else if (callType.equals("Cool")) {
                return configuration.mo123174c();
            }
        } else if (callType.equals("Cold")) {
            return configuration.mo123176e();
        }
        KAssert kAssert = KAssert.f135472a;
        if (Assert.m123228q()) {
            Assert.m123222k("Unknown histogram call type: " + callType);
        }
        return false;
    }
}
