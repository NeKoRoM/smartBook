package com.google.android.exoplayer2.p198ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.util.Util;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class SubtitleView extends FrameLayout {

    /* JADX INFO: renamed from: b */
    private List f79906b;

    /* JADX INFO: renamed from: c */
    private CaptionStyleCompat f79907c;

    /* JADX INFO: renamed from: d */
    private int f79908d;

    /* JADX INFO: renamed from: f */
    private float f79909f;

    /* JADX INFO: renamed from: g */
    private float f79910g;

    /* JADX INFO: renamed from: h */
    private boolean f79911h;

    /* JADX INFO: renamed from: i */
    private boolean f79912i;

    /* JADX INFO: renamed from: j */
    private int f79913j;

    /* JADX INFO: renamed from: k */
    private Output f79914k;

    /* JADX INFO: renamed from: l */
    private View f79915l;

    /* JADX INFO: loaded from: classes8.dex */
    interface Output {
        /* JADX INFO: renamed from: a */
        void mo72862a(List list, CaptionStyleCompat captionStyleCompat, float f3, int i3, float f4);
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface ViewType {
    }

    public SubtitleView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f79906b = Collections.emptyList();
        this.f79907c = CaptionStyleCompat.f79506g;
        this.f79908d = 0;
        this.f79909f = 0.0533f;
        this.f79910g = 0.08f;
        this.f79911h = true;
        this.f79912i = true;
        CanvasSubtitleOutput canvasSubtitleOutput = new CanvasSubtitleOutput(context);
        this.f79914k = canvasSubtitleOutput;
        this.f79915l = canvasSubtitleOutput;
        addView(canvasSubtitleOutput);
        this.f79913j = 1;
    }

    /* JADX INFO: renamed from: a */
    private Cue m73172a(Cue cue) {
        Cue.Builder builderM72208b = cue.m72208b();
        if (!this.f79911h) {
            SubtitleViewUtils.m73180e(builderM72208b);
        } else if (!this.f79912i) {
            SubtitleViewUtils.m73181f(builderM72208b);
        }
        return builderM72208b.m72209a();
    }

    /* JADX INFO: renamed from: c */
    private void m73173c(int i3, float f3) {
        this.f79908d = i3;
        this.f79909f = f3;
        m73174d();
    }

    /* JADX INFO: renamed from: d */
    private void m73174d() {
        this.f79914k.mo72862a(getCuesWithStylingPreferencesApplied(), this.f79907c, this.f79909f, this.f79908d, this.f79910g);
    }

    private List<Cue> getCuesWithStylingPreferencesApplied() {
        if (this.f79911h && this.f79912i) {
            return this.f79906b;
        }
        ArrayList arrayList = new ArrayList(this.f79906b.size());
        for (int i3 = 0; i3 < this.f79906b.size(); i3++) {
            arrayList.add(m73172a((Cue) this.f79906b.get(i3)));
        }
        return arrayList;
    }

    private float getUserCaptionFontScale() {
        CaptioningManager captioningManager;
        if (Util.f80617a < 19 || isInEditMode() || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return 1.0f;
        }
        return captioningManager.getFontScale();
    }

    private CaptionStyleCompat getUserCaptionStyle() {
        if (Util.f80617a < 19 || isInEditMode()) {
            return CaptionStyleCompat.f79506g;
        }
        CaptioningManager captioningManager = (CaptioningManager) getContext().getSystemService("captioning");
        return (captioningManager == null || !captioningManager.isEnabled()) ? CaptionStyleCompat.f79506g : CaptionStyleCompat.m72863a(captioningManager.getUserStyle());
    }

    private <T extends View & Output> void setView(T t2) {
        removeView(this.f79915l);
        View view = this.f79915l;
        if (view instanceof WebViewSubtitleOutput) {
            ((WebViewSubtitleOutput) view).m73203g();
        }
        this.f79915l = t2;
        this.f79914k = t2;
        addView(t2);
    }

    /* JADX INFO: renamed from: b */
    public void m73175b(float f3, boolean z2) {
        m73173c(z2 ? 1 : 0, f3);
    }

    public void setApplyEmbeddedFontSizes(boolean z2) {
        this.f79912i = z2;
        m73174d();
    }

    public void setApplyEmbeddedStyles(boolean z2) {
        this.f79911h = z2;
        m73174d();
    }

    public void setBottomPaddingFraction(float f3) {
        this.f79910g = f3;
        m73174d();
    }

    public void setCues(@Nullable List<Cue> list) {
        if (list == null) {
            list = Collections.emptyList();
        }
        this.f79906b = list;
        m73174d();
    }

    public void setFractionalTextSize(float f3) {
        m73175b(f3, false);
    }

    public void setStyle(CaptionStyleCompat captionStyleCompat) {
        this.f79907c = captionStyleCompat;
        m73174d();
    }

    public void setViewType(int i3) {
        if (this.f79913j == i3) {
            return;
        }
        if (i3 == 1) {
            setView(new CanvasSubtitleOutput(getContext()));
        } else {
            if (i3 != 2) {
                throw new IllegalArgumentException();
            }
            setView(new WebViewSubtitleOutput(getContext()));
        }
        this.f79913j = i3;
    }
}
