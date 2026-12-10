package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public final class ia0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC21752hv f153678a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ia0$a */
    @DebugMetadata(m151440c = "com.yandex.mobile.ads.features.debugpanel.domain.GetAdUnitDataUseCase", m151441f = "GetAdUnitDataUseCase.kt", m151442l = {17}, m151443m = "invoke")
    static final class C21780a extends ContinuationImpl {

        /* JADX INFO: renamed from: b */
        ia0 f153679b;

        /* JADX INFO: renamed from: c */
        String f153680c;

        /* JADX INFO: renamed from: d */
        /* synthetic */ Object f153681d;

        /* JADX INFO: renamed from: f */
        int f153683f;

        C21780a(Continuation<? super C21780a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f153681d = obj;
            this.f153683f |= Integer.MIN_VALUE;
            return ia0.this.m137393a(null, false, this);
        }
    }

    public ia0(@NotNull InterfaceC21752hv repo) {
        Intrinsics.m151744j(repo, "repo");
        this.f153678a = repo;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Nullable
    /* JADX INFO: renamed from: a */
    public final Object m137393a(@NotNull String str, boolean z2, @NotNull Continuation<? super C22713wt> continuation) {
        C21780a c21780a;
        ia0 ia0Var;
        String str2;
        Object next;
        C22907zt c22907zt;
        Object next2;
        Object next3;
        String strM135567d;
        if (continuation instanceof C21780a) {
            c21780a = (C21780a) continuation;
            int i3 = c21780a.f153683f;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c21780a.f153683f = i3 - Integer.MIN_VALUE;
            } else {
                c21780a = new C21780a(continuation);
            }
        } else {
            c21780a = new C21780a(continuation);
        }
        Object objMo137093a = c21780a.f153681d;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c21780a.f153683f;
        if (i4 == 0) {
            ResultKt.m150695b(objMo137093a);
            InterfaceC21752hv interfaceC21752hv = this.f153678a;
            c21780a.f153679b = this;
            c21780a.f153680c = str;
            c21780a.f153683f = 1;
            objMo137093a = interfaceC21752hv.mo137093a(z2, c21780a);
            if (objMo137093a == objF) {
                return objF;
            }
            ia0Var = this;
            str2 = str;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = c21780a.f153680c;
            ia0Var = c21780a.f153679b;
            ResultKt.m150695b(objMo137093a);
        }
        C22146nu c22146nu = (C22146nu) objMo137093a;
        Iterator<T> it = c22146nu.m139231a().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.m151739e(((C22521tt) next).m141172a(), str2));
        C22521tt c22521tt = (C22521tt) next;
        if (c22521tt == null) {
            return null;
        }
        List<C21502du> listM136463a = c22146nu.m139232b().m136463a();
        C22780xt c22780xtM141174c = c22521tt.m141174c();
        ia0Var.getClass();
        if (c22780xtM141174c == null) {
            c22907zt = new C22907zt(CollectionsKt.m151042n());
        } else {
            List<C22581ut> listM142824b = c22780xtM141174c.m142824b();
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listM142824b, 10));
            for (C22581ut c22581ut : listM142824b) {
                Iterator<T> it2 = listM136463a.iterator();
                do {
                    if (!it2.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it2.next();
                } while (!Intrinsics.m151739e(((C21502du) next3).m135568e(), c22581ut.m141767e()));
                C21502du c21502du = (C21502du) next3;
                String str3 = (c21502du == null || (strM135567d = c21502du.m135567d()) == null) ? "" : strM135567d;
                List<C21955ku> listM141765c = c22581ut.m141765c();
                ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(listM141765c, 10));
                for (C21955ku c21955ku : listM141765c) {
                    arrayList2.add(new C21372bv(c21955ku.m138315a(), c21955ku.m138316b()));
                }
                arrayList.add(new C22858yt(str3, c22581ut.m141767e(), arrayList2, c22581ut.m141764b(), c22581ut.m141766d(), C22858yt.a.C28402a.f161566a));
            }
            List<C21295au> listM142825c = c22780xtM141174c.m142825c();
            ArrayList arrayList3 = new ArrayList(CollectionsKt.m151055y(listM142825c, 10));
            for (C21295au c21295au : listM142825c) {
                Iterator<T> it3 = listM136463a.iterator();
                do {
                    if (!it3.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it3.next();
                } while (!Intrinsics.m151739e(((C21502du) next2).m135568e(), c21295au.m134096e()));
                C21502du c21502du2 = (C21502du) next2;
                String strM135567d2 = c21502du2 != null ? c21502du2.m135567d() : null;
                String str4 = strM135567d2 == null ? "" : strM135567d2;
                List<C22860yv> listM134097f = c21295au.m134097f();
                ArrayList arrayList4 = new ArrayList(CollectionsKt.m151055y(listM134097f, 10));
                for (C22860yv c22860yv : listM134097f) {
                    arrayList4.add(new C21372bv(c22860yv.m143349a(), c22860yv.m143350b()));
                }
                arrayList3.add(new C22858yt(str4, c21295au.m134096e(), arrayList4, null, c21295au.m134095d(), new C22858yt.a.b(c21295au.m134094c(), c21295au.m134093b())));
            }
            c22907zt = new C22907zt(CollectionsKt.m151106T0(arrayList, arrayList3));
        }
        return new C22713wt(c22521tt.m141175d(), c22521tt.m141173b(), str2, c22907zt);
    }
}
