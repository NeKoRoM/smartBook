package com.yandex.metrica.impl.p356ob;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.qh */
/* JADX INFO: loaded from: classes2.dex */
public class C20945qh extends AbstractC20918ph<C20756jh> {

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20810lh f148510b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private C20702hh f148511c;

    /* JADX INFO: renamed from: d */
    private long f148512d;

    public C20945qh() {
        this(new C20810lh());
    }

    @VisibleForTesting
    C20945qh(@NonNull C20810lh c20810lh) {
        this.f148510b = c20810lh;
    }

    /* JADX INFO: renamed from: a */
    private void m132819a(Uri.Builder builder, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        builder.appendQueryParameter(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public void m132820a(long j3) {
        this.f148512d = j3;
    }

    /* JADX INFO: renamed from: a */
    public void m132821a(@NonNull Uri.Builder builder, @NonNull C20756jh c20756jh) {
        m132780a(builder);
        builder.path("report");
        C20702hh c20702hh = this.f148511c;
        if (c20702hh != null) {
            builder.appendQueryParameter(CommonUrlParts.DEVICE_ID, C20196O2.m130861a(c20702hh.f147546a, c20756jh.m131963g()));
            builder.appendQueryParameter(CommonUrlParts.UUID, C20196O2.m130861a(this.f148511c.f147547b, c20756jh.m131980x()));
            m132819a(builder, "analytics_sdk_version", this.f148511c.f147548c);
            m132819a(builder, CommonUrlParts.ANALYTICS_SDK_VERSION_NAME, this.f148511c.f147549d);
            builder.appendQueryParameter(CommonUrlParts.APP_VERSION, C20196O2.m130861a(this.f148511c.f147552g, c20756jh.m131962f()));
            builder.appendQueryParameter(CommonUrlParts.APP_VERSION_CODE, C20196O2.m130861a(this.f148511c.f147554i, c20756jh.m131954b()));
            builder.appendQueryParameter(CommonUrlParts.OS_VERSION, C20196O2.m130861a(this.f148511c.f147555j, c20756jh.m131972p()));
            m132819a(builder, CommonUrlParts.OS_API_LEVEL, this.f148511c.f147556k);
            m132819a(builder, CommonUrlParts.ANALYTICS_SDK_BUILD_NUMBER, this.f148511c.f147550e);
            m132819a(builder, CommonUrlParts.ANALYTICS_SDK_BUILD_TYPE, this.f148511c.f147551f);
            m132819a(builder, "app_debuggable", this.f148511c.f147553h);
            builder.appendQueryParameter(CommonUrlParts.LOCALE, C20196O2.m130861a(this.f148511c.f147557l, c20756jh.m131968l()));
            builder.appendQueryParameter(CommonUrlParts.ROOT_STATUS, C20196O2.m130861a(this.f148511c.f147558m, c20756jh.m131965i()));
            builder.appendQueryParameter(CommonUrlParts.APP_FRAMEWORK, C20196O2.m130861a(this.f148511c.f147559n, c20756jh.m131956c()));
            m132819a(builder, "attribution_id", this.f148511c.f147560o);
            C20702hh c20702hh2 = this.f148511c;
            String str = c20702hh2.f147551f;
            String str2 = c20702hh2.f147561p;
            if (str != null && str.contains("source") && !TextUtils.isEmpty(str2)) {
                builder.appendQueryParameter("commit_hash", str2);
            }
        }
        builder.appendQueryParameter("api_key_128", c20756jh.m132315C());
        builder.appendQueryParameter("app_id", c20756jh.m131973q());
        builder.appendQueryParameter(CommonUrlParts.APP_PLATFORM, "android");
        builder.appendQueryParameter("model", c20756jh.m131970n());
        builder.appendQueryParameter(CommonUrlParts.MANUFACTURER, c20756jh.m131969m());
        builder.appendQueryParameter(CommonUrlParts.SCREEN_WIDTH, String.valueOf(c20756jh.m131978v()));
        builder.appendQueryParameter(CommonUrlParts.SCREEN_HEIGHT, String.valueOf(c20756jh.m131977u()));
        builder.appendQueryParameter(CommonUrlParts.SCREEN_DPI, String.valueOf(c20756jh.m131976t()));
        builder.appendQueryParameter(CommonUrlParts.SCALE_FACTOR, String.valueOf(c20756jh.m131975s()));
        builder.appendQueryParameter(CommonUrlParts.DEVICE_TYPE, c20756jh.m131966j());
        m132819a(builder, "clids_set", c20756jh.m132318F());
        builder.appendQueryParameter(CommonUrlParts.APP_SET_ID, c20756jh.m131958d());
        builder.appendQueryParameter(CommonUrlParts.APP_SET_ID_SCOPE, c20756jh.m131960e());
        this.f148510b.m132608a(builder, c20756jh.m131947a());
        builder.appendQueryParameter(CommonUrlParts.REQUEST_ID, String.valueOf(this.f148512d));
    }

    /* JADX INFO: renamed from: a */
    public void m132822a(@NonNull C20702hh c20702hh) {
        this.f148511c = c20702hh;
    }
}
