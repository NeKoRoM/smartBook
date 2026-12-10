package com.yandex.mobile.ads.impl;

import com.json.InterfaceC13347c3;
import com.yandex.mobile.ads.C21220R;
import io.appmetrica.analytics.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(m151440c = "com.yandex.mobile.ads.features.debugpanel.ui.viewmodel.IntegrationInspectorViewModel$updateData$1", m151441f = "IntegrationInspectorViewModel.kt", m151442l = {108, InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR, InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL, BuildConfig.API_LEVEL}, m151443m = "invokeSuspend")
final class sk0 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: b */
    AbstractC22407ru f158381b;

    /* JADX INFO: renamed from: c */
    Object f158382c;

    /* JADX INFO: renamed from: d */
    int f158383d;

    /* JADX INFO: renamed from: e */
    final /* synthetic */ rk0 f158384e;

    /* JADX INFO: renamed from: f */
    final /* synthetic */ boolean f158385f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    sk0(rk0 rk0Var, boolean z2, Continuation<? super sk0> continuation) {
        super(2, continuation);
        this.f158384e = rk0Var;
        this.f158385f = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new sk0(this.f158384e, this.f158385f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new sk0(this.f158384e, this.f158385f, (Continuation) obj2).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00fc A[LOOP:1: B:33:0x00f6->B:35:0x00fc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:47:0x0154  */
    /* JADX WARN: Code duplicated, block: B:50:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:52:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:54:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:56:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:59:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:60:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:62:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:63:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:77:0x0245  */
    /* JADX WARN: Code duplicated, block: B:79:0x026c  */
    /* JADX WARN: Code duplicated, block: B:82:0x027c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0216 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        AbstractC22407ru abstractC22407ruM140506a;
        Object objM138823a;
        AbstractC22407ru abstractC22407ru;
        Object objM137393a;
        Object objM137718a;
        C21659g9 c21659g9;
        Object objM138108a;
        C22714wu c22714wu;
        C22713wt adUnit;
        List listC;
        C22858yt.a aVarM143342f;
        EnumC21569eu enumC21569eu;
        C22858yt.a aVarM143342f2;
        C22858yt.a.b bVar;
        List<C22716wv> listM143343a;
        C21502du mediationNetworkData;
        List listC2;
        String strM135565b;
        String strM135566c;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f158383d;
        ?? M133867a = 0;
        M133867a = 0;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            abstractC22407ruM140506a = ((C22408rv) this.f158384e.f157809m.getValue()).m140506a();
            if (((C22408rv) this.f158384e.f157809m.getValue()).m140508c().isEmpty() || this.f158385f) {
                rk0 rk0Var = this.f158384e;
                rk0.m140363a(rk0Var, C22408rv.m140505a((C22408rv) rk0Var.f157809m.getValue(), null, null, true, null, 11));
            }
            if (abstractC22407ruM140506a instanceof AbstractC22407ru.d) {
                C22714wu c22714wu2 = this.f158384e.f157804h;
                ka0 ka0Var = this.f158384e.f157800d;
                boolean z2 = this.f158385f;
                this.f158381b = abstractC22407ruM140506a;
                this.f158382c = c22714wu2;
                this.f158383d = 1;
                objM138108a = ka0Var.m138108a(z2, this);
                if (objM138108a == objF) {
                    return objF;
                }
                c22714wu = c22714wu2;
                M133867a = c22714wu.m142564a((C22582uu) objM138108a);
            } else if (abstractC22407ruM140506a instanceof AbstractC22407ru.c) {
                C21659g9 c21659g10 = this.f158384e.f157805i;
                ja0 ja0Var = this.f158384e.f157801e;
                boolean z3 = this.f158385f;
                this.f158381b = abstractC22407ruM140506a;
                this.f158382c = c21659g10;
                this.f158383d = 2;
                objM137718a = ja0Var.m137718a(z3, this);
                if (objM137718a == objF) {
                    return objF;
                }
                c21659g9 = c21659g10;
                C21371bu adUnits = (C21371bu) objM137718a;
                c21659g9.getClass();
                Intrinsics.m151744j(adUnits, "adUnits");
                List<C22654vt> listM134622a = adUnits.m134622a();
                M133867a = new ArrayList(CollectionsKt.m151055y(listM134622a, 10));
                for (C22654vt c22654vt : listM134622a) {
                    M133867a.add(new AbstractC22526tv.a(c22654vt.m142242c(), c22654vt.m142241b(), c22654vt.m142240a()));
                }
            } else if (abstractC22407ruM140506a instanceof AbstractC22407ru.b) {
                C21253a9 c21253a9 = this.f158384e.f157807k;
                AbstractC22526tv.g gVarM140499b = ((AbstractC22407ru.b) abstractC22407ruM140506a).m140499b();
                c21253a9.getClass();
                M133867a = C21253a9.m133867a(gVarM140499b);
            } else if (abstractC22407ruM140506a instanceof AbstractC22407ru.a) {
                ia0 ia0Var = this.f158384e.f157802f;
                String strM140498b = ((AbstractC22407ru.a) abstractC22407ruM140506a).m140498b();
                boolean z4 = this.f158385f;
                this.f158381b = abstractC22407ruM140506a;
                this.f158383d = 3;
                objM137393a = ia0Var.m137393a(strM140498b, z4, this);
                if (objM137393a == objF) {
                    return objF;
                }
                abstractC22407ru = abstractC22407ruM140506a;
                adUnit = (C22713wt) objM137393a;
                if (adUnit != null) {
                    this.f158384e.f157806j.getClass();
                    Intrinsics.m151744j(adUnit, "adUnit");
                    listC = CollectionsKt.m151031c();
                    listC.add(AbstractC22526tv.d.f158965a);
                    listC.add(new AbstractC22526tv.e(adUnit.m142558d()));
                    listC.add(new AbstractC22526tv.f("Format", adUnit.m142556b()));
                    listC.add(new AbstractC22526tv.f("ID", adUnit.m142555a()));
                    for (C22858yt c22858yt : adUnit.m142557c().m143620a()) {
                        aVarM143342f = c22858yt.m143342f();
                        if (aVarM143342f instanceof C22858yt.a.C28402a) {
                            enumC21569eu = EnumC21569eu.f152126c;
                        } else {
                            if (aVarM143342f instanceof C22858yt.a.b) {
                                throw new NoWhenBranchMatchedException();
                            }
                            enumC21569eu = EnumC21569eu.f152127d;
                        }
                        EnumC21569eu enumC21569eu2 = enumC21569eu;
                        aVarM143342f2 = c22858yt.m143342f();
                        if (aVarM143342f2 instanceof C22858yt.a.b) {
                            bVar = (C22858yt.a.b) aVarM143342f2;
                        } else {
                            bVar = null;
                        }
                        if (bVar != null) {
                            listM143343a = bVar.m143343a();
                        } else {
                            listM143343a = null;
                        }
                        listC.add(new AbstractC22526tv.g(c22858yt.m143338b(), c22858yt.m143339c(), new C22147nv("Mediation", C21220R.attr.debug_panel_label_secondary, null, C21220R.style.DebugPanelText_Body2, 4), new C22021lu(C21220R.attr.debug_panel_label_primary, C21220R.style.DebugPanelText_Body1, enumC21569eu2.m135986a()), null, c22858yt.m143337a(), c22858yt.m143340d(), c22858yt.m143341e(), listM143343a, enumC21569eu2, null, 1024));
                    }
                    M133867a = CollectionsKt.m151029a(listC);
                }
                abstractC22407ruM140506a = abstractC22407ru;
            } else {
                if (!(abstractC22407ruM140506a instanceof AbstractC22407ru.e)) {
                    throw new NoWhenBranchMatchedException();
                }
                ma0 ma0Var = this.f158384e.f157803g;
                String strM140500b = ((AbstractC22407ru.e) abstractC22407ruM140506a).m140500b();
                boolean z5 = this.f158385f;
                this.f158381b = abstractC22407ruM140506a;
                this.f158383d = 4;
                objM138823a = ma0Var.m138823a(strM140500b, z5, this);
                if (objM138823a == objF) {
                    return objF;
                }
                abstractC22407ru = abstractC22407ruM140506a;
                mediationNetworkData = (C21502du) objM138823a;
                if (mediationNetworkData != null) {
                    this.f158384e.f157808l.getClass();
                    Intrinsics.m151744j(mediationNetworkData, "mediationNetworkData");
                    listC2 = CollectionsKt.m151031c();
                    listC2.add(AbstractC22526tv.d.f158965a);
                    listC2.add(new AbstractC22526tv.e("Integration"));
                    strM135565b = mediationNetworkData.m135565b();
                    if (strM135565b != null) {
                        listC2.add(new AbstractC22526tv.f("Adapter Version", strM135565b));
                    }
                    strM135566c = mediationNetworkData.m135566c();
                    if (strM135566c != null) {
                        listC2.add(new AbstractC22526tv.f("Latest Adapter Version", strM135566c));
                    }
                    AbstractC22526tv.c.a aVar = AbstractC22526tv.c.a.TEST_MODE;
                    listC2.add(new AbstractC22526tv.c());
                    M133867a = CollectionsKt.m151029a(listC2);
                }
                abstractC22407ruM140506a = abstractC22407ru;
            }
        } else if (i3 == 1) {
            c22714wu = (C22714wu) this.f158382c;
            abstractC22407ruM140506a = this.f158381b;
            ResultKt.m150695b(obj);
            objM138108a = obj;
            M133867a = c22714wu.m142564a((C22582uu) objM138108a);
        } else if (i3 == 2) {
            c21659g9 = (C21659g9) this.f158382c;
            abstractC22407ruM140506a = this.f158381b;
            ResultKt.m150695b(obj);
            objM137718a = obj;
            C21371bu adUnits2 = (C21371bu) objM137718a;
            c21659g9.getClass();
            Intrinsics.m151744j(adUnits2, "adUnits");
            List<C22654vt> listM134622a2 = adUnits2.m134622a();
            M133867a = new ArrayList(CollectionsKt.m151055y(listM134622a2, 10));
            while (r1.hasNext()) {
                M133867a.add(new AbstractC22526tv.a(c22654vt.m142242c(), c22654vt.m142241b(), c22654vt.m142240a()));
            }
        } else if (i3 == 3) {
            abstractC22407ru = this.f158381b;
            ResultKt.m150695b(obj);
            objM137393a = obj;
            adUnit = (C22713wt) objM137393a;
            if (adUnit != null) {
                this.f158384e.f157806j.getClass();
                Intrinsics.m151744j(adUnit, "adUnit");
                listC = CollectionsKt.m151031c();
                listC.add(AbstractC22526tv.d.f158965a);
                listC.add(new AbstractC22526tv.e(adUnit.m142558d()));
                listC.add(new AbstractC22526tv.f("Format", adUnit.m142556b()));
                listC.add(new AbstractC22526tv.f("ID", adUnit.m142555a()));
                while (r3.hasNext()) {
                    aVarM143342f = c22858yt.m143342f();
                    if (aVarM143342f instanceof C22858yt.a.C28402a) {
                        enumC21569eu = EnumC21569eu.f152126c;
                    } else {
                        if (aVarM143342f instanceof C22858yt.a.b) {
                            throw new NoWhenBranchMatchedException();
                        }
                        enumC21569eu = EnumC21569eu.f152127d;
                    }
                    EnumC21569eu enumC21569eu3 = enumC21569eu;
                    aVarM143342f2 = c22858yt.m143342f();
                    if (aVarM143342f2 instanceof C22858yt.a.b) {
                        bVar = (C22858yt.a.b) aVarM143342f2;
                    } else {
                        bVar = null;
                    }
                    if (bVar != null) {
                        listM143343a = bVar.m143343a();
                    } else {
                        listM143343a = null;
                    }
                    listC.add(new AbstractC22526tv.g(c22858yt.m143338b(), c22858yt.m143339c(), new C22147nv("Mediation", C21220R.attr.debug_panel_label_secondary, null, C21220R.style.DebugPanelText_Body2, 4), new C22021lu(C21220R.attr.debug_panel_label_primary, C21220R.style.DebugPanelText_Body1, enumC21569eu3.m135986a()), null, c22858yt.m143337a(), c22858yt.m143340d(), c22858yt.m143341e(), listM143343a, enumC21569eu3, null, 1024));
                }
                M133867a = CollectionsKt.m151029a(listC);
            }
            abstractC22407ruM140506a = abstractC22407ru;
        } else {
            if (i3 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            abstractC22407ru = this.f158381b;
            ResultKt.m150695b(obj);
            objM138823a = obj;
            mediationNetworkData = (C21502du) objM138823a;
            if (mediationNetworkData != null) {
                this.f158384e.f157808l.getClass();
                Intrinsics.m151744j(mediationNetworkData, "mediationNetworkData");
                listC2 = CollectionsKt.m151031c();
                listC2.add(AbstractC22526tv.d.f158965a);
                listC2.add(new AbstractC22526tv.e("Integration"));
                strM135565b = mediationNetworkData.m135565b();
                if (strM135565b != null) {
                    listC2.add(new AbstractC22526tv.f("Adapter Version", strM135565b));
                }
                strM135566c = mediationNetworkData.m135566c();
                if (strM135566c != null) {
                    listC2.add(new AbstractC22526tv.f("Latest Adapter Version", strM135566c));
                }
                AbstractC22526tv.c.a aVar2 = AbstractC22526tv.c.a.TEST_MODE;
                listC2.add(new AbstractC22526tv.c());
                M133867a = CollectionsKt.m151029a(listC2);
            }
            abstractC22407ruM140506a = abstractC22407ru;
        }
        if (M133867a == 0) {
            rk0.m140378m(this.f158384e);
        } else if (Intrinsics.m151739e(abstractC22407ruM140506a, ((C22408rv) this.f158384e.f157809m.getValue()).m140506a())) {
            rk0.m140363a(this.f158384e, C22408rv.m140505a((C22408rv) this.f158384e.f157809m.getValue(), null, null, false, M133867a, 3));
        }
        return Unit.f175455a;
    }
}
