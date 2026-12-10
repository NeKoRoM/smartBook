package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.C21220R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.wu */
/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class C22714wu {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f160651a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final lu0 f160652b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final wu0 f160653c;

    public C22714wu(@NotNull Context context, @NotNull lu0 versionValidator, @NotNull wu0 networkErrorMapper) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(versionValidator, "versionValidator");
        Intrinsics.m151744j(networkErrorMapper, "networkErrorMapper");
        this.f160651a = context;
        this.f160652b = versionValidator;
        this.f160653c = networkErrorMapper;
    }

    /* JADX INFO: renamed from: a */
    private final C22147nv m142562a(Boolean bool) {
        if (Intrinsics.m151739e(bool, Boolean.TRUE)) {
            String string = this.f160651a.getString(C21220R.string.yes);
            Intrinsics.m151743i(string, "getString(...)");
            return new C22147nv(string, 0, null, 0, 14);
        }
        if (Intrinsics.m151739e(bool, Boolean.FALSE)) {
            String string2 = this.f160651a.getString(C21220R.string.f149531no);
            Intrinsics.m151743i(string2, "getString(...)");
            return new C22147nv(string2, 0, null, 0, 14);
        }
        if (bool != null) {
            throw new NoWhenBranchMatchedException();
        }
        String string3 = this.f160651a.getString(C21220R.string.no_value_set);
        Intrinsics.m151743i(string3, "getString(...)");
        return new C22147nv(string3, 0, null, 0, 14);
    }

    /* JADX INFO: renamed from: a */
    private final void m142563a(List<AbstractC22526tv> list, C21502du c21502du) {
        C22147nv c22147nv;
        if (c21502du.m135564a() instanceof C21502du.a.c) {
            String string = this.f160651a.getString(C21220R.string.not_integrated);
            Intrinsics.m151743i(string, "getString(...)");
            c22147nv = new C22147nv(string, 0, null, 0, 14);
        } else {
            String strM135569f = c21502du.m135569f();
            if (strM135569f == null || StringsKt.m158041n0(strM135569f)) {
                String string2 = this.f160651a.getString(C21220R.string.sdk_undefined);
                Intrinsics.m151743i(string2, "getString(...)");
                c22147nv = new C22147nv(string2, 0, null, 0, 14);
            } else {
                String lowerCase = c21502du.m135569f().toLowerCase(Locale.ROOT);
                Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
                c22147nv = new C22147nv("SDK " + lowerCase, 0, null, 0, 14);
            }
        }
        C22147nv c22147nv2 = c22147nv;
        C21502du.a aVarM135564a = c21502du.m135564a();
        C21502du.a.b bVar = aVarM135564a instanceof C21502du.a.b ? (C21502du.a.b) aVarM135564a : null;
        vu0 vu0VarM135570a = bVar != null ? bVar.m135570a() : null;
        StringBuilder sb = new StringBuilder();
        if (c21502du.m135565b() != null) {
            sb.append("Adapter " + c21502du.m135565b() + "  ");
        }
        if (c21502du.m135566c() != null) {
            sb.append("Latest " + c21502du.m135566c());
        }
        String string3 = sb.toString();
        Intrinsics.m151743i(string3, "toString(...)");
        String strM135565b = c21502du.m135565b();
        list.add(new AbstractC22526tv.g(c21502du.m135568e(), c21502du.m135567d(), c22147nv2, new C22021lu(string3, (strM135565b == null || StringsKt.m158041n0(strM135565b) || this.f160652b.m138656a(c21502du.m135565b(), c21502du.m135566c())) ? C21220R.attr.debug_panel_label_secondary : C21220R.attr.debug_panel_color_orange), this.f160653c.m142565a(vu0VarM135570a), null, null, null, null, null, c21502du.m135569f(), 992));
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final List<AbstractC22526tv> m142564a(@NotNull C22582uu debugPanelData) {
        C22147nv c22147nv;
        C22147nv c22147nv2;
        Intrinsics.m151744j(debugPanelData, "debugPanelData");
        List<AbstractC22526tv> listC = CollectionsKt.m151031c();
        C21885ju c21885juM141772c = debugPanelData.m141772c();
        AbstractC22526tv.d dVar = AbstractC22526tv.d.f158965a;
        listC.add(dVar);
        String string = this.f160651a.getString(C21220R.string.application_info);
        Intrinsics.m151743i(string, "getString(...)");
        listC.add(new AbstractC22526tv.e(string));
        listC.add(new AbstractC22526tv.f("Application ID", c21885juM141772c.m137850b()));
        String string2 = this.f160651a.getString(C21220R.string.app_version);
        Intrinsics.m151743i(string2, "getString(...)");
        listC.add(new AbstractC22526tv.f(string2, c21885juM141772c.m137851c()));
        String string3 = this.f160651a.getString(C21220R.string.system);
        Intrinsics.m151743i(string3, "getString(...)");
        listC.add(new AbstractC22526tv.f(string3, c21885juM141772c.m137852d()));
        String string4 = this.f160651a.getString(C21220R.string.api_level);
        Intrinsics.m151743i(string4, "getString(...)");
        listC.add(new AbstractC22526tv.f(string4, c21885juM141772c.m137849a()));
        C22022lv c22022lvM141775f = debugPanelData.m141775f();
        listC.add(dVar);
        String string5 = this.f160651a.getString(C21220R.string.sdk_integration);
        Intrinsics.m151743i(string5, "getString(...)");
        listC.add(new AbstractC22526tv.e(string5));
        String string6 = this.f160651a.getString(C21220R.string.ads_sdk_version);
        Intrinsics.m151743i(string6, "getString(...)");
        listC.add(new AbstractC22526tv.f(string6, c22022lvM141775f.m138658b()));
        int iOrdinal = c22022lvM141775f.m138657a().m138991b().ordinal();
        if (iOrdinal == 0) {
            String string7 = this.f160651a.getString(C21220R.string.integrated);
            Intrinsics.m151743i(string7, "getString(...)");
            c22147nv = new C22147nv(string7, C21220R.attr.debug_panel_color_green, Integer.valueOf(C21220R.drawable.debug_panel_icon_success), 0, 8);
        } else if (iOrdinal == 1) {
            String string8 = this.f160651a.getString(C21220R.string.integrated);
            Intrinsics.m151743i(string8, "getString(...)");
            c22147nv = new C22147nv(string8, C21220R.attr.debug_panel_color_red, Integer.valueOf(C21220R.drawable.debug_panel_icon_error), 0, 8);
        } else {
            if (iOrdinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            String string9 = this.f160651a.getString(C21220R.string.integration_errors);
            Intrinsics.m151743i(string9, "getString(...)");
            c22147nv = new C22147nv(string9, C21220R.attr.debug_panel_color_red, Integer.valueOf(C21220R.drawable.debug_panel_icon_error), 0, 8);
        }
        int iM139240a = c22022lvM141775f.m138657a().m138991b() == C22092mv.a.f155717b ? C21220R.attr.debug_panel_label_primary : c22147nv.m139240a();
        List<String> listM138990a = c22022lvM141775f.m138657a().m138990a();
        listC.add(new AbstractC22526tv.f(this.f160651a.getString(C21220R.string.sdk_integration_status), c22147nv, listM138990a != null ? new C22021lu(iM139240a, C21220R.style.DebugPanelText_Body2, CollectionsKt.m151091E0(listM138990a, "\n", null, null, 0, null, null, 62, null)) : null));
        C22462st c22462stM141770a = debugPanelData.m141770a();
        if (c22462stM141770a.m140869c() != null || c22462stM141770a.m140867a() != null || c22462stM141770a.m140868b() != null) {
            listC.add(dVar);
            String string10 = this.f160651a.getString(C21220R.string.advertisement_network_settings);
            Intrinsics.m151743i(string10, "getString(...)");
            listC.add(new AbstractC22526tv.e(string10));
            String strM140869c = c22462stM141770a.m140869c();
            if (strM140869c != null) {
                listC.add(new AbstractC22526tv.f("Page ID", strM140869c));
            }
            String strM140868b = c22462stM141770a.m140868b();
            if (strM140868b != null) {
                String string11 = this.f160651a.getString(C21220R.string.app_review_status);
                Intrinsics.m151743i(string11, "getString(...)");
                listC.add(new AbstractC22526tv.f(string11, strM140868b));
            }
            String strM140867a = c22462stM141770a.m140867a();
            if (strM140867a != null) {
                listC.add(new AbstractC22526tv.f("app-ads.txt", strM140867a));
            }
            listC.add(AbstractC22526tv.b.f158960a);
        }
        C21627fu c21627fuM141771b = debugPanelData.m141771b();
        if (!c21627fuM141771b.m136463a().isEmpty()) {
            listC.add(dVar);
            List listD1 = CollectionsKt.m151116d1(c21627fuM141771b.m136463a(), new C22655vu());
            ArrayList arrayList = new ArrayList();
            for (Object obj : listD1) {
                if (((C21502du) obj).m135564a() instanceof C21502du.a.C28394a) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listD1) {
                if (((C21502du) obj2).m135564a() instanceof C21502du.a.b) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : listD1) {
                if (((C21502du) obj3).m135564a() instanceof C21502du.a.c) {
                    arrayList3.add(obj3);
                }
            }
            if (!arrayList.isEmpty()) {
                String string12 = this.f160651a.getString(C21220R.string.completed_integration);
                Intrinsics.m151743i(string12, "getString(...)");
                listC.add(new AbstractC22526tv.e(string12));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    m142563a(listC, (C21502du) it.next());
                }
            }
            if (!arrayList2.isEmpty()) {
                String string13 = this.f160651a.getString(C21220R.string.invalid_integration);
                Intrinsics.m151743i(string13, "getString(...)");
                listC.add(new AbstractC22526tv.e(string13));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    m142563a(listC, (C21502du) it2.next());
                }
            }
            if (!arrayList3.isEmpty()) {
                String string14 = this.f160651a.getString(C21220R.string.missing_integration);
                Intrinsics.m151743i(string14, "getString(...)");
                listC.add(new AbstractC22526tv.e(string14));
                Iterator it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    m142563a(listC, (C21502du) it3.next());
                }
            }
        }
        C22091mu c22091muM141773d = debugPanelData.m141773d();
        AbstractC22526tv.d dVar2 = AbstractC22526tv.d.f158965a;
        listC.add(dVar2);
        String string15 = this.f160651a.getString(C21220R.string.user_privacy);
        Intrinsics.m151743i(string15, "getString(...)");
        listC.add(new AbstractC22526tv.e(string15));
        listC.add(new AbstractC22526tv.f(this.f160651a.getString(C21220R.string.age_restricted_user), m142562a(c22091muM141773d.m138985a()), null));
        listC.add(new AbstractC22526tv.f(this.f160651a.getString(C21220R.string.has_location_consent), m142562a(Boolean.valueOf(c22091muM141773d.m138987c())), null));
        listC.add(new AbstractC22526tv.f(this.f160651a.getString(C21220R.string.has_user_consent), m142562a(c22091muM141773d.m138988d()), null));
        String string16 = this.f160651a.getString(C21220R.string.tcf_consent);
        if (c22091muM141773d.m138986b()) {
            String string17 = this.f160651a.getString(C21220R.string.provided);
            Intrinsics.m151743i(string17, "getString(...)");
            c22147nv2 = new C22147nv(string17, 0, null, 0, 14);
        } else {
            String string18 = this.f160651a.getString(C21220R.string.no_value_set);
            Intrinsics.m151743i(string18, "getString(...)");
            c22147nv2 = new C22147nv(string18, 0, null, 0, 14);
        }
        listC.add(new AbstractC22526tv.f(string16, c22147nv2, null));
        C22522tu c22522tuM141774e = debugPanelData.m141774e();
        listC.add(dVar2);
        String string19 = this.f160651a.getString(C21220R.string.features);
        Intrinsics.m151743i(string19, "getString(...)");
        listC.add(new AbstractC22526tv.e(string19));
        AbstractC22526tv.h.a aVar = AbstractC22526tv.h.a.DEBUG_ERROR_INDICATOR;
        listC.add(new AbstractC22526tv.h(c22522tuM141774e.m141180a()));
        return CollectionsKt.m151029a(listC);
    }
}
