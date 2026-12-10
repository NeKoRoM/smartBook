package com.applovin.exoplayer2.p036ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.applovin.impl.AbstractC4370fo;
import com.applovin.impl.AbstractC5288xp;
import com.applovin.impl.C4124a5;
import com.applovin.impl.C4175af;
import com.applovin.impl.C4759nh;
import com.applovin.impl.C4833ph;
import com.applovin.impl.C4840po;
import com.applovin.impl.C4865q6;
import com.applovin.impl.C4946sd;
import com.applovin.impl.C5139to;
import com.applovin.impl.C5165ud;
import com.applovin.impl.C5265x2;
import com.applovin.impl.C5289xq;
import com.applovin.impl.InterfaceC4876qh;
import com.applovin.impl.u10;
import com.applovin.impl.v10;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class SubtitleView extends FrameLayout implements InterfaceC4876qh.e {

    /* JADX INFO: renamed from: a */
    private List f52590a;

    /* JADX INFO: renamed from: b */
    private C5265x2 f52591b;

    /* JADX INFO: renamed from: c */
    private int f52592c;

    /* JADX INFO: renamed from: d */
    private float f52593d;

    /* JADX INFO: renamed from: f */
    private float f52594f;

    /* JADX INFO: renamed from: g */
    private boolean f52595g;

    /* JADX INFO: renamed from: h */
    private boolean f52596h;

    /* JADX INFO: renamed from: i */
    private int f52597i;

    /* JADX INFO: renamed from: j */
    private InterfaceC4098a f52598j;

    /* JADX INFO: renamed from: k */
    private View f52599k;

    /* JADX INFO: renamed from: com.applovin.exoplayer2.ui.SubtitleView$a */
    /* JADX INFO: loaded from: classes.dex */
    interface InterfaceC4098a {
        /* JADX INFO: renamed from: a */
        void mo45554a(List list, C5265x2 c5265x2, float f3, int i3, float f4);
    }

    public SubtitleView(Context context) {
        this(context, null);
    }

    public SubtitleView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f52590a = Collections.emptyList();
        this.f52591b = C5265x2.f60204g;
        this.f52592c = 0;
        this.f52593d = 0.0533f;
        this.f52594f = 0.08f;
        this.f52595g = true;
        this.f52596h = true;
        C4099a c4099a = new C4099a(context);
        this.f52598j = c4099a;
        this.f52599k = c4099a;
        addView(c4099a);
        this.f52597i = 1;
    }

    /* JADX INFO: renamed from: a */
    private C4124a5 m45518a(C4124a5 c4124a5) {
        C4124a5.b bVarM45774a = c4124a5.m45774a();
        if (!this.f52595g) {
            AbstractC4106h.m45701a(bVarM45774a);
        } else if (!this.f52596h) {
            AbstractC4106h.m45703b(bVarM45774a);
        }
        return bVarM45774a.m45781a();
    }

    /* JADX INFO: renamed from: a */
    private void m45519a(int i3, float f3) {
        this.f52592c = i3;
        this.f52593d = f3;
        m45520e();
    }

    /* JADX INFO: renamed from: e */
    private void m45520e() {
        this.f52598j.mo45554a(getCuesWithStylingPreferencesApplied(), this.f52591b, this.f52593d, this.f52592c, this.f52594f);
    }

    private List<C4124a5> getCuesWithStylingPreferencesApplied() {
        if (this.f52595g && this.f52596h) {
            return this.f52590a;
        }
        ArrayList arrayList = new ArrayList(this.f52590a.size());
        for (int i3 = 0; i3 < this.f52590a.size(); i3++) {
            arrayList.add(m45518a((C4124a5) this.f52590a.get(i3)));
        }
        return arrayList;
    }

    private float getUserCaptionFontScale() {
        CaptioningManager captioningManager;
        if (AbstractC5288xp.f60487a < 19 || isInEditMode() || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return 1.0f;
        }
        return captioningManager.getFontScale();
    }

    private C5265x2 getUserCaptionStyle() {
        if (AbstractC5288xp.f60487a < 19 || isInEditMode()) {
            return C5265x2.f60204g;
        }
        CaptioningManager captioningManager = (CaptioningManager) getContext().getSystemService("captioning");
        return (captioningManager == null || !captioningManager.isEnabled()) ? C5265x2.f60204g : C5265x2.m53670a(captioningManager.getUserStyle());
    }

    private <T extends View & InterfaceC4098a> void setView(T t2) {
        removeView(this.f52599k);
        View view = this.f52599k;
        if (view instanceof C4108j) {
            ((C4108j) view).m45714a();
        }
        this.f52599k = t2;
        this.f52598j = t2;
        addView(t2);
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo45521a() {
        v10.m53082a(this);
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo45522a(float f3) {
        v10.m53083b(this, f3);
    }

    /* JADX INFO: renamed from: a */
    public void m45523a(float f3, boolean z2) {
        m45519a(z2 ? 1 : 0, f3);
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo45524a(int i3) {
        v10.m53084c(this, i3);
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo45525a(int i3, int i4) {
        v10.m53085d(this, i3, i4);
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo45526a(C4175af c4175af) {
        v10.m53086e(this, c4175af);
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo45527a(AbstractC4370fo abstractC4370fo, int i3) {
        v10.m53087f(this, abstractC4370fo, i3);
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo45528a(C4759nh c4759nh) {
        v10.m53088g(this, c4759nh);
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo45529a(C4833ph c4833ph) {
        v10.m53089h(this, c4833ph);
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo45530a(C4840po c4840po, C5139to c5139to) {
        v10.m53090i(this, c4840po, c5139to);
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo45531a(C4865q6 c4865q6) {
        v10.m53091j(this, c4865q6);
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo45532a(InterfaceC4876qh.b bVar) {
        v10.m53092k(this, bVar);
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo45533a(InterfaceC4876qh.f fVar, InterfaceC4876qh.f fVar2, int i3) {
        v10.m53093l(this, fVar, fVar2, i3);
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo45534a(InterfaceC4876qh interfaceC4876qh, InterfaceC4876qh.d dVar) {
        v10.m53094m(this, interfaceC4876qh, dVar);
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo45535a(C4946sd c4946sd, int i3) {
        v10.m53095n(this, c4946sd, i3);
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo45536a(C5165ud c5165ud) {
        v10.m53096o(this, c5165ud);
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo45537a(C5289xq c5289xq) {
        v10.m53097p(this, c5289xq);
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e
    /* JADX INFO: renamed from: a */
    public void mo45538a(List list) {
        setCues(list);
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo45539a(boolean z2) {
        v10.m53099r(this, z2);
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo45540a(boolean z2, int i3) {
        v10.m53100s(this, z2, i3);
    }

    @Override // com.applovin.impl.InterfaceC4876qh.c
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void mo45541b() {
        u10.m52803l(this);
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void mo45542b(int i3) {
        v10.m53101t(this, i3);
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void mo45543b(int i3, boolean z2) {
        v10.m53102u(this, i3, z2);
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void mo45544b(C4759nh c4759nh) {
        v10.m53103v(this, c4759nh);
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void mo45545b(boolean z2) {
        v10.m53104w(this, z2);
    }

    @Override // com.applovin.impl.InterfaceC4876qh.c
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void mo45546b(boolean z2, int i3) {
        u10.m52806o(this, z2, i3);
    }

    /* JADX INFO: renamed from: c */
    public void m45547c() {
        setStyle(getUserCaptionStyle());
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void mo45548c(int i3) {
        v10.m53105x(this, i3);
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void mo45549c(boolean z2) {
        v10.m53106y(this, z2);
    }

    /* JADX INFO: renamed from: d */
    public void m45550d() {
        setFractionalTextSize(getUserCaptionFontScale() * 0.0533f);
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
    /* JADX INFO: renamed from: d */
    public /* synthetic */ void mo45551d(boolean z2) {
        v10.m53107z(this, z2);
    }

    @Override // com.applovin.impl.InterfaceC4876qh.c
    /* JADX INFO: renamed from: e */
    public /* synthetic */ void mo45552e(int i3) {
        u10.m52810s(this, i3);
    }

    @Override // com.applovin.impl.InterfaceC4876qh.c
    /* JADX INFO: renamed from: e */
    public /* synthetic */ void mo45553e(boolean z2) {
        u10.m52811t(this, z2);
    }

    public void setApplyEmbeddedFontSizes(boolean z2) {
        this.f52596h = z2;
        m45520e();
    }

    public void setApplyEmbeddedStyles(boolean z2) {
        this.f52595g = z2;
        m45520e();
    }

    public void setBottomPaddingFraction(float f3) {
        this.f52594f = f3;
        m45520e();
    }

    public void setCues(@Nullable List<C4124a5> list) {
        if (list == null) {
            list = Collections.emptyList();
        }
        this.f52590a = list;
        m45520e();
    }

    public void setFractionalTextSize(float f3) {
        m45523a(f3, false);
    }

    public void setStyle(C5265x2 c5265x2) {
        this.f52591b = c5265x2;
        m45520e();
    }

    public void setViewType(int i3) {
        if (this.f52597i == i3) {
            return;
        }
        if (i3 == 1) {
            setView(new C4099a(getContext()));
        } else {
            if (i3 != 2) {
                throw new IllegalArgumentException();
            }
            setView(new C4108j(getContext()));
        }
        this.f52597i = i3;
    }
}
