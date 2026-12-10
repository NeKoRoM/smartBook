package com.p346my.target;

import android.content.Context;
import android.view.View;
import java.util.List;

/* JADX INFO: renamed from: com.my.target.j4 */
/* JADX INFO: loaded from: classes9.dex */
public class C17858j4 implements InterfaceC17956o4 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC17956o4.a f128311a;

    /* JADX INFO: renamed from: b */
    public final C17875k4 f128312b;

    /* JADX INFO: renamed from: c */
    public C17785f f128313c;

    /* JADX INFO: renamed from: com.my.target.j4$a */
    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C17732c f128314a;

        public a(C17732c c17732c) {
            this.f128314a = c17732c;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C17858j4.this.m117052a(view.getContext(), this.f128314a);
        }
    }

    /* JADX INFO: renamed from: com.my.target.j4$b */
    /* JADX INFO: loaded from: classes10.dex */
    public class b implements C17751d.a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC17715b f128316a;

        public b(AbstractC17715b abstractC17715b) {
            this.f128316a = abstractC17715b;
        }

        @Override // com.p346my.target.C17751d.a
        /* JADX INFO: renamed from: a */
        public void mo116641a(Context context) {
            C17858j4.this.f128311a.mo116422a(this.f128316a, context);
        }
    }

    public C17858j4(C17875k4 c17875k4, InterfaceC17956o4.a aVar) {
        this.f128312b = c17875k4;
        this.f128311a = aVar;
    }

    /* JADX INFO: renamed from: a */
    public static C17858j4 m117050a(Context context, InterfaceC17956o4.a aVar) {
        return new C17858j4(new C17875k4(context), aVar);
    }

    /* JADX INFO: renamed from: a */
    private void m117051a(AbstractC17715b abstractC17715b) {
        C17732c adChoices = abstractC17715b.getAdChoices();
        if (adChoices == null) {
            return;
        }
        this.f128312b.m117114a(adChoices, new a(adChoices));
        List listM116541a = adChoices.m116541a();
        if (listM116541a == null) {
            return;
        }
        C17785f c17785fM116745a = C17785f.m116745a(listM116541a, new C17821h1());
        this.f128313c = c17785fM116745a;
        c17785fM116745a.m116748a(new b(abstractC17715b));
    }

    @Override // com.p346my.target.InterfaceC17956o4
    /* JADX INFO: renamed from: a */
    public void mo116978a() {
    }

    /* JADX INFO: renamed from: a */
    public void m117052a(Context context, C17732c c17732c) {
        C17785f c17785f = this.f128313c;
        if (c17785f == null || !c17785f.m116749b()) {
            C17785f c17785f2 = this.f128313c;
            if (c17785f2 == null) {
                AbstractC17891l3.m117209a(c17732c.m116543b(), context);
            } else {
                c17785f2.m116747a(context);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m117053a(final C18119y3 c18119y3) {
        this.f128312b.m117115a(c18119y3.getOptimalLandscapeImage(), c18119y3.getOptimalPortraitImage(), c18119y3.getCloseIcon());
        this.f128312b.setAgeRestrictions(c18119y3.getAgeRestrictions());
        this.f128312b.getImageView().setOnClickListener(new View.OnClickListener() { // from class: com.my.target.kc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f128416b.m117054a(c18119y3, view);
            }
        });
        this.f128312b.getCloseButton().setOnClickListener(new View.OnClickListener() { // from class: com.my.target.lc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f128487b.m117055b(c18119y3, view);
            }
        });
        m117051a((AbstractC17715b) c18119y3);
        this.f128311a.mo116423a(c18119y3, this.f128312b);
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m117054a(C18119y3 c18119y3, View view) {
        this.f128311a.mo116424a(c18119y3, null, 1, view.getContext());
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m117055b(C18119y3 c18119y3, View view) {
        this.f128311a.mo116425b(c18119y3, view.getContext());
    }

    @Override // com.p346my.target.InterfaceC17956o4
    public void destroy() {
    }

    @Override // com.p346my.target.InterfaceC17956o4
    public View getCloseButton() {
        return this.f128312b.getCloseButton();
    }

    @Override // com.p346my.target.InterfaceC17956o4
    /* JADX INFO: renamed from: j */
    public View mo116988j() {
        return this.f128312b;
    }

    @Override // com.p346my.target.InterfaceC17956o4
    public void pause() {
    }

    @Override // com.p346my.target.InterfaceC17956o4
    public void stop() {
    }
}
