package com.json;

import android.content.Context;
import android.text.TextUtils;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.model.BasePlacement;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.json.mediationsdk.utils.IronSourceUtils;
import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: renamed from: com.ironsource.fo */
/* JADX INFO: loaded from: classes10.dex */
public class C13486fo implements InterfaceC13946qe, InterfaceC13946qe.a {

    /* JADX INFO: renamed from: a */
    private static final String f100228a = "CappingManager.IS_DELIVERY_ENABLED";

    /* JADX INFO: renamed from: b */
    private static final String f100229b = "CappingManager.IS_CAPPING_ENABLED";

    /* JADX INFO: renamed from: c */
    private static final String f100230c = "CappingManager.IS_PACING_ENABLED";

    /* JADX INFO: renamed from: d */
    private static final String f100231d = "CappingManager.MAX_NUMBER_OF_SHOWS";

    /* JADX INFO: renamed from: e */
    private static final String f100232e = "CappingManager.CAPPING_TYPE";

    /* JADX INFO: renamed from: f */
    private static final String f100233f = "CappingManager.SECONDS_BETWEEN_SHOWS";

    /* JADX INFO: renamed from: g */
    private static final String f100234g = "CappingManager.CURRENT_NUMBER_OF_SHOWS";

    /* JADX INFO: renamed from: h */
    private static final String f100235h = "CappingManager.CAPPING_TIME_THRESHOLD";

    /* JADX INFO: renamed from: i */
    private static final String f100236i = "CappingManager.TIME_OF_THE_PREVIOUS_SHOW";

    /* JADX INFO: renamed from: com.ironsource.fo$a */
    /* JADX INFO: loaded from: classes8.dex */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f100237a;

        static {
            int[] iArr = new int[EnumC13523go.values().length];
            f100237a = iArr;
            try {
                iArr[EnumC13523go.PER_DAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f100237a[EnumC13523go.PER_HOUR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.fo$b */
    /* JADX INFO: loaded from: classes2.dex */
    public enum b {
        CAPPED_PER_DELIVERY,
        CAPPED_PER_COUNT,
        CAPPED_PER_PACE,
        NOT_CAPPED
    }

    /* JADX INFO: renamed from: a */
    private long m94707a(EnumC13523go enumC13523go) {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        int i3 = a.f100237a[enumC13523go.ordinal()];
        if (i3 == 1) {
            calendar.set(14, 0);
            calendar.set(13, 0);
            calendar.set(12, 0);
            calendar.set(11, 0);
            calendar.add(6, 1);
        } else if (i3 == 2) {
            calendar.set(14, 0);
            calendar.set(13, 0);
            calendar.set(12, 0);
            calendar.add(11, 1);
        }
        return calendar.getTimeInMillis();
    }

    /* JADX INFO: renamed from: a */
    private String m94708a(IronSource.AD_UNIT ad_unit) {
        if (ad_unit == IronSource.AD_UNIT.REWARDED_VIDEO) {
            return IronSourceConstants.REWARDED_VIDEO_AD_UNIT;
        }
        if (ad_unit == IronSource.AD_UNIT.INTERSTITIAL) {
            return "Interstitial";
        }
        if (ad_unit == IronSource.AD_UNIT.BANNER) {
            return "Banner";
        }
        return ad_unit == IronSource.AD_UNIT.NATIVE_AD ? IronSourceConstants.NATIVE_AD_UNIT : ad_unit.toString();
    }

    /* JADX INFO: renamed from: a */
    private String m94709a(String str, String str2, String str3) {
        return str + "_" + str2 + "_" + str3;
    }

    /* JADX INFO: renamed from: a */
    private void m94710a(Context context, String str, String str2) {
        EnumC13523go enumC13523go;
        int i3 = 0;
        if (IronSourceUtils.getBooleanFromSharedPrefs(context, m94709a(str, f100230c, str2), false)) {
            IronSourceUtils.saveLongToSharedPrefs(context, m94709a(str, f100236i, str2), System.currentTimeMillis());
        }
        if (IronSourceUtils.getBooleanFromSharedPrefs(context, m94709a(str, f100229b, str2), false)) {
            String strM94709a = m94709a(str, f100234g, str2);
            int intFromSharedPrefs = IronSourceUtils.getIntFromSharedPrefs(context, strM94709a, 0);
            if (intFromSharedPrefs == 0) {
                String stringFromSharedPrefs = IronSourceUtils.getStringFromSharedPrefs(context, m94709a(str, f100232e, str2), EnumC13523go.PER_DAY.toString());
                EnumC13523go[] enumC13523goArrValues = EnumC13523go.values();
                int length = enumC13523goArrValues.length;
                while (true) {
                    if (i3 >= length) {
                        enumC13523go = null;
                        break;
                    }
                    enumC13523go = enumC13523goArrValues[i3];
                    if (enumC13523go.f100402a.equals(stringFromSharedPrefs)) {
                        break;
                    } else {
                        i3++;
                    }
                }
                IronSourceUtils.saveLongToSharedPrefs(context, m94709a(str, f100235h, str2), m94707a(enumC13523go));
            }
            IronSourceUtils.saveIntToSharedPrefs(context, strM94709a, intFromSharedPrefs + 1);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m94711a(Context context, String str, String str2, C13368co c13368co) {
        boolean zM94062e = c13368co.m94062e();
        IronSourceUtils.saveBooleanToSharedPrefs(context, m94709a(str, f100228a, str2), zM94062e);
        if (zM94062e) {
            boolean zM94061d = c13368co.m94061d();
            IronSourceUtils.saveBooleanToSharedPrefs(context, m94709a(str, f100229b, str2), zM94061d);
            if (zM94061d) {
                IronSourceUtils.saveIntToSharedPrefs(context, m94709a(str, f100231d, str2), c13368co.m94059b());
                IronSourceUtils.saveStringToSharedPrefs(context, m94709a(str, f100232e, str2), c13368co.m94058a().toString());
            }
            boolean zM94063f = c13368co.m94063f();
            IronSourceUtils.saveBooleanToSharedPrefs(context, m94709a(str, f100230c, str2), zM94063f);
            if (zM94063f) {
                IronSourceUtils.saveIntToSharedPrefs(context, m94709a(str, f100233f, str2), c13368co.m94060c());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private b m94712b(Context context, String str, String str2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!IronSourceUtils.getBooleanFromSharedPrefs(context, m94709a(str, f100228a, str2), true)) {
            return b.CAPPED_PER_DELIVERY;
        }
        if (IronSourceUtils.getBooleanFromSharedPrefs(context, m94709a(str, f100230c, str2), false)) {
            if (jCurrentTimeMillis - IronSourceUtils.getLongFromSharedPrefs(context, m94709a(str, f100236i, str2), 0L) < IronSourceUtils.getIntFromSharedPrefs(context, m94709a(str, f100233f, str2), 0) * 1000) {
                return b.CAPPED_PER_PACE;
            }
        }
        if (IronSourceUtils.getBooleanFromSharedPrefs(context, m94709a(str, f100229b, str2), false)) {
            int intFromSharedPrefs = IronSourceUtils.getIntFromSharedPrefs(context, m94709a(str, f100231d, str2), 0);
            String strM94709a = m94709a(str, f100234g, str2);
            int intFromSharedPrefs2 = IronSourceUtils.getIntFromSharedPrefs(context, strM94709a, 0);
            String strM94709a2 = m94709a(str, f100235h, str2);
            if (jCurrentTimeMillis >= IronSourceUtils.getLongFromSharedPrefs(context, strM94709a2, 0L)) {
                IronSourceUtils.saveIntToSharedPrefs(context, strM94709a, 0);
                IronSourceUtils.saveLongToSharedPrefs(context, strM94709a2, 0L);
            } else if (intFromSharedPrefs2 >= intFromSharedPrefs) {
                return b.CAPPED_PER_COUNT;
            }
        }
        return b.NOT_CAPPED;
    }

    @Override // com.json.InterfaceC13946qe
    /* JADX INFO: renamed from: a */
    public synchronized b mo94713a(Context context, BasePlacement basePlacement, IronSource.AD_UNIT ad_unit) {
        try {
            if (context == null) {
                return b.NOT_CAPPED;
            }
            if (basePlacement == null) {
                return b.NOT_CAPPED;
            }
            String strM94708a = m94708a(ad_unit);
            if (basePlacement.getPlacementName() == null) {
                return b.NOT_CAPPED;
            }
            if (basePlacement.getPlacementAvailabilitySettings() == null) {
                return b.NOT_CAPPED;
            }
            return m94712b(context, strM94708a, basePlacement.getPlacementName());
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.json.InterfaceC13946qe.a
    /* JADX INFO: renamed from: a */
    public synchronized void mo94714a(Context context, String str, IronSource.AD_UNIT ad_unit) {
        if (context == null) {
            return;
        }
        if (str == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m94710a(context, m94708a(ad_unit), str);
    }

    @Override // com.json.InterfaceC13946qe
    /* JADX INFO: renamed from: b */
    public synchronized boolean mo94715b(Context context, BasePlacement basePlacement, IronSource.AD_UNIT ad_unit) {
        return mo94713a(context, basePlacement, ad_unit) != b.NOT_CAPPED;
    }

    @Override // com.json.InterfaceC13946qe.a
    /* JADX INFO: renamed from: c */
    public synchronized void mo94716c(Context context, BasePlacement basePlacement, IronSource.AD_UNIT ad_unit) {
        if (context == null || basePlacement == null) {
            return;
        }
        C13368co placementAvailabilitySettings = basePlacement.getPlacementAvailabilitySettings();
        if (placementAvailabilitySettings == null) {
            return;
        }
        m94711a(context, m94708a(ad_unit), basePlacement.getPlacementName(), placementAvailabilitySettings);
    }
}
