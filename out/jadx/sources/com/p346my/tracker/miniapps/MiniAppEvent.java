package com.p346my.tracker.miniapps;

import com.p346my.tracker.obfuscated.AbstractC18197j0;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
public final class MiniAppEvent extends AbstractC18197j0 {
    public final String customUserId;
    public final Map<String, String> eventParams;
    public final String miniAppId;
    public final String name;
    public final String platformUserId;
    public final String query;

    MiniAppEvent(int i3, String str, String str2, String str3, String str4, String str5, Map<String, String> map) {
        super(i3);
        this.miniAppId = str;
        this.platformUserId = str2;
        this.query = str3;
        this.customUserId = str4;
        this.name = str5;
        this.eventParams = map;
    }
}
