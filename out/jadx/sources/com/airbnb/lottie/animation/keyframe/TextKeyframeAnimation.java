package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieFrameInfo;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class TextKeyframeAnimation extends KeyframeAnimation<DocumentData> {
    public TextKeyframeAnimation(List list) {
        super(list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public DocumentData mo43849i(Keyframe keyframe, float f3) {
        Object obj;
        LottieValueCallback lottieValueCallback = this.f51263e;
        if (lottieValueCallback == null) {
            return (f3 != 1.0f || (obj = keyframe.f51826c) == null) ? (DocumentData) keyframe.f51825b : (DocumentData) obj;
        }
        float f4 = keyframe.f51830g;
        Float f5 = keyframe.f51831h;
        float fFloatValue = f5 == null ? Float.MAX_VALUE : f5.floatValue();
        Object obj2 = keyframe.f51825b;
        DocumentData documentData = (DocumentData) obj2;
        Object obj3 = keyframe.f51826c;
        return (DocumentData) lottieValueCallback.m44392b(f4, fFloatValue, documentData, obj3 == null ? (DocumentData) obj2 : (DocumentData) obj3, f3, m43845d(), m43847f());
    }

    /* JADX INFO: renamed from: q */
    public void m43894q(final LottieValueCallback lottieValueCallback) {
        final LottieFrameInfo lottieFrameInfo = new LottieFrameInfo();
        final DocumentData documentData = new DocumentData();
        super.m43854n(new LottieValueCallback<DocumentData>() { // from class: com.airbnb.lottie.animation.keyframe.TextKeyframeAnimation.1
            @Override // com.airbnb.lottie.value.LottieValueCallback
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public DocumentData mo43598a(LottieFrameInfo lottieFrameInfo2) {
                lottieFrameInfo.m44381h(lottieFrameInfo2.m44379f(), lottieFrameInfo2.m44374a(), ((DocumentData) lottieFrameInfo2.m44380g()).f51358a, ((DocumentData) lottieFrameInfo2.m44375b()).f51358a, lottieFrameInfo2.m44377d(), lottieFrameInfo2.m44376c(), lottieFrameInfo2.m44378e());
                String str = (String) lottieValueCallback.mo43598a(lottieFrameInfo);
                DocumentData documentData2 = (DocumentData) (lottieFrameInfo2.m44376c() == 1.0f ? lottieFrameInfo2.m44375b() : lottieFrameInfo2.m44380g());
                documentData.m43920a(str, documentData2.f51359b, documentData2.f51360c, documentData2.f51361d, documentData2.f51362e, documentData2.f51363f, documentData2.f51364g, documentData2.f51365h, documentData2.f51366i, documentData2.f51367j, documentData2.f51368k);
                return documentData;
            }
        });
    }
}
