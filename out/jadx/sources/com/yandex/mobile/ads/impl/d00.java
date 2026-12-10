package com.yandex.mobile.ads.impl;

import com.yandex.div.DivDataTag;
import com.yandex.div2.DivData;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class d00 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f151225a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final JSONObject f151226b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final JSONObject f151227c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final List<mf0> f151228d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final DivData f151229e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final DivDataTag f151230f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final Set<C22866yz> f151231g;

    public d00(@NotNull String target, @NotNull JSONObject card, @Nullable JSONObject jSONObject, @Nullable List<mf0> list, @NotNull DivData divData, @NotNull DivDataTag divDataTag, @NotNull Set<C22866yz> divAssets) {
        Intrinsics.m151744j(target, "target");
        Intrinsics.m151744j(card, "card");
        Intrinsics.m151744j(divData, "divData");
        Intrinsics.m151744j(divDataTag, "divDataTag");
        Intrinsics.m151744j(divAssets, "divAssets");
        this.f151225a = target;
        this.f151226b = card;
        this.f151227c = jSONObject;
        this.f151228d = list;
        this.f151229e = divData;
        this.f151230f = divDataTag;
        this.f151231g = divAssets;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Set<C22866yz> m135173a() {
        return this.f151231g;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final DivData m135174b() {
        return this.f151229e;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final DivDataTag m135175c() {
        return this.f151230f;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final List<mf0> m135176d() {
        return this.f151228d;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final String m135177e() {
        return this.f151225a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d00)) {
            return false;
        }
        d00 d00Var = (d00) obj;
        return Intrinsics.m151739e(this.f151225a, d00Var.f151225a) && Intrinsics.m151739e(this.f151226b, d00Var.f151226b) && Intrinsics.m151739e(this.f151227c, d00Var.f151227c) && Intrinsics.m151739e(this.f151228d, d00Var.f151228d) && Intrinsics.m151739e(this.f151229e, d00Var.f151229e) && Intrinsics.m151739e(this.f151230f, d00Var.f151230f) && Intrinsics.m151739e(this.f151231g, d00Var.f151231g);
    }

    public final int hashCode() {
        int iHashCode = (this.f151226b.hashCode() + (this.f151225a.hashCode() * 31)) * 31;
        JSONObject jSONObject = this.f151227c;
        int iHashCode2 = (iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        List<mf0> list = this.f151228d;
        return this.f151231g.hashCode() + ((this.f151230f.hashCode() + ((this.f151229e.hashCode() + ((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31)) * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        return "DivKitDesign(target=" + this.f151225a + ", card=" + this.f151226b + ", templates=" + this.f151227c + ", images=" + this.f151228d + ", divData=" + this.f151229e + ", divDataTag=" + this.f151230f + ", divAssets=" + this.f151231g + ")";
    }
}
