package com.yandex.mobile.ads.impl;

import android.view.View;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.yandex.div.core.extension.DivExtensionHandler;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivBase;
import com.yandex.div2.DivData;
import com.yandex.div2.DivExtension;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import p477s1.AbstractC27900a;

/* JADX INFO: loaded from: classes11.dex */
public final class kt1 implements DivExtensionHandler {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final hj1 f154777a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22217oz f154778b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final d40 f154779c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final e40 f154780d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final ConcurrentHashMap<DivData, mt1> f154781e;

    public /* synthetic */ kt1(hj1 hj1Var) {
        this(hj1Var, new C22217oz(), new d40(), new e40());
    }

    public kt1(@NotNull hj1 reporter, @NotNull C22217oz divExtensionProvider, @NotNull d40 extensionPositionParser, @NotNull e40 extensionViewNameParser) {
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(divExtensionProvider, "divExtensionProvider");
        Intrinsics.m151744j(extensionPositionParser, "extensionPositionParser");
        Intrinsics.m151744j(extensionViewNameParser, "extensionViewNameParser");
        this.f154777a = reporter;
        this.f154778b = divExtensionProvider;
        this.f154779c = extensionPositionParser;
        this.f154780d = extensionViewNameParser;
        this.f154781e = new ConcurrentHashMap<>();
    }

    /* JADX INFO: renamed from: a */
    public final void m138313a(@NotNull DivData divData, @NotNull ht1 sliderAdPrivate) {
        Intrinsics.m151744j(divData, "divData");
        Intrinsics.m151744j(sliderAdPrivate, "sliderAdPrivate");
        this.f154781e.put(divData, new mt1(sliderAdPrivate, this.f154777a, new C22217oz(), new d40(), new l11(), new C21732hf(l11.m138362c(sliderAdPrivate))));
    }

    @Override // com.yandex.div.core.extension.DivExtensionHandler
    public /* bridge */ /* synthetic */ void beforeBindView(@NotNull Div2View div2View, @NotNull ExpressionResolver expressionResolver, @NotNull View view, @NotNull DivBase divBase) {
        AbstractC27900a.m167299a(this, div2View, expressionResolver, view, divBase);
    }

    @Override // com.yandex.div.core.extension.DivExtensionHandler
    public final void bindView(@NotNull Div2View div2View, @NotNull ExpressionResolver expressionResolver, @NotNull View view, @NotNull DivBase divBase) {
        Intrinsics.m151744j(div2View, "div2View");
        Intrinsics.m151744j(expressionResolver, "expressionResolver");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(divBase, "divBase");
        mt1 mt1Var = this.f154781e.get(div2View.getDivData());
        if (mt1Var != null) {
            mt1Var.m138983a(div2View, view, divBase);
        }
    }

    @Override // com.yandex.div.core.extension.DivExtensionHandler
    public final boolean matches(@NotNull DivBase divBase) {
        DivExtension divExtension;
        Integer numValueOf;
        Intrinsics.m151744j(divBase, "divBase");
        this.f154778b.getClass();
        Intrinsics.m151744j(divBase, "divBase");
        Intrinsics.m151744j(MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "extensionId");
        List extensions = divBase.getExtensions();
        String string = null;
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
        if (divExtension == null) {
            return false;
        }
        this.f154779c.getClass();
        Intrinsics.m151744j(divExtension, "divExtension");
        JSONObject jSONObject = divExtension.params;
        if (jSONObject != null) {
            try {
                numValueOf = Integer.valueOf(jSONObject.getInt(C14170v8.h.f104147L));
            } catch (JSONException unused) {
                numValueOf = null;
            }
        } else {
            numValueOf = null;
        }
        this.f154780d.getClass();
        Intrinsics.m151744j(divExtension, "divExtension");
        JSONObject jSONObject2 = divExtension.params;
        if (jSONObject2 != null) {
            try {
                string = jSONObject2.getString("view_name");
            } catch (JSONException unused2) {
            }
        }
        return numValueOf != null && Intrinsics.m151739e("native_ad_view", string);
    }

    @Override // com.yandex.div.core.extension.DivExtensionHandler
    public /* bridge */ /* synthetic */ void preprocess(@NotNull DivBase divBase, @NotNull ExpressionResolver expressionResolver) {
        AbstractC27900a.m167300b(this, divBase, expressionResolver);
    }

    @Override // com.yandex.div.core.extension.DivExtensionHandler
    public final void unbindView(@NotNull Div2View div2View, @NotNull ExpressionResolver expressionResolver, @NotNull View view, @NotNull DivBase divBase) {
        Intrinsics.m151744j(div2View, "div2View");
        Intrinsics.m151744j(expressionResolver, "expressionResolver");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(divBase, "divBase");
        if (this.f154781e.get(div2View.getDivData()) != null) {
            Intrinsics.m151744j(div2View, "div2View");
            Intrinsics.m151744j(view, "view");
            Intrinsics.m151744j(divBase, "divBase");
        }
    }
}
