package io.appmetrica.analytics.impl;

import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.networktasks.internal.BaseRequestConfig;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.zg */
/* JADX INFO: loaded from: classes6.dex */
public final class C24631zg extends BaseRequestConfig.BaseRequestArguments {

    /* JADX INFO: renamed from: a */
    @Nullable
    public final String f166066a;

    /* JADX INFO: renamed from: b */
    @Nullable
    public final Location f166067b;

    /* JADX INFO: renamed from: c */
    public final boolean f166068c;

    /* JADX INFO: renamed from: d */
    public final boolean f166069d;

    /* JADX INFO: renamed from: e */
    public final int f166070e;

    /* JADX INFO: renamed from: f */
    public final int f166071f;

    /* JADX INFO: renamed from: g */
    public final int f166072g;

    /* JADX INFO: renamed from: h */
    public final boolean f166073h;

    /* JADX INFO: renamed from: i */
    public final boolean f166074i;

    /* JADX INFO: renamed from: j */
    @Nullable
    public final Map<String, String> f166075j;

    /* JADX INFO: renamed from: k */
    public final int f166076k;

    public C24631zg(@NonNull C23384C4 c23384c4) {
        this(c23384c4.f163035a, c23384c4.f163036b, c23384c4.f163037c, c23384c4.f163038d, c23384c4.f163039e, c23384c4.f163040f, c23384c4.f163041g, c23384c4.f163042h, c23384c4.f163043i, c23384c4.f163044j, c23384c4.f163045k);
    }

    public C24631zg(String str, Boolean bool, Location location, Boolean bool2, Integer num, Integer num2, Integer num3, Boolean bool3, Boolean bool4, Map map, Integer num4) {
        this.f166066a = str;
        Boolean bool5 = Boolean.FALSE;
        this.f166068c = ((Boolean) WrapUtils.getOrDefault(bool, bool5)).booleanValue();
        this.f166067b = location;
        this.f166069d = ((Boolean) WrapUtils.getOrDefault(bool2, bool5)).booleanValue();
        this.f166070e = Math.max(10, ((Integer) WrapUtils.getOrDefault(num, 10)).intValue());
        this.f166071f = ((Integer) WrapUtils.getOrDefault(num2, 7)).intValue();
        this.f166072g = ((Integer) WrapUtils.getOrDefault(num3, 90)).intValue();
        this.f166073h = ((Boolean) WrapUtils.getOrDefault(bool3, bool5)).booleanValue();
        this.f166074i = ((Boolean) WrapUtils.getOrDefault(bool4, Boolean.TRUE)).booleanValue();
        this.f166075j = map;
        this.f166076k = ((Integer) WrapUtils.getOrDefault(num4, 1000)).intValue();
    }

    /* JADX INFO: renamed from: a */
    public static C24631zg m145994a() {
        return new C24631zg(null, null, null, null, null, null, null, null, null, null, null);
    }

    @Override // io.appmetrica.analytics.networktasks.internal.ArgumentsMerger
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final boolean compareWithOtherArguments(@NonNull C23384C4 c23384c4) {
        Location location;
        Map<String, String> map;
        String str;
        Boolean bool = c23384c4.f163036b;
        if (bool != null && this.f166068c != bool.booleanValue()) {
            return false;
        }
        Boolean bool2 = c23384c4.f163038d;
        if (bool2 != null && this.f166069d != bool2.booleanValue()) {
            return false;
        }
        Integer num = c23384c4.f163039e;
        if (num != null && this.f166070e != num.intValue()) {
            return false;
        }
        Integer num2 = c23384c4.f163040f;
        if (num2 != null && this.f166071f != num2.intValue()) {
            return false;
        }
        Integer num3 = c23384c4.f163041g;
        if (num3 != null && this.f166072g != num3.intValue()) {
            return false;
        }
        Boolean bool3 = c23384c4.f163042h;
        if (bool3 != null && this.f166073h != bool3.booleanValue()) {
            return false;
        }
        Boolean bool4 = c23384c4.f163043i;
        if (bool4 != null && this.f166074i != bool4.booleanValue()) {
            return false;
        }
        String str2 = c23384c4.f163035a;
        if (str2 != null && ((str = this.f166066a) == null || !str.equals(str2))) {
            return false;
        }
        Map<String, String> map2 = c23384c4.f163044j;
        if (map2 != null && ((map = this.f166075j) == null || !map.equals(map2))) {
            return false;
        }
        Integer num4 = c23384c4.f163045k;
        if (num4 != null && this.f166076k != num4.intValue()) {
            return false;
        }
        Location location2 = c23384c4.f163037c;
        if (location2 != null && (location = this.f166067b) != location2) {
            if (location == null || location.getTime() != location2.getTime() || location.getElapsedRealtimeNanos() != location2.getElapsedRealtimeNanos() || Double.compare(location2.getLatitude(), location.getLatitude()) != 0 || Double.compare(location2.getLongitude(), location.getLongitude()) != 0 || Double.compare(location2.getAltitude(), location.getAltitude()) != 0 || Float.compare(location2.getSpeed(), location.getSpeed()) != 0 || Float.compare(location2.getBearing(), location.getBearing()) != 0 || Float.compare(location2.getAccuracy(), location.getAccuracy()) != 0) {
                return false;
            }
            if (AndroidUtils.isApiAchieved(26) && (Float.compare(location2.getVerticalAccuracyMeters(), location.getVerticalAccuracyMeters()) != 0 || Float.compare(location2.getSpeedAccuracyMetersPerSecond(), location.getSpeedAccuracyMetersPerSecond()) != 0 || Float.compare(location2.getBearingAccuracyDegrees(), location.getBearingAccuracyDegrees()) != 0)) {
                return false;
            }
            if (location.getProvider() != null) {
                if (!location.getProvider().equals(location2.getProvider())) {
                    return false;
                }
            } else if (location2.getProvider() != null) {
                return false;
            }
            if (location.getExtras() != null) {
                if (!location.getExtras().equals(location2.getExtras())) {
                    return false;
                }
            } else if (location2.getExtras() != null) {
                return false;
            }
        }
        return true;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.ArgumentsMerger
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C24631zg mergeFrom(@NonNull C23384C4 c23384c4) {
        return new C24631zg((String) WrapUtils.getOrDefaultNullable(c23384c4.f163035a, this.f166066a), (Boolean) WrapUtils.getOrDefaultNullable(c23384c4.f163036b, Boolean.valueOf(this.f166068c)), (Location) WrapUtils.getOrDefaultNullable(c23384c4.f163037c, this.f166067b), (Boolean) WrapUtils.getOrDefaultNullable(c23384c4.f163038d, Boolean.valueOf(this.f166069d)), (Integer) WrapUtils.getOrDefaultNullable(c23384c4.f163039e, Integer.valueOf(this.f166070e)), (Integer) WrapUtils.getOrDefaultNullable(c23384c4.f163040f, Integer.valueOf(this.f166071f)), (Integer) WrapUtils.getOrDefaultNullable(c23384c4.f163041g, Integer.valueOf(this.f166072g)), (Boolean) WrapUtils.getOrDefaultNullable(c23384c4.f163042h, Boolean.valueOf(this.f166073h)), (Boolean) WrapUtils.getOrDefaultNullable(c23384c4.f163043i, Boolean.valueOf(this.f166074i)), (Map) WrapUtils.getOrDefaultNullable(c23384c4.f163044j, this.f166075j), (Integer) WrapUtils.getOrDefaultNullable(c23384c4.f163045k, Integer.valueOf(this.f166076k)));
    }
}
