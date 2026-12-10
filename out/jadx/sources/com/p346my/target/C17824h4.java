package com.p346my.target;

import android.content.Context;
import com.json.C13467f5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.my.target.h4 */
/* JADX INFO: loaded from: classes7.dex */
public class C17824h4 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18088w4 f128190a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f128191b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public C18023s4.c f128192c;

    /* JADX INFO: renamed from: com.my.target.h4$a */
    /* JADX INFO: loaded from: classes12.dex */
    public class a implements ViewOnTouchListenerC18084w0.b {
        public a() {
        }

        @Override // com.p346my.target.ViewOnTouchListenerC18084w0.b
        /* JADX INFO: renamed from: a */
        public void mo116915a(C18039t3 c18039t3, int i3) {
            C17824h4 c17824h4 = C17824h4.this;
            C18023s4.c cVar = c17824h4.f128192c;
            if (cVar != null) {
                cVar.mo116424a(c18039t3, null, i3, c17824h4.f128190a.getView().getContext());
            }
        }

        @Override // com.p346my.target.ViewOnTouchListenerC18084w0.b
        /* JADX INFO: renamed from: a */
        public void mo116916a(List list) {
            Context context = C17824h4.this.f128190a.getView().getContext();
            String strM117177d = C17881ka.m117177d(context);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C18039t3 c18039t3 = (C18039t3) it.next();
                if (!C17824h4.this.f128191b.contains(c18039t3)) {
                    C17824h4.this.f128191b.add(c18039t3);
                    C17762da statHolder = c18039t3.getStatHolder();
                    if (strM117177d != null) {
                        C17779ea.m116730a(statHolder.m116683a(strM117177d), context);
                    }
                    C17779ea.m116730a(statHolder.m116690b(C13467f5.f100134u), context);
                }
            }
        }
    }

    public C17824h4(List list, ViewOnTouchListenerC18084w0 viewOnTouchListenerC18084w0) {
        this.f128190a = viewOnTouchListenerC18084w0;
        viewOnTouchListenerC18084w0.setCarouselListener(new a());
        for (int i3 : viewOnTouchListenerC18084w0.getNumbersOfCurrentShowingCards()) {
            if (i3 < list.size() && i3 >= 0) {
                C18039t3 c18039t3 = (C18039t3) list.get(i3);
                this.f128191b.add(c18039t3);
                C17779ea.m116730a(c18039t3.getStatHolder().m116690b(C13467f5.f100134u), viewOnTouchListenerC18084w0.getView().getContext());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C17824h4 m116913a(List list, ViewOnTouchListenerC18084w0 viewOnTouchListenerC18084w0) {
        return new C17824h4(list, viewOnTouchListenerC18084w0);
    }

    /* JADX INFO: renamed from: a */
    public void m116914a(C18023s4.c cVar) {
        this.f128192c = cVar;
    }
}
