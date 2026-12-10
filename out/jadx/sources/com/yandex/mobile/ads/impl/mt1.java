package com.yandex.mobile.ads.impl;

import android.view.View;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div2.DivBase;
import com.yandex.div2.DivExtension;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class mt1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ht1 f155702a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final hj1 f155703b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22217oz f155704c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final d40 f155705d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final C21732hf f155706e;

    public mt1(@NotNull ht1 sliderAdPrivate, @NotNull hj1 reporter, @NotNull C22217oz divExtensionProvider, @NotNull d40 extensionPositionParser, @NotNull l11 assetNamesProvider, @NotNull C21732hf assetsNativeAdViewProviderCreator) {
        Intrinsics.m151744j(sliderAdPrivate, "sliderAdPrivate");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(divExtensionProvider, "divExtensionProvider");
        Intrinsics.m151744j(extensionPositionParser, "extensionPositionParser");
        Intrinsics.m151744j(assetNamesProvider, "assetNamesProvider");
        Intrinsics.m151744j(assetsNativeAdViewProviderCreator, "assetsNativeAdViewProviderCreator");
        this.f155702a = sliderAdPrivate;
        this.f155703b = reporter;
        this.f155704c = divExtensionProvider;
        this.f155705d = extensionPositionParser;
        this.f155706e = assetsNativeAdViewProviderCreator;
    }

    /* JADX INFO: renamed from: a */
    public final void m138983a(@NotNull Div2View div2View, @NotNull View view, @NotNull DivBase divBase) {
        DivExtension divExtension;
        Intrinsics.m151744j(div2View, "div2View");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(divBase, "divBase");
        view.setVisibility(8);
        this.f155704c.getClass();
        Intrinsics.m151744j(divBase, "divBase");
        Intrinsics.m151744j(MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "extensionId");
        List extensions = divBase.getExtensions();
        Integer numValueOf = null;
        if (extensions == null) {
            divExtension = null;
            break;
        }
        Iterator it = extensions.iterator();
        do {
            if (!it.hasNext()) {
                divExtension = null;
                break;
            }
            divExtension = (DivExtension) it.next();
        } while (!Intrinsics.m151739e(MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, divExtension.id));
        if (divExtension != null) {
            this.f155705d.getClass();
            Intrinsics.m151744j(divExtension, "divExtension");
            JSONObject jSONObject = divExtension.params;
            if (jSONObject != null) {
                try {
                    numValueOf = Integer.valueOf(jSONObject.getInt(C14170v8.h.f104147L));
                } catch (JSONException unused) {
                }
            }
            if (numValueOf != null) {
                ArrayList arrayListMo135680d = this.f155702a.mo135680d();
                if (numValueOf.intValue() < 0 || numValueOf.intValue() >= arrayListMo135680d.size()) {
                    return;
                }
                try {
                    ((k11) arrayListMo135680d.get(numValueOf.intValue())).mo135216b(this.f155706e.m136986a(view, new d81(numValueOf.intValue())), C22912zy.m143646a(div2View).m136793a(numValueOf.intValue()));
                    view.setVisibility(0);
                } catch (y01 e3) {
                    this.f155703b.reportError("Failed to bind DivKit Slider Inner Ad", e3);
                }
            }
        }
    }
}
