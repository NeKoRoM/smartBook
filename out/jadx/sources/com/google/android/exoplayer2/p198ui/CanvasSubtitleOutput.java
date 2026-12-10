package com.google.android.exoplayer2.p198ui;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.exoplayer2.text.Cue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
final class CanvasSubtitleOutput extends View implements SubtitleView.Output {

    /* JADX INFO: renamed from: b */
    private final List f79500b;

    /* JADX INFO: renamed from: c */
    private List f79501c;

    /* JADX INFO: renamed from: d */
    private int f79502d;

    /* JADX INFO: renamed from: f */
    private float f79503f;

    /* JADX INFO: renamed from: g */
    private CaptionStyleCompat f79504g;

    /* JADX INFO: renamed from: h */
    private float f79505h;

    public CanvasSubtitleOutput(Context context) {
        this(context, null);
    }

    public CanvasSubtitleOutput(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f79500b = new ArrayList();
        this.f79501c = Collections.emptyList();
        this.f79502d = 0;
        this.f79503f = 0.0533f;
        this.f79504g = CaptionStyleCompat.f79506g;
        this.f79505h = 0.08f;
    }

    /* JADX INFO: renamed from: b */
    private static Cue m72861b(Cue cue) {
        Cue.Builder builderM72224p = cue.m72208b().m72219k(-3.4028235E38f).m72220l(Integer.MIN_VALUE).m72224p(null);
        if (cue.f78772h == 0) {
            builderM72224p.m72216h(1.0f - cue.f78771g, 0);
        } else {
            builderM72224p.m72216h((-cue.f78771g) - 1.0f, 1);
        }
        int i3 = cue.f78773i;
        if (i3 == 0) {
            builderM72224p.m72217i(2);
        } else if (i3 == 2) {
            builderM72224p.m72217i(0);
        }
        return builderM72224p.m72209a();
    }

    @Override // com.google.android.exoplayer2.ui.SubtitleView.Output
    /* JADX INFO: renamed from: a */
    public void mo72862a(List list, CaptionStyleCompat captionStyleCompat, float f3, int i3, float f4) {
        this.f79501c = list;
        this.f79504g = captionStyleCompat;
        this.f79503f = f3;
        this.f79502d = i3;
        this.f79505h = f4;
        while (this.f79500b.size() < list.size()) {
            this.f79500b.add(new SubtitlePainter(getContext()));
        }
        invalidate();
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        List list = this.f79501c;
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
        float fM73183h = SubtitleViewUtils.m73183h(this.f79502d, this.f79503f, height, i3);
        if (fM73183h <= 0.0f) {
            return;
        }
        int size = list.size();
        int i4 = 0;
        while (i4 < size) {
            Cue cueM72861b = (Cue) list.get(i4);
            if (cueM72861b.f78782r != Integer.MIN_VALUE) {
                cueM72861b = m72861b(cueM72861b);
            }
            Cue cue = cueM72861b;
            int i5 = paddingBottom;
            ((SubtitlePainter) this.f79500b.get(i4)).m73171b(cue, this.f79504g, fM73183h, SubtitleViewUtils.m73183h(cue.f78780p, cue.f78781q, height, i3), this.f79505h, canvas, paddingLeft, paddingTop, width, i5);
            i4++;
            size = size;
            i3 = i3;
            paddingBottom = i5;
            width = width;
        }
    }
}
