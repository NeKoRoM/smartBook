package com.yandex.android.beacon;

import android.net.Uri;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.android.net.CookieStorage;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001:\u0002\"#B7\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010!\u001a\u0004\u0018\u00010\u001f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010 ¨\u0006$"}, m150671d2 = {"Lcom/yandex/android/beacon/BeaconItem;", "", "Landroid/net/Uri;", "url", "", "", "headers", "Lorg/json/JSONObject;", "payload", "", "addTimestamp", "<init>", "(Landroid/net/Uri;Ljava/util/Map;Lorg/json/JSONObject;J)V", "Lcom/yandex/android/beacon/BeaconItem$Persistent;", "a", "()Lcom/yandex/android/beacon/BeaconItem$Persistent;", "toString", "()Ljava/lang/String;", "Landroid/net/Uri;", "e", "()Landroid/net/Uri;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/Map;", "c", "()Ljava/util/Map;", "Lorg/json/JSONObject;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lorg/json/JSONObject;", "J", "getAddTimestamp", "()J", "Lcom/yandex/android/net/CookieStorage;", "()Lcom/yandex/android/net/CookieStorage;", "cookieStorage", "NonPersistent", "Persistent", "beacon_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public abstract class BeaconItem {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Uri url;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final Map headers;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final JSONObject payload;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final long addTimestamp;

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\n\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, m150671d2 = {"Lcom/yandex/android/beacon/BeaconItem$NonPersistent;", "Lcom/yandex/android/beacon/BeaconItem;", "Lcom/yandex/android/beacon/BeaconItem$Persistent;", "a", "()Lcom/yandex/android/beacon/BeaconItem$Persistent;", "Lcom/yandex/android/net/CookieStorage;", "e", "Lcom/yandex/android/net/CookieStorage;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/yandex/android/net/CookieStorage;", "cookieStorage", "beacon_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class NonPersistent extends BeaconItem {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final CookieStorage cookieStorage;

        @Override // com.yandex.android.beacon.BeaconItem
        /* JADX INFO: renamed from: a */
        public Persistent mo119876a() {
            return null;
        }

        @Override // com.yandex.android.beacon.BeaconItem
        /* JADX INFO: renamed from: b, reason: from getter */
        public CookieStorage getCookieStorage() {
            return this.cookieStorage;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m150671d2 = {"Lcom/yandex/android/beacon/BeaconItem$Persistent;", "Lcom/yandex/android/beacon/BeaconItem;", "Landroid/net/Uri;", "url", "", "", "headers", "Lorg/json/JSONObject;", "payload", "", "addTimestamp", "rowId", "<init>", "(Landroid/net/Uri;Ljava/util/Map;Lorg/json/JSONObject;JJ)V", "a", "()Lcom/yandex/android/beacon/BeaconItem$Persistent;", "e", "J", "f", "()J", "Lcom/yandex/android/net/CookieStorage;", "Lcom/yandex/android/net/CookieStorage;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/yandex/android/net/CookieStorage;", "cookieStorage", "beacon_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Persistent extends BeaconItem {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final long rowId;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final CookieStorage cookieStorage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Persistent(Uri url, Map headers, JSONObject jSONObject, long j3, long j4) {
            super(url, headers, jSONObject, j3);
            Intrinsics.m151744j(url, "url");
            Intrinsics.m151744j(headers, "headers");
            this.rowId = j4;
        }

        @Override // com.yandex.android.beacon.BeaconItem
        /* JADX INFO: renamed from: a */
        public Persistent mo119876a() {
            return this;
        }

        @Override // com.yandex.android.beacon.BeaconItem
        /* JADX INFO: renamed from: b, reason: from getter */
        public CookieStorage getCookieStorage() {
            return this.cookieStorage;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final long getRowId() {
            return this.rowId;
        }
    }

    public BeaconItem(Uri url, Map headers, JSONObject jSONObject, long j3) {
        Intrinsics.m151744j(url, "url");
        Intrinsics.m151744j(headers, "headers");
        this.url = url;
        this.headers = headers;
        this.payload = jSONObject;
        this.addTimestamp = j3;
    }

    /* JADX INFO: renamed from: a */
    public abstract Persistent mo119876a();

    /* JADX INFO: renamed from: b */
    public abstract CookieStorage getCookieStorage();

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Map getHeaders() {
        return this.headers;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final JSONObject getPayload() {
        return this.payload;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Uri getUrl() {
        return this.url;
    }

    public String toString() {
        return "BeaconItem{url=" + this.url + ", headers=" + this.headers + ", addTimestamp=" + this.addTimestamp;
    }
}
