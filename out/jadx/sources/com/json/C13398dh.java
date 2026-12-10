package com.json;

import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.json.mediationsdk.utils.IronSourceUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.ironsourceads.IronSourceAds;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.dh */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002J!\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u0005\u0010\rJ\u000e\u0010\u0005\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eJ\u0016\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013J\u0016\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¨\u0006\u0017"}, m150671d2 = {"Lcom/ironsource/dh;", "", "Ljava/lang/Runnable;", "runnable", "", "a", "callback", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "Lcom/unity3d/ironsourceads/IronSourceAds$AdFormat;", "adFormats", "", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "(Ljava/util/List;)[Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "Lcom/ironsource/dq;", "error", "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "", IronSourceConstants.EVENTS_DURATION, "Lcom/ironsource/cr$a;", "responseOrigin", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C13398dh {

    /* JADX INFO: renamed from: com.ironsource.dh$a */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f99905a;

        static {
            int[] iArr = new int[IronSourceAds.AdFormat.values().length];
            try {
                iArr[IronSourceAds.AdFormat.BANNER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IronSourceAds.AdFormat.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IronSourceAds.AdFormat.REWARDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f99905a = iArr;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final IronSourceError m94266a(@NotNull SdkError error) {
        Intrinsics.m151744j(error, "error");
        if (error.m94323c() == 2070 || error.m94323c() == 2110) {
            return C13547hb.f100549a.m95120b();
        }
        if (error.m94323c() == 2080 || error.m94323c() == 2100) {
            return C13547hb.f100549a.m95123c();
        }
        return error.m94323c() == 2090 ? C13547hb.f100549a.m95117a() : new IronSourceError(510, error.m94324d());
    }

    /* JADX INFO: renamed from: a */
    public final void m94267a(long duration, @NotNull C13371cr.a responseOrigin) {
        Intrinsics.m151744j(responseOrigin, "responseOrigin");
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(true);
        try {
            mediationAdditionalData.put("isMultipleAdObjects", 1);
            mediationAdditionalData.put(IronSourceConstants.EVENTS_DURATION, duration);
            mediationAdditionalData.put(IronSourceConstants.EVENTS_EXT1, responseOrigin.m94113a());
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
        C13994rp.m97779i().mo94818a(new C13657kb(IronSourceConstants.SDK_INIT_SUCCESS, mediationAdditionalData));
    }

    /* JADX INFO: renamed from: a */
    public final void m94268a(@NotNull SdkError error, long duration) {
        Intrinsics.m151744j(error, "error");
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(true);
        try {
            mediationAdditionalData.put("errorCode", error.m94323c());
            mediationAdditionalData.put("reason", error.m94324d());
            mediationAdditionalData.put(IronSourceConstants.EVENTS_DURATION, duration);
            mediationAdditionalData.put("isMultipleAdObjects", 1);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
        C13994rp.m97779i().mo94818a(new C13657kb(IronSourceConstants.SDK_INIT_FAILED, mediationAdditionalData));
    }

    /* JADX INFO: renamed from: a */
    public final void m94269a(@NotNull Runnable runnable) {
        Intrinsics.m151744j(runnable, "runnable");
        C14176ve.m98648a(C14176ve.f104298a, runnable, 0L, 2, null);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final IronSource.AD_UNIT[] m94270a(@NotNull List<? extends IronSourceAds.AdFormat> adFormats) {
        IronSource.AD_UNIT ad_unit;
        Intrinsics.m151744j(adFormats, "adFormats");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = adFormats.iterator();
        while (it.hasNext()) {
            int i3 = a.f99905a[((IronSourceAds.AdFormat) it.next()).ordinal()];
            if (i3 == 1) {
                ad_unit = IronSource.AD_UNIT.BANNER;
            } else if (i3 == 2) {
                ad_unit = IronSource.AD_UNIT.INTERSTITIAL;
            } else if (i3 == 3) {
                ad_unit = IronSource.AD_UNIT.REWARDED_VIDEO;
            }
            arrayList.add(ad_unit);
        }
        return (IronSource.AD_UNIT[]) arrayList.toArray(new IronSource.AD_UNIT[0]);
    }

    /* JADX INFO: renamed from: b */
    public final void m94271b(@NotNull Runnable callback) {
        Intrinsics.m151744j(callback, "callback");
        C14176ve.f104298a.mo95573a(callback);
    }
}
