package com.bytedance.adsdk.p085Sg;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.adsdk.p085Sg.p088tN.p090tN.C5759Sg;
import com.bytedance.adsdk.p085Sg.p088tN.p090tN.C5762tN;
import com.bytedance.adsdk.p085Sg.p091vc.C5770vc;
import com.bytedance.adsdk.ugeno.InterfaceC5887tN;
import com.bytedance.component.sdk.annotation.FloatRange;
import com.bytedance.component.sdk.annotation.MainThread;
import com.bytedance.component.sdk.annotation.RawRes;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.vc */
/* JADX INFO: loaded from: classes14.dex */
public class C5767vc extends ImageView {

    /* JADX INFO: renamed from: Sg */
    private static final InterfaceC5723eT<Throwable> f63326Sg = new InterfaceC5723eT<Throwable>() { // from class: com.bytedance.adsdk.Sg.vc.1
        @Override // com.bytedance.adsdk.p085Sg.InterfaceC5723eT
        public void YFl(Throwable th) {
            C5770vc.YFl(th);
        }
    };
    private static final String YFl = "vc";
    private final InterfaceC5723eT<Throwable> AlY;
    private YFl Cfr;
    private final NjR DSW;

    /* JADX INFO: renamed from: EH */
    private final Set<Object> f63327EH;

    /* JADX INFO: renamed from: GA */
    private boolean f63328GA;

    /* JADX INFO: renamed from: Ga */
    private final Runnable f63329Ga;

    /* JADX INFO: renamed from: Ne */
    private int f63330Ne;

    @RawRes
    private int NjR;
    private int UZM;
    private int VOe;
    private final Handler Wwa;

    /* JADX INFO: renamed from: YI */
    private String f63331YI;
    private boolean YoT;
    private long aIu;

    /* JADX INFO: renamed from: bZ */
    private int f63332bZ;
    private Sg dXO;

    /* JADX INFO: renamed from: eT */
    private boolean f63333eT;

    /* JADX INFO: renamed from: lG */
    private DSW f63334lG;

    /* JADX INFO: renamed from: nc */
    private InterfaceC5887tN f63335nc;
    private final Set<AlY> pDU;

    /* JADX INFO: renamed from: qO */
    private Handler f63336qO;
    private String qsH;
    private C5678GA<DSW> rkt;

    /* JADX INFO: renamed from: tN */
    private final InterfaceC5723eT<DSW> f63337tN;

    /* JADX INFO: renamed from: vc */
    private int f63338vc;

    /* JADX INFO: renamed from: wN */
    private InterfaceC5723eT<Throwable> f63339wN;
    private C5762tN wXo;

    /* JADX INFO: renamed from: com.bytedance.adsdk.Sg.vc$4, reason: invalid class name */
    /* JADX INFO: loaded from: classes7.dex */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] YFl;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            YFl = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                YFl[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                YFl[ImageView.ScaleType.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                YFl[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.Sg.vc$AlY */
    /* JADX INFO: loaded from: classes10.dex */
    private enum AlY {
        SET_ANIMATION,
        SET_PROGRESS,
        SET_REPEAT_MODE,
        SET_REPEAT_COUNT,
        SET_IMAGE_ASSETS,
        PLAY_OPTION
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.Sg.vc$Sg */
    /* JADX INFO: loaded from: classes5.dex */
    public interface Sg {
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.Sg.vc$YFl */
    /* JADX INFO: loaded from: classes5.dex */
    public interface YFl {
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.Sg.vc$tN */
    /* JADX INFO: loaded from: classes13.dex */
    private static class tN extends View.BaseSavedState {
        public static final Parcelable.Creator<tN> CREATOR = new Parcelable.Creator<tN>() { // from class: com.bytedance.adsdk.Sg.vc.tN.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
            public tN createFromParcel(Parcel parcel) {
                return new tN(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
            public tN[] newArray(int i3) {
                return new tN[i3];
            }
        };
        boolean AlY;
        int DSW;

        /* JADX INFO: renamed from: Sg */
        int f63349Sg;
        String YFl;

        /* JADX INFO: renamed from: tN */
        float f63350tN;

        /* JADX INFO: renamed from: vc */
        int f63351vc;

        /* JADX INFO: renamed from: wN */
        String f63352wN;

        private tN(Parcel parcel) {
            super(parcel);
            this.YFl = parcel.readString();
            this.f63350tN = parcel.readFloat();
            this.AlY = parcel.readInt() == 1;
            this.f63352wN = parcel.readString();
            this.f63351vc = parcel.readInt();
            this.DSW = parcel.readInt();
        }

        tN(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeString(this.YFl);
            parcel.writeFloat(this.f63350tN);
            parcel.writeInt(this.AlY ? 1 : 0);
            parcel.writeString(this.f63352wN);
            parcel.writeInt(this.f63351vc);
            parcel.writeInt(this.DSW);
        }
    }

    public C5767vc(Context context) {
        super(context);
        this.f63337tN = new InterfaceC5723eT<DSW>() { // from class: com.bytedance.adsdk.Sg.vc.5
            @Override // com.bytedance.adsdk.p085Sg.InterfaceC5723eT
            public void YFl(DSW dsw) {
                C5767vc.this.setComposition(dsw);
            }
        };
        this.AlY = new InterfaceC5723eT<Throwable>() { // from class: com.bytedance.adsdk.Sg.vc.6
            @Override // com.bytedance.adsdk.p085Sg.InterfaceC5723eT
            public void YFl(Throwable th) {
                if (C5767vc.this.f63338vc != 0) {
                    C5767vc c5767vc = C5767vc.this;
                    c5767vc.setImageResource(c5767vc.f63338vc);
                }
                (C5767vc.this.f63339wN == null ? C5767vc.f63326Sg : C5767vc.this.f63339wN).YFl(th);
            }
        };
        this.f63338vc = 0;
        this.DSW = new NjR();
        this.f63333eT = false;
        this.YoT = false;
        this.f63328GA = true;
        this.pDU = new HashSet();
        this.f63327EH = new HashSet();
        this.Wwa = new Handler(Looper.getMainLooper());
        this.aIu = 0L;
        this.f63329Ga = new Runnable() { // from class: com.bytedance.adsdk.Sg.vc.3
            @Override // java.lang.Runnable
            public void run() {
                Log.i("TMe", "--==--- timer callback, timer: " + C5767vc.this.f63330Ne + ", " + C5767vc.this.VOe);
                if (C5767vc.this.f63330Ne > C5767vc.this.VOe) {
                    C5767vc.m56379EH(C5767vc.this);
                    C5762tN c5762tN = C5767vc.this.wXo;
                    StringBuilder sb = new StringBuilder();
                    sb.append(C5767vc.this.f63330Ne);
                    c5762tN.YFl(sb.toString());
                    C5767vc.this.invalidate();
                    C5767vc.this.m56380EH();
                    return;
                }
                if (C5767vc.this.f63332bZ < 0 || C5767vc.this.UZM < 0) {
                    Log.i("TMe", "--==--- timer end, frame invalid: " + C5767vc.this.f63332bZ + StringUtils.COMMA + C5767vc.this.UZM);
                } else {
                    Log.i("TMe", "--==--- timer end, play anim, startframe: " + C5767vc.this.f63332bZ);
                    C5767vc.this.YFl();
                    C5767vc c5767vc = C5767vc.this;
                    c5767vc.setFrame(c5767vc.f63332bZ);
                    C5767vc.this.YFl(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.Sg.vc.3.1
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            if (C5767vc.this.getFrame() < C5767vc.this.UZM - 1 || C5767vc.this.getFrame() >= C5767vc.this.UZM + 2) {
                                return;
                            }
                            Log.i("TMe", "--==--- timer end, play anim, endframe: " + C5767vc.this.UZM);
                            C5767vc.this.m56401Sg(this);
                            C5767vc.this.m56403vc();
                        }
                    });
                }
                if (TextUtils.isEmpty(C5767vc.this.f63331YI) || C5767vc.this.dXO == null) {
                    return;
                }
                Sg unused = C5767vc.this.dXO;
                String unused2 = C5767vc.this.f63331YI;
            }
        };
        qsH();
    }

    private void AlY(Matrix matrix, float f3, float f4, float f5, float f6) {
        if (f5 >= f3 || f6 >= f4) {
            if (f5 / f6 >= f3 / f4) {
                float f7 = f3 / f5;
                matrix.preScale(f7, f7);
                matrix.postTranslate(0.0f, (f4 - (f6 * f7)) / 2.0f);
                return;
            } else {
                float f8 = f4 / f6;
                matrix.preScale(f8, f8);
                matrix.postTranslate((f3 - (f5 * f8)) / 2.0f, 0.0f);
                return;
            }
        }
        if (f5 / f6 >= f3 / f4) {
            float f9 = f3 / f5;
            matrix.preScale(f9, f9);
            matrix.postTranslate(0.0f, (f4 - (f6 * f9)) / 2.0f);
        } else {
            float f10 = f4 / f6;
            matrix.preScale(f10, f10);
            matrix.postTranslate((f3 - (f5 * f10)) / 2.0f, 0.0f);
        }
    }

    /* JADX INFO: renamed from: EH */
    static /* synthetic */ int m56379EH(C5767vc c5767vc) {
        int i3 = c5767vc.f63330Ne;
        c5767vc.f63330Ne = i3 - 1;
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: EH */
    public void m56380EH() {
        this.Wwa.postDelayed(this.f63329Ga, 1000L);
    }

    /* JADX INFO: renamed from: GA */
    private void m56382GA() {
        C5678GA<DSW> c5678ga = this.rkt;
        if (c5678ga != null) {
            c5678ga.m56164Sg(this.f63337tN);
            this.rkt.AlY(this.AlY);
        }
    }

    private void NjR() {
        YFl(new Animator.AnimatorListener() { // from class: com.bytedance.adsdk.Sg.vc.7
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                C5767vc.this.m56400Sg(this);
                C5767vc.this.pDU();
            }
        });
    }

    /* JADX INFO: renamed from: Sg */
    private C5678GA<DSW> m56383Sg(final String str) {
        if (isInEditMode()) {
            return new C5678GA<>(new Callable<YoT<DSW>>() { // from class: com.bytedance.adsdk.Sg.vc.12
                @Override // java.util.concurrent.Callable
                /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
                public YoT<DSW> call() throws Exception {
                    return C5767vc.this.f63328GA ? qsH.m56273tN(C5767vc.this.getContext(), str) : qsH.m56274tN(C5767vc.this.getContext(), str, null);
                }
            }, true);
        }
        return this.f63328GA ? qsH.m56266Sg(getContext(), str) : qsH.m56267Sg(getContext(), str, (String) null);
    }

    /* JADX INFO: renamed from: Sg */
    private com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl m56385Sg(MotionEvent motionEvent) {
        C5759Sg c5759SgYFl;
        NjR njR = this.DSW;
        if (njR == null || (c5759SgYFl = njR.YFl()) == null) {
            return null;
        }
        return YFl(c5759SgYFl, motionEvent);
    }

    /* JADX INFO: renamed from: Sg */
    private void m56386Sg(Matrix matrix, float f3, float f4, float f5, float f6) {
        if (f5 < f3 && f6 < f4) {
            matrix.postTranslate((f3 - f5) / 2.0f, (f4 - f6) / 2.0f);
            return;
        }
        if (f5 / f6 >= f3 / f4) {
            float f7 = f3 / f5;
            matrix.preScale(f7, f7);
            matrix.postTranslate(0.0f, (f4 - (f6 * f7)) / 2.0f);
        } else {
            float f8 = f4 / f6;
            matrix.preScale(f8, f8);
            matrix.postTranslate((f3 - (f5 * f8)) / 2.0f, 0.0f);
        }
    }

    private void Wwa() {
        boolean zAlY = AlY();
        setImageDrawable(null);
        setImageDrawable(this.DSW);
        if (zAlY) {
            this.DSW.m56185eT();
        }
    }

    private C5678GA<DSW> YFl(@RawRes final int i3) {
        if (isInEditMode()) {
            return new C5678GA<>(new Callable<YoT<DSW>>() { // from class: com.bytedance.adsdk.Sg.vc.11
                @Override // java.util.concurrent.Callable
                /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
                public YoT<DSW> call() throws Exception {
                    return C5767vc.this.f63328GA ? qsH.m56268Sg(C5767vc.this.getContext(), i3) : qsH.m56269Sg(C5767vc.this.getContext(), i3, (String) null);
                }
            }, true);
        }
        return this.f63328GA ? qsH.YFl(getContext(), i3) : qsH.YFl(getContext(), i3, (String) null);
    }

    private C5725nc YFl(String str) {
        NjR njR;
        DSW dswM56184bZ;
        Map<String, C5725nc> mapRkt;
        if (TextUtils.isEmpty(str) || (njR = this.DSW) == null || (dswM56184bZ = njR.m56184bZ()) == null || (mapRkt = dswM56184bZ.rkt()) == null) {
            return null;
        }
        return mapRkt.get(str);
    }

    private com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl YFl(C5759Sg c5759Sg, MotionEvent motionEvent) {
        com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl YFl2;
        for (com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl yFl : c5759Sg.YoT()) {
            if (yFl instanceof C5759Sg) {
                if (yFl.qsH() && yFl.m56364vc() > 0.0f) {
                    RectF rectF = new RectF();
                    yFl.YFl(rectF, yFl.AlY(), true);
                    if (rectF.width() >= 3.0f && rectF.height() >= 3.0f && (YFl2 = YFl((C5759Sg) yFl, motionEvent)) != null) {
                        return YFl2;
                    }
                }
            } else if (yFl.qsH() && yFl.m56364vc() > 0.0f) {
                RectF rectF2 = new RectF();
                yFl.YFl(rectF2, yFl.AlY(), true);
                RectF rectF3 = new RectF();
                YFl(rectF3, rectF2);
                if (YFl(motionEvent, rectF3)) {
                    return yFl;
                }
            }
        }
        return null;
    }

    private C5762tN YFl(C5759Sg c5759Sg, String str) {
        for (com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl yFl : c5759Sg.YoT()) {
            if (yFl instanceof C5759Sg) {
                C5762tN c5762tNYFl = YFl((C5759Sg) yFl, str);
                if (c5762tNYFl != null) {
                    return c5762tNYFl;
                }
            } else if (TextUtils.equals(str, yFl.NjR()) && (yFl instanceof C5762tN)) {
                return (C5762tN) yFl;
            }
        }
        return null;
    }

    private void YFl(@FloatRange(from = 0.0d, to = 1.0d) float f3, boolean z2) {
        if (z2) {
            this.pDU.add(AlY.SET_PROGRESS);
        }
        this.DSW.AlY(f3);
    }

    private void YFl(Matrix matrix, float f3, float f4, float f5, float f6) {
        if (f5 / f6 >= f3 / f4) {
            float f7 = f4 / f6;
            matrix.preScale(f7, f7);
            matrix.postTranslate(-(((f5 * f7) - f3) / 2.0f), 0.0f);
        } else {
            float f8 = f3 / f5;
            matrix.preScale(f8, f8);
            matrix.postTranslate(0.0f, -(((f6 * f8) - f4) / 2.0f));
        }
    }

    private void YFl(RectF rectF, RectF rectF2) {
        float width = getWidth();
        float height = getHeight();
        float fWidth = this.DSW.getBounds().width();
        float fHeight = this.DSW.getBounds().height();
        if (width == 0.0f || height == 0.0f || fWidth == 0.0f || fHeight == 0.0f) {
            return;
        }
        Matrix matrix = new Matrix();
        int i3 = AnonymousClass4.YFl[getScaleType().ordinal()];
        if (i3 == 1) {
            YFl(matrix, width, height, fWidth, fHeight);
        } else if (i3 == 2) {
            m56386Sg(matrix, width, height, fWidth, fHeight);
        } else if (i3 == 3) {
            m56395tN(matrix, width, height, fWidth, fHeight);
        } else if (i3 == 4) {
            AlY(matrix, width, height, fWidth, fHeight);
        }
        matrix.mapRect(rectF, rectF2);
    }

    private void YFl(int[][] iArr) {
        if (iArr == null || iArr.length == 0) {
            return;
        }
        try {
            int[] iArr2 = iArr[0];
            int i3 = iArr2[0];
            final int i4 = iArr2[1];
            if (i3 < 0 || i4 < 0) {
                return;
            }
            Log.i("TMe", "--==--- inel enter, play anim, startframe: ".concat(String.valueOf(i3)));
            rkt();
            YFl();
            setFrame(i3);
            YFl(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.Sg.vc.10
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    if (C5767vc.this.getFrame() < i4 - 1 || C5767vc.this.getFrame() >= i4 + 2) {
                        return;
                    }
                    Log.i("TMe", "--==--- inel enter, play anim end, endframe: " + i4 + ", realFrame: " + C5767vc.this.getFrame());
                    C5767vc.this.m56401Sg(this);
                    C5767vc.this.m56403vc();
                }
            });
        } catch (Throwable unused) {
        }
    }

    private boolean YFl(MotionEvent motionEvent) {
        DSW.C5673Sg globalEvent = getGlobalEvent();
        return (globalEvent == null || TextUtils.isEmpty(globalEvent.YFl)) ? false : true;
    }

    private boolean YFl(MotionEvent motionEvent, RectF rectF) {
        if (motionEvent != null && rectF != null) {
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            if (x2 >= rectF.left && x2 <= rectF.right && y2 >= rectF.top && y2 <= rectF.bottom) {
                return true;
            }
        }
        return false;
    }

    private void YoT() {
        YFl(new Animator.AnimatorListener() { // from class: com.bytedance.adsdk.Sg.vc.9
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                aIu aiuM56175Ne;
                C5767vc.this.m56400Sg(this);
                String playDelayedELExpressTimeS = C5767vc.this.getPlayDelayedELExpressTimeS();
                if (!TextUtils.isEmpty(playDelayedELExpressTimeS) && (aiuM56175Ne = C5767vc.this.DSW.m56175Ne()) != null) {
                    try {
                        int i3 = Integer.parseInt(aiuM56175Ne.YFl(playDelayedELExpressTimeS)) * 1000;
                        if (C5767vc.this.aIu > 0) {
                            long jElapsedRealtime = (C5767vc.this.aIu + ((long) i3)) - SystemClock.elapsedRealtime();
                            Log.i("TMe", "--==-- lottie delayed time: ".concat(String.valueOf(jElapsedRealtime)));
                            if (jElapsedRealtime > 0) {
                                C5767vc.this.m56403vc();
                                C5767vc.this.setVisibility(8);
                                if (C5767vc.this.f63336qO == null) {
                                    C5767vc.this.f63336qO = new Handler(Looper.getMainLooper());
                                }
                                C5767vc.this.f63336qO.removeCallbacksAndMessages(null);
                                C5767vc.this.f63336qO.postDelayed(new Runnable() { // from class: com.bytedance.adsdk.Sg.vc.9.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        Log.i("TMe", "--==-- lottie real start play");
                                        C5767vc.this.setVisibility(0);
                                        C5767vc.this.YFl();
                                        C5767vc.this.m56387eT();
                                    }
                                }, jElapsedRealtime);
                                return;
                            }
                        }
                    } catch (NumberFormatException unused) {
                    }
                }
                C5767vc.this.m56387eT();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: eT */
    public void m56387eT() {
        Map<String, Object> map;
        DSW.YFl globalConfig = getGlobalConfig();
        if (globalConfig == null || (map = globalConfig.f62963Sg) == null) {
            return;
        }
        map.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DSW.YFl getGlobalConfig() {
        DSW dswM56184bZ;
        NjR njR = this.DSW;
        if (njR == null || (dswM56184bZ = njR.m56184bZ()) == null) {
            return null;
        }
        return dswM56184bZ.m56147eT();
    }

    private DSW.C5673Sg getGlobalEvent() {
        DSW dswM56184bZ;
        NjR njR = this.DSW;
        if (njR == null || (dswM56184bZ = njR.m56184bZ()) == null) {
            return null;
        }
        return dswM56184bZ.m56149nc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getPlayDelayedELExpressTimeS() {
        DSW dswM56184bZ;
        NjR njR = this.DSW;
        if (njR == null || (dswM56184bZ = njR.m56184bZ()) == null) {
            return null;
        }
        return dswM56184bZ.NjR();
    }

    /* JADX INFO: renamed from: lG */
    private void m56390lG() {
        this.f63334lG = null;
        this.DSW.qsH();
    }

    /* JADX INFO: renamed from: nc */
    private void m56391nc() {
        YFl(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.Sg.vc.8
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                Map<String, Object> map;
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (!(animatedValue instanceof Float) || ((Float) animatedValue).floatValue() < 0.98f) {
                    return;
                }
                C5767vc.this.m56401Sg(this);
                DSW.YFl globalConfig = C5767vc.this.getGlobalConfig();
                if (globalConfig == null || (map = globalConfig.f62964tN) == null || map.isEmpty() || C5767vc.this.Cfr == null) {
                    return;
                }
                YFl unused = C5767vc.this.Cfr;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pDU() {
        NjR njR;
        int i3;
        int i4;
        final int i5;
        if (this.f63334lG == null || (njR = this.DSW) == null) {
            return;
        }
        aIu aiuM56175Ne = njR.m56175Ne();
        DSW.C5674tN c5674tNQsH = this.f63334lG.qsH();
        if (c5674tNQsH == null || aiuM56175Ne == null) {
            return;
        }
        final int i6 = c5674tNQsH.YFl;
        if (i6 < 0) {
            Log.i("TMe", "--==--- timer fail, ke is invalid: ".concat(String.valueOf(i6)));
            return;
        }
        int[] iArr = c5674tNQsH.f62968wN;
        final int i7 = -1;
        if (iArr == null || iArr.length < 2) {
            i3 = -1;
            i4 = -1;
        } else {
            i4 = iArr[0];
            i3 = iArr[1];
        }
        String strYFl = aiuM56175Ne.YFl(c5674tNQsH.f62966tN);
        String strYFl2 = aiuM56175Ne.YFl(c5674tNQsH.AlY);
        try {
            i5 = Integer.parseInt(strYFl);
            try {
                i7 = Integer.parseInt(strYFl2);
            } catch (NumberFormatException unused) {
            }
        } catch (NumberFormatException unused2) {
            i5 = -1;
        }
        Log.i("TMe", "--==--- prepare timer, startS: " + i5 + ", lenS: " + i7);
        if (TextUtils.isEmpty(c5674tNQsH.f62965Sg)) {
            Log.i("TMe", "--==--- timer fail, id is invalid: " + c5674tNQsH.f62965Sg);
            return;
        }
        Log.i("TMe", "--==--- timer, id:" + c5674tNQsH.f62965Sg);
        C5762tN c5762tNM56394tN = m56394tN(c5674tNQsH.f62965Sg);
        if (c5762tNM56394tN != null) {
            Log.i("TMe", "--==--- timer success");
            this.f63331YI = c5674tNQsH.f62967vc;
            this.wXo = c5762tNM56394tN;
            this.f63330Ne = i5;
            this.VOe = i5 - i7;
            this.f63332bZ = i4;
            this.UZM = i3;
            YFl(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.Sg.vc.2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    if (C5767vc.this.getFrame() < i6 - 1 || C5767vc.this.getFrame() >= i6 + 2) {
                        return;
                    }
                    Log.i("TMe", "--==--- enter timer point, frame: " + C5767vc.this.getFrame());
                    C5767vc.this.m56401Sg(this);
                    if (i5 < 0 || i7 < 0) {
                        Log.i("TMe", "--==--- enter timer callback, NOT start timer");
                    } else {
                        Log.i("TMe", "--==--- enter timer callback, start timer");
                        C5767vc.this.m56380EH();
                    }
                    C5767vc.this.m56403vc();
                }
            });
        }
    }

    private void qsH() {
        setSaveEnabled(false);
        this.f63328GA = true;
        setFallbackResource(0);
        setImageAssetsFolder("");
        YFl(0.0f, false);
        YFl(false, getContext().getApplicationContext());
        setIgnoreDisabledSystemAnimations(false);
        this.DSW.YFl(Boolean.valueOf(C5770vc.YFl(getContext()) != 0.0f));
        NjR();
        m56391nc();
        YoT();
    }

    private void rkt() {
        this.Wwa.removeCallbacksAndMessages(null);
    }

    private void setCompositionTask(C5678GA<DSW> c5678ga) {
        this.pDU.add(AlY.SET_ANIMATION);
        m56390lG();
        m56382GA();
        this.rkt = c5678ga.YFl(this.f63337tN).m56165tN(this.AlY);
    }

    /* JADX INFO: renamed from: tN */
    private C5762tN m56394tN(String str) {
        C5759Sg c5759SgYFl;
        NjR njR = this.DSW;
        if (njR == null || (c5759SgYFl = njR.YFl()) == null) {
            return null;
        }
        return YFl(c5759SgYFl, str);
    }

    /* JADX INFO: renamed from: tN */
    private void m56395tN(Matrix matrix, float f3, float f4, float f5, float f6) {
        matrix.postTranslate((f3 - f5) / 2.0f, (f4 - f6) / 2.0f);
    }

    public boolean AlY() {
        return this.DSW.aIu();
    }

    /* JADX INFO: renamed from: Sg */
    public void m56399Sg() {
        this.DSW.m56172EH();
    }

    /* JADX INFO: renamed from: Sg */
    public void m56400Sg(Animator.AnimatorListener animatorListener) {
        this.DSW.m56178Sg(animatorListener);
    }

    /* JADX INFO: renamed from: Sg */
    public void m56401Sg(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.DSW.m56179Sg(animatorUpdateListener);
    }

    public Bitmap YFl(String str, Bitmap bitmap) {
        return this.DSW.YFl(str, bitmap);
    }

    @MainThread
    public void YFl() {
        this.pDU.add(AlY.PLAY_OPTION);
        this.DSW.NjR();
        if (this.aIu == 0) {
            this.aIu = SystemClock.elapsedRealtime();
        }
    }

    public void YFl(Animator.AnimatorListener animatorListener) {
        this.DSW.YFl(animatorListener);
    }

    public void YFl(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.DSW.YFl(animatorUpdateListener);
    }

    public void YFl(InterfaceC5887tN interfaceC5887tN) {
        this.f63335nc = interfaceC5887tN;
    }

    public void YFl(InputStream inputStream, String str) {
        setCompositionTask(qsH.YFl(inputStream, str));
    }

    public void YFl(String str, String str2) {
        YFl(new ByteArrayInputStream(str.getBytes()), str2);
    }

    @Deprecated
    public void YFl(boolean z2) {
        this.DSW.m56199wN(z2 ? -1 : 0);
    }

    public void YFl(boolean z2, Context context) {
        this.DSW.YFl(z2, context);
    }

    public boolean getClipToCompositionBounds() {
        return this.DSW.m56182Sg();
    }

    public DSW getComposition() {
        return this.f63334lG;
    }

    public long getDuration() {
        DSW dsw = this.f63334lG;
        if (dsw != null) {
            return (long) dsw.m56153wN();
        }
        return 0L;
    }

    public int getFrame() {
        return this.DSW.m56186lG();
    }

    public String getImageAssetsFolder() {
        return this.DSW.m56189tN();
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.DSW.AlY();
    }

    public float getMaxFrame() {
        return this.DSW.m56173GA();
    }

    public float getMinFrame() {
        return this.DSW.YoT();
    }

    public Wwa getPerformanceTracker() {
        return this.DSW.m56194vc();
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float getProgress() {
        return this.DSW.m56174Ga();
    }

    public EnumC5726qO getRenderMode() {
        return this.DSW.m56198wN();
    }

    public int getRepeatCount() {
        return this.DSW.m56188qO();
    }

    public int getRepeatMode() {
        return this.DSW.Wwa();
    }

    public float getSpeed() {
        return this.DSW.pDU();
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if ((drawable instanceof NjR) && ((NjR) drawable).m56198wN() == EnumC5726qO.SOFTWARE) {
            this.DSW.invalidateSelf();
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        NjR njR = this.DSW;
        if (drawable2 == njR) {
            super.invalidateDrawable(njR);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!isInEditMode() && this.YoT) {
            this.DSW.NjR();
        }
        InterfaceC5887tN interfaceC5887tN = this.f63335nc;
        if (interfaceC5887tN != null) {
            interfaceC5887tN.DSW();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rkt();
        Handler handler = this.f63336qO;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        m56402tN();
        m56399Sg();
        InterfaceC5887tN interfaceC5887tN = this.f63335nc;
        if (interfaceC5887tN != null) {
            interfaceC5887tN.qsH();
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        int i3;
        if (!(parcelable instanceof tN)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        tN tNVar = (tN) parcelable;
        super.onRestoreInstanceState(tNVar.getSuperState());
        this.qsH = tNVar.YFl;
        Set<AlY> set = this.pDU;
        AlY alY = AlY.SET_ANIMATION;
        if (!set.contains(alY) && !TextUtils.isEmpty(this.qsH)) {
            setAnimation(this.qsH);
        }
        this.NjR = tNVar.f63349Sg;
        if (!this.pDU.contains(alY) && (i3 = this.NjR) != 0) {
            setAnimation(i3);
        }
        if (!this.pDU.contains(AlY.SET_PROGRESS)) {
            YFl(tNVar.f63350tN, false);
        }
        if (!this.pDU.contains(AlY.PLAY_OPTION) && tNVar.AlY) {
            YFl();
        }
        if (!this.pDU.contains(AlY.SET_IMAGE_ASSETS)) {
            setImageAssetsFolder(tNVar.f63352wN);
        }
        if (!this.pDU.contains(AlY.SET_REPEAT_MODE)) {
            setRepeatMode(tNVar.f63351vc);
        }
        if (this.pDU.contains(AlY.SET_REPEAT_COUNT)) {
            return;
        }
        setRepeatCount(tNVar.DSW);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        tN tNVar = new tN(super.onSaveInstanceState());
        tNVar.YFl = this.qsH;
        tNVar.f63349Sg = this.NjR;
        tNVar.f63350tN = this.DSW.m56174Ga();
        tNVar.AlY = this.DSW.wXo();
        tNVar.f63352wN = this.DSW.m56189tN();
        tNVar.f63351vc = this.DSW.Wwa();
        tNVar.DSW = this.DSW.m56188qO();
        return tNVar;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int[][] iArr;
        com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl yFlM56385Sg = m56385Sg(motionEvent);
        if (yFlM56385Sg == null) {
            if (getGlobalConfig() == null || getGlobalConfig().YFl != 1) {
                return super.onTouchEvent(motionEvent);
            }
            return false;
        }
        String strNjR = yFlM56385Sg.NjR();
        if (yFlM56385Sg instanceof C5759Sg) {
            if (getGlobalConfig() == null || getGlobalConfig().YFl != 1) {
                return super.onTouchEvent(motionEvent);
            }
            return false;
        }
        if (strNjR != null && strNjR.startsWith("CSJCLOSE")) {
            rkt();
        }
        C5725nc c5725ncYFl = YFl(yFlM56385Sg.m56365wN());
        if (c5725ncYFl != null && motionEvent.getAction() == 1) {
            if (TextUtils.isEmpty(c5725ncYFl.m56262wN()) && strNjR != null && !strNjR.endsWith("CSJNO")) {
                YFl(motionEvent);
            }
            int[][] iArrM56261vc = c5725ncYFl.m56261vc();
            if (iArrM56261vc != null) {
                YFl(iArrM56261vc);
            } else if (getGlobalEvent() != null && (iArr = getGlobalEvent().f62962Sg) != null) {
                YFl(iArr);
            }
        }
        if (strNjR == null || !strNjR.startsWith("CSJNTP")) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    public void setAnimation(@RawRes int i3) {
        this.NjR = i3;
        this.qsH = null;
        setCompositionTask(YFl(i3));
    }

    public void setAnimation(String str) {
        this.qsH = str;
        this.NjR = 0;
        setCompositionTask(m56383Sg(str));
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        YFl(str, (String) null);
    }

    public void setAnimationFromUrl(String str) {
        setCompositionTask(this.f63328GA ? qsH.YFl(getContext(), str) : qsH.YFl(getContext(), str, (String) null));
    }

    public void setApplyingOpacityToLayersEnabled(boolean z2) {
        this.DSW.m56200wN(z2);
    }

    public void setCacheComposition(boolean z2) {
        this.f63328GA = z2;
    }

    public void setClipToCompositionBounds(boolean z2) {
        this.DSW.YFl(z2);
    }

    public void setComposition(DSW dsw) {
        if (C5772wN.YFl) {
            Log.v(YFl, "Set Composition \n".concat(String.valueOf(dsw)));
        }
        this.DSW.setCallback(this);
        this.f63334lG = dsw;
        this.f63333eT = true;
        boolean zYFl = this.DSW.YFl(dsw, getContext().getApplicationContext());
        this.f63333eT = false;
        if (getDrawable() != this.DSW || zYFl) {
            if (!zYFl) {
                Wwa();
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator<Object> it = this.f63327EH.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
    }

    public void setDefaultFontFileExtension(String str) {
        this.DSW.DSW(str);
    }

    public void setFailureListener(InterfaceC5723eT<Throwable> interfaceC5723eT) {
        this.f63339wN = interfaceC5723eT;
    }

    public void setFallbackResource(int i3) {
        this.f63338vc = i3;
    }

    public void setFontAssetDelegate(C5734tN c5734tN) {
        this.DSW.YFl(c5734tN);
    }

    public void setFontMap(Map<String, Typeface> map) {
        this.DSW.YFl(map);
    }

    public void setFrame(int i3) {
        this.DSW.m56191tN(i3);
    }

    public void setIgnoreDisabledSystemAnimations(boolean z2) {
        this.DSW.DSW(z2);
    }

    public void setImageAssetDelegate(com.bytedance.adsdk.p085Sg.AlY alY) {
        this.DSW.YFl(alY);
    }

    public void setImageAssetsFolder(String str) {
        this.DSW.YFl(str);
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        m56382GA();
        super.setImageBitmap(bitmap);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        m56382GA();
        super.setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i3) {
        m56382GA();
        super.setImageResource(i3);
    }

    public void setLottieAnimListener(YFl yFl) {
        this.Cfr = yFl;
    }

    public void setLottieClicklistener(Sg sg) {
        this.dXO = sg;
    }

    public void setMaintainOriginalImageBounds(boolean z2) {
        this.DSW.m56181Sg(z2);
    }

    public void setMaxFrame(int i3) {
        this.DSW.m56177Sg(i3);
    }

    public void setMaxFrame(String str) {
        this.DSW.m56192tN(str);
    }

    public void setMaxProgress(@FloatRange(from = 0.0d, to = 1.0d) float f3) {
        this.DSW.m56176Sg(f3);
    }

    public void setMinAndMaxFrame(String str) {
        this.DSW.AlY(str);
    }

    public void setMinFrame(int i3) {
        this.DSW.YFl(i3);
    }

    public void setMinFrame(String str) {
        this.DSW.m56180Sg(str);
    }

    public void setMinProgress(float f3) {
        this.DSW.YFl(f3);
    }

    public void setOutlineMasksAndMattes(boolean z2) {
        this.DSW.AlY(z2);
    }

    public void setPerformanceTrackingEnabled(boolean z2) {
        this.DSW.m56193tN(z2);
    }

    public void setProgress(@FloatRange(from = 0.0d, to = 1.0d) float f3) {
        YFl(f3, true);
    }

    public void setRenderMode(EnumC5726qO enumC5726qO) {
        this.DSW.YFl(enumC5726qO);
    }

    public void setRepeatCount(int i3) {
        this.pDU.add(AlY.SET_REPEAT_COUNT);
        this.DSW.m56199wN(i3);
    }

    public void setRepeatMode(int i3) {
        this.pDU.add(AlY.SET_REPEAT_MODE);
        this.DSW.AlY(i3);
    }

    public void setSafeMode(boolean z2) {
        this.DSW.m56196vc(z2);
    }

    public void setSpeed(float f3) {
        this.DSW.m56190tN(f3);
    }

    public void setTextDelegate(aIu aiu) {
        this.DSW.YFl(aiu);
    }

    public void setUseCompositionFrameRate(boolean z2) {
        this.DSW.qsH(z2);
    }

    /* JADX INFO: renamed from: tN */
    public void m56402tN() {
        this.DSW.rkt();
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        NjR njR;
        if (!this.f63333eT && drawable == (njR = this.DSW) && njR.aIu()) {
            m56403vc();
        } else if (!this.f63333eT && (drawable instanceof NjR)) {
            NjR njR2 = (NjR) drawable;
            if (njR2.aIu()) {
                njR2.m56183YI();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    @MainThread
    /* JADX INFO: renamed from: vc */
    public void m56403vc() {
        this.YoT = false;
        this.DSW.m56183YI();
    }

    @MainThread
    /* JADX INFO: renamed from: wN */
    public void m56404wN() {
        this.pDU.add(AlY.PLAY_OPTION);
        this.DSW.UZM();
    }
}
