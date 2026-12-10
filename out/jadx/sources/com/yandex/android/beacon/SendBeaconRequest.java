package com.yandex.android.beacon;

import android.net.Uri;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.android.net.CookieStorage;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u0000 %2\u00020\u0001:\u0001&B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006'"}, m150671d2 = {"Lcom/yandex/android/beacon/SendBeaconRequest;", "", "Landroid/net/Uri;", "url", "", "", "headers", "Lorg/json/JSONObject;", "payload", "Lcom/yandex/android/net/CookieStorage;", "cookieStorage", "<init>", "(Landroid/net/Uri;Ljava/util/Map;Lorg/json/JSONObject;Lcom/yandex/android/net/CookieStorage;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/net/Uri;", "()Landroid/net/Uri;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/Map;", "getHeaders", "()Ljava/util/Map;", "c", "Lorg/json/JSONObject;", "getPayload", "()Lorg/json/JSONObject;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/android/net/CookieStorage;", "getCookieStorage", "()Lcom/yandex/android/net/CookieStorage;", "e", "Companion", "beacon_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final /* data */ class SendBeaconRequest {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final Uri url;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final Map headers;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final JSONObject payload;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final CookieStorage cookieStorage;

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/yandex/android/beacon/SendBeaconRequest$Companion;", "", "<init>", "()V", "Lcom/yandex/android/beacon/BeaconItem;", "beaconItem", "Lcom/yandex/android/beacon/SendBeaconRequest;", "a", "(Lcom/yandex/android/beacon/BeaconItem;)Lcom/yandex/android/beacon/SendBeaconRequest;", "beacon_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final SendBeaconRequest m119900a(BeaconItem beaconItem) {
            Intrinsics.m151744j(beaconItem, "beaconItem");
            return new SendBeaconRequest(beaconItem.getUrl(), beaconItem.getHeaders(), beaconItem.getPayload(), beaconItem.getCookieStorage());
        }
    }

    public SendBeaconRequest(Uri url, Map headers, JSONObject jSONObject, CookieStorage cookieStorage) {
        Intrinsics.m151744j(url, "url");
        Intrinsics.m151744j(headers, "headers");
        this.url = url;
        this.headers = headers;
        this.payload = jSONObject;
        this.cookieStorage = cookieStorage;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Uri getUrl() {
        return this.url;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SendBeaconRequest)) {
            return false;
        }
        SendBeaconRequest sendBeaconRequest = (SendBeaconRequest) other;
        return Intrinsics.m151739e(this.url, sendBeaconRequest.url) && Intrinsics.m151739e(this.headers, sendBeaconRequest.headers) && Intrinsics.m151739e(this.payload, sendBeaconRequest.payload) && Intrinsics.m151739e(this.cookieStorage, sendBeaconRequest.cookieStorage);
    }

    public int hashCode() {
        int iHashCode = ((this.url.hashCode() * 31) + this.headers.hashCode()) * 31;
        JSONObject jSONObject = this.payload;
        int iHashCode2 = (iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        CookieStorage cookieStorage = this.cookieStorage;
        return iHashCode2 + (cookieStorage != null ? cookieStorage.hashCode() : 0);
    }

    public String toString() {
        return "SendBeaconRequest(url=" + this.url + ", headers=" + this.headers + ", payload=" + this.payload + ", cookieStorage=" + this.cookieStorage + ')';
    }
}
