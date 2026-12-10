package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.graphics.Bitmap;
import com.json.C14170v8;
import com.json.mediationsdk.IronSourceSegment;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.monetization.ads.mediation.nativeads.MediatedNativeAdAssets;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
public final class lz0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final xe0 f155279a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final jq0 f155280b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22553ue f155281c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C21268af f155282d;

    public /* synthetic */ lz0(Context context) {
        kf0 kf0Var = new kf0();
        xe0 xe0Var = new xe0(context, kf0Var);
        this(context, kf0Var, xe0Var, new jq0(xe0Var), new C22553ue(), new C21268af());
    }

    @JvmOverloads
    public lz0(@NotNull Context context, @NotNull kf0 imageSizeValidator, @NotNull xe0 imageAssetConverter, @NotNull jq0 mediaAssetConverter, @NotNull C22553ue assetCreatorProvider, @NotNull C21268af assetValueValidatorProvider) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(imageSizeValidator, "imageSizeValidator");
        Intrinsics.m151744j(imageAssetConverter, "imageAssetConverter");
        Intrinsics.m151744j(mediaAssetConverter, "mediaAssetConverter");
        Intrinsics.m151744j(assetCreatorProvider, "assetCreatorProvider");
        Intrinsics.m151744j(assetValueValidatorProvider, "assetValueValidatorProvider");
        this.f155279a = imageAssetConverter;
        this.f155280b = mediaAssetConverter;
        this.f155281c = assetCreatorProvider;
        this.f155282d = assetValueValidatorProvider;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:19:0x004e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0091  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b1  */
    /* JADX INFO: renamed from: a */
    private final C22061me m138683a(Object obj, String name) {
        InterfaceC22886ze ye0Var;
        AbstractC22495te yv1Var;
        this.f155282d.getClass();
        Intrinsics.m151744j(name, "name");
        int iHashCode = name.hashCode();
        if (iHashCode != -1074675180) {
            if (iHashCode != 3226745) {
                if (iHashCode == 103772132 && name.equals(C14170v8.h.f104142I0)) {
                    ye0Var = new mq0(new ye0(), new ls0());
                }
            } else if (name.equals("icon")) {
                ye0Var = new ye0();
            }
            ye0Var = new zv1();
        } else if (name.equals("favicon")) {
            ye0Var = new ye0();
        } else {
            ye0Var = new zv1();
        }
        if (obj == null || !ye0Var.mo138937a(obj)) {
            return null;
        }
        this.f155281c.getClass();
        Intrinsics.m151744j(name, "name");
        switch (name) {
            case "close_button":
                yv1Var = new C21620fn();
                break;
            case "favicon":
                yv1Var = new nf0();
                break;
            case "rating":
            case "review_count":
                yv1Var = new b81(new el1());
                break;
            case "icon":
                yv1Var = new nf0();
                break;
            case "media":
                yv1Var = new kq0();
                break;
            default:
                yv1Var = new yv1();
                break;
        }
        return yv1Var.mo134247a(obj, name);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final List<C22061me<? extends Object>> m138684a(@NotNull MediatedNativeAdAssets nativeAdAssets, @NotNull Map<String, Bitmap> imageValues) {
        Intrinsics.m151744j(nativeAdAssets, "nativeAdAssets");
        Intrinsics.m151744j(imageValues, "imageValues");
        return CollectionsKt.m151142r0(CollectionsKt.m151045q(m138683a(nativeAdAssets.getCom.ironsource.mediationsdk.IronSourceSegment.AGE java.lang.String(), IronSourceSegment.AGE), m138683a(nativeAdAssets.getBody(), "body"), m138683a(nativeAdAssets.getCallToAction(), "call_to_action"), m138683a(nativeAdAssets.getDomain(), C14170v8.i.f104218D), m138683a(this.f155279a.m142717a(imageValues, nativeAdAssets.getFavicon()), "favicon"), m138683a(this.f155279a.m142717a(imageValues, nativeAdAssets.getIcon()), "icon"), m138683a(this.f155280b.m137819a(imageValues, nativeAdAssets.getImage(), nativeAdAssets.getCom.ironsource.v8.h.I0 java.lang.String()), C14170v8.h.f104142I0), m138683a(nativeAdAssets.getPrice(), "price"), m138683a(String.valueOf(nativeAdAssets.getCom.mbridge.msdk.foundation.entity.CampaignEx.JSON_KEY_STAR java.lang.String()), CampaignEx.JSON_KEY_STAR), m138683a(nativeAdAssets.getReviewCount(), "review_count"), m138683a(nativeAdAssets.getSponsored(), "sponsored"), m138683a(nativeAdAssets.getTitle(), "title"), m138683a(nativeAdAssets.getWarning(), "warning")));
    }
}
