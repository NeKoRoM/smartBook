package ru.yoomoney.sdk.yoopinning;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ0\u0010\u000b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\t¨\u0006\u001c"}, m150671d2 = {"Lru/yoomoney/sdk/yoopinning/CertificatesListResponse;", "", "", "", "blackList", "whiteList", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "component1", "()Ljava/util/List;", "component2", "copy", "(Ljava/util/List;Ljava/util/List;)Lru/yoomoney/sdk/yoopinning/CertificatesListResponse;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "getBlackList", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getWhiteList", "Companion", "yoopinning_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final /* data */ class CertificatesListResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final List blackList;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final List whiteList;

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, m150671d2 = {"Lru/yoomoney/sdk/yoopinning/CertificatesListResponse$Companion;", "", "<init>", "()V", "Lorg/json/JSONArray;", "", "", "a", "(Lorg/json/JSONArray;)Ljava/util/List;", "payloadData", "Lru/yoomoney/sdk/yoopinning/CertificatesListResponse;", "fromJson", "(Ljava/lang/String;)Lru/yoomoney/sdk/yoopinning/CertificatesListResponse;", "BLACK_LIST_NAME", "Ljava/lang/String;", "WHITE_LIST_NAME", "yoopinning_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        private final List m167286a(JSONArray jSONArray) throws JSONException {
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            if (length > 0) {
                int i3 = 0;
                while (true) {
                    int i4 = i3 + 1;
                    String string = jSONArray.getString(i3);
                    Intrinsics.m151743i(string, "this.getString(i)");
                    arrayList.add(string);
                    if (i4 >= length) {
                        break;
                    }
                    i3 = i4;
                }
            }
            return arrayList;
        }

        @NotNull
        public final CertificatesListResponse fromJson(@NotNull String payloadData) throws JSONException {
            Intrinsics.m151744j(payloadData, "payloadData");
            JSONObject jSONObject = new JSONObject(payloadData);
            JSONArray jSONArray = jSONObject.getJSONArray("trustlist");
            Intrinsics.m151743i(jSONArray, "json.getJSONArray(WHITE_LIST_NAME)");
            List listM167286a = m167286a(jSONArray);
            JSONArray jSONArray2 = jSONObject.getJSONArray("blacklist");
            Intrinsics.m151743i(jSONArray2, "json.getJSONArray(BLACK_LIST_NAME)");
            return new CertificatesListResponse(m167286a(jSONArray2), listM167286a);
        }
    }

    public CertificatesListResponse(@NotNull List<String> blackList, @NotNull List<String> whiteList) {
        Intrinsics.m151744j(blackList, "blackList");
        Intrinsics.m151744j(whiteList, "whiteList");
        this.blackList = blackList;
        this.whiteList = whiteList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CertificatesListResponse copy$default(CertificatesListResponse certificatesListResponse, List list, List list2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = certificatesListResponse.blackList;
        }
        if ((i3 & 2) != 0) {
            list2 = certificatesListResponse.whiteList;
        }
        return certificatesListResponse.copy(list, list2);
    }

    @NotNull
    public final List<String> component1() {
        return this.blackList;
    }

    @NotNull
    public final List<String> component2() {
        return this.whiteList;
    }

    @NotNull
    public final CertificatesListResponse copy(@NotNull List<String> blackList, @NotNull List<String> whiteList) {
        Intrinsics.m151744j(blackList, "blackList");
        Intrinsics.m151744j(whiteList, "whiteList");
        return new CertificatesListResponse(blackList, whiteList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CertificatesListResponse)) {
            return false;
        }
        CertificatesListResponse certificatesListResponse = (CertificatesListResponse) other;
        return Intrinsics.m151739e(this.blackList, certificatesListResponse.blackList) && Intrinsics.m151739e(this.whiteList, certificatesListResponse.whiteList);
    }

    @NotNull
    public final List<String> getBlackList() {
        return this.blackList;
    }

    @NotNull
    public final List<String> getWhiteList() {
        return this.whiteList;
    }

    public int hashCode() {
        return (this.blackList.hashCode() * 31) + this.whiteList.hashCode();
    }

    @NotNull
    public String toString() {
        return "CertificatesListResponse(blackList=" + this.blackList + ", whiteList=" + this.whiteList + ")";
    }
}
