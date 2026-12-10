package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.fu, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\u0006\u0010\u0003\u001a\u00020\u0002J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0004HÆ\u0003J'\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u0004HÆ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\t\u0010\u000e\u001a\u00020\rHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013¨\u0006\u0018"}, m150671d2 = {"Lcom/ironsource/fu;", "", "Lorg/json/JSONObject;", "g", "", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", C13588if.f100689k, C13588if.f100690l, C13588if.f100691m, "", "toString", "", "hashCode", "other", "equals", "Z", "e", "()Z", "f", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "<init>", "(ZZZ)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final /* data */ class ViewVisibilityParams {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final boolean isVisible;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final boolean isWindowVisible;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final boolean isShown;

    public ViewVisibilityParams(boolean z2, boolean z3, boolean z4) {
        this.isVisible = z2;
        this.isWindowVisible = z3;
        this.isShown = z4;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ ViewVisibilityParams m94752a(ViewVisibilityParams viewVisibilityParams, boolean z2, boolean z3, boolean z4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = viewVisibilityParams.isVisible;
        }
        if ((i3 & 2) != 0) {
            z3 = viewVisibilityParams.isWindowVisible;
        }
        if ((i3 & 4) != 0) {
            z4 = viewVisibilityParams.isShown;
        }
        return viewVisibilityParams.m94753a(z2, z3, z4);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ViewVisibilityParams m94753a(boolean isVisible, boolean isWindowVisible, boolean isShown) {
        return new ViewVisibilityParams(isVisible, isWindowVisible, isShown);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getIsVisible() {
        return this.isVisible;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsWindowVisible() {
        return this.isWindowVisible;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getIsShown() {
        return this.isShown;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m94757d() {
        return this.isShown;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m94758e() {
        return this.isVisible;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ViewVisibilityParams)) {
            return false;
        }
        ViewVisibilityParams viewVisibilityParams = (ViewVisibilityParams) other;
        return this.isVisible == viewVisibilityParams.isVisible && this.isWindowVisible == viewVisibilityParams.isWindowVisible && this.isShown == viewVisibilityParams.isShown;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m94759f() {
        return this.isWindowVisible;
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public final JSONObject m94760g() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put(C13588if.f100689k, this.isVisible).put(C13588if.f100690l, this.isWindowVisible).put(C13588if.f100691m, this.isShown);
        Intrinsics.m151743i(jSONObjectPut, "JSONObject()\n        .pu…ts.IS_SHOWN_KEY, isShown)");
        return jSONObjectPut;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    public int hashCode() {
        boolean z2 = this.isVisible;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int i3 = r2 * 31;
        boolean z3 = this.isWindowVisible;
        ?? r3 = z3;
        if (z3) {
            r3 = 1;
        }
        int i4 = (i3 + r3) * 31;
        boolean z4 = this.isShown;
        return i4 + (z4 ? 1 : z4);
    }

    @NotNull
    public String toString() {
        return "ViewVisibilityParams(isVisible=" + this.isVisible + ", isWindowVisible=" + this.isWindowVisible + ", isShown=" + this.isShown + ')';
    }
}
