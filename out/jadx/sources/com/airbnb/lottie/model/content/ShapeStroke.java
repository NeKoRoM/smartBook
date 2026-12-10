package com.airbnb.lottie.model.content;

import android.graphics.Paint;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.StrokeContent;
import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ShapeStroke implements ContentModel {

    /* JADX INFO: renamed from: a */
    private final String f51506a;

    /* JADX INFO: renamed from: b */
    private final AnimatableFloatValue f51507b;

    /* JADX INFO: renamed from: c */
    private final List f51508c;

    /* JADX INFO: renamed from: d */
    private final AnimatableColorValue f51509d;

    /* JADX INFO: renamed from: e */
    private final AnimatableIntegerValue f51510e;

    /* JADX INFO: renamed from: f */
    private final AnimatableFloatValue f51511f;

    /* JADX INFO: renamed from: g */
    private final LineCapType f51512g;

    /* JADX INFO: renamed from: h */
    private final LineJoinType f51513h;

    /* JADX INFO: renamed from: i */
    private final float f51514i;

    /* JADX INFO: renamed from: j */
    private final boolean f51515j;

    /* JADX INFO: renamed from: com.airbnb.lottie.model.content.ShapeStroke$1 */
    static /* synthetic */ class C38571 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f51516a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f51517b;

        static {
            int[] iArr = new int[LineJoinType.values().length];
            f51517b = iArr;
            try {
                iArr[LineJoinType.BEVEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f51517b[LineJoinType.MITER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f51517b[LineJoinType.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[LineCapType.values().length];
            f51516a = iArr2;
            try {
                iArr2[LineCapType.BUTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f51516a[LineCapType.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f51516a[LineCapType.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public enum LineCapType {
        BUTT,
        ROUND,
        UNKNOWN;

        /* JADX INFO: renamed from: a */
        public Paint.Cap m44049a() {
            int i3 = C38571.f51516a[ordinal()];
            if (i3 != 1) {
                return i3 != 2 ? Paint.Cap.SQUARE : Paint.Cap.ROUND;
            }
            return Paint.Cap.BUTT;
        }
    }

    public enum LineJoinType {
        MITER,
        ROUND,
        BEVEL;

        /* JADX INFO: renamed from: a */
        public Paint.Join m44050a() {
            int i3 = C38571.f51517b[ordinal()];
            if (i3 == 1) {
                return Paint.Join.BEVEL;
            }
            if (i3 == 2) {
                return Paint.Join.MITER;
            }
            if (i3 != 3) {
                return null;
            }
            return Paint.Join.ROUND;
        }
    }

    public ShapeStroke(String str, AnimatableFloatValue animatableFloatValue, List list, AnimatableColorValue animatableColorValue, AnimatableIntegerValue animatableIntegerValue, AnimatableFloatValue animatableFloatValue2, LineCapType lineCapType, LineJoinType lineJoinType, float f3, boolean z2) {
        this.f51506a = str;
        this.f51507b = animatableFloatValue;
        this.f51508c = list;
        this.f51509d = animatableColorValue;
        this.f51510e = animatableIntegerValue;
        this.f51511f = animatableFloatValue2;
        this.f51512g = lineCapType;
        this.f51513h = lineJoinType;
        this.f51514i = f3;
        this.f51515j = z2;
    }

    @Override // com.airbnb.lottie.model.content.ContentModel
    /* JADX INFO: renamed from: a */
    public Content mo43948a(LottieDrawable lottieDrawable, BaseLayer baseLayer) {
        return new StrokeContent(lottieDrawable, baseLayer, this);
    }

    /* JADX INFO: renamed from: b */
    public LineCapType m44039b() {
        return this.f51512g;
    }

    /* JADX INFO: renamed from: c */
    public AnimatableColorValue m44040c() {
        return this.f51509d;
    }

    /* JADX INFO: renamed from: d */
    public AnimatableFloatValue m44041d() {
        return this.f51507b;
    }

    /* JADX INFO: renamed from: e */
    public LineJoinType m44042e() {
        return this.f51513h;
    }

    /* JADX INFO: renamed from: f */
    public List m44043f() {
        return this.f51508c;
    }

    /* JADX INFO: renamed from: g */
    public float m44044g() {
        return this.f51514i;
    }

    /* JADX INFO: renamed from: h */
    public String m44045h() {
        return this.f51506a;
    }

    /* JADX INFO: renamed from: i */
    public AnimatableIntegerValue m44046i() {
        return this.f51510e;
    }

    /* JADX INFO: renamed from: j */
    public AnimatableFloatValue m44047j() {
        return this.f51511f;
    }

    /* JADX INFO: renamed from: k */
    public boolean m44048k() {
        return this.f51515j;
    }
}
