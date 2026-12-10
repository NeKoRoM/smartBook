package com.p346my.target;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.p346my.target.common.MyTargetActivity;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.my.target.a4 */
/* JADX INFO: loaded from: classes8.dex */
public final class C17698a4 extends AbstractC18055u3 {

    /* JADX INFO: renamed from: h */
    public final C18119y3 f127842h;

    /* JADX INFO: renamed from: i */
    public C17727bb f127843i;

    /* JADX INFO: renamed from: j */
    public final C18126ya f127844j;

    /* JADX INFO: renamed from: k */
    public WeakReference f127845k;

    /* JADX INFO: renamed from: l */
    public C18009r7 f127846l;

    /* JADX INFO: renamed from: com.my.target.a4$a */
    /* JADX INFO: loaded from: classes10.dex */
    public class a extends C17727bb.a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ View f127847a;

        public a(View view) {
            this.f127847a = view;
        }

        @Override // com.p346my.target.C17727bb.a
        /* JADX INFO: renamed from: a */
        public void mo116421a() {
            View closeButton;
            super.mo116421a();
            C18009r7 c18009r7 = C17698a4.this.f127846l;
            if (c18009r7 != null) {
                c18009r7.m117759a(this.f127847a, new C18009r7.b[0]);
                WeakReference weakReference = C17698a4.this.f127845k;
                if (weakReference != null && (closeButton = ((C17858j4) weakReference.get()).getCloseButton()) != null) {
                    C17698a4.this.f127846l.m117761a(new C18009r7.b(closeButton, 0));
                }
                C17698a4.this.f127846l.m117764c();
            }
        }
    }

    /* JADX INFO: renamed from: com.my.target.a4$b */
    /* JADX INFO: loaded from: classes3.dex */
    public static class b implements InterfaceC17956o4.a {

        /* JADX INFO: renamed from: a */
        public final C17698a4 f127849a;

        public b(C17698a4 c17698a4) {
            this.f127849a = c17698a4;
        }

        @Override // com.p346my.target.InterfaceC17956o4.a
        /* JADX INFO: renamed from: a */
        public void mo116422a(AbstractC17715b abstractC17715b, Context context) {
            this.f127849a.m118004a(abstractC17715b, context);
        }

        @Override // com.p346my.target.InterfaceC17956o4.a
        /* JADX INFO: renamed from: a */
        public void mo116423a(AbstractC17715b abstractC17715b, View view) {
            AbstractC17864ja.m117087a("InterstitialAdImagineEngine$InterstitialImageListener: Ad shown, banner Id = " + abstractC17715b.getId());
            this.f127849a.m116418a(abstractC17715b, view);
        }

        @Override // com.p346my.target.InterfaceC17956o4.a
        /* JADX INFO: renamed from: a */
        public void mo116424a(AbstractC17715b abstractC17715b, String str, int i3, Context context) {
            this.f127849a.m116417a(context, i3);
        }

        @Override // com.p346my.target.InterfaceC17956o4.a
        /* JADX INFO: renamed from: b */
        public void mo116425b(AbstractC17715b abstractC17715b, Context context) {
            this.f127849a.m116419b(abstractC17715b, context);
        }
    }

    public C17698a4(C18119y3 c18119y3, InterfaceC17805g2.a aVar) {
        super(aVar);
        this.f127842h = c18119y3;
        this.f127844j = C18126ya.m118371a(c18119y3.getStatHolder());
    }

    /* JADX INFO: renamed from: a */
    public static C17698a4 m116415a(C18119y3 c18119y3, InterfaceC17805g2.a aVar) {
        return new C17698a4(c18119y3, aVar);
    }

    /* JADX INFO: renamed from: a */
    private void m116416a(ViewGroup viewGroup) {
        this.f127846l = C18009r7.m117750a(this.f127842h, 2, null, viewGroup.getContext());
        C17858j4 c17858j4M117050a = C17858j4.m117050a(viewGroup.getContext(), new b(this));
        this.f127845k = new WeakReference(c17858j4M117050a);
        c17858j4M117050a.m117053a(this.f127842h);
        viewGroup.addView(c17858j4M117050a.mo116988j(), new FrameLayout.LayoutParams(-1, -1));
    }

    /* JADX INFO: renamed from: a */
    public void m116417a(Context context, int i3) {
        C18116y0.m118265a().m118268a(this.f127842h, i3, context);
        this.f129256a.onClick();
        dismiss();
    }

    /* JADX INFO: renamed from: a */
    public void m116418a(AbstractC17715b abstractC17715b, View view) {
        C17727bb c17727bb = this.f127843i;
        if (c17727bb != null) {
            c17727bb.m116537d();
        }
        C17727bb c17727bbM116526b = C17727bb.m116526b(this.f127842h.getViewability(), this.f127842h.getStatHolder());
        this.f127843i = c17727bbM116526b;
        c17727bbM116526b.m116529a(new a(view));
        if (this.f129257b) {
            this.f127843i.m116535b(view);
        }
        AbstractC17864ja.m117087a("InterstitialAdImagineEngine: Ad shown, banner Id = " + abstractC17715b.getId());
    }

    /* JADX INFO: renamed from: b */
    public void m116419b(AbstractC17715b abstractC17715b, Context context) {
        C17779ea.m116730a(abstractC17715b.getStatHolder().m116690b("closedByUser"), context);
        dismiss();
    }

    @Override // com.p346my.target.AbstractC18055u3
    /* JADX INFO: renamed from: d */
    public boolean mo116420d() {
        return this.f127842h.isAllowBackButton();
    }

    @Override // com.p346my.target.AbstractC18055u3, com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityCreate(MyTargetActivity myTargetActivity, Intent intent, FrameLayout frameLayout) {
        super.onActivityCreate(myTargetActivity, intent, frameLayout);
        m116416a(frameLayout);
    }

    @Override // com.p346my.target.AbstractC18055u3, com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityDestroy() {
        super.onActivityDestroy();
        C17727bb c17727bb = this.f127843i;
        if (c17727bb != null) {
            c17727bb.m116537d();
            this.f127843i = null;
        }
        C18009r7 c18009r7 = this.f127846l;
        if (c18009r7 != null) {
            c18009r7.m117754a();
        }
    }

    @Override // com.p346my.target.AbstractC18055u3, com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityPause() {
        super.onActivityPause();
        C17727bb c17727bb = this.f127843i;
        if (c17727bb != null) {
            c17727bb.m116537d();
        }
        this.f127844j.m118375a((View) null);
    }

    @Override // com.p346my.target.AbstractC18055u3, com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityResume() {
        C17858j4 c17858j4;
        super.onActivityResume();
        WeakReference weakReference = this.f127845k;
        if (weakReference == null || (c17858j4 = (C17858j4) weakReference.get()) == null) {
            return;
        }
        C17727bb c17727bb = this.f127843i;
        if (c17727bb != null) {
            c17727bb.m116535b(c17858j4.mo116988j());
        }
        this.f127844j.m118375a(c17858j4.mo116988j());
        this.f127844j.m118376b();
    }
}
