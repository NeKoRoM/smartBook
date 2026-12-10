package com.airbnb.lottie.model.layer;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableTextFrame;
import com.airbnb.lottie.model.animatable.AnimatableTextProperties;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.content.BlurEffect;
import com.airbnb.lottie.parser.DropShadowEffect;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class Layer {

    /* JADX INFO: renamed from: a */
    private final List f51579a;

    /* JADX INFO: renamed from: b */
    private final LottieComposition f51580b;

    /* JADX INFO: renamed from: c */
    private final String f51581c;

    /* JADX INFO: renamed from: d */
    private final long f51582d;

    /* JADX INFO: renamed from: e */
    private final LayerType f51583e;

    /* JADX INFO: renamed from: f */
    private final long f51584f;

    /* JADX INFO: renamed from: g */
    private final String f51585g;

    /* JADX INFO: renamed from: h */
    private final List f51586h;

    /* JADX INFO: renamed from: i */
    private final AnimatableTransform f51587i;

    /* JADX INFO: renamed from: j */
    private final int f51588j;

    /* JADX INFO: renamed from: k */
    private final int f51589k;

    /* JADX INFO: renamed from: l */
    private final int f51590l;

    /* JADX INFO: renamed from: m */
    private final float f51591m;

    /* JADX INFO: renamed from: n */
    private final float f51592n;

    /* JADX INFO: renamed from: o */
    private final int f51593o;

    /* JADX INFO: renamed from: p */
    private final int f51594p;

    /* JADX INFO: renamed from: q */
    private final AnimatableTextFrame f51595q;

    /* JADX INFO: renamed from: r */
    private final AnimatableTextProperties f51596r;

    /* JADX INFO: renamed from: s */
    private final AnimatableFloatValue f51597s;

    /* JADX INFO: renamed from: t */
    private final List f51598t;

    /* JADX INFO: renamed from: u */
    private final MatteType f51599u;

    /* JADX INFO: renamed from: v */
    private final boolean f51600v;

    /* JADX INFO: renamed from: w */
    private final BlurEffect f51601w;

    /* JADX INFO: renamed from: x */
    private final DropShadowEffect f51602x;

    /* JADX INFO: loaded from: classes3.dex */
    public enum LayerType {
        PRE_COMP,
        SOLID,
        IMAGE,
        NULL,
        SHAPE,
        TEXT,
        UNKNOWN
    }

    /* JADX INFO: loaded from: classes12.dex */
    public enum MatteType {
        NONE,
        ADD,
        INVERT,
        LUMA,
        LUMA_INVERTED,
        UNKNOWN
    }

    public Layer(List list, LottieComposition lottieComposition, String str, long j3, LayerType layerType, long j4, String str2, List list2, AnimatableTransform animatableTransform, int i3, int i4, int i5, float f3, float f4, int i6, int i7, AnimatableTextFrame animatableTextFrame, AnimatableTextProperties animatableTextProperties, List list3, MatteType matteType, AnimatableFloatValue animatableFloatValue, boolean z2, BlurEffect blurEffect, DropShadowEffect dropShadowEffect) {
        this.f51579a = list;
        this.f51580b = lottieComposition;
        this.f51581c = str;
        this.f51582d = j3;
        this.f51583e = layerType;
        this.f51584f = j4;
        this.f51585g = str2;
        this.f51586h = list2;
        this.f51587i = animatableTransform;
        this.f51588j = i3;
        this.f51589k = i4;
        this.f51590l = i5;
        this.f51591m = f3;
        this.f51592n = f4;
        this.f51593o = i6;
        this.f51594p = i7;
        this.f51595q = animatableTextFrame;
        this.f51596r = animatableTextProperties;
        this.f51598t = list3;
        this.f51599u = matteType;
        this.f51597s = animatableFloatValue;
        this.f51600v = z2;
        this.f51601w = blurEffect;
        this.f51602x = dropShadowEffect;
    }

    /* JADX INFO: renamed from: a */
    public BlurEffect m44093a() {
        return this.f51601w;
    }

    /* JADX INFO: renamed from: b */
    LottieComposition m44094b() {
        return this.f51580b;
    }

    /* JADX INFO: renamed from: c */
    public DropShadowEffect m44095c() {
        return this.f51602x;
    }

    /* JADX INFO: renamed from: d */
    public long m44096d() {
        return this.f51582d;
    }

    /* JADX INFO: renamed from: e */
    List m44097e() {
        return this.f51598t;
    }

    /* JADX INFO: renamed from: f */
    public LayerType m44098f() {
        return this.f51583e;
    }

    /* JADX INFO: renamed from: g */
    List m44099g() {
        return this.f51586h;
    }

    /* JADX INFO: renamed from: h */
    MatteType m44100h() {
        return this.f51599u;
    }

    /* JADX INFO: renamed from: i */
    String m44101i() {
        return this.f51581c;
    }

    /* JADX INFO: renamed from: j */
    long m44102j() {
        return this.f51584f;
    }

    /* JADX INFO: renamed from: k */
    int m44103k() {
        return this.f51594p;
    }

    /* JADX INFO: renamed from: l */
    int m44104l() {
        return this.f51593o;
    }

    /* JADX INFO: renamed from: m */
    String m44105m() {
        return this.f51585g;
    }

    /* JADX INFO: renamed from: n */
    List m44106n() {
        return this.f51579a;
    }

    /* JADX INFO: renamed from: o */
    int m44107o() {
        return this.f51590l;
    }

    /* JADX INFO: renamed from: p */
    int m44108p() {
        return this.f51589k;
    }

    /* JADX INFO: renamed from: q */
    int m44109q() {
        return this.f51588j;
    }

    /* JADX INFO: renamed from: r */
    float m44110r() {
        return this.f51592n / this.f51580b.m43605e();
    }

    /* JADX INFO: renamed from: s */
    AnimatableTextFrame m44111s() {
        return this.f51595q;
    }

    /* JADX INFO: renamed from: t */
    AnimatableTextProperties m44112t() {
        return this.f51596r;
    }

    public String toString() {
        return m44117y("");
    }

    /* JADX INFO: renamed from: u */
    AnimatableFloatValue m44113u() {
        return this.f51597s;
    }

    /* JADX INFO: renamed from: v */
    float m44114v() {
        return this.f51591m;
    }

    /* JADX INFO: renamed from: w */
    AnimatableTransform m44115w() {
        return this.f51587i;
    }

    /* JADX INFO: renamed from: x */
    public boolean m44116x() {
        return this.f51600v;
    }

    /* JADX INFO: renamed from: y */
    public String m44117y(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(m44101i());
        sb.append("\n");
        Layer layerM43620t = this.f51580b.m43620t(m44102j());
        if (layerM43620t != null) {
            sb.append("\t\tParents: ");
            sb.append(layerM43620t.m44101i());
            Layer layerM43620t2 = this.f51580b.m43620t(layerM43620t.m44102j());
            while (layerM43620t2 != null) {
                sb.append("->");
                sb.append(layerM43620t2.m44101i());
                layerM43620t2 = this.f51580b.m43620t(layerM43620t2.m44102j());
            }
            sb.append(str);
            sb.append("\n");
        }
        if (!m44099g().isEmpty()) {
            sb.append(str);
            sb.append("\tMasks: ");
            sb.append(m44099g().size());
            sb.append("\n");
        }
        if (m44109q() != 0 && m44108p() != 0) {
            sb.append(str);
            sb.append("\tBackground: ");
            sb.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(m44109q()), Integer.valueOf(m44108p()), Integer.valueOf(m44107o())));
        }
        if (!this.f51579a.isEmpty()) {
            sb.append(str);
            sb.append("\tShapes:\n");
            for (Object obj : this.f51579a) {
                sb.append(str);
                sb.append("\t\t");
                sb.append(obj);
                sb.append("\n");
            }
        }
        return sb.toString();
    }
}
