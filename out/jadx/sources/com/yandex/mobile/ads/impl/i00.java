package com.yandex.mobile.ads.impl;

import com.yandex.div.DivDataTag;
import com.yandex.div2.DivData;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class i00 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final hj1 f153403a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22030lz f153404b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22153nz f153405c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final f00 f153406d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final C22559uh f153407e;

    public /* synthetic */ i00(hj1 hj1Var) {
        this(hj1Var, new C22030lz(hj1Var), new C22153nz(), new f00(), new C22559uh());
    }

    public i00(@NotNull hj1 reporter, @NotNull C22030lz divDataCreator, @NotNull C22153nz divDataTagCreator, @NotNull f00 assetsProvider, @NotNull C22559uh base64Decoder) {
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(divDataCreator, "divDataCreator");
        Intrinsics.m151744j(divDataTagCreator, "divDataTagCreator");
        Intrinsics.m151744j(assetsProvider, "assetsProvider");
        Intrinsics.m151744j(base64Decoder, "base64Decoder");
        this.f153403a = reporter;
        this.f153404b = divDataCreator;
        this.f153405c = divDataTagCreator;
        this.f153406d = assetsProvider;
        this.f153407e = base64Decoder;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final d00 m137167a(@NotNull C21756hy design) {
        Intrinsics.m151744j(design, "design");
        if (Intrinsics.m151739e(EnumC22152ny.DIV_KIT.m139264a(), design.m137124d())) {
            try {
                String strM137123c = design.m137123c();
                String strM137122b = design.m137122b();
                this.f153407e.getClass();
                JSONObject jSONObject = new JSONObject(C22559uh.m141414a(strM137122b));
                JSONObject jSONObject2 = jSONObject.getJSONObject("card");
                JSONObject jSONObject3 = jSONObject.has("templates") ? jSONObject.getJSONObject("templates") : null;
                List<mf0> listM137121a = design.m137121a();
                C22030lz c22030lz = this.f153404b;
                Intrinsics.m151741g(jSONObject2);
                DivData divDataM138682a = c22030lz.m138682a(jSONObject2, jSONObject3);
                this.f153405c.getClass();
                String string = UUID.randomUUID().toString();
                Intrinsics.m151743i(string, "toString(...)");
                DivDataTag divDataTag = new DivDataTag(string);
                Set<C22866yz> setM136041a = this.f153406d.m136041a(jSONObject2);
                if (divDataM138682a != null) {
                    return new d00(strM137123c, jSONObject2, jSONObject3, listM137121a, divDataM138682a, divDataTag, setM136041a);
                }
            } catch (Throwable th) {
                this.f153403a.reportError("Failed to parse DivKit design", th);
            }
        }
        return null;
    }
}
