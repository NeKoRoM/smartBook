package com.mbridge.msdk.dycreator.baseview.cusview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.mbridge.msdk.dycreator.baseview.GradientOrientationUtils;
import com.mbridge.msdk.dycreator.p235a.C16210b;
import com.mbridge.msdk.dycreator.p235a.EnumC16211c;
import com.mbridge.msdk.dycreator.p240e.C16277b;
import com.mbridge.msdk.foundation.tools.C16489af;
import java.util.HashMap;

/* JADX INFO: loaded from: classes11.dex */
public class MBCusRoundImageView extends ImageView {

    /* JADX INFO: renamed from: a */
    private int f122302a;

    /* JADX INFO: renamed from: b */
    private int f122303b;

    /* JADX INFO: renamed from: c */
    private int f122304c;

    /* JADX INFO: renamed from: d */
    private int f122305d;

    /* JADX INFO: renamed from: e */
    private Xfermode f122306e;

    /* JADX INFO: renamed from: f */
    private int f122307f;

    /* JADX INFO: renamed from: g */
    private int f122308g;

    /* JADX INFO: renamed from: h */
    private int f122309h;

    /* JADX INFO: renamed from: i */
    private int f122310i;

    /* JADX INFO: renamed from: j */
    private int f122311j;

    /* JADX INFO: renamed from: k */
    private int f122312k;

    /* JADX INFO: renamed from: l */
    private int f122313l;

    /* JADX INFO: renamed from: m */
    private int f122314m;

    /* JADX INFO: renamed from: n */
    private int f122315n;

    /* JADX INFO: renamed from: o */
    private float[] f122316o;

    /* JADX INFO: renamed from: p */
    private float[] f122317p;

    /* JADX INFO: renamed from: q */
    private RectF f122318q;

    /* JADX INFO: renamed from: r */
    private RectF f122319r;

    /* JADX INFO: renamed from: s */
    private boolean f122320s;

    /* JADX INFO: renamed from: t */
    private boolean f122321t;

    /* JADX INFO: renamed from: u */
    private Path f122322u;

    /* JADX INFO: renamed from: v */
    private Paint f122323v;

    /* JADX INFO: renamed from: com.mbridge.msdk.dycreator.baseview.cusview.MBCusRoundImageView$1 */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class C162301 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f122324a;

        static {
            int[] iArr = new int[EnumC16211c.values().length];
            f122324a = iArr;
            try {
                iArr[EnumC16211c.id.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f122324a[EnumC16211c.src.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f122324a[EnumC16211c.background.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f122324a[EnumC16211c.contentDescription.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f122324a[EnumC16211c.tag.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f122324a[EnumC16211c.visibility.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f122324a[EnumC16211c.scaleType.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f122324a[EnumC16211c.padding.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f122324a[EnumC16211c.paddingTop.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f122324a[EnumC16211c.paddingBottom.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f122324a[EnumC16211c.paddingLeft.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f122324a[EnumC16211c.paddingRight.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f122324a[EnumC16211c.layout_width.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f122324a[EnumC16211c.layout_height.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f122324a[EnumC16211c.gravity.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f122324a[EnumC16211c.layout_gravity.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
        }
    }

    public MBCusRoundImageView(Context context) {
        this(context, null);
    }

    public MBCusRoundImageView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, null, 0);
        try {
            setAttributeSet(attributeSet);
            setLayoutParams(generateLayoutParams(context, attributeSet));
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    public MBCusRoundImageView(Context context, @Nullable AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f122322u = new Path();
        this.f122323v = new Paint();
        this.f122316o = new float[8];
        this.f122317p = new float[8];
        this.f122319r = new RectF();
        this.f122318q = new RectF();
        this.f122306e = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
    }

    public ViewGroup.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        HashMap<String, EnumC16211c> mapM111730c = C16210b.m111720a().m111730c();
        int attributeCount = attributeSet.getAttributeCount();
        for (int i3 = 0; i3 < attributeCount; i3++) {
            EnumC16211c enumC16211c = mapM111730c.get(attributeSet.getAttributeName(i3));
            if (enumC16211c != null) {
                int i4 = C162301.f122324a[enumC16211c.ordinal()];
                if (i4 == 6) {
                    String attributeValue = attributeSet.getAttributeValue(i3);
                    if (!TextUtils.isEmpty(attributeValue)) {
                        if (attributeValue.equals("invisible")) {
                            setVisibility(4);
                        } else if (attributeValue.equalsIgnoreCase("gone")) {
                            setVisibility(8);
                        }
                    }
                } else if (i4 == 13) {
                    String attributeValue2 = attributeSet.getAttributeValue(i3);
                    if (attributeValue2.startsWith("f") || attributeValue2.startsWith("m")) {
                        layoutParams.width = -1;
                    } else if (attributeValue2.startsWith("wrap")) {
                        layoutParams.width = -2;
                    } else {
                        layoutParams.width = C16210b.m111720a().m111727b(attributeValue2);
                    }
                } else if (i4 == 14) {
                    String attributeValue3 = attributeSet.getAttributeValue(i3);
                    if (attributeValue3.startsWith("f") || attributeValue3.startsWith("m")) {
                        layoutParams.height = -1;
                    } else if (attributeValue3.startsWith("wrap")) {
                        layoutParams.height = -2;
                    } else {
                        layoutParams.height = C16210b.m111720a().m111727b(attributeValue3);
                    }
                }
            }
        }
        return layoutParams;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (canvas == null) {
            return;
        }
        try {
            canvas.saveLayer(this.f122318q, null, 31);
            int i3 = this.f122307f;
            int i4 = this.f122314m;
            int i5 = this.f122308g;
            canvas.scale(((i3 - (i4 * 2)) * 1.0f) / i3, ((i5 - (i4 * 2)) * 1.0f) / i5, i3 / 2.0f, i5 / 2.0f);
            super.onDraw(canvas);
            Paint paint = this.f122323v;
            if (paint != null) {
                paint.reset();
                this.f122323v.setAntiAlias(true);
                this.f122323v.setStyle(Paint.Style.FILL);
                this.f122323v.setXfermode(this.f122306e);
            }
            Path path = this.f122322u;
            if (path != null) {
                path.reset();
                this.f122322u.addRoundRect(this.f122318q, this.f122317p, Path.Direction.CCW);
            }
            canvas.drawPath(this.f122322u, this.f122323v);
            Paint paint2 = this.f122323v;
            if (paint2 != null) {
                paint2.setXfermode(null);
            }
            canvas.restore();
            if (this.f122320s) {
                int i6 = this.f122314m;
                int i7 = this.f122315n;
                RectF rectF = this.f122319r;
                float[] fArr = this.f122316o;
                try {
                    Path path2 = this.f122322u;
                    if (path2 != null) {
                        path2.reset();
                    }
                    Paint paint3 = this.f122323v;
                    if (paint3 != null) {
                        paint3.setStrokeWidth(i6);
                        this.f122323v.setColor(i7);
                        this.f122323v.setStyle(Paint.Style.STROKE);
                    }
                    Path path3 = this.f122322u;
                    if (path3 != null) {
                        path3.addRoundRect(rectF, fArr, Path.Direction.CCW);
                    }
                    canvas.drawPath(this.f122322u, this.f122323v);
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
        } catch (Exception e4) {
            C16489af.m112964a("MBridgeImageView", e4.getMessage());
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i3, int i4, int i5, int i6) {
        int i7;
        int i8;
        int i9;
        super.onSizeChanged(i3, i4, i5, i6);
        try {
            this.f122307f = i3;
            this.f122308g = i4;
            int i10 = 0;
            if (this.f122321t) {
                try {
                    if (this.f122316o != null && this.f122317p != null) {
                        while (true) {
                            i7 = 2;
                            if (i10 >= 2) {
                                break;
                            }
                            float[] fArr = this.f122316o;
                            int i11 = this.f122310i;
                            fArr[i10] = i11;
                            this.f122317p[i10] = i11 - (this.f122314m / 2.0f);
                            i10++;
                        }
                        while (true) {
                            i8 = 4;
                            if (i7 >= 4) {
                                break;
                            }
                            float[] fArr2 = this.f122316o;
                            int i12 = this.f122311j;
                            fArr2[i7] = i12;
                            this.f122317p[i7] = i12 - (this.f122314m / 2.0f);
                            i7++;
                        }
                        while (true) {
                            if (i8 >= 6) {
                                break;
                            }
                            float[] fArr3 = this.f122316o;
                            int i13 = this.f122312k;
                            fArr3[i8] = i13;
                            this.f122317p[i8] = i13 - (this.f122314m / 2.0f);
                            i8++;
                        }
                        for (i9 = 6; i9 < 8; i9++) {
                            float[] fArr4 = this.f122316o;
                            int i14 = this.f122313l;
                            fArr4[i9] = i14;
                            this.f122317p[i9] = i14 - (this.f122314m / 2.0f);
                        }
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            } else if (this.f122316o != null && this.f122317p != null) {
                while (true) {
                    try {
                        float[] fArr5 = this.f122316o;
                        if (i10 >= fArr5.length) {
                            break;
                        }
                        int i15 = this.f122309h;
                        fArr5[i10] = i15;
                        this.f122317p[i10] = i15 - (this.f122314m / 2.0f);
                        i10++;
                    } catch (Exception e4) {
                        e4.printStackTrace();
                    }
                }
            }
            RectF rectF = this.f122319r;
            if (rectF != null) {
                int i16 = this.f122314m;
                rectF.set(i16 / 2.0f, i16 / 2.0f, this.f122307f - (i16 / 2.0f), this.f122308g - (i16 / 2.0f));
            }
            RectF rectF2 = this.f122318q;
            if (rectF2 != null) {
                rectF2.set(0.0f, 0.0f, this.f122307f, this.f122308g);
            }
        } catch (Exception e5) {
            C16489af.m112967b("MBridgeImageView", e5.getMessage());
        }
    }

    public void setAttributeSet(AttributeSet attributeSet) {
        String[] strArrSplit;
        HashMap<String, EnumC16211c> mapM111730c = C16210b.m111720a().m111730c();
        int attributeCount = attributeSet.getAttributeCount();
        for (int i3 = 0; i3 < attributeCount; i3++) {
            EnumC16211c enumC16211c = mapM111730c.get(attributeSet.getAttributeName(i3));
            if (enumC16211c != null) {
                switch (C162301.f122324a[enumC16211c.ordinal()]) {
                    case 1:
                        String attributeValue = attributeSet.getAttributeValue(i3);
                        if (attributeValue.startsWith("@+id/")) {
                            setId(attributeValue.substring(5).hashCode());
                        }
                        break;
                    case 2:
                        C16210b.m111720a().m111726a(attributeSet.getAttributeValue(i3), this);
                        break;
                    case 3:
                        String attributeValue2 = attributeSet.getAttributeValue(i3);
                        if (attributeValue2.startsWith("#")) {
                            try {
                                strArrSplit = attributeValue2.split("-");
                            } catch (Exception unused) {
                                strArrSplit = null;
                            }
                            if (strArrSplit != null && strArrSplit.length <= 2) {
                                setBackgroundColor(C16210b.m111720a().m111722a(attributeSet.getAttributeValue(i3)));
                            } else if (strArrSplit == null || strArrSplit.length != 3) {
                                setBackgroundColor(C16210b.m111720a().m111722a(attributeSet.getAttributeValue(i3)));
                            } else {
                                try {
                                    GradientDrawable gradientDrawable = new GradientDrawable(GradientOrientationUtils.getOrientation(strArrSplit[2]), new int[]{Color.parseColor(strArrSplit[0]), Color.parseColor(strArrSplit[1])});
                                    gradientDrawable.setGradientType(0);
                                    setBackground(gradientDrawable);
                                } catch (Exception unused2) {
                                    setBackgroundColor(C16210b.m111720a().m111722a(attributeSet.getAttributeValue(i3)));
                                }
                            }
                        } else {
                            if (attributeValue2.startsWith("@drawable/")) {
                                attributeValue2 = attributeValue2.substring(10);
                            }
                            setBackgroundResource(getResources().getIdentifier(attributeValue2, "drawable", getContext().getPackageName()));
                        }
                        break;
                    case 4:
                        String attributeValue3 = attributeSet.getAttributeValue(i3);
                        if (!TextUtils.isEmpty(attributeValue3)) {
                            CharSequence charSequence = (String) C16277b.f122581a.get(attributeValue3.substring(8));
                            if (!TextUtils.isEmpty(charSequence)) {
                                setContentDescription(charSequence);
                            }
                        }
                        break;
                    case 5:
                        String attributeValue4 = attributeSet.getAttributeValue(i3);
                        if (!TextUtils.isEmpty(attributeValue4)) {
                            String str = C16277b.f122581a.get(attributeValue4.substring(8));
                            if (!TextUtils.isEmpty(str)) {
                                setTag(str);
                            }
                        }
                        break;
                    case 6:
                        String attributeValue5 = attributeSet.getAttributeValue(i3);
                        if (!TextUtils.isEmpty(attributeValue5)) {
                            if (attributeValue5.equals("invisible")) {
                                setVisibility(4);
                            } else if (attributeValue5.equalsIgnoreCase("gone")) {
                                setVisibility(8);
                            }
                        }
                        break;
                    case 7:
                        String attributeValue6 = attributeSet.getAttributeValue(i3);
                        if (!TextUtils.isEmpty(attributeValue6)) {
                            if (attributeValue6.equals("fitXY")) {
                                setScaleType(ImageView.ScaleType.FIT_XY);
                            } else if (attributeValue6.equals("centerInside")) {
                                setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                            } else if (attributeValue6.equals("centerCrop")) {
                                setScaleType(ImageView.ScaleType.CENTER_CROP);
                            }
                        }
                        break;
                    case 8:
                        int iM111727b = C16210b.m111720a().m111727b(attributeSet.getAttributeValue(i3));
                        this.f122305d = iM111727b;
                        this.f122304c = iM111727b;
                        this.f122303b = iM111727b;
                        this.f122302a = iM111727b;
                        setPadding(iM111727b, iM111727b, iM111727b, iM111727b);
                        break;
                    case 9:
                        int iM111727b2 = C16210b.m111720a().m111727b(attributeSet.getAttributeValue(i3));
                        this.f122303b = iM111727b2;
                        setPadding(this.f122302a, iM111727b2, this.f122304c, this.f122305d);
                        break;
                    case 10:
                        int iM111727b3 = C16210b.m111720a().m111727b(attributeSet.getAttributeValue(i3));
                        this.f122305d = iM111727b3;
                        setPadding(this.f122302a, this.f122303b, this.f122304c, iM111727b3);
                        break;
                    case 11:
                        int iM111727b4 = C16210b.m111720a().m111727b(attributeSet.getAttributeValue(i3));
                        this.f122302a = iM111727b4;
                        setPadding(iM111727b4, this.f122303b, this.f122304c, this.f122305d);
                        break;
                    case 12:
                        int iM111727b5 = C16210b.m111720a().m111727b(attributeSet.getAttributeValue(i3));
                        this.f122304c = iM111727b5;
                        setPadding(this.f122302a, this.f122303b, iM111727b5, this.f122305d);
                        break;
                }
            }
        }
    }

    public void setBorder(int i3, int i4, int i5) {
        this.f122320s = true;
        this.f122314m = i4;
        this.f122315n = i5;
        this.f122309h = i3;
    }

    public void setCornerRadius(int i3) {
        this.f122309h = i3;
    }

    public void setCustomBorder(int i3, int i4, int i5, int i6, int i7, int i8) {
        this.f122320s = true;
        this.f122321t = true;
        this.f122314m = i7;
        this.f122315n = i8;
        this.f122310i = i3;
        this.f122312k = i5;
        this.f122311j = i4;
        this.f122313l = i6;
    }
}
