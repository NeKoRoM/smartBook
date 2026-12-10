package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.TextDelegate;
import com.airbnb.lottie.animation.content.ContentGroup;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.TextKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.model.Font;
import com.airbnb.lottie.model.FontCharacter;
import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableTextProperties;
import com.airbnb.lottie.model.content.ShapeGroup;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class TextLayer extends BaseLayer {

    /* JADX INFO: renamed from: D */
    private final StringBuilder f51626D;

    /* JADX INFO: renamed from: E */
    private final RectF f51627E;

    /* JADX INFO: renamed from: F */
    private final Matrix f51628F;

    /* JADX INFO: renamed from: G */
    private final Paint f51629G;

    /* JADX INFO: renamed from: H */
    private final Paint f51630H;

    /* JADX INFO: renamed from: I */
    private final Map f51631I;

    /* JADX INFO: renamed from: J */
    private final LongSparseArray f51632J;

    /* JADX INFO: renamed from: K */
    private final TextKeyframeAnimation f51633K;

    /* JADX INFO: renamed from: L */
    private final LottieDrawable f51634L;

    /* JADX INFO: renamed from: M */
    private final LottieComposition f51635M;

    /* JADX INFO: renamed from: N */
    private BaseKeyframeAnimation f51636N;

    /* JADX INFO: renamed from: O */
    private BaseKeyframeAnimation f51637O;

    /* JADX INFO: renamed from: P */
    private BaseKeyframeAnimation f51638P;

    /* JADX INFO: renamed from: Q */
    private BaseKeyframeAnimation f51639Q;

    /* JADX INFO: renamed from: R */
    private BaseKeyframeAnimation f51640R;

    /* JADX INFO: renamed from: S */
    private BaseKeyframeAnimation f51641S;

    /* JADX INFO: renamed from: T */
    private BaseKeyframeAnimation f51642T;

    /* JADX INFO: renamed from: U */
    private BaseKeyframeAnimation f51643U;

    /* JADX INFO: renamed from: V */
    private BaseKeyframeAnimation f51644V;

    /* JADX INFO: renamed from: W */
    private BaseKeyframeAnimation f51645W;

    /* JADX INFO: renamed from: com.airbnb.lottie.model.layer.TextLayer$3 */
    /* JADX INFO: loaded from: classes2.dex */
    static /* synthetic */ class C38623 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f51648a;

        static {
            int[] iArr = new int[DocumentData.Justification.values().length];
            f51648a = iArr;
            try {
                iArr[DocumentData.Justification.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f51648a[DocumentData.Justification.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f51648a[DocumentData.Justification.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    TextLayer(LottieDrawable lottieDrawable, Layer layer) {
        AnimatableFloatValue animatableFloatValue;
        AnimatableFloatValue animatableFloatValue2;
        AnimatableColorValue animatableColorValue;
        AnimatableColorValue animatableColorValue2;
        super(lottieDrawable, layer);
        this.f51626D = new StringBuilder(2);
        this.f51627E = new RectF();
        this.f51628F = new Matrix();
        int i3 = 1;
        this.f51629G = new Paint(i3) { // from class: com.airbnb.lottie.model.layer.TextLayer.1
            {
                setStyle(Paint.Style.FILL);
            }
        };
        this.f51630H = new Paint(i3) { // from class: com.airbnb.lottie.model.layer.TextLayer.2
            {
                setStyle(Paint.Style.STROKE);
            }
        };
        this.f51631I = new HashMap();
        this.f51632J = new LongSparseArray();
        this.f51634L = lottieDrawable;
        this.f51635M = layer.m44094b();
        TextKeyframeAnimation textKeyframeAnimationMo43944m = layer.m44111s().mo43944m();
        this.f51633K = textKeyframeAnimationMo43944m;
        textKeyframeAnimationMo43944m.m43842a(this);
        m44084i(textKeyframeAnimationMo43944m);
        AnimatableTextProperties animatableTextPropertiesM44112t = layer.m44112t();
        if (animatableTextPropertiesM44112t != null && (animatableColorValue2 = animatableTextPropertiesM44112t.f51397a) != null) {
            BaseKeyframeAnimation baseKeyframeAnimationMo43944m = animatableColorValue2.mo43944m();
            this.f51636N = baseKeyframeAnimationMo43944m;
            baseKeyframeAnimationMo43944m.m43842a(this);
            m44084i(this.f51636N);
        }
        if (animatableTextPropertiesM44112t != null && (animatableColorValue = animatableTextPropertiesM44112t.f51398b) != null) {
            BaseKeyframeAnimation baseKeyframeAnimationMo43944m2 = animatableColorValue.mo43944m();
            this.f51638P = baseKeyframeAnimationMo43944m2;
            baseKeyframeAnimationMo43944m2.m43842a(this);
            m44084i(this.f51638P);
        }
        if (animatableTextPropertiesM44112t != null && (animatableFloatValue2 = animatableTextPropertiesM44112t.f51399c) != null) {
            BaseKeyframeAnimation baseKeyframeAnimationMo43944m3 = animatableFloatValue2.mo43944m();
            this.f51640R = baseKeyframeAnimationMo43944m3;
            baseKeyframeAnimationMo43944m3.m43842a(this);
            m44084i(this.f51640R);
        }
        if (animatableTextPropertiesM44112t == null || (animatableFloatValue = animatableTextPropertiesM44112t.f51400d) == null) {
            return;
        }
        BaseKeyframeAnimation baseKeyframeAnimationMo43944m4 = animatableFloatValue.mo43944m();
        this.f51642T = baseKeyframeAnimationMo43944m4;
        baseKeyframeAnimationMo43944m4.m43842a(this);
        m44084i(this.f51642T);
    }

    /* JADX INFO: renamed from: P */
    private void m44118P(DocumentData.Justification justification, Canvas canvas, float f3) {
        int i3 = C38623.f51648a[justification.ordinal()];
        if (i3 == 2) {
            canvas.translate(-f3, 0.0f);
        } else {
            if (i3 != 3) {
                return;
            }
            canvas.translate((-f3) / 2.0f, 0.0f);
        }
    }

    /* JADX INFO: renamed from: Q */
    private String m44119Q(String str, int i3) {
        int iCodePointAt = str.codePointAt(i3);
        int iCharCount = Character.charCount(iCodePointAt) + i3;
        while (iCharCount < str.length()) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (!m44132d0(iCodePointAt2)) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt2);
            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
        }
        long j3 = iCodePointAt;
        if (this.f51632J.m2330d(j3)) {
            return (String) this.f51632J.m2331e(j3);
        }
        this.f51626D.setLength(0);
        while (i3 < iCharCount) {
            int iCodePointAt3 = str.codePointAt(i3);
            this.f51626D.appendCodePoint(iCodePointAt3);
            i3 += Character.charCount(iCodePointAt3);
        }
        String string = this.f51626D.toString();
        this.f51632J.m2336m(j3, string);
        return string;
    }

    /* JADX INFO: renamed from: R */
    private void m44120R(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    /* JADX INFO: renamed from: S */
    private void m44121S(FontCharacter fontCharacter, Matrix matrix, float f3, DocumentData documentData, Canvas canvas) {
        List listM44128Z = m44128Z(fontCharacter);
        for (int i3 = 0; i3 < listM44128Z.size(); i3++) {
            Path pathMo43809F = ((ContentGroup) listM44128Z.get(i3)).mo43809F();
            pathMo43809F.computeBounds(this.f51627E, false);
            this.f51628F.set(matrix);
            this.f51628F.preTranslate(0.0f, (-documentData.f51364g) * Utils.m44350e());
            this.f51628F.preScale(f3, f3);
            pathMo43809F.transform(this.f51628F);
            if (documentData.f51368k) {
                m44124V(pathMo43809F, this.f51629G, canvas);
                m44124V(pathMo43809F, this.f51630H, canvas);
            } else {
                m44124V(pathMo43809F, this.f51630H, canvas);
                m44124V(pathMo43809F, this.f51629G, canvas);
            }
        }
    }

    /* JADX INFO: renamed from: T */
    private void m44122T(String str, DocumentData documentData, Canvas canvas) {
        if (documentData.f51368k) {
            m44120R(str, this.f51629G, canvas);
            m44120R(str, this.f51630H, canvas);
        } else {
            m44120R(str, this.f51630H, canvas);
            m44120R(str, this.f51629G, canvas);
        }
    }

    /* JADX INFO: renamed from: U */
    private void m44123U(String str, DocumentData documentData, Canvas canvas, float f3) {
        int length = 0;
        while (length < str.length()) {
            String strM44119Q = m44119Q(str, length);
            length += strM44119Q.length();
            m44122T(strM44119Q, documentData, canvas);
            canvas.translate(this.f51629G.measureText(strM44119Q) + f3, 0.0f);
        }
    }

    /* JADX INFO: renamed from: V */
    private void m44124V(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    /* JADX INFO: renamed from: W */
    private void m44125W(String str, DocumentData documentData, Matrix matrix, Font font, Canvas canvas, float f3, float f4) {
        float fFloatValue;
        for (int i3 = 0; i3 < str.length(); i3++) {
            FontCharacter fontCharacter = (FontCharacter) this.f51635M.m43603c().m2638e(FontCharacter.m43925c(str.charAt(i3), font.m43921a(), font.m43923c()));
            if (fontCharacter != null) {
                m44121S(fontCharacter, matrix, f4, documentData, canvas);
                float fM43927b = ((float) fontCharacter.m43927b()) * f4 * Utils.m44350e() * f3;
                float f5 = documentData.f51362e / 10.0f;
                BaseKeyframeAnimation baseKeyframeAnimation = this.f51643U;
                if (baseKeyframeAnimation != null) {
                    fFloatValue = ((Float) baseKeyframeAnimation.mo43848h()).floatValue();
                } else {
                    BaseKeyframeAnimation baseKeyframeAnimation2 = this.f51642T;
                    if (baseKeyframeAnimation2 != null) {
                        fFloatValue = ((Float) baseKeyframeAnimation2.mo43848h()).floatValue();
                    }
                    canvas.translate(fM43927b + (f5 * f3), 0.0f);
                }
                f5 += fFloatValue;
                canvas.translate(fM43927b + (f5 * f3), 0.0f);
            }
        }
    }

    /* JADX INFO: renamed from: X */
    private void m44126X(DocumentData documentData, Matrix matrix, Font font, Canvas canvas) {
        BaseKeyframeAnimation baseKeyframeAnimation = this.f51644V;
        float fFloatValue = (baseKeyframeAnimation != null ? ((Float) baseKeyframeAnimation.mo43848h()).floatValue() : documentData.f51360c) / 100.0f;
        float fM44352g = Utils.m44352g(matrix);
        String str = documentData.f51358a;
        float fM44350e = documentData.f51363f * Utils.m44350e();
        List listM44130b0 = m44130b0(str);
        int size = listM44130b0.size();
        for (int i3 = 0; i3 < size; i3++) {
            String str2 = (String) listM44130b0.get(i3);
            float fM44129a0 = m44129a0(str2, font, fFloatValue, fM44352g);
            canvas.save();
            m44118P(documentData.f51361d, canvas, fM44129a0);
            canvas.translate(0.0f, (i3 * fM44350e) - (((size - 1) * fM44350e) / 2.0f));
            m44125W(str2, documentData, matrix, font, canvas, fM44352g, fFloatValue);
            canvas.restore();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0093 A[LOOP:0: B:20:0x0091->B:21:0x0093, LOOP_END] */
    /* JADX INFO: renamed from: Y */
    private void m44127Y(DocumentData documentData, Font font, Canvas canvas) {
        float fFloatValue;
        float fM44350e;
        List listM44130b0;
        int size;
        int i3;
        Typeface typefaceM44131c0 = m44131c0(font);
        if (typefaceM44131c0 == null) {
            return;
        }
        String strM43793c = documentData.f51358a;
        TextDelegate textDelegateM43739V = this.f51634L.m43739V();
        if (textDelegateM43739V != null) {
            strM43793c = textDelegateM43739V.m43793c(getName(), strM43793c);
        }
        this.f51629G.setTypeface(typefaceM44131c0);
        BaseKeyframeAnimation baseKeyframeAnimation = this.f51644V;
        float fFloatValue2 = baseKeyframeAnimation != null ? ((Float) baseKeyframeAnimation.mo43848h()).floatValue() : documentData.f51360c;
        this.f51629G.setTextSize(Utils.m44350e() * fFloatValue2);
        this.f51630H.setTypeface(this.f51629G.getTypeface());
        this.f51630H.setTextSize(this.f51629G.getTextSize());
        float fM44350e2 = documentData.f51363f * Utils.m44350e();
        float f3 = documentData.f51362e / 10.0f;
        BaseKeyframeAnimation baseKeyframeAnimation2 = this.f51643U;
        if (baseKeyframeAnimation2 == null) {
            BaseKeyframeAnimation baseKeyframeAnimation3 = this.f51642T;
            if (baseKeyframeAnimation3 != null) {
                fFloatValue = ((Float) baseKeyframeAnimation3.mo43848h()).floatValue();
            }
            fM44350e = ((f3 * Utils.m44350e()) * fFloatValue2) / 100.0f;
            listM44130b0 = m44130b0(strM43793c);
            size = listM44130b0.size();
            for (i3 = 0; i3 < size; i3++) {
                String str = (String) listM44130b0.get(i3);
                float fMeasureText = this.f51630H.measureText(str) + ((str.length() - 1) * fM44350e);
                canvas.save();
                m44118P(documentData.f51361d, canvas, fMeasureText);
                canvas.translate(0.0f, (i3 * fM44350e2) - (((size - 1) * fM44350e2) / 2.0f));
                m44123U(str, documentData, canvas, fM44350e);
                canvas.restore();
            }
        }
        fFloatValue = ((Float) baseKeyframeAnimation2.mo43848h()).floatValue();
        f3 += fFloatValue;
        fM44350e = ((f3 * Utils.m44350e()) * fFloatValue2) / 100.0f;
        listM44130b0 = m44130b0(strM43793c);
        size = listM44130b0.size();
        while (i3 < size) {
            String str2 = (String) listM44130b0.get(i3);
            float fMeasureText2 = this.f51630H.measureText(str2) + ((str2.length() - 1) * fM44350e);
            canvas.save();
            m44118P(documentData.f51361d, canvas, fMeasureText2);
            canvas.translate(0.0f, (i3 * fM44350e2) - (((size - 1) * fM44350e2) / 2.0f));
            m44123U(str2, documentData, canvas, fM44350e);
            canvas.restore();
        }
    }

    /* JADX INFO: renamed from: Z */
    private List m44128Z(FontCharacter fontCharacter) {
        if (this.f51631I.containsKey(fontCharacter)) {
            return (List) this.f51631I.get(fontCharacter);
        }
        List listM43926a = fontCharacter.m43926a();
        int size = listM43926a.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.add(new ContentGroup(this.f51634L, this, (ShapeGroup) listM43926a.get(i3)));
        }
        this.f51631I.put(fontCharacter, arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: a0 */
    private float m44129a0(String str, Font font, float f3, float f4) {
        float fM43927b = 0.0f;
        for (int i3 = 0; i3 < str.length(); i3++) {
            FontCharacter fontCharacter = (FontCharacter) this.f51635M.m43603c().m2638e(FontCharacter.m43925c(str.charAt(i3), font.m43921a(), font.m43923c()));
            if (fontCharacter != null) {
                fM43927b = (float) (((double) fM43927b) + (fontCharacter.m43927b() * ((double) f3) * ((double) Utils.m44350e()) * ((double) f4)));
            }
        }
        return fM43927b;
    }

    /* JADX INFO: renamed from: b0 */
    private List m44130b0(String str) {
        return Arrays.asList(str.replaceAll("\r\n", "\r").replaceAll("\n", "\r").split("\r"));
    }

    /* JADX INFO: renamed from: c0 */
    private Typeface m44131c0(Font font) {
        Typeface typeface;
        BaseKeyframeAnimation baseKeyframeAnimation = this.f51645W;
        if (baseKeyframeAnimation != null && (typeface = (Typeface) baseKeyframeAnimation.mo43848h()) != null) {
            return typeface;
        }
        Typeface typefaceM43741W = this.f51634L.m43741W(font.m43921a(), font.m43923c());
        return typefaceM43741W != null ? typefaceM43741W : font.m43924d();
    }

    /* JADX INFO: renamed from: d0 */
    private boolean m44132d0(int i3) {
        return Character.getType(i3) == 16 || Character.getType(i3) == 27 || Character.getType(i3) == 6 || Character.getType(i3) == 28 || Character.getType(i3) == 8 || Character.getType(i3) == 19;
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer, com.airbnb.lottie.animation.content.DrawingContent
    /* JADX INFO: renamed from: a */
    public void mo43796a(RectF rectF, Matrix matrix, boolean z2) {
        super.mo43796a(rectF, matrix, z2);
        rectF.set(0.0f, 0.0f, this.f51635M.m43602b().width(), this.f51635M.m43602b().height());
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer, com.airbnb.lottie.model.KeyPathElement
    /* JADX INFO: renamed from: g */
    public void mo43800g(Object obj, LottieValueCallback lottieValueCallback) {
        super.mo43800g(obj, lottieValueCallback);
        if (obj == LottieProperty.f50996a) {
            BaseKeyframeAnimation baseKeyframeAnimation = this.f51637O;
            if (baseKeyframeAnimation != null) {
                m44078H(baseKeyframeAnimation);
            }
            if (lottieValueCallback == null) {
                this.f51637O = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f51637O = valueCallbackKeyframeAnimation;
            valueCallbackKeyframeAnimation.m43842a(this);
            m44084i(this.f51637O);
            return;
        }
        if (obj == LottieProperty.f50997b) {
            BaseKeyframeAnimation baseKeyframeAnimation2 = this.f51639Q;
            if (baseKeyframeAnimation2 != null) {
                m44078H(baseKeyframeAnimation2);
            }
            if (lottieValueCallback == null) {
                this.f51639Q = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation2 = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f51639Q = valueCallbackKeyframeAnimation2;
            valueCallbackKeyframeAnimation2.m43842a(this);
            m44084i(this.f51639Q);
            return;
        }
        if (obj == LottieProperty.f51014s) {
            BaseKeyframeAnimation baseKeyframeAnimation3 = this.f51641S;
            if (baseKeyframeAnimation3 != null) {
                m44078H(baseKeyframeAnimation3);
            }
            if (lottieValueCallback == null) {
                this.f51641S = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation3 = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f51641S = valueCallbackKeyframeAnimation3;
            valueCallbackKeyframeAnimation3.m43842a(this);
            m44084i(this.f51641S);
            return;
        }
        if (obj == LottieProperty.f51015t) {
            BaseKeyframeAnimation baseKeyframeAnimation4 = this.f51643U;
            if (baseKeyframeAnimation4 != null) {
                m44078H(baseKeyframeAnimation4);
            }
            if (lottieValueCallback == null) {
                this.f51643U = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation4 = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f51643U = valueCallbackKeyframeAnimation4;
            valueCallbackKeyframeAnimation4.m43842a(this);
            m44084i(this.f51643U);
            return;
        }
        if (obj == LottieProperty.f50986F) {
            BaseKeyframeAnimation baseKeyframeAnimation5 = this.f51644V;
            if (baseKeyframeAnimation5 != null) {
                m44078H(baseKeyframeAnimation5);
            }
            if (lottieValueCallback == null) {
                this.f51644V = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation5 = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f51644V = valueCallbackKeyframeAnimation5;
            valueCallbackKeyframeAnimation5.m43842a(this);
            m44084i(this.f51644V);
            return;
        }
        if (obj != LottieProperty.f50993M) {
            if (obj == LottieProperty.f50995O) {
                this.f51633K.m43894q(lottieValueCallback);
                return;
            }
            return;
        }
        BaseKeyframeAnimation baseKeyframeAnimation6 = this.f51645W;
        if (baseKeyframeAnimation6 != null) {
            m44078H(baseKeyframeAnimation6);
        }
        if (lottieValueCallback == null) {
            this.f51645W = null;
            return;
        }
        ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation6 = new ValueCallbackKeyframeAnimation(lottieValueCallback);
        this.f51645W = valueCallbackKeyframeAnimation6;
        valueCallbackKeyframeAnimation6.m43842a(this);
        m44084i(this.f51645W);
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer
    /* JADX INFO: renamed from: t */
    void mo44085t(Canvas canvas, Matrix matrix, int i3) {
        canvas.save();
        if (!this.f51634L.m43740V0()) {
            canvas.concat(matrix);
        }
        DocumentData documentData = (DocumentData) this.f51633K.mo43848h();
        Font font = (Font) this.f51635M.m43607g().get(documentData.f51359b);
        if (font == null) {
            canvas.restore();
            return;
        }
        BaseKeyframeAnimation baseKeyframeAnimation = this.f51637O;
        if (baseKeyframeAnimation != null) {
            this.f51629G.setColor(((Integer) baseKeyframeAnimation.mo43848h()).intValue());
        } else {
            BaseKeyframeAnimation baseKeyframeAnimation2 = this.f51636N;
            if (baseKeyframeAnimation2 != null) {
                this.f51629G.setColor(((Integer) baseKeyframeAnimation2.mo43848h()).intValue());
            } else {
                this.f51629G.setColor(documentData.f51365h);
            }
        }
        BaseKeyframeAnimation baseKeyframeAnimation3 = this.f51639Q;
        if (baseKeyframeAnimation3 != null) {
            this.f51630H.setColor(((Integer) baseKeyframeAnimation3.mo43848h()).intValue());
        } else {
            BaseKeyframeAnimation baseKeyframeAnimation4 = this.f51638P;
            if (baseKeyframeAnimation4 != null) {
                this.f51630H.setColor(((Integer) baseKeyframeAnimation4.mo43848h()).intValue());
            } else {
                this.f51630H.setColor(documentData.f51366i);
            }
        }
        int iIntValue = ((this.f51561x.m43903h() == null ? 100 : ((Integer) this.f51561x.m43903h().mo43848h()).intValue()) * 255) / 100;
        this.f51629G.setAlpha(iIntValue);
        this.f51630H.setAlpha(iIntValue);
        BaseKeyframeAnimation baseKeyframeAnimation5 = this.f51641S;
        if (baseKeyframeAnimation5 != null) {
            this.f51630H.setStrokeWidth(((Float) baseKeyframeAnimation5.mo43848h()).floatValue());
        } else {
            BaseKeyframeAnimation baseKeyframeAnimation6 = this.f51640R;
            if (baseKeyframeAnimation6 != null) {
                this.f51630H.setStrokeWidth(((Float) baseKeyframeAnimation6.mo43848h()).floatValue());
            } else {
                this.f51630H.setStrokeWidth(documentData.f51367j * Utils.m44350e() * Utils.m44352g(matrix));
            }
        }
        if (this.f51634L.m43740V0()) {
            m44126X(documentData, matrix, font, canvas);
        } else {
            m44127Y(documentData, font, canvas);
        }
        canvas.restore();
    }
}
