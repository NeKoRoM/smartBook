package io.appmetrica.analytics.impl;

import android.content.Context;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.unity3d.services.UnityAdsConstants;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdTrackingInfo;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdTrackingInfoResult;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.K7 */
/* JADX INFO: loaded from: classes8.dex */
public final class C23581K7 {

    /* JADX INFO: renamed from: a */
    public final Context f163485a;

    /* JADX INFO: renamed from: b */
    public final C23764S f163486b;

    /* JADX INFO: renamed from: c */
    public final C23986b2 f163487c;

    public C23581K7(Context context) {
        this(context, C24235ka.m145367h().m145390v(), C24235ka.m145367h().m145371b());
    }

    public C23581K7(Context context, C23764S c23764s, C23986b2 c23986b2) {
        this.f163485a = context;
        this.f163486b = c23764s;
        this.f163487c = c23986b2;
    }

    /* JADX INFO: renamed from: a */
    public final String m144297a() {
        byte[] bArrDigest;
        AdTrackingInfoResult yandex = this.f163486b.mo144542a(this.f163485a, new C23476Fm(5, UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE)).getYandex();
        if (!yandex.isValid()) {
            String id = this.f163487c.getAppSetId().getId();
            if (id != null && id.length() != 0) {
                try {
                    UUID.fromString(id);
                    if (!Intrinsics.m151739e(id, "00000000-0000-0000-0000-000000000000")) {
                        return StringsKt.m157963J(id, "-", "", false, 4, null);
                    }
                } catch (Throwable unused) {
                }
            }
            return StringsKt.m157963J(UUID.randomUUID().toString(), "-", "", false, 4, null).toLowerCase(Locale.US);
        }
        AdTrackingInfo adTrackingInfo = yandex.mAdTrackingInfo;
        Intrinsics.m151741g(adTrackingInfo);
        String str = adTrackingInfo.advId;
        Intrinsics.m151741g(str);
        try {
            bArrDigest = MessageDigest.getInstance(SameMD5.TAG).digest(str.getBytes(Charsets.UTF_8));
        } catch (NoSuchAlgorithmException unused2) {
            bArrDigest = new byte[0];
        }
        return StringUtils.toHexString(bArrDigest);
    }
}
