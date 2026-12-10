package com.p346my.target;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.my.target.k8 */
/* JADX INFO: loaded from: classes4.dex */
public class C17879k8 {

    /* JADX INFO: renamed from: a */
    public final C18010r8 f128401a;

    /* JADX INFO: renamed from: b */
    public final C18009r7 f128402b;

    /* JADX INFO: renamed from: c */
    public final Context f128403c;

    /* JADX INFO: renamed from: d */
    public final C17778e9 f128404d;

    /* JADX INFO: renamed from: e */
    public boolean f128405e = true;

    public C17879k8(C18010r8 c18010r8, C18009r7 c18009r7, Context context) {
        this.f128401a = c18010r8;
        this.f128402b = c18009r7;
        this.f128403c = context;
        this.f128404d = C17778e9.m116725a(context);
    }

    /* JADX INFO: renamed from: a */
    public static C17879k8 m117139a(C18010r8 c18010r8, C18009r7 c18009r7, Context context) {
        return new C17879k8(c18010r8, c18009r7, context);
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC17909m4 m117140a(C17757d5 c17757d5, C18099x c18099x, C18006r4.a aVar) {
        return C18006r4.m117724a(c17757d5, c18099x, aVar, this, AbstractC17825h5.m116917a(this.f128405e, c18099x.getContext()));
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC17913m8 m117141a(InterfaceC17913m8.a aVar) {
        return new ViewOnClickListenerC17930n8(this.f128404d, this.f128403c, aVar);
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC17969p0 m117142a() {
        return new ViewOnTouchListenerC17986q0(this.f128403c, this.f128401a, this.f128404d);
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC17973p4 m117143a(C18039t3 c18039t3, InterfaceC17973p4.a aVar) {
        return C17990q4.m117667a(c18039t3, aVar);
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC18027s8 m117144a(C17720b4 c17720b4, View view, View view2, View view3, InterfaceC18027s8.a aVar) {
        if (c17720b4.getInterstitialAdCards().isEmpty()) {
            return c17720b4.getVideoBanner() != null ? new C18092w8(view, view2, aVar, view3, this.f128404d, this.f128403c) : new C18076v8(view, view2, aVar, view3, this.f128404d, this.f128403c);
        }
        return new C18060u8(c17720b4.getInterstitialAdCards().get(0).isImageOnly(), view, view2, aVar, view3, this.f128404d, this.f128403c);
    }

    /* JADX INFO: renamed from: a */
    public C18091w7 m117145a(C17757d5 c17757d5) {
        return C18091w7.m118161a(c17757d5, this.f128402b, this.f128403c);
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC18104x4 m117146a(C17811g8 c17811g8, List list, InterfaceC18104x4.a aVar) {
        InterfaceC18104x4 interfaceC18104x4M118006a = C18056u4.m118006a(c17811g8, list, aVar);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(m117143a((C18039t3) it.next(), interfaceC18104x4M118006a));
        }
        c17811g8.setAdapter(new C17922n0(arrayList, this));
        return interfaceC18104x4M118006a;
    }

    /* JADX INFO: renamed from: a */
    public void m117147a(boolean z2) {
        this.f128405e = z2;
    }

    /* JADX INFO: renamed from: b */
    public C18099x m117148b() {
        return new C18099x(this.f128403c);
    }

    /* JADX INFO: renamed from: c */
    public C17811g8 m117149c() {
        return new C17811g8(this.f128403c);
    }

    /* JADX INFO: renamed from: d */
    public Handler m117150d() {
        return new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: renamed from: e */
    public InterfaceC17960o8 m117151e() {
        return new C17977p8(this.f128403c);
    }
}
