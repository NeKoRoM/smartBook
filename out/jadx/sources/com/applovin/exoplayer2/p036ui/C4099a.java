package com.applovin.exoplayer2.p036ui;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;
import com.applovin.impl.C4124a5;
import com.applovin.impl.C5265x2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.exoplayer2.ui.a */
/* JADX INFO: loaded from: classes.dex */
final class C4099a extends View implements SubtitleView.InterfaceC4098a {

    /* JADX INFO: renamed from: a */
    private final List f52600a;

    /* JADX INFO: renamed from: b */
    private List f52601b;

    /* JADX INFO: renamed from: c */
    private int f52602c;

    /* JADX INFO: renamed from: d */
    private float f52603d;

    /* JADX INFO: renamed from: f */
    private C5265x2 f52604f;

    /* JADX INFO: renamed from: g */
    private float f52605g;

    public C4099a(Context context) {
        this(context, null);
    }

    public C4099a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f52600a = new ArrayList();
        this.f52601b = Collections.emptyList();
        this.f52602c = 0;
        this.f52603d = 0.0533f;
        this.f52604f = C5265x2.f60204g;
        this.f52605g = 0.08f;
    }

    /* JADX INFO: renamed from: a */
    private static C4124a5 m45555a(C4124a5 c4124a5) {
        C4124a5.b bVarM45786b = c4124a5.m45774a().m45783b(-3.4028235E38f).m45785b(Integer.MIN_VALUE).m45786b((Layout.Alignment) null);
        if (c4124a5.f52831g == 0) {
            bVarM45786b.m45776a(1.0f - c4124a5.f52830f, 0);
        } else {
            bVarM45786b.m45776a((-c4124a5.f52830f) - 1.0f, 1);
        }
        int i3 = c4124a5.f52832h;
        if (i3 == 0) {
            bVarM45786b.m45777a(2);
        } else if (i3 == 2) {
            bVarM45786b.m45777a(0);
        }
        return bVarM45786b.m45781a();
    }

    @Override // com.applovin.exoplayer2.p036ui.SubtitleView.InterfaceC4098a
    /* JADX INFO: renamed from: a */
    public void mo45554a(List list, C5265x2 c5265x2, float f3, int i3, float f4) {
        this.f52601b = list;
        this.f52604f = c5265x2;
        this.f52603d = f3;
        this.f52602c = i3;
        this.f52605g = f4;
        while (this.f52600a.size() < list.size()) {
            this.f52600a.add(new C4105g(getContext()));
        }
        invalidate();
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        List list = this.f52601b;
        if (list.isEmpty()) {
            return;
        }
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int paddingBottom = height - getPaddingBottom();
        if (paddingBottom <= paddingTop || width <= paddingLeft) {
            return;
        }
        int i3 = paddingBottom - paddingTop;
        float fM45699a = AbstractC4106h.m45699a(this.f52602c, this.f52603d, height, i3);
        if (fM45699a <= 0.0f) {
            return;
        }
        int size = list.size();
        int i4 = 0;
        while (i4 < size) {
            C4124a5 c4124a5M45555a = (C4124a5) list.get(i4);
            if (c4124a5M45555a.f52841q != Integer.MIN_VALUE) {
                c4124a5M45555a = m45555a(c4124a5M45555a);
            }
            C4124a5 c4124a5 = c4124a5M45555a;
            int i5 = paddingBottom;
            ((C4105g) this.f52600a.get(i4)).m45698a(c4124a5, this.f52604f, fM45699a, AbstractC4106h.m45699a(c4124a5.f52839o, c4124a5.f52840p, height, i3), this.f52605g, canvas, paddingLeft, paddingTop, width, i5);
            i4++;
            size = size;
            i3 = i3;
            paddingBottom = i5;
            width = width;
        }
    }
}
