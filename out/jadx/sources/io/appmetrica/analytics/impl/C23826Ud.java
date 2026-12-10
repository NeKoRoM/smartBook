package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.AndroidUtils;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Ud */
/* JADX INFO: loaded from: classes6.dex */
public final class C23826Ud extends C24341oc {
    public C23826Ud() {
        super(EnumC23898Xd.UNDEFINED);
        m145617a(1, EnumC23898Xd.WIFI);
        m145617a(0, EnumC23898Xd.CELL);
        m145617a(3, EnumC23898Xd.ETHERNET);
        m145617a(2, EnumC23898Xd.BLUETOOTH);
        m145617a(4, EnumC23898Xd.VPN);
        if (AndroidUtils.isApiAchieved(27)) {
            m145617a(6, EnumC23898Xd.LOWPAN);
        }
        if (AndroidUtils.isApiAchieved(26)) {
            m145617a(5, EnumC23898Xd.WIFI_AWARE);
        }
    }
}
