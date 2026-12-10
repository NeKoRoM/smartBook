package com.fasterxml.jackson.databind.jsonFormatVisitors;

import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;

/* JADX INFO: loaded from: classes5.dex */
public enum JsonValueFormat {
    COLOR("color"),
    DATE("date"),
    DATE_TIME("date-time"),
    EMAIL("email"),
    HOST_NAME("host-name"),
    IP_ADDRESS("ip-address"),
    IPV6("ipv6"),
    PHONE("phone"),
    REGEX("regex"),
    STYLE(TtmlNode.TAG_STYLE),
    TIME("time"),
    URI("uri"),
    UTC_MILLISEC("utc-millisec"),
    UUID(CommonUrlParts.UUID);


    /* JADX INFO: renamed from: b */
    private final String f71029b;

    JsonValueFormat(String str) {
        this.f71029b = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f71029b;
    }
}
