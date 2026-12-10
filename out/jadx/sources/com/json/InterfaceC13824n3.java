package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.n3 */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bp\u0018\u0000 \u00062\u00020\u0001:\u0002\u0006\tR\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0004\u0082\u0001\u0001\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/n3;", "", "", "c", "()Ljava/lang/String;", "successCallback", "a", "failCallback", "Lcom/ironsource/qf$e;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/ironsource/qf$e;", C14170v8.h.f104186m, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "demandSourceName", "Lcom/ironsource/n3$a;", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public interface InterfaceC13824n3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f102230a;

    /* JADX INFO: renamed from: com.ironsource.n3$a */
    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0006\u0007R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\u0082\u0001\u0002\b\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/n3$a;", "Lcom/ironsource/n3;", "", "getUrl", "()Ljava/lang/String;", "url", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/n3$a$a;", "Lcom/ironsource/n3$a$b;", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public interface a extends InterfaceC13824n3 {

        /* JADX INFO: renamed from: com.ironsource.n3$a$a, reason: collision with other inner class name and from toString */
        /* JADX INFO: loaded from: classes13.dex */
        @Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0016BG\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\t\u0012\u0006\u0010\u0014\u001a\u00020\u000b\u0012\u0006\u0010\u0015\u001a\u00020\u000b¢\u0006\u0004\b,\u0010-J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0002HÆ\u0003J\t\u0010\b\u001a\u00020\u0002HÆ\u0003J\t\u0010\n\u001a\u00020\tHÆ\u0003J\t\u0010\f\u001a\u00020\u000bHÆ\u0003J\t\u0010\r\u001a\u00020\u000bHÆ\u0003JY\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u000bHÆ\u0001J\t\u0010\u0017\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0018\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003R\u001a\u0010\u000e\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\u000f\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u001e\u001a\u0004\b\u0016\u0010 R\u001a\u0010\u0010\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001d\u0010#R\u001a\u0010\u0011\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b!\u0010 R\u001a\u0010\u0012\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b$\u0010 R\u0017\u0010\u0013\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u0014\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0015\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b+\u0010*¨\u0006."}, m150671d2 = {"Lcom/ironsource/n3$a$a;", "Lcom/ironsource/n3$a;", "", "e", "f", "Lcom/ironsource/qf$e;", "g", "h", "i", "Lcom/ironsource/n3$a$a$a;", "j", "", CampaignEx.JSON_KEY_AD_K, "l", "successCallback", "failCallback", C14170v8.h.f104186m, "demandSourceName", "url", C14207w8.COORDINATES, "action", C14207w8.META_STATE, "a", "toString", "hashCode", "", "other", "", "equals", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "c", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/ironsource/qf$e;", "()Lcom/ironsource/qf$e;", "getUrl", "Lcom/ironsource/n3$a$a$a;", C13832nb.f102296q, "()Lcom/ironsource/n3$a$a$a;", "I", "m", "()I", "o", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/ironsource/qf$e;Ljava/lang/String;Ljava/lang/String;Lcom/ironsource/n3$a$a$a;II)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
        public static final /* data */ class Click implements a {

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @NotNull
            private final String successCallback;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @NotNull
            private final String failCallback;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            @NotNull
            private final C13947qf.e productType;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata */
            @NotNull
            private final String demandSourceName;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata */
            @NotNull
            private final String url;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
            @NotNull
            private final Coordinates coordinates;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
            private final int action;

            /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
            private final int metaState;

            /* JADX INFO: renamed from: com.ironsource.n3$a$a$a, reason: collision with other inner class name and from toString */
            /* JADX INFO: loaded from: classes5.dex */
            @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\u001d\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001J\t\u0010\b\u001a\u00020\u0007HÖ\u0001J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u0013"}, m150671d2 = {"Lcom/ironsource/n3$a$a$a;", "", "", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "x", "y", "", "toString", "hashCode", "other", "", "equals", "I", "c", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "<init>", "(II)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
            public static final /* data */ class Coordinates {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
                private final int x;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
                private final int y;

                public Coordinates(int i3, int i4) {
                    this.x = i3;
                    this.y = i4;
                }

                /* JADX INFO: renamed from: a */
                public static /* synthetic */ Coordinates m97050a(Coordinates coordinates, int i3, int i4, int i5, Object obj) {
                    if ((i5 & 1) != 0) {
                        i3 = coordinates.x;
                    }
                    if ((i5 & 2) != 0) {
                        i4 = coordinates.y;
                    }
                    return coordinates.m97052a(i3, i4);
                }

                /* JADX INFO: renamed from: a, reason: from getter */
                public final int getX() {
                    return this.x;
                }

                @NotNull
                /* JADX INFO: renamed from: a */
                public final Coordinates m97052a(int x2, int y2) {
                    return new Coordinates(x2, y2);
                }

                /* JADX INFO: renamed from: b, reason: from getter */
                public final int getY() {
                    return this.y;
                }

                /* JADX INFO: renamed from: c */
                public final int m97054c() {
                    return this.x;
                }

                /* JADX INFO: renamed from: d */
                public final int m97055d() {
                    return this.y;
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Coordinates)) {
                        return false;
                    }
                    Coordinates coordinates = (Coordinates) other;
                    return this.x == coordinates.x && this.y == coordinates.y;
                }

                public int hashCode() {
                    return (this.x * 31) + this.y;
                }

                @NotNull
                public String toString() {
                    return "Coordinates(x=" + this.x + ", y=" + this.y + ')';
                }
            }

            public Click(@NotNull String successCallback, @NotNull String failCallback, @NotNull C13947qf.e productType, @NotNull String demandSourceName, @NotNull String url, @NotNull Coordinates coordinates, int i3, int i4) {
                Intrinsics.m151744j(successCallback, "successCallback");
                Intrinsics.m151744j(failCallback, "failCallback");
                Intrinsics.m151744j(productType, "productType");
                Intrinsics.m151744j(demandSourceName, "demandSourceName");
                Intrinsics.m151744j(url, "url");
                Intrinsics.m151744j(coordinates, "coordinates");
                this.successCallback = successCallback;
                this.failCallback = failCallback;
                this.productType = productType;
                this.demandSourceName = demandSourceName;
                this.url = url;
                this.coordinates = coordinates;
                this.action = i3;
                this.metaState = i4;
            }

            @NotNull
            /* JADX INFO: renamed from: a */
            public final Click m97038a(@NotNull String successCallback, @NotNull String failCallback, @NotNull C13947qf.e productType, @NotNull String demandSourceName, @NotNull String url, @NotNull Coordinates coordinates, int action, int metaState) {
                Intrinsics.m151744j(successCallback, "successCallback");
                Intrinsics.m151744j(failCallback, "failCallback");
                Intrinsics.m151744j(productType, "productType");
                Intrinsics.m151744j(demandSourceName, "demandSourceName");
                Intrinsics.m151744j(url, "url");
                Intrinsics.m151744j(coordinates, "coordinates");
                return new Click(successCallback, failCallback, productType, demandSourceName, url, coordinates, action, metaState);
            }

            @Override // com.json.InterfaceC13824n3
            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public String getFailCallback() {
                return this.failCallback;
            }

            @Override // com.json.InterfaceC13824n3
            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public C13947qf.e getProductType() {
                return this.productType;
            }

            @Override // com.json.InterfaceC13824n3
            @NotNull
            /* JADX INFO: renamed from: c, reason: from getter */
            public String getSuccessCallback() {
                return this.successCallback;
            }

            @Override // com.json.InterfaceC13824n3
            @NotNull
            /* JADX INFO: renamed from: d, reason: from getter */
            public String getDemandSourceName() {
                return this.demandSourceName;
            }

            @NotNull
            /* JADX INFO: renamed from: e */
            public final String m97039e() {
                return getSuccessCallback();
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Click)) {
                    return false;
                }
                Click click = (Click) other;
                return Intrinsics.m151739e(getSuccessCallback(), click.getSuccessCallback()) && Intrinsics.m151739e(getFailCallback(), click.getFailCallback()) && getProductType() == click.getProductType() && Intrinsics.m151739e(getDemandSourceName(), click.getDemandSourceName()) && Intrinsics.m151739e(getUrl(), click.getUrl()) && Intrinsics.m151739e(this.coordinates, click.coordinates) && this.action == click.action && this.metaState == click.metaState;
            }

            @NotNull
            /* JADX INFO: renamed from: f */
            public final String m97040f() {
                return getFailCallback();
            }

            @NotNull
            /* JADX INFO: renamed from: g */
            public final C13947qf.e m97041g() {
                return getProductType();
            }

            @Override // com.json.InterfaceC13824n3.a
            @NotNull
            public String getUrl() {
                return this.url;
            }

            @NotNull
            /* JADX INFO: renamed from: h */
            public final String m97042h() {
                return getDemandSourceName();
            }

            public int hashCode() {
                return (((((((((((((getSuccessCallback().hashCode() * 31) + getFailCallback().hashCode()) * 31) + getProductType().hashCode()) * 31) + getDemandSourceName().hashCode()) * 31) + getUrl().hashCode()) * 31) + this.coordinates.hashCode()) * 31) + this.action) * 31) + this.metaState;
            }

            @NotNull
            /* JADX INFO: renamed from: i */
            public final String m97043i() {
                return getUrl();
            }

            @NotNull
            /* JADX INFO: renamed from: j, reason: from getter */
            public final Coordinates getCoordinates() {
                return this.coordinates;
            }

            /* JADX INFO: renamed from: k, reason: from getter */
            public final int getAction() {
                return this.action;
            }

            /* JADX INFO: renamed from: l, reason: from getter */
            public final int getMetaState() {
                return this.metaState;
            }

            /* JADX INFO: renamed from: m */
            public final int m97047m() {
                return this.action;
            }

            @NotNull
            /* JADX INFO: renamed from: n */
            public final Coordinates m97048n() {
                return this.coordinates;
            }

            /* JADX INFO: renamed from: o */
            public final int m97049o() {
                return this.metaState;
            }

            @NotNull
            public String toString() {
                return "Click(successCallback=" + getSuccessCallback() + ", failCallback=" + getFailCallback() + ", productType=" + getProductType() + ", demandSourceName=" + getDemandSourceName() + ", url=" + getUrl() + ", coordinates=" + this.coordinates + ", action=" + this.action + ", metaState=" + this.metaState + ')';
            }
        }

        /* JADX INFO: renamed from: com.ironsource.n3$a$b, reason: from toString */
        @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0002HÆ\u0003J\t\u0010\b\u001a\u00020\u0002HÆ\u0003J;\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u0002HÆ\u0001J\t\u0010\u000f\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0010HÖ\u0001J\u0013\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003R\u001a\u0010\t\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\n\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u000e\u0010\u0019R\u001a\u0010\u000b\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0016\u0010\u001cR\u001a\u0010\f\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u001a\u0010\r\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019¨\u0006 "}, m150671d2 = {"Lcom/ironsource/n3$a$b;", "Lcom/ironsource/n3$a;", "", "e", "f", "Lcom/ironsource/qf$e;", "g", "h", "i", "successCallback", "failCallback", C14170v8.h.f104186m, "demandSourceName", "url", "a", "toString", "", "hashCode", "", "other", "", "equals", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "c", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/ironsource/qf$e;", "()Lcom/ironsource/qf$e;", "getUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/ironsource/qf$e;Ljava/lang/String;Ljava/lang/String;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
        public static final /* data */ class Impression implements a {

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @NotNull
            private final String successCallback;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @NotNull
            private final String failCallback;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            @NotNull
            private final C13947qf.e productType;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata */
            @NotNull
            private final String demandSourceName;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata */
            @NotNull
            private final String url;

            public Impression(@NotNull String successCallback, @NotNull String failCallback, @NotNull C13947qf.e productType, @NotNull String demandSourceName, @NotNull String url) {
                Intrinsics.m151744j(successCallback, "successCallback");
                Intrinsics.m151744j(failCallback, "failCallback");
                Intrinsics.m151744j(productType, "productType");
                Intrinsics.m151744j(demandSourceName, "demandSourceName");
                Intrinsics.m151744j(url, "url");
                this.successCallback = successCallback;
                this.failCallback = failCallback;
                this.productType = productType;
                this.demandSourceName = demandSourceName;
                this.url = url;
            }

            /* JADX INFO: renamed from: a */
            public static /* synthetic */ Impression m97056a(Impression impression, String str, String str2, C13947qf.e eVar, String str3, String str4, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    str = impression.getSuccessCallback();
                }
                if ((i3 & 2) != 0) {
                    str2 = impression.getFailCallback();
                }
                String str5 = str2;
                if ((i3 & 4) != 0) {
                    eVar = impression.getProductType();
                }
                C13947qf.e eVar2 = eVar;
                if ((i3 & 8) != 0) {
                    str3 = impression.getDemandSourceName();
                }
                String str6 = str3;
                if ((i3 & 16) != 0) {
                    str4 = impression.getUrl();
                }
                return impression.m97057a(str, str5, eVar2, str6, str4);
            }

            @NotNull
            /* JADX INFO: renamed from: a */
            public final Impression m97057a(@NotNull String successCallback, @NotNull String failCallback, @NotNull C13947qf.e productType, @NotNull String demandSourceName, @NotNull String url) {
                Intrinsics.m151744j(successCallback, "successCallback");
                Intrinsics.m151744j(failCallback, "failCallback");
                Intrinsics.m151744j(productType, "productType");
                Intrinsics.m151744j(demandSourceName, "demandSourceName");
                Intrinsics.m151744j(url, "url");
                return new Impression(successCallback, failCallback, productType, demandSourceName, url);
            }

            @Override // com.json.InterfaceC13824n3
            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public String getFailCallback() {
                return this.failCallback;
            }

            @Override // com.json.InterfaceC13824n3
            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public C13947qf.e getProductType() {
                return this.productType;
            }

            @Override // com.json.InterfaceC13824n3
            @NotNull
            /* JADX INFO: renamed from: c, reason: from getter */
            public String getSuccessCallback() {
                return this.successCallback;
            }

            @Override // com.json.InterfaceC13824n3
            @NotNull
            /* JADX INFO: renamed from: d, reason: from getter */
            public String getDemandSourceName() {
                return this.demandSourceName;
            }

            @NotNull
            /* JADX INFO: renamed from: e */
            public final String m97058e() {
                return getSuccessCallback();
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Impression)) {
                    return false;
                }
                Impression impression = (Impression) other;
                return Intrinsics.m151739e(getSuccessCallback(), impression.getSuccessCallback()) && Intrinsics.m151739e(getFailCallback(), impression.getFailCallback()) && getProductType() == impression.getProductType() && Intrinsics.m151739e(getDemandSourceName(), impression.getDemandSourceName()) && Intrinsics.m151739e(getUrl(), impression.getUrl());
            }

            @NotNull
            /* JADX INFO: renamed from: f */
            public final String m97059f() {
                return getFailCallback();
            }

            @NotNull
            /* JADX INFO: renamed from: g */
            public final C13947qf.e m97060g() {
                return getProductType();
            }

            @Override // com.json.InterfaceC13824n3.a
            @NotNull
            public String getUrl() {
                return this.url;
            }

            @NotNull
            /* JADX INFO: renamed from: h */
            public final String m97061h() {
                return getDemandSourceName();
            }

            public int hashCode() {
                return (((((((getSuccessCallback().hashCode() * 31) + getFailCallback().hashCode()) * 31) + getProductType().hashCode()) * 31) + getDemandSourceName().hashCode()) * 31) + getUrl().hashCode();
            }

            @NotNull
            /* JADX INFO: renamed from: i */
            public final String m97062i() {
                return getUrl();
            }

            @NotNull
            public String toString() {
                return "Impression(successCallback=" + getSuccessCallback() + ", failCallback=" + getFailCallback() + ", productType=" + getProductType() + ", demandSourceName=" + getDemandSourceName() + ", url=" + getUrl() + ')';
            }
        }

        @NotNull
        String getUrl();
    }

    /* JADX INFO: renamed from: com.ironsource.n3$b, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0005\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¨\u0006\u000b"}, m150671d2 = {"Lcom/ironsource/n3$b;", "", "Lorg/json/JSONObject;", "json", "Lcom/ironsource/n3$a;", "a", "", "jsonString", "Lcom/ironsource/n3;", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f102230a = new Companion();

        private Companion() {
        }

        /* JADX INFO: renamed from: a */
        private final a m97063a(JSONObject json) throws JSONException {
            String successCallback = json.getString("success");
            String failCallback = json.getString(C14170v8.f.f104067e);
            String demandSourceName = json.getString("demandSourceName");
            String string = json.getString(C14170v8.h.f104186m);
            Intrinsics.m151743i(string, "json.getString(ParametersKeys.PRODUCT_TYPE)");
            C13947qf.e eVarValueOf = C13947qf.e.valueOf(string);
            JSONObject jSONObject = json.getJSONObject("params");
            String url = jSONObject.getString("url");
            String strOptString = jSONObject.optString("type");
            if (Intrinsics.m151739e(strOptString, "click")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(C14207w8.COORDINATES);
                int i3 = jSONObject2.getInt(C14207w8.SCREEN_X);
                int i4 = jSONObject2.getInt(C14207w8.SCREEN_Y);
                int iOptInt = jSONObject.optInt("action", 0);
                int iOptInt2 = jSONObject.optInt(C14207w8.META_STATE, 0);
                Intrinsics.m151743i(successCallback, "successCallback");
                Intrinsics.m151743i(failCallback, "failCallback");
                Intrinsics.m151743i(demandSourceName, "demandSourceName");
                Intrinsics.m151743i(url, "url");
                return new a.Click(successCallback, failCallback, eVarValueOf, demandSourceName, url, new a.Click.Coordinates(i3, i4), iOptInt, iOptInt2);
            }
            if (!Intrinsics.m151739e(strOptString, "impression")) {
                throw new IllegalArgumentException("JSON does not contain valid type: " + jSONObject.optString("type"));
            }
            Intrinsics.m151743i(successCallback, "successCallback");
            Intrinsics.m151743i(failCallback, "failCallback");
            Intrinsics.m151743i(demandSourceName, "demandSourceName");
            Intrinsics.m151743i(url, "url");
            return new a.Impression(successCallback, failCallback, eVarValueOf, demandSourceName, url);
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public final InterfaceC13824n3 m97064a(@NotNull String jsonString) {
            Intrinsics.m151744j(jsonString, "jsonString");
            JSONObject jSONObject = new JSONObject(jsonString);
            String strOptString = jSONObject.optString("type", "none");
            if (Intrinsics.m151739e(strOptString, C14207w8.ATTRIBUTION)) {
                return m97063a(jSONObject);
            }
            throw new IllegalArgumentException("unsupported message type: " + strOptString);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    String getFailCallback();

    @NotNull
    /* JADX INFO: renamed from: b */
    C13947qf.e getProductType();

    @NotNull
    /* JADX INFO: renamed from: c */
    String getSuccessCallback();

    @NotNull
    /* JADX INFO: renamed from: d */
    String getDemandSourceName();
}
